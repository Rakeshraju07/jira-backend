package com.jira.jira.service;

import com.jira.jira.model.User;
import com.jira.jira.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // create user
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // get all users
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // get user by id
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow();
    }

    // update user
    public User updateUser(Long id, User updatedUser) {
        User user = userRepository.findById(id).orElseThrow();

        user.setName(updatedUser.getName());
        user.setEmail(updatedUser.getEmail());
        user.setPassword(updatedUser.getPassword());
        user.setRole(updatedUser.getRole());

        return userRepository.save(user);
    }

    // delete user
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}