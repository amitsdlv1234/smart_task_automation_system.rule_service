package com.smart_task_automation_system.rule_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "rules")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Rule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String conditionType;     // e.g., PENDING_FOR_DAYS, DUE_SOON
    private Integer conditionValue;   // e.g., 2 days

    private String actionType;        // e.g., SEND_REMINDER, UPDATE_STATUS

    @Column(length = 4000)
    private String actionPayload;     // json string (email template or status)

    private boolean enabled = true;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}

