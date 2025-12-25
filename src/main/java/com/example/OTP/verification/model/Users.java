package com.example.OTP.verification.model;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Users {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
public Long userId;
public String email;
public String otp;
public String username;
public String password;
public boolean verified;


}
