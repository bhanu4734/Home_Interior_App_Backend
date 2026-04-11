package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.DesignTemplateRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DesignTemplateRoomRepository extends JpaRepository<DesignTemplateRoom, Long> {
    List<DesignTemplateRoom> findByDesignTemplateId(Long designTemplateId);
}
