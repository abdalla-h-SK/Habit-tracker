package com.habittracker.habit_tracker.controller;

import com.habittracker.habit_tracker.dto.HabitLogRequest;
import com.habittracker.habit_tracker.dto.HabitLogResponse;
import com.habittracker.habit_tracker.dto.StreakResponse;
import com.habittracker.habit_tracker.service.HabitLogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/habits")
@RequiredArgsConstructor
public class HabitLogController {

    private final HabitLogService habitLogService;

    @PostMapping("/{habitId}/log")
    public ResponseEntity<HabitLogResponse> createHabitLog(
            @Valid @RequestBody HabitLogRequest request,
            @PathVariable Integer habitId){
        return ResponseEntity.ok(habitLogService.createHabitLog(request, habitId));
    }

    @GetMapping("/{habitId}/logs")
    public ResponseEntity<List<HabitLogResponse>> getAllLogsForHabit(@PathVariable Integer habitId){
        return ResponseEntity.ok(habitLogService.getAllLogsForHabit(habitId));
    }

    @GetMapping("/{habitId}/streak")
    public ResponseEntity<StreakResponse> getCurrentStreakAndLongestStreak(@PathVariable Integer habitId){
        return ResponseEntity.ok(habitLogService.getCurrentStreakAndLongestStreak(habitId));
    }

    @DeleteMapping("/logs/{id}")
    public ResponseEntity<Void> deleteHabitLog(@PathVariable Integer id){
        habitLogService.deleteHabitLog(id);
        return ResponseEntity.noContent().build();
    }
}
