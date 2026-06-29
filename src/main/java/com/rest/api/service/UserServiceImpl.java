package com.rest.api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.rest.api.dto.UserMapper;
import com.rest.api.dto.UserRequest;
import com.rest.api.dto.UserResponse;
import com.rest.api.entity.User;
import com.rest.api.entity.repository.UserRepo;
import com.rest.api.exceptions.ResourceNotFoundException;
import com.rest.api.exceptions.UserAlreadyExistsException;

@Service
public class UserServiceImpl implements UserService {
	private final UserRepo userRepo;

	private PasswordEncoder passwordEncoder;


	public UserServiceImpl(UserRepo userRepo, PasswordEncoder passwordEncoder) {
		this.userRepo = userRepo;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public UserResponse createUser(UserRequest userRequest) {

		userRepo.findByEmail(userRequest.getEmail()).ifPresent(user -> {
			throw new UserAlreadyExistsException("User already exists with email: " + userRequest.getEmail());
		});

		User user = UserMapper.requestToEntity(userRequest);

		user.setPassword(passwordEncoder.encode(userRequest.getPassword()));

		User savedUser = userRepo.save(user);

		return UserMapper.entityToResponse(savedUser);
	}

	@Override
	public List<UserResponse> allUser(int page, int size) {

		Pageable pageable = PageRequest.of(page, size);

		Page<User> userPage = userRepo.findAll(pageable);

		return userPage.getContent().stream()
				.map(user -> new UserResponse(user.getId(), user.getName(), user.getEmail()))
				.collect(Collectors.toList());
	}

	@Override
	public UserResponse getUserById(Long id) {
		User users = userRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id :" + id));
		return new UserResponse(users.getId(), users.getName(), users.getEmail());
	}

	@Override
	public UserResponse updateUser(Long id, UserRequest userRequest) {
		User usersfound = userRepo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id :" + id));
		usersfound.setName(userRequest.getName());
		usersfound.setEmail(userRequest.getEmail());
		usersfound.setPassword(userRequest.getPassword());
		User updatedUser = userRepo.save(usersfound);

		return UserMapper.entityToResponse(updatedUser);
	}

	@Override
	public void deleteUser(Long id) {
		if (!userRepo.existsById(id)) {
			System.out.println("user not found");
			return;
		}
		userRepo.deleteById(id);
	}

}
