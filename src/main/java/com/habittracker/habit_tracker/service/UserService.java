package com.habittracker.habit_tracker.service;

import com.habittracker.habit_tracker.dto.UserRequest;
import com.habittracker.habit_tracker.dto.UserResponse;
import com.habittracker.habit_tracker.entity.User;
import com.habittracker.habit_tracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public UserResponse createUser(UserRequest request) {
        Optional<User> userInDb = userRepository.findByEmail(request.email());
        if (userInDb.isPresent()){
            throw new RuntimeException(String.format("Email: %s , already exists", request.email()));
        }

        User user = User.builder()
                .name(request.name())
                .email(request.email())
                .build();

        return toUserResponse(userRepository.save(user));
    }

    public UserResponse getUserById(Integer id) {
        return userRepository.findById(id)
                .map(this::toUserResponse)
                .orElseThrow(() -> new RuntimeException(String.format("User with id %d not found", id)));
    }



    private UserResponse toUserResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getCreatedAt().toString()
        );
    }
}
