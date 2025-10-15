package org.example.projekatvebserver.service;


import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.JWTVerifier;
import org.apache.commons.codec.digest.DigestUtils;
import org.example.projekatvebserver.entities.User;
import org.example.projekatvebserver.repository.user.UserRepository;
import org.example.projekatvebserver.requests.AddUserRequest;

import javax.inject.Inject;
import java.util.Date;
import java.util.List;

public class UserService {
@Inject
UserRepository userRepository;
public String login(String email, String password){
    String hashPassword = DigestUtils.sha256Hex(password);

    User user = this.userRepository.findUserByEmail(email);

    if(!user.isActive()){
        return null;
    }
    if(!user.getLozinkaHash().trim().equals(hashPassword)){
        System.out.println("Lozinka se ne poklapa.");
        return null;
    }

    Date otvoreno = new Date();
    Date isticanje = new Date(otvoreno.getTime()+24*60*60*1000);

    Algorithm algorithm = Algorithm.HMAC256("secret");
    return JWT.create()
            .withIssuedAt(otvoreno)
            .withExpiresAt(isticanje)
            .withSubject(email)
            .withClaim("role", user.getTip().name())
            .withClaim("id", user.getId())
            .sign(algorithm);
}

    public boolean isAuthorized(String token){
        try {
            Algorithm algorithm = Algorithm.HMAC256("secret");
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT jwt = verifier.verify(token);

            String username = jwt.getSubject();

            User user = this.userRepository.findUserByEmail(username);

            return user != null;
        } catch (Exception e) {
            return false;
        }
    }
    public User addUser(AddUserRequest addUserRequest, String email) {
    User admin = this.userRepository.findUserByEmail(email);
    if(admin == null || !admin.getTip().name().equals("ADMIN")) {
        throw new RuntimeException("Samo admin ima pravo da dodaje nove ADMINE ili EVENT CREATORE!");
    }
    User user = new User();
    user.setEmail(addUserRequest.getEmail());
    user.setLozinkaHash(DigestUtils.sha256Hex(addUserRequest.getPassword()));
    user.setTip(User.Tip.valueOf(addUserRequest.getRole()));
    user.setIme(addUserRequest.getIme());
    user.setPrezime(addUserRequest.getPrezime());
    user.setStatus(1);
    return this.userRepository.addUser(user);
    }

    public Boolean isAdmin(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256("secret");
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT jwt = verifier.verify(token);
            String tip = jwt.getClaim("role").asString();
            return "ADMIN".equals(tip);
        } catch (Exception e) {
            return false;
        }
    }
    public Boolean isEventCreator(String token){
        try {
            Algorithm algorithm = Algorithm.HMAC256("secret");
            JWTVerifier verifier = JWT.require(algorithm).build();
            DecodedJWT jwt = verifier.verify(token);
            String tip = jwt.getClaim("role").asString();
            return "EVENT_CREATOR".equals(tip);
        }catch (Exception e) {
            return false;
        }
        }
        public List<User> findAllUsers() {
            return this.userRepository.findAllUsers();
        }
        public User updateUser(User user) {
        return this.userRepository.updateUser(user);
        }
         public User findUserById(long id) {
         return userRepository.findUserById(id);
    }
        public User setStatus(long id, boolean isActive) {
        User user = this.userRepository.findUserById(id);
        user.setStatus(isActive ? 1 : 0);
            return userRepository.updateUser(user);
        }
        public List<User> find10Users(int page) {
        return this.userRepository.find10Users(page);
        }
    }



