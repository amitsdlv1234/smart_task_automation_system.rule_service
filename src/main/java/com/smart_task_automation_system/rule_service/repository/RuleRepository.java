package com.smart_task_automation_system.rule_service.repository;

import com.smart_task_automation_system.rule_service.entity.Rule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RuleRepository extends JpaRepository<Rule,Long> {
    List<Rule> findByEnabledTrue();
}
