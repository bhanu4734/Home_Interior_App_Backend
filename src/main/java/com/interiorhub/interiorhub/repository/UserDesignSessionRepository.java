package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.UserDesignSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserDesignSessionRepository
        extends JpaRepository<UserDesignSession, Long> {

    Optional<UserDesignSession> findByUserIdAndStateNot(
            Long userId,
            String state
    );
}
