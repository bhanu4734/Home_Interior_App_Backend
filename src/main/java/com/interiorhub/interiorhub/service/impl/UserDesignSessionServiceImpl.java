package com.interiorhub.interiorhub.service.impl;

import com.interiorhub.interiorhub.entity.*;
import com.interiorhub.interiorhub.enums.DesignSessionState;
import com.interiorhub.interiorhub.repository.*;
import com.interiorhub.interiorhub.service.UserDesignSessionService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserDesignSessionServiceImpl
        implements UserDesignSessionService {

    private final UserDesignSessionRepository repository;
    private final HomeProfileRepository homeProfileRepository;
    private final DesignTemplateRepository designTemplateRepository;

    public UserDesignSessionServiceImpl(
            UserDesignSessionRepository repository,
            HomeProfileRepository homeProfileRepository,
            DesignTemplateRepository designTemplateRepository) {
        this.repository = repository;
        this.homeProfileRepository = homeProfileRepository;
        this.designTemplateRepository = designTemplateRepository;
    }

    @Override
    public UserDesignSession startSession(Long userId, Long homeProfileId) {

        HomeProfile homeProfile =
                homeProfileRepository.findById(java.util.Objects.requireNonNull(homeProfileId))
                        .orElseThrow(() -> new RuntimeException("Home not found"));

        UserDesignSession session = UserDesignSession.builder()
                .userId(userId)
                .homeProfile(homeProfile)
                .state(DesignSessionState.HOME_CREATED)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        return java.util.Objects.requireNonNull(repository.save(session));
    }

    @Override
    public UserDesignSession selectDesign(
            Long sessionId,
            Long designTemplateId) {

        UserDesignSession session =
                repository.findById(java.util.Objects.requireNonNull(sessionId))
                        .orElseThrow(() -> new RuntimeException("Session not found"));

        DesignTemplate template =
                designTemplateRepository.findById(java.util.Objects.requireNonNull(designTemplateId))
                        .orElseThrow(() -> new RuntimeException("Design not found"));

        session.setDesignTemplate(template);
        session.setState(DesignSessionState.DESIGN_SELECTED);
        session.setUpdatedAt(LocalDateTime.now());

        return java.util.Objects.requireNonNull(repository.save(session));
    }

    @Override
    public UserDesignSession getSession(Long sessionId) {
        return repository.findById(java.util.Objects.requireNonNull(sessionId))
                .orElseThrow(() -> new RuntimeException("Session not found"));
    }

    @Override
    public UserDesignSession finalizeDesignSession(Long sessionId) {
        UserDesignSession session =
                repository.findById(java.util.Objects.requireNonNull(sessionId))
                        .orElseThrow(() -> new RuntimeException("Session not found"));

        session.setState(DesignSessionState.FINALIZED);
        session.setUpdatedAt(LocalDateTime.now());

        return java.util.Objects.requireNonNull(repository.save(session));
    }
}
