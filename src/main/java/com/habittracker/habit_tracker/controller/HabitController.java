package com.habittracker.habit_tracker.controller;

import com.habittracker.habit_tracker.dto.HabitRequest;
import com.habittracker.habit_tracker.dto.HabitResponse;
import com.habittracker.habit_tracker.repository.HabitRepository;
import com.habittracker.habit_tracker.service.HabitService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/habits")
@RequiredArgsConstructor
public class HabitController {

    private final HabitService habitService;

    @PostMapping
    public ResponseEntity<HabitResponse> createHabit(@Valid @RequestBody HabitRequest request){
        return ResponseEntity.ok(habitService.createHabit(request));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<HabitResponse>> getAllHabitByUser(@PathVariable Integer userId){
        return ResponseEntity.ok(habitService.getAllHabitsByUser(userId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHabit(@PathVariable Integer id){
        habitService.deleteHabit(id);
        return ResponseEntity.noContent().build();
    }
}
