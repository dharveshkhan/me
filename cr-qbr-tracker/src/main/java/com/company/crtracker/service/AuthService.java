package com.company.crtracker.service;

import com.company.crtracker.dao.UserDao;
import com.company.crtracker.model.User;
import com.company.crtracker.util.AppConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    private final UserDao userDao;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserDao userDao, PasswordEncoder passwordEncoder) {
        this.userDao = userDao;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<User> authenticate(String username, String password) {
        if (username == null || password == null) {
            return Optional.empty();
        }

        try {
            Optional<User> userOpt = userDao.findByUsername(username.trim());
            if (userOpt.isEmpty()) {
                log.warn("Login failed - user not found: {}", username);
                return Optional.empty();
            }

            User user = userOpt.get();
            if (passwordEncoder.matches(password, user.getPassword())) {
                return Optional.of(user);
            }

            log.warn("Login failed - invalid password for user: {}", username);
            return Optional.empty();
        } catch (Exception e) {
            log.error("Authentication error for user: {}", username, e);
            return Optional.empty();
        }
    }

    public boolean isAdmin(User user) {
        return user != null && AppConstants.ROLE_ADMIN.equalsIgnoreCase(user.getRole());
    }
}
