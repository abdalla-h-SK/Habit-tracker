package com.habittracker.habit_tracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record HabitRequest(

        @NotNull(message = "User ID is required")
        @Positive(message = "User ID must be a positive number")
        Integer userId,

        @NotBlank(message = "Habit name is required")
        @Size(min = 2, max = 100, message = "Habit name must be between 2 and 100 characters")
        String name,

        @Size(max = 500, message = "Description cannot exceed 500 characters")
        String description

) {}