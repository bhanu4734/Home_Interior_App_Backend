package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByHomeProfileId(Long homeProfileId);
}
