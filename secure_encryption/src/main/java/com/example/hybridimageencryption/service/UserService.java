package com.example.hybridimageencryption.service;

import com.example.hybridimageencryption.entity.User;
import com.example.hybridimageencryption.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * User registration, authentication and administration.
 *
 * <p>Project requirement: passwords are stored and compared as plain text.</p>
 */
@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Original {@code UserDAO.registerUser}: always inserts a PENDING account.
     *
     * @return true on success, false on failure (e.g. duplicate username).
     */
    @Transactional
    public boolean register(User user) {

        try {
            // Store the password exactly as entered (plain text project requirement).
            user.setStatus("PENDING");
            userRepository.save(user);
            return true;
        } catch (DataIntegrityViolationException e) {
            log.warn("Registration failed (duplicate?) for username={}", user.getUsername());
            return false;
        } catch (Exception e) {
            log.error("Registration failed for username={}", user.getUsername(), e);
            return false;
        }
    }

    /**
     * Original {@code UserDAO.loginUser}: username + password + role + status='ACTIVE'.
     * Compares the entered password directly with the plain-text database value.
     */
    @Transactional
    public User login(String username, String password, String role) {
        User user = userRepository.findActiveByUsernameAndRole(username, role);
        if (user == null) {
            return null;
        }
        String stored = user.getPassword();
        // No hashing, encoding, or automatic password conversion.
        return stored != null && stored.equals(password) ? user : null;
    }

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAllByOrderByUserIdDesc();
    }

    @Transactional(readOnly = true)
    public List<User> findPending() {
        return userRepository.findByStatusOrderByUserIdDesc("PENDING");
    }

    @Transactional(readOnly = true)
    public User findById(Integer userId) {
        return userRepository.findById(userId).orElse(null);
    }

    /** Original ApproveUserServlet: update users set status='ACTIVE' where user_id=? */
    @Transactional
    public void approve(Integer userId) {
        userRepository.updateStatus(userId, "ACTIVE");
    }

    /** Original BlockUserServlet: update users set status='BLOCKED' where user_id=? */
    @Transactional
    public void block(Integer userId) {
        userRepository.updateStatus(userId, "BLOCKED");
    }
}