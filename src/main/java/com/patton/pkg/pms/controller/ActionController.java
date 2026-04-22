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

import com.patton.pkg.pms.entity.Action;
import com.patton.pkg.pms.service.ActionServices;
import com.patton.pkg.pms.service.PlanServices;

@RestController
@RequestMapping("/pms")
public class ActionController {

    @Autowired
    private ActionServices action;

    @Autowired
    private PlanServices plans;

    private static Logger logger = LoggerFactory.getLogger(ActionController.class);

    @GetMapping("/getAllAction")
    public List<Action> getAllAction() {
        return action.retrieveAllAction();
    }

    @PostMapping(path = "/addAction", consumes = "application/json", produces = "application/json")
    public ResponseEntity<Action> addAction(@RequestBody Action ac) {
        // Validates the parent plan exists — throws PlanNotFoundException (404) if not
        plans.findById(ac.getPlanId());
        Action saved = action.save(ac);
        return ResponseEntity.ok(saved);
    }
}
