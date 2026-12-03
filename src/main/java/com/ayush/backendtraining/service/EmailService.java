package com.ayush.backendtraining.service;

import com.ayush.backendtraining.event.UserCreatedEvent;
import com.ayush.backendtraining.model.User;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @EventListener
    public void handleUserCreatedEvent(UserCreatedEvent userCreatedEvent) {
        User user = userCreatedEvent.CreatedUser();
        System.out.println("Registered user #" + user.getId() + ": " + user.getEmail());
    }
}
