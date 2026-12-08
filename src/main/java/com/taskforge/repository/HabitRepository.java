package com.taskforge.repository;

import com.taskforge.entity.Habit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HabitRepository extends JpaRepository<Habit, Long>
{

}
