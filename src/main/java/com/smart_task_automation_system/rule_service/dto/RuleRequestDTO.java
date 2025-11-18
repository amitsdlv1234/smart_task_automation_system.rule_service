package com.smart_task_automation_system.rule_service.dto;

import lombok.Data;

@Data
public class RuleRequestDTO {
    private String name;
    private String conditionType;
    private Integer conditionValue;
    private String actionType;
    private String actionPayload;
    private Boolean enabled;
}
