package com.taskforge.entity;
import com.taskforge.enums.Priority;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Task
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String category;
    private boolean completed;
    @Enumerated(EnumType.STRING)
    private Priority priority;
}