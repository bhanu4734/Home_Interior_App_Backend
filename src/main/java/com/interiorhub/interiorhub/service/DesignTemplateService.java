package com.interiorhub.interiorhub.service;

import com.interiorhub.interiorhub.dto.DesignRecommendationRequest;
import com.interiorhub.interiorhub.dto.DesignTemplateDTO;
import com.interiorhub.interiorhub.dto.RoomBreakdownDTO;

import java.util.List;

public interface DesignTemplateService {
    List<DesignTemplateDTO> getRecommendations(DesignRecommendationRequest request);
    List<DesignTemplateDTO> getRecommendationsForHomeProfile(Long homeProfileId);
    List<RoomBreakdownDTO> getRoomBreakdown(Long designId);
    DesignTemplateDTO selectDesign(Long designId);
}
