package org.example.model;
import java.security.MessageDigest;

import java.security.NoSuchAlgorithmException;
import java.util.*;

public class UserService {

    UserRepository userRepo = new UserRepository();

    public UserService() {

    }

    public User register(String username, String password) {

        if (userRepo.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        User user = new User(username, hashPassword(password));
        return this.userRepo.addUser(user);

    }


    public User login(String username, String password) {

        Optional<User> user = userRepo.findByUsername(username);

        if (user.isEmpty()) {
            throw new RuntimeException("Username does not exist");
        }

        User userAccount = user.get();

        if (!userAccount.getPassword().equals(hashPassword(password))) {
            throw new RuntimeException("Wrong Password");
        }

        return userAccount;
    }

    public void changePassword(Long userId, String oldPassword, String newPassword) {

    }



    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(password.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            // SHA-256 is always available, this will never happen
            throw new RuntimeException("Hashing algorithm not found", e);
        }
    }

    private String hashP(String Password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(Password.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        }
        catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Hash algorithm not found", e);
        }
    }

}
