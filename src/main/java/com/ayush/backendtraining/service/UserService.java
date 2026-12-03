package com.ayush.backendtraining.service;

import com.ayush.backendtraining.dto.UserDTO;
import com.ayush.backendtraining.event.UserCreatedEvent;
import com.ayush.backendtraining.model.User;
import com.ayush.backendtraining.repository.UserRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;
    private ApplicationEventPublisher applicationEventPublisher;

    public UserService(UserRepository userRepository, ApplicationEventPublisher applicationEventPublisher) {
        this.userRepository = userRepository;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    public User createNewUser(UserDTO user) {
        User createdUser = userRepository.createUser(user);
        applicationEventPublisher.publishEvent(new UserCreatedEvent(createdUser));

        return createdUser;
    }

}
