package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.DesignTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface DesignTemplateRepository extends JpaRepository<DesignTemplate, Long>, JpaSpecificationExecutor<DesignTemplate> {
}
