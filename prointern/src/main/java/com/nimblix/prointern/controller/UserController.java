package com.nimblix.prointern.controller;

import com.nimblix.prointern.dto.LoginRequest;
import com.nimblix.prointern.dto.SignupRequest;
import com.nimblix.prointern.model.User;
import com.nimblix.prointern.service.UserService;
import com.nimblix.prointern.util.UserResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/apiauth")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<User> signup(@RequestBody SignupRequest request) {
        return new ResponseEntity<>(userService.registerUser(request),HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse<User>> login(@RequestBody LoginRequest request) {
        try {
            User user = userService.loginUser(request.getEmail(), request.getPassword());
            return ResponseEntity.ok(new UserResponse<>(true, "Login successful", user));
        } catch (RuntimeException e) {
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new UserResponse<>(false, e.getMessage(), null));
        }
    }

}
