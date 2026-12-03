package com.ayush.backendtraining.event;

import com.ayush.backendtraining.model.User;

import java.time.LocalDateTime;

public record UserCreatedEvent(User CreatedUser, LocalDateTime eventFiredAt) {

    public UserCreatedEvent(User createdUser) {
        this(createdUser, LocalDateTime.now());
    }
}
