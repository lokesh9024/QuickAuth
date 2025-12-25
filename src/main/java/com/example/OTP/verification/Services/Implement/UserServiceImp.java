package com.example.OTP.verification.Services.Implement;


import java.util.Random;

import org.springframework.stereotype.Service;

import com.example.OTP.verification.UserRepository;
import com.example.OTP.verification.Response.RegisterResponse;
import com.example.OTP.verification.model.Users;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImp extends Thread implements com.example.OTP.verification.Services.UserService {
	
	final private  UserRepository  userrepository;
	private final EmailService emailservice;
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
String otp=generateOtp();
users.setOtp(otp);
   Users saveduser=  userrepository.save(users);
     sendVerificationEmail(saveduser.getEmail(),otp);

     RegisterResponse response=RegisterResponse.builder()
    		 .username(users.getUsername())
    		 .email(users.getEmail())
    		 .build();
     return response;
	}
	@Override
	public void verify(String email,String otp)
	{
		Users users=userrepository.findByEmail(email);
		if(users == null)
		{
			throw new RuntimeException("users not found");
			
		}
		else if(users.isVerified())
		{
			throw new RuntimeException("user is already verified");
			
		}
		else if (otp.equals(users.getOtp()))
		{
			users.setVerified(true);
			userrepository.save(users);
			
		}else {
			throw new RuntimeException("internal server error");
			
		}
	}
	private String generateOtp()
	{
		Random random=new Random();
 int otpvalue=		10000 + random.nextInt(90000);
 return String.valueOf(otpvalue);
 
	}
	
	
	private void sendVerificationEmail(String email,String otp)
	{
	
	
		String subject="Email verification";
		String body="your verification Otp is"+otp;
		emailservice.sendEmail(email, subject, body);
	
		
	}
	}

