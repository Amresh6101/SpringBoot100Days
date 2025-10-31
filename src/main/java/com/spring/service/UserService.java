package com.spring.service;

import com.spring.entity.User;
import com.spring.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final Logger logger= LoggerFactory.getLogger(UserService.class);

    public User createUser(User user) {
        logger.info("creating user...");
        return userRepository.save(user);
    }

    public User updateUser(Long id, User updatedUser) {
        logger.info("updating user...");
        return userRepository.findById(id).map(user -> {
            user.setName(updatedUser.getName());
            user.setEmail(updatedUser.getEmail());
            return userRepository.save(user);
        }).orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public void deleteUser(Long id) {
        logger.debug("deleting user...");
        userRepository.deleteById(id);
    }

    public List<User> getAllUsers() {
        logger.warn("getAllUser user...");
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        logger.trace("getting user by id...");
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public List<User> searchUsers(String keyword) {
        logger.trace("searching user by keyword...");
        return userRepository.findByNameContainingIgnoreCase(keyword);
    }

}
