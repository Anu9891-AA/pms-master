package com.patton.pkg.pms.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;

import com.patton.pkg.pms.entity.Action;
import com.patton.pkg.pms.entity.PmsItem;

import software.amazon.awssdk.enhanced.dynamodb.DynamoDbIndex;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;

@Service
public class ActionServices {

    private final DynamoDbTable<PmsItem> pmsTable;

    public ActionServices(DynamoDbTable<PmsItem> pmsTable) {
        this.pmsTable = pmsTable;
    }

    /** Returns all actions by querying the itemType-index GSI. */
    public List<Action> retrieveAllAction() {
        DynamoDbIndex<PmsItem> index = pmsTable.index("itemType-index");
        return StreamSupport.stream(
                index.query(r -> r.queryConditional(
                        QueryConditional.keyEqualTo(k -> k.partitionValue("ACTION"))))
                        .spliterator(), false)
                .flatMap(page -> page.items().stream())
                .map(this::toAction)
                .collect(Collectors.toList());
    }

    /**
     * Saves an action under its parent plan.
     * PK = PLAN#<planId>, SK = ACTION#<seqNo5d>#<actionId>
     * The zero-padded seqNo in the SK ensures actions are returned in sequence order
     * when the partition is queried (e.g. ACTION#00001#..., ACTION#00002#...).
     */
    public Action save(Action ac) {
        String actionId = (ac.getActionId() != null && !ac.getActionId().isBlank())
                ? ac.getActionId()
                : UUID.randomUUID().toString();

        int seq = ac.getSeqNo() != null ? ac.getSeqNo() : 0;
        String now = LocalDate.now().toString();

        PmsItem item = new PmsItem();
        item.setPk("PLAN#" + ac.getPlanId());
        item.setSk(String.format("ACTION#%05d#%s", seq, actionId));
        item.setItemType("ACTION");
        item.setEntityId(actionId);
        item.setPlanId(ac.getPlanId());
        item.setSeqNo(seq);
        item.setName(ac.getName());
        item.setType(ac.getType());
        item.setShortDescription(ac.getShortDescription());
        item.setLongDescription(ac.getLongDescription());
        item.setMinimumDuration(ac.getMinimumDuration());
        item.setMaximumDuration(ac.getMaximumDuration());
        item.setStatus(ac.getStatus() != null ? ac.getStatus() : "Not Started");
        item.setCreatedDate(ac.getCreatedDate() != null ? ac.getCreatedDate() : now);
        item.setUpdatedDate(now);

        pmsTable.putItem(item);

        return toAction(item);
    }

    /**
     * Returns all actions for a given plan in sequence order.
     * Uses a single table Query on PK = PLAN#<planId>, SK begins_with ACTION#
     * (no GSI needed — ordering is guaranteed by the zero-padded seqNo in the SK).
     */
    public List<Action> findByPlanId(String planId) {
        return StreamSupport.stream(
                pmsTable.query(r -> r.queryConditional(
                        QueryConditional.sortBeginsWith(k -> k
                                .partitionValue("PLAN#" + planId)
                                .sortValue("ACTION#"))))
                        .spliterator(), false)
                .flatMap(page -> page.items().stream())
                .map(this::toAction)
                .collect(Collectors.toList());
    }

    private Action toAction(PmsItem item) {
        Action a = new Action();
        a.setActionId(item.getEntityId());
        a.setPlanId(item.getPlanId());
        a.setSeqNo(item.getSeqNo());
        a.setName(item.getName());
        a.setType(item.getType());
        a.setShortDescription(item.getShortDescription());
        a.setLongDescription(item.getLongDescription());
        a.setMinimumDuration(item.getMinimumDuration());
        a.setMaximumDuration(item.getMaximumDuration());
        a.setStatus(item.getStatus());
        a.setCreatedDate(item.getCreatedDate());
        a.setUpdatedDate(item.getUpdatedDate());
        return a;
    }
}
