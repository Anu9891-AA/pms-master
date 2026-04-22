package com.patton.pkg.pms.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.patton.pkg.pms.entity.Goal;
import com.patton.pkg.pms.service.GoalServices;

@RestController
@RequestMapping("/pms")
public class GoalController {

    @Autowired
    private GoalServices goal;

    private static Logger logger = LoggerFactory.getLogger(GoalController.class);

    @GetMapping("/getAllGoal")
    public List<Goal> getAllGoal() {
        return goal.retrieveAllGoals();
    }

    @PostMapping(path = "/addGoal", consumes = "application/json", produces = "application/json")
    public Goal addGoal(@RequestBody Goal gl) {
        return goal.save(gl);
    }
}
