package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.HomeProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HomeProfileRepository extends JpaRepository<HomeProfile, Long> {
    Optional<HomeProfile> findByUserUserId(Long userId);
}
