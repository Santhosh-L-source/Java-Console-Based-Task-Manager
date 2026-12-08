package com.taskforge.controller;

import com.taskforge.entity.Habit;
import com.taskforge.service.HabitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/habits")
@RestController
public class HabitController
{
    @Autowired
    private HabitService habitService;

    @PostMapping
    public Habit createHabits(@RequestBody Habit habit)
    {
        return habitService.createHabit(habit);
    }

    @GetMapping
    public List<Habit> getAllHabits() {
        return habitService.getAllHabits();
    }

    @PutMapping("/{id}/mark-done")
    public Habit markHabitDone(@PathVariable Long id) {
        return habitService.markHabitDone(id);
    }
}
