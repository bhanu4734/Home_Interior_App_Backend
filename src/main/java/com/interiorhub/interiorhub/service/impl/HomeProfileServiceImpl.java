package com.interiorhub.interiorhub.service.impl;

import com.interiorhub.interiorhub.dto.HomeDefinitionRequestDTO;
import com.interiorhub.interiorhub.entity.HomeProfile;
import com.interiorhub.interiorhub.entity.Room;
import com.interiorhub.interiorhub.entity.User;
import com.interiorhub.interiorhub.repository.HomeProfileRepository;
import com.interiorhub.interiorhub.repository.UserRepository;
import com.interiorhub.interiorhub.service.HomeProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HomeProfileServiceImpl implements HomeProfileService {

    private final HomeProfileRepository homeProfileRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public HomeProfile defineHomeAndRooms(HomeDefinitionRequestDTO request) {
        User user = userRepository.findById(java.util.Objects.requireNonNull(request.getUserId(), "userId must not be null"))
                .orElseThrow(() -> new RuntimeException("User not found"));

        HomeProfile homeProfile = new HomeProfile();
        homeProfile.setUser(user);
        homeProfile.setHomeType(request.getHomeType());
        homeProfile.setCity(request.getCity());
        homeProfile.setTotalArea(request.getTotalArea());
        homeProfile.setStatus("DEFINED");

        if (request.getRooms() != null) {
            homeProfile.setRooms(request.getRooms().stream().map(roomDto -> {
                Room room = new Room();
                room.setHomeProfile(homeProfile);
                room.setRoomType(roomDto.getRoomType());
                room.setRoomName(roomDto.getRoomName());
                room.setArea(roomDto.getArea());
                room.setLengthFt(roomDto.getLengthFt());
                room.setWidthFt(roomDto.getWidthFt());
                room.setHeightFt(roomDto.getHeightFt());
                return room;
            }).collect(Collectors.toList()));
        }

        return homeProfileRepository.save(homeProfile);
    }
}
