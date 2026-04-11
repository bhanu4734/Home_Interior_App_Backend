package com.interiorhub.interiorhub.controller;

import com.interiorhub.interiorhub.entity.UserDesignSession;
import com.interiorhub.interiorhub.service.UserDesignSessionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/design-sessions")
public class UserDesignSessionController {

    private final UserDesignSessionService service;

    public UserDesignSessionController(UserDesignSessionService service) {
        this.service = service;
    }

    @PostMapping("/start")
    public UserDesignSession startSession(
            @RequestParam Long userId,
            @RequestParam Long homeProfileId) {

        return service.startSession(userId, homeProfileId);
    }

    @PostMapping("/{sessionId}/select-design")
    public UserDesignSession selectDesign(
            @PathVariable Long sessionId,
            @RequestParam Long designTemplateId) {

        return service.selectDesign(sessionId, designTemplateId);
    }

    @GetMapping("/{sessionId}")
    public UserDesignSession getSession(
            @PathVariable Long sessionId) {

        return service.getSession(sessionId);
    }
}
