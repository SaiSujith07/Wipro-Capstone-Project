package com.busreservation.dto;

import com.busreservation.entity.User;

import lombok.Data;

@Data
public class UserLoginResponse extends CommonApiResponse {

	private User user;
	
	private String jwtToken;

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getJwtToken() {
		return jwtToken;
	}

	public void setJwtToken(String jwtToken) {
		this.jwtToken = jwtToken;
	}

	public UserLoginResponse(String responseMessage, boolean isSuccess, User user, String jwtToken) {
		super(responseMessage, isSuccess);
		this.user = user;
		this.jwtToken = jwtToken;
	}

	public UserLoginResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public UserLoginResponse(String responseMessage, boolean isSuccess) {
		super(responseMessage, isSuccess);
		// TODO Auto-generated constructor stub
	}

}
