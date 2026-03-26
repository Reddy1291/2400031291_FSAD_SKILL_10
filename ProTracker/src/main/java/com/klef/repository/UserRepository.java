package com.klef.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}