package org.example.service;

import org.example.model.SessionLog;
import org.example.repository.SessionLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SessionLogService {
    private final SessionLogRepository sessionLogRepository;

    @Autowired
    public SessionLogService(SessionLogRepository sessionLogRepository) {
        this.sessionLogRepository = sessionLogRepository;
    }

    public SessionLog save(SessionLog log) {
        return sessionLogRepository.save(log);
    }
}

