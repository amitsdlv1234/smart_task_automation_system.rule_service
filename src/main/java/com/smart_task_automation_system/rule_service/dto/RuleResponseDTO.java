package com.smart_task_automation_system.rule_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RuleResponseDTO {
    private Long id;
    private String name;
    private String conditionType;
    private Integer conditionValue;
    private String actionType;
    private String actionPayload;
    private boolean enabled;
}
