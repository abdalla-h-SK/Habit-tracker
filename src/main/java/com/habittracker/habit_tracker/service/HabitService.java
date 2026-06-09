package com.habittracker.habit_tracker.service;

import com.habittracker.habit_tracker.dto.HabitRequest;
import com.habittracker.habit_tracker.dto.HabitResponse;
import com.habittracker.habit_tracker.entity.Habit;
import com.habittracker.habit_tracker.entity.User;
import com.habittracker.habit_tracker.repository.HabitRepository;
import com.habittracker.habit_tracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HabitService {

    private final HabitRepository habitRepository;
    private final UserRepository userRepository;

    public HabitResponse createHabit(HabitRequest request) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new RuntimeException(String.format("User with id %d not found", request.userId())));

        Habit habit = Habit.builder()
                .name(request.name())
                .description(request.description())
                .user(user)
                .build();

        return toHabitResponse(habitRepository.save(habit));
    }

    public List<HabitResponse> getAllHabitsByUser(Integer userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException(String.format("User with id %d not found", userId)));

        return habitRepository.findByUserId(userId)
                .stream()
                .map(this::toHabitResponse)
                .toList();
    }

    public void deleteHabit(Integer id) {
        habitRepository.findById(id).ifPresentOrElse(habitRepository::delete,
                () -> {throw new RuntimeException(String.format("Habit with id %d not found", id));});
    }


    private HabitResponse toHabitResponse(Habit habit){
        return new HabitResponse(
                habit.getId(),
                habit.getUser().getId(),
                habit.getName(),
                habit.getDescription(),
                habit.getCreatedAt().toString()
        );
    }
}
