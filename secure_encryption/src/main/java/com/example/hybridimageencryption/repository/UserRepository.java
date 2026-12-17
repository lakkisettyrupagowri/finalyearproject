package com.example.hybridimageencryption.repository;

import com.example.hybridimageencryption.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {

    /** Loads an active account by username and role; plain-text password is checked in UserService. */
    @Query("select u from User u where u.username = :username "
            + "and u.role = :role "
            + "and u.status = 'ACTIVE'")
    User findActiveByUsernameAndRole(@Param("username") String username,
                                     @Param("role") String role);

    // Password verification is performed in UserService using direct plain-text comparison.

    List<User> findByStatusOrderByUserIdDesc(String status);

    List<User> findAllByOrderByUserIdDesc();

    @Modifying
    @Query("update User u set u.status = :status where u.userId = :userId")
    int updateStatus(@Param("userId") Integer userId,
                     @Param("status") String status);
}
