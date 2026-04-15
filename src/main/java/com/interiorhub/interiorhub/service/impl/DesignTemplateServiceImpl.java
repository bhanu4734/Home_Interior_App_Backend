package com.interiorhub.interiorhub.service.impl;

import com.interiorhub.interiorhub.dto.*;
import com.interiorhub.interiorhub.entity.*;
import com.interiorhub.interiorhub.exception.ResourceNotFoundException;
import com.interiorhub.interiorhub.repository.*;
import com.interiorhub.interiorhub.service.DesignTemplateService;
import com.interiorhub.interiorhub.specification.DesignTemplateSpecification;

import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j
public class DesignTemplateServiceImpl implements DesignTemplateService {


    private final DesignTemplateRepository designTemplateRepository;

    private final DesignTemplateAssetRepository designTemplateAssetRepository;

    private final DesignTemplateRoomRepository designTemplateRoomRepository;




    @Override
    public List<DesignTemplateDTO> getRecommendations(
            DesignRecommendationRequest request
    ) {
        try {
            Specification<DesignTemplate> spec =
                    Specification.where(
                                    DesignTemplateSpecification.isActive()
                            )
                            .and(DesignTemplateSpecification.hasHomeType(
                                    request.getHomeType()
                            ))
                            .and(DesignTemplateSpecification.hasBudgetLevel(
                                    request.getBudgetLevel()
                            ))
                            .and(DesignTemplateSpecification.hasStyle(
                                    request.getStyle()
                            ))
                            .and(DesignTemplateSpecification.hasPriority(
                                    request.getPriority()
                            ));

            List<DesignTemplate> templates =
                    designTemplateRepository.findAll(spec);

            if (templates.isEmpty()) {
                log.warn("No templates found, returning fallback universal recommendations");
                // Fallback: Return all active templates limit to 5
                return getFallbackRecommendations();
            }

            return templates.stream()
                    .map(this::convertToDTO)
                    .collect(Collectors.toList());
        } catch (Exception ex) {
            log.error("Error fetching recommendations", ex);
            throw new RuntimeException(
                    "Failed to fetch recommendations",
                    ex
            );
        }
    }

    private final HomeProfileRepository homeProfileRepository;

    @Override
    public List<DesignTemplateDTO> getRecommendationsForHomeProfile(Long homeProfileId) {
        HomeProfile profile = homeProfileRepository.findById(java.util.Objects.requireNonNull(homeProfileId))
                .orElseThrow(() -> new ResourceNotFoundException("HomeProfile not found: " + homeProfileId));
        
        DesignRecommendationRequest request = new DesignRecommendationRequest();
        request.setHomeType(profile.getHomeType());
        // Could infer budget or style from profile if those fields existed, 
        // using just homeType for initial query
        
        return getRecommendations(request);
    }

    private List<DesignTemplateDTO> getFallbackRecommendations() {
         Specification<DesignTemplate> activeSpec = Specification.where(DesignTemplateSpecification.isActive());
         List<DesignTemplate> allActive = designTemplateRepository.findAll(activeSpec);
         
         return allActive.stream()
                .limit(5)
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }



    private DesignTemplateDTO convertToDTO(
            DesignTemplate template
    ) {

        List<DesignTemplateAsset> assets =
                designTemplateAssetRepository
                        .findByDesignTemplateId(template.getId());



        List<String> imageUrls =
                Optional.ofNullable(assets)
                        .orElse(Collections.emptyList())
                        .stream()

                        .filter(asset ->
                                asset != null &&
                                        asset.getDesignAsset() != null &&
                                        asset.getDesignAsset().getAssetUrl() != null
                        )

                        .map(asset ->
                                asset.getDesignAsset().getAssetUrl()
                        )

                        .collect(Collectors.toList());



        return DesignTemplateDTO.builder()

                .designId(template.getId())

                .name(template.getName())

                .description(template.getDescription())

                .homeType(template.getHomeType())

                .budgetLevel(template.getBudgetLevel())

                .style(template.getStyle())

                .priority(template.getPriority())

                .imageUrls(imageUrls)

                .build();

    }



    @Override
    public List<RoomBreakdownDTO> getRoomBreakdown(Long designId) {


        designTemplateRepository
                .findById(java.util.Objects.requireNonNull(designId))
                .orElseThrow(() ->

                        new ResourceNotFoundException(
                                "Design not found: " + designId
                        )
                );



        List<DesignTemplateRoom> rooms =
                designTemplateRoomRepository
                        .findByDesignTemplateId(designId);



        return rooms.stream()

                .map(room ->

                        RoomBreakdownDTO.builder()

                                .roomId(room.getId())

                                .roomName(room.getRoomName())

                                .roomType(room.getRoomType())

                                .minRooms(room.getMinRooms())

                                .maxRooms(room.getMaxRooms())

                                .notes(room.getNotes())

                                .build()

                )

                .collect(Collectors.toList());

    }



    @Override
    public DesignTemplateDTO selectDesign(Long designId) {


        DesignTemplate template =
                designTemplateRepository
                        .findById(java.util.Objects.requireNonNull(designId))
                        .orElseThrow(() ->

                                new ResourceNotFoundException(
                                        "Design not found: " + designId
                                )
                        );



        if (!Boolean.TRUE.equals(template.getActive())) {

            throw new IllegalStateException(
                    "Design is inactive"
            );

        }



        return convertToDTO(template);

    }

}