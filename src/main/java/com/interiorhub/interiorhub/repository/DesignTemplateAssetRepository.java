package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.DesignTemplateAsset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DesignTemplateAssetRepository extends JpaRepository<DesignTemplateAsset, Long> {
    List<DesignTemplateAsset> findByDesignTemplateId(Long designTemplateId);
}
