package com.rest.api.dto;

import com.rest.api.entity.User;

public class UserMapper {

	public  static User requestToEntity(UserRequest userRequest) {

		User user = new User();
		user.setEmail(userRequest.getEmail());
		user.setName(userRequest.getName());
		user.setPassword(userRequest.getPassword());

		return user;

	}

	public static UserResponse entityToResponse(User user) {
		UserResponse response = new UserResponse();
		response.setEmail(user.getEmail());
		response.setName(user.getName());
		response.setId(user.getId());

		return response;
	}

}
