package com.rest.api.entity.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rest.api.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
	public Optional<User> findByEmail(String email);
}
