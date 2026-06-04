package com.glpi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.glpi.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    
}