package com.taskforge.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.temporal.*;

@Entity
@Data
@NoArgsConstructor
public class Habit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int currStreak;
    private LocalDate lastCompletedDate;
    private int longestStreak;
    public void markDoneToday() {
        LocalDate today = LocalDate.now();
        if (lastCompletedDate == null) {
            currStreak = 1;
        } else {
            long diff = ChronoUnit.DAYS.between(lastCompletedDate, today);

            if (diff == 0) {
                System.out.println("Already Completed Today!");
                return;
            } else if (diff == 1) {
                currStreak++;
            } else {
                currStreak = 1;
            }
        }
        lastCompletedDate = today;
        longestStreak = Math.max(longestStreak, currStreak);
    }

}