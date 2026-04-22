package com.patton.pkg.pms.entity;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbSecondaryPartitionKey;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbSortKey;

/**
 * Single DynamoDB entity for PMS_MASTER_TBL.
 * Represents Goal, Plan, and Action items using composite key patterns.
 *
 * ┌─────────────────────────────────────────────────────────────────────────┐
 * │  Table: PMS_MASTER_TBL                                                  │
 * ├──────────────────┬──────────────────────────────────────────────────────┤
 * │  Item type       │  PK                    │  SK                         │
 * ├──────────────────┼────────────────────────┼─────────────────────────────┤
 * │  GOAL            │  GOAL#<goalId>         │  GOAL#<goalId>              │
 * │  PLAN            │  GOAL#<goalId>         │  PLAN#<planId>              │
 * │  ACTION          │  PLAN#<planId>         │  ACTION#<seqNo5d>#<actionId>│
 * └──────────────────┴────────────────────────┴─────────────────────────────┘
 *
 * GSI 1 — itemType-index   : PK = itemType   → list all Goals / Plans / Actions
 * GSI 2 — entityId-index   : PK = entityId   → find any item directly by its UUID
 */
@DynamoDbBean
public class PmsItem {

    // ── Table keys ────────────────────────────────────────────────────────────
    private String pk;
    private String sk;

    // ── GSI attributes ────────────────────────────────────────────────────────
    /** "GOAL" | "PLAN" | "ACTION" — partition key for itemType-index */
    private String itemType;
    /** Plain UUID (goalId / planId / actionId) — partition key for entityId-index */
    private String entityId;

    // ── Shared attributes ─────────────────────────────────────────────────────
    /** goalName for GOAL items; plan/action name for PLAN/ACTION items */
    private String name;
    private String shortDescription;
    private String longDescription;
    private String createdDate;   // ISO-8601 string, e.g. "2026-01-15"
    private String updatedDate;

    // ── GOAL-specific ─────────────────────────────────────────────────────────
    /** "Active" | "Inactive" */
    private String goalStatus;
    /** Shared by GOAL (training days) and ACTION (task days) */
    private Integer minimumDuration;
    private Integer maximumDuration;

    // ── PLAN-specific ─────────────────────────────────────────────────────────
    /** Parent goal UUID — set only on PLAN items */
    private String goalId;
    /** "Beginner" | "Intermediate" | "Advanced" */
    private String level;

    // ── ACTION-specific ───────────────────────────────────────────────────────
    /** Parent plan UUID — set only on ACTION items */
    private String planId;
    /** Sequence number within the plan (also encoded in SK for ordering) */
    private Integer seqNo;
    /** "Learning" | "Hands-on" | "Assessment" */
    private String type;
    /** "Not Started" | "In Progress" | "Completed" */
    private String status;

    // ── Table key getters (annotated) ─────────────────────────────────────────

    @DynamoDbPartitionKey
    @DynamoDbAttribute("pk")
    public String getPk() { return pk; }
    public void setPk(String pk) { this.pk = pk; }

    @DynamoDbSortKey
    @DynamoDbAttribute("sk")
    public String getSk() { return sk; }
    public void setSk(String sk) { this.sk = sk; }

    // ── GSI key getters ───────────────────────────────────────────────────────

    @DynamoDbSecondaryPartitionKey(indexNames = "itemType-index")
    @DynamoDbAttribute("itemType")
    public String getItemType() { return itemType; }
    public void setItemType(String itemType) { this.itemType = itemType; }

    @DynamoDbSecondaryPartitionKey(indexNames = "entityId-index")
    @DynamoDbAttribute("entityId")
    public String getEntityId() { return entityId; }
    public void setEntityId(String entityId) { this.entityId = entityId; }

    // ── Shared attribute getters ──────────────────────────────────────────────

    @DynamoDbAttribute("name")
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @DynamoDbAttribute("shortDescription")
    public String getShortDescription() { return shortDescription; }
    public void setShortDescription(String shortDescription) { this.shortDescription = shortDescription; }

    @DynamoDbAttribute("longDescription")
    public String getLongDescription() { return longDescription; }
    public void setLongDescription(String longDescription) { this.longDescription = longDescription; }

    @DynamoDbAttribute("createdDate")
    public String getCreatedDate() { return createdDate; }
    public void setCreatedDate(String createdDate) { this.createdDate = createdDate; }

    @DynamoDbAttribute("updatedDate")
    public String getUpdatedDate() { return updatedDate; }
    public void setUpdatedDate(String updatedDate) { this.updatedDate = updatedDate; }

    // ── GOAL attribute getters ────────────────────────────────────────────────

    @DynamoDbAttribute("goalStatus")
    public String getGoalStatus() { return goalStatus; }
    public void setGoalStatus(String goalStatus) { this.goalStatus = goalStatus; }

    @DynamoDbAttribute("minimumDuration")
    public Integer getMinimumDuration() { return minimumDuration; }
    public void setMinimumDuration(Integer minimumDuration) { this.minimumDuration = minimumDuration; }

    @DynamoDbAttribute("maximumDuration")
    public Integer getMaximumDuration() { return maximumDuration; }
    public void setMaximumDuration(Integer maximumDuration) { this.maximumDuration = maximumDuration; }

    // ── PLAN attribute getters ────────────────────────────────────────────────

    @DynamoDbAttribute("goalId")
    public String getGoalId() { return goalId; }
    public void setGoalId(String goalId) { this.goalId = goalId; }

    @DynamoDbAttribute("level")
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    // ── ACTION attribute getters ──────────────────────────────────────────────

    @DynamoDbAttribute("planId")
    public String getPlanId() { return planId; }
    public void setPlanId(String planId) { this.planId = planId; }

    @DynamoDbAttribute("seqNo")
    public Integer getSeqNo() { return seqNo; }
    public void setSeqNo(Integer seqNo) { this.seqNo = seqNo; }

    @DynamoDbAttribute("type")
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    @DynamoDbAttribute("status")
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
