package com.estudo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.estudo.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {}