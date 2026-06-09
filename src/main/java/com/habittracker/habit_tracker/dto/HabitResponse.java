package com.habittracker.habit_tracker.dto;

public record HabitResponse(

        Integer id,
        Integer userId,
        String name,
        String description,
        String createdAt

) {}
