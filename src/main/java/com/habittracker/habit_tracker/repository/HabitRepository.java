package com.habittracker.habit_tracker.repository;

import com.habittracker.habit_tracker.entity.Habit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HabitRepository extends JpaRepository<Habit, Integer> {
    List<Habit> findByUserId(Integer userId);
}
