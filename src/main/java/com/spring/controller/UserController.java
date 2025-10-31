package com.spring.controller;

import com.spring.entity.User;
import com.spring.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public User createUser(@RequestBody User user){
        return  userService.createUser(user);

    }

    @PutMapping("/{id}")
    public  User updateUser(@PathVariable(value = "u1") Long u1,@RequestBody User user){
        return userService.updateUser(u1,user);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "User deleted successfully!";
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{userId}")
    public User getUserById(@PathVariable(value = "userId") Long id) {
        return userService.getUserById(id);
    }
    //note mapping and value inside path variable must be same otherwise it will give error

    @GetMapping("/search")
    public List<User> searchUsers(@RequestParam String keyword) {
        return userService.searchUsers(keyword);
    }

}
