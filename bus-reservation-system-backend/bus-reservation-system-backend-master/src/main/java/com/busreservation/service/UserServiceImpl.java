package com.busreservation.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.busreservation.entity.User;
import com.busreservation.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository userRepo;

	@Override
	public User registerUser(User user) {
		return userRepo.save(user);
	}

	@Override
	public User updateUser(User user) {
		return userRepo.save(user);
	}

	@Override
	public User getUserById(int userId) {
		return userRepo.findById(userId).get();
	}

	@Override
	public User getUserByEmailAndPassword(String email, String password) {
		return userRepo.findByEmailAndPassword(email, password);
	}

	@Override
	public User getUserByEmailAndPasswordAndRoles(String email, String password, String role) {
		return userRepo.findByEmailAndPasswordAndRoles(email, password, role);
	}

	@Override
	public User getUserByEmail(String email) {
		return userRepo.findByEmail(email);
	}

	@Override
	public List<User> getUsersByRolesAndStatus(String role, String status) {
		return userRepo.findByRolesAndStatus(role, status);
	}

	@Override
	public User getUserByEmailAndRoles(String email, String role) {
		return userRepo.findByEmailAndRoles(email, role);
	}

	@Override
	public List<User> getUserByRoles(String role) {
		return userRepo.findByRoles(role);
	}

}
