package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.DesignAsset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DesignAssetRepository extends JpaRepository<DesignAsset, Long> {
}
