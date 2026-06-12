package com.hexaware.authservice.repository;

import java.util.List; 
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository; 
import org.springframework.data.jpa.repository.Query;
 import org.springframework.stereotype.Repository;

import com.hexaware.authservice.entity.UserAccount;

@Repository
public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {

Optional<UserAccount> findByUsername(String username);

boolean existsByUsername(String username);

@Query(value = """
    select
        user_id as userId,
        username as username,
        role_name as roleName,
        enabled as enabled
    from vw_enabled_users
    """, nativeQuery = true)
List<EnabledUserView> findEnabledUsers();
} 