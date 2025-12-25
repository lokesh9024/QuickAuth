package com.example.OTP.verification.Controller;





import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.OTP.verification.Request.RegisterRequest;
import com.example.OTP.verification.Response.RegisterResponse;
import com.example.OTP.verification.Services.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
 @RequiredArgsConstructor
public class AuthController {
	
private final UserService userservice;

@PostMapping("/register")
public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest registerrequest){
RegisterResponse registerrespons= userservice.register(registerrequest);
return new ResponseEntity<>(registerrespons,HttpStatus.CREATED);
}

//public ResponseEntity<?> register(@RequestBody Map<String , String> request) {
 //   String email = request.get("email");
    // your send otp logic here
//	return ResponseEntity.ok("OTP send to "+email);
//}

/*@PostMapping("/verify")
 
ResponseEntity<?> verifyUser(@RequestBody RegisterRequest request)
{
try {
	userservice.verify(request.getEmail(),request.getOtp());
	//String email=request.get("email");
	//String otp=request.get("otp");
	return ResponseEntity.ok(
		    Map.of("valid", true, "message", "user verified success")
		);
	//return new  ResponseEntity<>("user verified success",HttpStatus.OK);
	
}
catch(Exception e)
{
	return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
}
}
*/
@PostMapping("/verify")
public ResponseEntity<?> verifyUser(@RequestBody RegisterRequest request) {
    try {
        userservice.verify(request.getEmail(), request.getOtp());
        
        Map<String, Object> response = new HashMap<>();
        response.put("valid", true);
        response.put("message", "User verified successfully");

        return ResponseEntity.ok(response);

    } catch (Exception e) {
        Map<String, Object> response = new HashMap<>();
        response.put("valid", false);
        response.put("message", "Invalid OTP");

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
}
