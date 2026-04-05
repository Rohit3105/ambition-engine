package com.example.task_manager;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service // This tells Spring "Hey, I'm the official Login Librarian!"
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Go to the MySQL Database and look for this user
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        // 2. Wrap your User data into a format Spring Security understands
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(), // This must be the BCrypt hashed password
                new ArrayList<>() // No special roles/permissions for now
        );
    }
}
