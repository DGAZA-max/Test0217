package com.sparta.test0217.repository;

import com.sparta.test0217.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
