package com.ayush.backendtraining.service;

import com.ayush.backendtraining.event.UserCreatedEvent;
import com.ayush.backendtraining.model.User;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuditService {

    @EventListener
    public void handleUserCreatedEvent(UserCreatedEvent userCreatedEvent) {
        Long userId = userCreatedEvent.CreatedUser().getId();
        LocalDateTime eventFiredAt = userCreatedEvent.eventFiredAt();
        System.out.println("Registered user #" + userId + " has been created at: " + eventFiredAt);
    }
}

