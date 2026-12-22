package com.example.spring.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.spring.DTO.LoginRequest;
import com.example.spring.DTO.LoginResponse;
import com.example.spring.DTO.UpdatePasswordRequestDto;
import com.example.spring.DTO.UserRequestDto;
import com.example.spring.DTO.UserResponseDto;
import com.example.spring.Entity.User;
import com.example.spring.Repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepo;
	
	public UserResponseDto addUser(UserRequestDto request)
	{
		User u=new User(request.getUsername(),request.getPassword(),request.getEmail());
		return MapToResponse(userRepo.save(u));
	}
	
	public List<UserResponseDto> getUsers()
	{
		List<UserResponseDto> response=new ArrayList<>();
		List<User> users=userRepo.findAll();
		for(User u:users)
		{
			response.add(MapToResponse(u));
		}
		return response;
	}
	
	
	public LoginResponse login(LoginRequest request)
	{
		Optional<User> userOpt=userRepo.findByEmail(request.getEmail());
		if (userOpt.isEmpty()) {
		    throw new RuntimeException("Invalid email or password");
		}
		User user=userOpt.get();
		if(!user.getPassword().equals(request.getPassword()))
		{
			throw new RuntimeException("Invalid email or Password");
		}
		LoginResponse response=new LoginResponse("Login Successfully",user.getId(),user.getUsername(),user.getEmail());
		return response;
	}
	
	public String updatePassword(UpdatePasswordRequestDto request)
	{
		if(!request.getPassword().equals(request.getConfirm_password()))
		{
			throw new RuntimeException("Password not matched");
		}
		User u=userRepo.findByEmail(request.getEmail()).orElseThrow(()->new RuntimeException("Email doesn't exist"));
		u.setPassword(request.getPassword());
		userRepo.save(u);
		return "Password changed succesfully";
	}
	
	
	private UserResponseDto MapToResponse(User request)
	{
		UserResponseDto response=new UserResponseDto(request.getId(),request.getUsername(),request.getEmail());
		return response;
	}
}
