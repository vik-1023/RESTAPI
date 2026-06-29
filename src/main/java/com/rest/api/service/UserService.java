package com.rest.api.service;

import java.util.List;

import com.rest.api.dto.UserRequest;
import com.rest.api.dto.UserResponse;


public interface UserService {
	
	public UserResponse createUser(UserRequest user);
	public List<UserResponse>allUser(int page,int size);
	public UserResponse getUserById(Long id);
	public UserResponse updateUser(Long id,UserRequest user);
	public void deleteUser(Long id);

}
