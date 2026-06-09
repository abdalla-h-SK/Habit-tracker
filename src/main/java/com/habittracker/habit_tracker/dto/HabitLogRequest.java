package com.habittracker.habit_tracker.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public record HabitLogRequest(

        @NotNull(message = "User ID is required")
        @Positive(message = "User ID must be a positive number")
        Integer userId,

        @NotNull(message = "Completed status is required")
        Boolean completed,

        LocalDate logDate  // optional, defaults to today if null

) {}