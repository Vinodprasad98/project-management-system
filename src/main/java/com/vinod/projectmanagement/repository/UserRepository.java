package com.vinod.projectmanagement.repository;

import com.vinod.projectmanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}