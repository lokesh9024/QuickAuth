package com.example.OTP.verification.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.OTP.verification.Request.RegisterRequest;
import com.example.OTP.verification.Response.RegisterResponse;
import com.example.OTP.verification.Services.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
 @RequiredArgsConstructor
public class AuthController {
	
private final UserService userservice;

@PostMapping("/register")
public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest registerrequest){
RegisterResponse registerrespons= userservice.register(registerrequest);
return new ResponseEntity<>(registerrespons,HttpStatus.CREATED);
}
}
