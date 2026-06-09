package com.habittracker.habit_tracker.service;

import com.habittracker.habit_tracker.dto.HabitLogRequest;
import com.habittracker.habit_tracker.dto.HabitLogResponse;
import com.habittracker.habit_tracker.dto.StreakResponse;
import com.habittracker.habit_tracker.entity.Habit;
import com.habittracker.habit_tracker.entity.HabitLog;
import com.habittracker.habit_tracker.entity.User;
import com.habittracker.habit_tracker.repository.HabitLogRepository;
import com.habittracker.habit_tracker.repository.HabitRepository;
import com.habittracker.habit_tracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HabitLogService {

    private final HabitRepository habitRepository;
    private final HabitLogRepository logRepository;
    private final UserRepository userRepository;

    public HabitLogResponse createHabitLog(HabitLogRequest request, Integer habitId) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() ->
                        new RuntimeException(String.format("User with id %d not found", request.userId())));

        Habit habit = habitRepository.findById(habitId)
                .orElseThrow(() ->
                        new RuntimeException(String.format("Habit with id %d not found", habitId)));

        if (!habit.getUser().getId().equals(request.userId())) {
            throw new RuntimeException("This habit does not belong to this user");
        }


        var logDate = request.logDate() != null ? request.logDate() : LocalDate.now();

        if (logRepository.existsByHabitIdAndLogDate(habitId, logDate)){
            throw new RuntimeException("Can't create 2 logs for a single habit in the same day");
        }

        HabitLog habitLog = HabitLog.builder()
                .completed(request.completed())
                .logDate(logDate)
                .habit(habit)
                .build();

        return toHabitLogResponse(logRepository.save(habitLog));
    }

    public List<HabitLogResponse> getAllLogsForHabit(Integer habitId) {
        habitRepository.findById(habitId)
                .orElseThrow(() ->
                        new RuntimeException(String.format("Habit with id %d not found", habitId)));

        return logRepository.findByHabitIdOrderByLogDateDesc(habitId).stream()
                .map(this::toHabitLogResponse)
                .toList();
    }

    public StreakResponse getCurrentStreakAndLongestStreak(Integer habitId) {
        habitRepository.findById(habitId)
                .orElseThrow(() ->
                        new RuntimeException(String.format("Habit with id %d not found", habitId)));

        List<HabitLog> logs = logRepository.findByHabitIdOrderByLogDateDesc(habitId);

        int currentStreak, longestStreak;
        currentStreak = calculateCurrentStreak(logs);
        longestStreak = calculateLongestStreak(logs);

        return new StreakResponse(
                currentStreak,
                longestStreak
        );
    }

    private int calculateCurrentStreak(List<HabitLog> logs) {
        if (logs.isEmpty()) return 0;

        LocalDate today = LocalDate.now();
        LocalDate mostRecent = logs.getFirst().getLogDate();

        if (mostRecent.isBefore(today.minusDays(1))) return 0;

        if (!logs.getFirst().isCompleted()){
            return 0;
        }

        int c_streak = 1;
        int i = 0;

        while (i < logs.size() -1 &&
                logs.get(i).getLogDate().equals(logs.get(i+1).getLogDate().plusDays(1)) &&
                logs.get(i+1).isCompleted()
        ){
            c_streak ++;
            i ++;
        }

        return c_streak;
    }

    private int calculateLongestStreak(List<HabitLog> logs) {
        if (logs.isEmpty()) return 0;

        int m_streak = 0;
        int j = 0;
        int i, c_streak;

        while (j < logs.size()){
            i = j;
            if (!logs.get(i).isCompleted()){
                c_streak = 0;
            }else{
                c_streak = 1;
                while (i < logs.size() -1 &&
                        logs.get(i).getLogDate().equals(logs.get(i+1).getLogDate().plusDays(1)) &&
                        logs.get(i+1).isCompleted()
                ){
                    c_streak ++;
                    i ++;
                }
            }
            m_streak = Math.max(m_streak, c_streak);
            j ++;
        }
        return m_streak;
    }

    public void deleteHabitLog(Integer id) {
        logRepository.findById(id).ifPresentOrElse(logRepository::delete,
                () -> {
            throw new RuntimeException(String.format("HabitLog with id %d not found", id));
        });
    }


    private HabitLogResponse toHabitLogResponse(HabitLog log){
        return new HabitLogResponse(
                log.getId(),
                log.getHabit().getId(),
                log.getLogDate().toString(),
                log.isCompleted(),
                log.getCreatedAt().toString()
        );
    }
}
