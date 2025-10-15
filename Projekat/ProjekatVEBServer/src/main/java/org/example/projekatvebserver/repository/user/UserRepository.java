package org.example.projekatvebserver.repository.user;

import org.example.projekatvebserver.entities.User;

import java.util.List;

public interface UserRepository {
    User findUserById(long id);
    User findUserByEmail(String email);
    User addUser(User user);
    void deleteUser(Long id);
    List<User> findAllUsers();
    User updateUser(User user);
    List<User> find10Users(int page);
}
