package com.example.entity;

import javax.persistence.*;
import lombok.*;

@Entity
@Table(name = "tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    // OPEN, IN_PROGRESS, DONE
    private String status;

    // which user (software developer) this task belongs to
    private String assignedTo;
}
