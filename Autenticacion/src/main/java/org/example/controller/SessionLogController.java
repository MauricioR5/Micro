package org.example.controller;

import org.example.model.SessionLog;
import org.example.service.SessionLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/api/session-logs")
public class SessionLogController {
    private final SessionLogService sessionLogService;

    @Autowired
    public SessionLogController(SessionLogService sessionLogService) {
        this.sessionLogService = sessionLogService;
    }

    @PostMapping
    public ResponseEntity<SessionLog> logAction(@RequestBody SessionLog log) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = (authentication != null && authentication.isAuthenticated()) ? authentication.getName() : "anonimo";
        log.setUsername(username);
        SessionLog savedLog = sessionLogService.save(log);
        return ResponseEntity.ok(savedLog);
    }
}
