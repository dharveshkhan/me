package com.company.crtracker.dao;

import com.company.crtracker.model.User;
import com.company.crtracker.util.DateUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserDao {

    private static final Logger log = LoggerFactory.getLogger(UserDao.class);

    private final JdbcTemplate jdbcTemplate;

    public UserDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<User> findByUsername(String username) {
        String sql = "SELECT USER_ID, USERNAME, PASSWORD, ROLE, CREATED_DATE FROM CR_USERS WHERE USERNAME = ?";
        try {
            List<User> users = jdbcTemplate.query(sql, (rs, rowNum) -> {
                User user = new User();
                user.setUserId(rs.getLong("USER_ID"));
                user.setUsername(rs.getString("USERNAME"));
                user.setPassword(rs.getString("PASSWORD"));
                user.setRole(rs.getString("ROLE"));
                user.setCreatedDate(DateUtil.getDate(rs, "CREATED_DATE"));
                return user;
            }, username);
            return users.isEmpty() ? Optional.empty() : Optional.of(users.get(0));
        } catch (Exception e) {
            log.error("Error finding user: {}", username, e);
            throw new RuntimeException("Failed to authenticate user", e);
        }
    }
}
