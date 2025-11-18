package com.smart_task_automation_system.rule_service.service;

import com.smart_task_automation_system.rule_service.dto.*;
import com.smart_task_automation_system.rule_service.entity.Rule;
import com.smart_task_automation_system.rule_service.exception.RuleNotFoundException;
import com.smart_task_automation_system.rule_service.repository.RuleRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RuleService {

    private final RuleRepository ruleRepository;

    public List<RuleResponseDTO> getAll() {
        return ruleRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<RuleResponseDTO> getEnabledRules() {
        return ruleRepository.findByEnabledTrue().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public RuleResponseDTO getById(Long id) {
        Rule rule = ruleRepository.findById(id)
                .orElseThrow(() -> new RuleNotFoundException("Rule with ID " + id + " not found"));
        return toDTO(rule);
    }

    public RuleResponseDTO create(RuleRequestDTO dto) {
        Rule rule = toEntity(dto);
        return toDTO(ruleRepository.save(rule));
    }

    public RuleResponseDTO update(Long id, RuleRequestDTO dto) {
        Rule rule = ruleRepository.findById(id)
                .orElseThrow(() -> new RuleNotFoundException("Rule with ID " + id + " not found"));

        rule.setName(dto.getName());
        rule.setConditionType(dto.getConditionType());
        rule.setConditionValue(dto.getConditionValue());
        rule.setActionType(dto.getActionType());
        rule.setActionPayload(dto.getActionPayload());
        rule.setEnabled(dto.getEnabled());

        return toDTO(ruleRepository.save(rule));
    }

    public void delete(Long id) {
        ruleRepository.deleteById(id);
    }

    private RuleResponseDTO toDTO(Rule rule) {
        return RuleResponseDTO.builder()
                .id(rule.getId())
                .name(rule.getName())
                .conditionType(rule.getConditionType())
                .conditionValue(rule.getConditionValue())
                .actionType(rule.getActionType())
                .actionPayload(rule.getActionPayload())
                .enabled(rule.isEnabled())
                .build();
    }

    private Rule toEntity(RuleRequestDTO dto) {
        return Rule.builder()
                .name(dto.getName())
                .conditionType(dto.getConditionType())
                .conditionValue(dto.getConditionValue())
                .actionType(dto.getActionType())
                .actionPayload(dto.getActionPayload())
                .enabled(dto.getEnabled() != null ? dto.getEnabled() : true)
                .build();
    }
}
