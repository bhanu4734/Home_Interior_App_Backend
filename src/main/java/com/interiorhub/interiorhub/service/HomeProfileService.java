package com.interiorhub.interiorhub.service;

import com.interiorhub.interiorhub.dto.HomeDefinitionRequestDTO;
import com.interiorhub.interiorhub.entity.HomeProfile;

public interface HomeProfileService {
    HomeProfile defineHomeAndRooms(HomeDefinitionRequestDTO request);
}
