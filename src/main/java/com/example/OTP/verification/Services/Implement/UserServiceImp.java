package com.example.OTP.verification.Services.Implement;


import org.springframework.stereotype.Service;

import com.example.OTP.verification.UserRepository;
import com.example.OTP.verification.Response.RegisterResponse;
import com.example.OTP.verification.model.Users;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImp implements com.example.OTP.verification.Services.UserService  {
	
	final private  UserRepository  userrepository;
	@Override
	public com.example.OTP.verification.Response.RegisterResponse register(com.example.OTP.verification.Request.RegisterRequest registerrequest) {
		// TODO Auto-generated method stub
Users existingUsers= userrepository.findByEmail(registerrequest.getEmail());
if(existingUsers!= null&& existingUsers.isVerified()) {
	throw new RuntimeException("user Already Registred");
}
Users users= Users.builder()
        .username(registerrequest.getUsername())
        .email(registerrequest.getEmail())
        .password(registerrequest.getPassword())
        .build();
     userrepository.save(users);
     RegisterResponse response=RegisterResponse.builder()
    		 .username(users.getUsername())
    		 .email(users.getEmail())
    		 .build();
     return response;
	}

}
