package com.patton.pkg.pms.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;

import com.patton.pkg.pms.entity.Goal;
import com.patton.pkg.pms.entity.PmsItem;
import com.patton.pkg.pms.error.GoalNotFoundException;

import software.amazon.awssdk.enhanced.dynamodb.DynamoDbIndex;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;

@Service
public class GoalServices {

    private final DynamoDbTable<PmsItem> pmsTable;

    public GoalServices(DynamoDbTable<PmsItem> pmsTable) {
        this.pmsTable = pmsTable;
    }

    /** Returns all goals by querying the itemType-index GSI. */
    public List<Goal> retrieveAllGoals() {
        DynamoDbIndex<PmsItem> index = pmsTable.index("itemType-index");
        return StreamSupport.stream(
                index.query(r -> r.queryConditional(
                        QueryConditional.keyEqualTo(k -> k.partitionValue("GOAL"))))
                        .spliterator(), false)
                .flatMap(page -> page.items().stream())
                .map(this::toGoal)
                .collect(Collectors.toList());
    }

    /**
     * Saves a goal. Generates a UUID if goalId is absent (new item).
     * Re-uses the provided goalId if present (update).
     */
    public Goal save(Goal gl) {
        String goalId = (gl.getGoalId() != null && !gl.getGoalId().isBlank())
                ? gl.getGoalId()
                : UUID.randomUUID().toString();

        String now = LocalDate.now().toString();

        PmsItem item = new PmsItem();
        item.setPk("GOAL#" + goalId);
        item.setSk("GOAL#" + goalId);
        item.setItemType("GOAL");
        item.setEntityId(goalId);
        item.setName(gl.getGoalName());
        item.setShortDescription(gl.getShortDescription());
        item.setLongDescription(gl.getLongDescription());
        item.setMinimumDuration(gl.getMinimumDuration());
        item.setMaximumDuration(gl.getMaximumDuration());
        item.setGoalStatus(gl.getGoalStatus() != null ? gl.getGoalStatus() : "Active");
        item.setCreatedDate(gl.getCreatedDate() != null ? gl.getCreatedDate() : now);
        item.setUpdatedDate(now);

        pmsTable.putItem(item);

        return toGoal(item);
    }

    /** Fetches a goal directly by its UUID (single GetItem — no GSI needed). */
    public Goal findById(String goalId) {
        Key key = Key.builder()
                .partitionValue("GOAL#" + goalId)
                .sortValue("GOAL#" + goalId)
                .build();
        PmsItem item = pmsTable.getItem(key);
        if (item == null) {
            throw new GoalNotFoundException(goalId);
        }
        return toGoal(item);
    }

    private Goal toGoal(PmsItem item) {
        Goal g = new Goal();
        g.setGoalId(item.getEntityId());
        g.setGoalName(item.getName());
        g.setShortDescription(item.getShortDescription());
        g.setLongDescription(item.getLongDescription());
        g.setMinimumDuration(item.getMinimumDuration());
        g.setMaximumDuration(item.getMaximumDuration());
        g.setGoalStatus(item.getGoalStatus());
        g.setCreatedDate(item.getCreatedDate());
        g.setUpdatedDate(item.getUpdatedDate());
        return g;
    }
}
