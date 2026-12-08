package com.taskforge.service;

import com.taskforge.entity.Habit;
import com.taskforge.repository.HabitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HabitService
{
    @Autowired
    private HabitRepository habitRepository;

    public Habit createHabit(Habit habit)
    {
        return habitRepository.save(habit);
    }
    public List<Habit> getAllHabits()
    {
        return habitRepository.findAll();
    }
    public  Habit markHabitDone(Long id)
    {
        Habit habit = habitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habit not found"));

        habit.markDoneToday();
        return habitRepository.save(habit);
    }
}
