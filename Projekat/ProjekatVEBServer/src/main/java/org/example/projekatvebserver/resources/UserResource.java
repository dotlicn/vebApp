package org.example.projekatvebserver.resources;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.example.projekatvebserver.entities.User;
import org.example.projekatvebserver.requests.AddUserRequest;
import org.example.projekatvebserver.requests.LoginRequest;
import org.example.projekatvebserver.service.UserService;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

    @Path("/users")
    public class UserResource {

        @Inject
        private UserService userService;

        @POST
        @Path("/login")
        @Produces({MediaType.APPLICATION_JSON})
        @Consumes({MediaType.APPLICATION_JSON})
        public Response login(@Valid LoginRequest loginRequest)
        {
            Map<String, String> response = new HashMap<>();

            String jwt = this.userService.login(loginRequest.getEmail(), loginRequest.getPassword());
            if (jwt == null) {
                response.put("message", "These credentials do not match our records");
                return Response.status(422, "Unprocessable Entity").entity(response).build();
            }

            response.put("jwt", jwt);

            return Response.ok(response).build();
        }
        @POST
        @Path("/create")
        @Produces(MediaType.APPLICATION_JSON)
        @Consumes(MediaType.APPLICATION_JSON)
        public Response addAdmin(@HeaderParam("Authorization")String authHeader, AddUserRequest addUserRequest){
            try {
                if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                    return Response.status(401, "Unauthorized").build();
                }
                String token = authHeader.replace("Bearer ", "").trim();
                Algorithm algorithm = Algorithm.HMAC256("secret");
                JWTVerifier verifier = JWT.require(algorithm).build();
                DecodedJWT jwt = verifier.verify(token);
                String adminEmail = jwt.getSubject();

                User newUser = userService.addUser(addUserRequest, adminEmail);
                return Response.ok(newUser).build();
            }

            catch (Exception e) {
                return Response.status(500).entity("Greška prilikom kreiranja korisnika").build();
            }
        }
        @Produces(MediaType.APPLICATION_JSON)
        @Consumes(MediaType.APPLICATION_JSON)
        @GET
        public Response getAllUsers(@HeaderParam("Authorization")String authHeader, @QueryParam("page") @DefaultValue("1") int page){
            try {
                if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                    return Response.status(401, "Unauthorized").build();
                }

                List<User> users = userService.find10Users(page);

                return Response.ok(users).build();
            } catch (Exception e) {
                e.printStackTrace();
                return Response.status(500).entity("Greška prilikom dobijanja korisnika").build();
            }
        }
        @Path("/{id}")
        @Produces(MediaType.APPLICATION_JSON)
        @Consumes(MediaType.APPLICATION_JSON)
        @PUT
        public User updateUser(@PathParam("id") int id, User user){
            user.setId(id);
            return this.userService.updateUser(user);
        }

        @Path("/{id}/status")
        @Produces(MediaType.APPLICATION_JSON)
        @Consumes(MediaType.APPLICATION_JSON)
        @PUT
        public Response setStatus(@PathParam("id") Long id, @QueryParam("active") boolean isActive){
            User user = userService.setStatus(id, isActive);
            return Response.ok(user).build();

        }








    }


