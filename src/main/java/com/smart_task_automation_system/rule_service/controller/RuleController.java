package com.smart_task_automation_system.rule_service.controller;

import com.smart_task_automation_system.rule_service.dto.*;
import com.smart_task_automation_system.rule_service.service.RuleService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rules")
@RequiredArgsConstructor
public class RuleController {

    private final RuleService ruleService;

    @GetMapping
    public List<RuleResponseDTO> getAllRules() {
        return ruleService.getAll();
    }

    @GetMapping("/enabled")
    public List<RuleResponseDTO> getEnabledRules() {
        return ruleService.getEnabledRules();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RuleResponseDTO> getRuleById(@PathVariable Long id) {
        return ResponseEntity.ok(ruleService.getById(id));
    }

    @PostMapping
    public ResponseEntity<RuleResponseDTO> createRule(@RequestBody RuleRequestDTO dto) {
        return ResponseEntity.ok(ruleService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RuleResponseDTO> updateRule(
            @PathVariable Long id, @RequestBody RuleRequestDTO dto) {
        return ResponseEntity.ok(ruleService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRule(@PathVariable Long id) {
        ruleService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
