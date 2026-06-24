package vn.chishiya.identity_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

import org.springframework.web.bind.annotation.RequestMapping;

import vn.chishiya.identity_service.dto.request.UserCreationRequest;
import vn.chishiya.identity_service.entity.User;
import vn.chishiya.identity_service.service.UserService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import vn.chishiya.identity_service.dto.request.UserUpdateRequest;
import vn.chishiya.identity_service.dto.response.ApiResponse;


@RestController
@RequestMapping("/users")
@Slf4j(topic = "USER-CONTROLLER")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public ApiResponse<User> createUser(@RequestBody @Valid UserCreationRequest req) {
        ApiResponse<User> apiResponse = new ApiResponse<>();
        apiResponse.setMessage("User created successfully!");
        apiResponse.setResult(userService.createUser(req));
        return apiResponse;
    }

    @GetMapping
    public List<User> getUsers() {
        return userService.getUsers();
    }

    @GetMapping("/{userId}")
    public User getUserById(@PathVariable("userId") String userId) {
        return userService.getUserById(userId);
    }

    @PutMapping("/{userId}")
    public User updateUser(@PathVariable("userId") String userId, @RequestBody UserUpdateRequest req) {
        return userService.updateUser(userId, req);
    }

    @DeleteMapping("/{userId}")
    public String deleteUser(@PathVariable("userId") String userId) {
        userService.deleteUser(userId);
        return "User has been deleted";
    }
}
