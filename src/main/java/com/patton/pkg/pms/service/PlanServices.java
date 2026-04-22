package com.patton.pkg.pms.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;

import com.patton.pkg.pms.entity.Plan;
import com.patton.pkg.pms.entity.PmsItem;
import com.patton.pkg.pms.error.PlanNotFoundException;

import software.amazon.awssdk.enhanced.dynamodb.DynamoDbIndex;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;

@Service
public class PlanServices {

    private final DynamoDbTable<PmsItem> pmsTable;

    public PlanServices(DynamoDbTable<PmsItem> pmsTable) {
        this.pmsTable = pmsTable;
    }

    /** Returns all plans by querying the itemType-index GSI. */
    public List<Plan> retrieveAllPlan() {
        DynamoDbIndex<PmsItem> index = pmsTable.index("itemType-index");
        return StreamSupport.stream(
                index.query(r -> r.queryConditional(
                        QueryConditional.keyEqualTo(k -> k.partitionValue("PLAN"))))
                        .spliterator(), false)
                .flatMap(page -> page.items().stream())
                .map(this::toPlan)
                .collect(Collectors.toList());
    }

    /**
     * Saves a plan under its parent goal.
     * PK = GOAL#<goalId>, SK = PLAN#<planId> — keeps all plans for a goal in the same partition.
     */
    public Plan save(Plan pl) {
        String planId = (pl.getPlanId() != null && !pl.getPlanId().isBlank())
                ? pl.getPlanId()
                : UUID.randomUUID().toString();

        String now = LocalDate.now().toString();

        PmsItem item = new PmsItem();
        item.setPk("GOAL#" + pl.getGoalId());
        item.setSk("PLAN#" + planId);
        item.setItemType("PLAN");
        item.setEntityId(planId);
        item.setGoalId(pl.getGoalId());
        item.setName(pl.getName());
        item.setLevel(pl.getLevel());
        item.setShortDescription(pl.getShortDescription());
        item.setLongDescription(pl.getLongDescription());
        item.setCreatedDate(pl.getCreatedDate() != null ? pl.getCreatedDate() : now);
        item.setUpdatedDate(now);

        pmsTable.putItem(item);

        return toPlan(item);
    }

    /**
     * Finds a plan by planId using the entityId-index GSI.
     * (PK is GOAL#<goalId> so direct GetItem requires knowing the goalId.)
     */
    public Plan findById(String planId) {
        DynamoDbIndex<PmsItem> index = pmsTable.index("entityId-index");
        return StreamSupport.stream(
                index.query(r -> r.queryConditional(
                        QueryConditional.keyEqualTo(k -> k.partitionValue(planId))))
                        .spliterator(), false)
                .flatMap(page -> page.items().stream())
                .filter(i -> "PLAN".equals(i.getItemType()))
                .findFirst()
                .map(this::toPlan)
                .orElseThrow(() -> new PlanNotFoundException(planId));
    }

    /** Returns all plans for a given goal using a single table Query (no GSI). */
    public List<Plan> findByGoalId(String goalId) {
        return StreamSupport.stream(
                pmsTable.query(r -> r.queryConditional(
                        QueryConditional.sortBeginsWith(k -> k
                                .partitionValue("GOAL#" + goalId)
                                .sortValue("PLAN#"))))
                        .spliterator(), false)
                .flatMap(page -> page.items().stream())
                .map(this::toPlan)
                .collect(Collectors.toList());
    }

    private Plan toPlan(PmsItem item) {
        Plan p = new Plan();
        p.setPlanId(item.getEntityId());
        p.setGoalId(item.getGoalId());
        p.setName(item.getName());
        p.setLevel(item.getLevel());
        p.setShortDescription(item.getShortDescription());
        p.setLongDescription(item.getLongDescription());
        p.setCreatedDate(item.getCreatedDate());
        p.setUpdatedDate(item.getUpdatedDate());
        return p;
    }
}
