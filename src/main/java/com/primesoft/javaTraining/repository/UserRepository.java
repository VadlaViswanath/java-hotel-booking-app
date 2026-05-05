package com.primesoft.javaTraining.repository;

import com.primesoft.javaTraining.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
