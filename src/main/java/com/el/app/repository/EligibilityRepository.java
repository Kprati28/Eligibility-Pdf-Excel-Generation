package com.el.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.el.app.entity.EligibilityEntity;

@Repository
public interface EligibilityRepository extends JpaRepository<EligibilityEntity, Integer>{

}
