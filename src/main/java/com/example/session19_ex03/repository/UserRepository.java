package com.example.session19_ex03.repository;

import com.example.session19_ex03.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}