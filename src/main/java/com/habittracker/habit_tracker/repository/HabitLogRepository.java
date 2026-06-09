package com.habittracker.habit_tracker.repository;

import com.habittracker.habit_tracker.entity.HabitLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface HabitLogRepository extends JpaRepository<HabitLog, Integer> {
    List<HabitLog> findByHabitIdOrderByLogDateDesc(Integer habitId);

    boolean existsByHabitIdAndLogDate(Integer habitId, LocalDate logDate);
}
