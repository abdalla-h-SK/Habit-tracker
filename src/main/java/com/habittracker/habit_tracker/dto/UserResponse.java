package com.habittracker.habit_tracker.dto;

public record UserResponse(

        Integer id,
        String name,
        String email,
        String createdAt

) {}
