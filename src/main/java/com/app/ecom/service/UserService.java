package com.app.ecom.service;

import com.app.ecom.repository.UserRepository;
import com.app.ecom.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public List<User> fetchAllUsers(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public Optional<User> fetchUser(Integer id){
        return userRepository.findById(id);
    }

    public boolean updateUser(Integer id, User updatedUser){
        return userRepository.findById(id)
                .map(exitingUser -> {
                    exitingUser.setFirstName(updatedUser.getFirstName());
                    exitingUser.setLastName(updatedUser.getLastName());
                    userRepository.save(exitingUser);
                    return true;
                }).orElse(false);

    }
}
