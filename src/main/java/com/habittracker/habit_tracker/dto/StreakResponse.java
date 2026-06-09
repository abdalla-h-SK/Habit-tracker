package com.habittracker.habit_tracker.dto;

public record StreakResponse(
        Integer currentStreak,
        Integer longestStreak
) {}
