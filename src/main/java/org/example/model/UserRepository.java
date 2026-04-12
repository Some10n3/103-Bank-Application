package org.example.model;

import java.util.*;

public class UserRepository {

    List<User> userList = new ArrayList<User>();
    Long userIdCount = 0L;

    public UserRepository() {

    }

    public User addUser(User user) {

        user.setId(userIdCount++);
        this.userList.add(user);

        return user;

    }

    public Optional<User> findUserById(Long userId) {

        for (User user : userList) {
            if (user.getId().equals(userId)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();

    }

    public Optional<User> findByUsername(String username) {

        if (userList.isEmpty()) { throw new RuntimeException("User list is empty"); }

        for (User user : userList) {
            if (user.getUsername().equals(username)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();

    }


}
