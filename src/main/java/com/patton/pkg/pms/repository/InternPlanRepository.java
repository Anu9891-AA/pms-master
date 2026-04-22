package com.patton.pkg.pms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.patton.pkg.pms.entity.InternPlan;
import com.patton.pkg.pms.util.InternPlanIdentity;

@Repository
public interface InternPlanRepository extends JpaRepository<InternPlan, InternPlanIdentity> {

}
