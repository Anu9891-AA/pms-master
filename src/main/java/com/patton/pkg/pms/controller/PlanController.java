package com.patton.pkg.pms.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.patton.pkg.pms.entity.Plan;
import com.patton.pkg.pms.service.GoalServices;
import com.patton.pkg.pms.service.PlanServices;

@RestController
@RequestMapping("/pms")
public class PlanController {

    @Autowired
    private GoalServices goals;

    @Autowired
    private PlanServices plan;

    private static Logger logger = LoggerFactory.getLogger(PlanController.class);

    @GetMapping("/getAllPlan")
    public List<Plan> getAllPlan() {
        return plan.retrieveAllPlan();
    }

    @PostMapping(path = "/addPlan", consumes = "application/json", produces = "application/json")
    public ResponseEntity<Plan> addPlan(@RequestBody Plan pl) {
        // Validates the parent goal exists — throws GoalNotFoundException (404) if not
        goals.findById(pl.getGoalId());
        Plan saved = plan.save(pl);
        return ResponseEntity.ok(saved);
    }
}
