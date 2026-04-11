package com.interiorhub.interiorhub.service;

import com.interiorhub.interiorhub.entity.UserDesignSession;

public interface UserDesignSessionService {

    UserDesignSession startSession(Long userId, Long homeProfileId);

    UserDesignSession selectDesign(Long sessionId, Long designTemplateId);

    UserDesignSession getSession(Long sessionId);

    UserDesignSession finalizeDesignSession(Long sessionId);
}
