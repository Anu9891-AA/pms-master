package com.patton.pkg.pms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.patton.pkg.pms.entity.InternAction;

@Repository
public interface InternActionRepository extends JpaRepository<InternAction, InternAction> {

}
