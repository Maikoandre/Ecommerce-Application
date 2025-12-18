package com.app.ecom;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final List<User> userList = new ArrayList<>();
    private Integer nextId = 1;

    public List<User> fetchAllUsers(){
        return userList;
    }

    public void addUser(User user){
        user.setId(nextId++);
        userList.add(user);
    }

    public Optional<User> fetchUser(Integer id){
        return userList.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public boolean updateUser(Integer id, User updatedUser){
        return userList.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .map(exitingUser -> {
                    exitingUser.setFirstName(updatedUser.getFirstName());
                    exitingUser.setLastName(updatedUser.getLastName());
                    return true;
                }).orElse(false);

    }
}
