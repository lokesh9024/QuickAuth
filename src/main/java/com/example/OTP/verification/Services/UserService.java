package com.example.OTP.verification.Services;

import com.example.OTP.verification.Request.RegisterRequest;
import com.example.OTP.verification.Response.RegisterResponse;

public interface UserService {
 RegisterResponse register(RegisterRequest regiserrequest);
void verify(String email,String otp);
}
