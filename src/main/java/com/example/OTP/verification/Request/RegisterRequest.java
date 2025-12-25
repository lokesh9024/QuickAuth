package com.example.OTP.verification.Request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class RegisterRequest {
     public String email;
	public String username;
	public String password;
	public String otp;
	
	

}
