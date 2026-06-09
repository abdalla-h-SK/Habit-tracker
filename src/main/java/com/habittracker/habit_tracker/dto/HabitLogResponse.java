package com.habittracker.habit_tracker.dto;

public record HabitLogResponse(

        Integer id,
        Integer habitId,
        String logDate,
        Boolean completed,
        String createdAt

) {}
