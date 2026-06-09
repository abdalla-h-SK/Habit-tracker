package com.habittracker.habit_tracker.controller;

import com.habittracker.habit_tracker.dto.UserRequest;
import com.habittracker.habit_tracker.dto.UserResponse;
import com.habittracker.habit_tracker.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request){
        return ResponseEntity.ok(userService.createUser(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable("id") Integer id){
        return ResponseEntity.ok(userService.getUserById(id));
    }

}
