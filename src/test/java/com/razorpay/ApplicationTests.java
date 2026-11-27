package com.razorpay;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.util.Date;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import com.fasterxml.jackson.databind.cfg.ContextAttributes.Impl;
import com.razorpay.common.exception.ResourceNotFoundException;
import com.razorpay.merchant.dto.request.LoginRequest;
import com.razorpay.merchant.dto.response.LoginResponse;
import com.razorpay.merchant.entity.AppUser;
import com.razorpay.merchant.security.JwtUtil;
import com.razorpay.merchant.service.impl.AuthServiceImpl;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

@SpringBootTest
class ApplicationTests {

	AuthServiceImpl authImpl; 
	@Autowired
	public JwtUtil jwtService;
//	
//	@Override
//	public LoginResponse login(LoginRequest request) {
//		
//		authenticationManager.authenticate(
//				new UsernamePasswordAuthenticationToken(request.email(), request.password())
//		);
//				
//		AppUser appUser = appUserRepository.findByEmail(request.email())
//	                .orElseThrow(() -> new ResourceNotFoundException("User", request.email()));
//		
//		String token = jwtUtil.generateAccessToken(request.email(), appUser.getMerchant().getId(), 
//				appUser.getRole().toString());
//
//        return new LoginResponse(token);
//		
//	}
	

//	@Test
//	void tokenLoginTest() {
//		
//		String email = "rsbhasagi@gmail.com";
//		UUID merchantId = UUID.randomUUID();; 
//		String role = "ROLE_OWNER";
//		String password = "rahul@12345";
//		
//		LoginRequest request = new LoginRequest(email, password);
//		
//		LoginResponse response =  authImpl.login(request);
//				
//		
//		
//		String token = jwtService.generateAccessToken(email, merchantId, role);
//		System.out.println(token);
//		
//        assertNotNull(token);
//
//        Claims claims = Jwts.parser()
//                .verifyWith(jwtService.getSecretKey()) 
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//
//        assertEquals(email, claims.getSubject());
//        assertEquals(role, claims.get("role", String.class));
//        assertEquals(merchantId.toString(), claims.get("merchant_id", String.class));
//	}
	
	
	
	
	
	
	
	
	
	
	
//	@Test
//	void tokenTest() {
//		
//		String email = "rsbhasagi@gmail.com";
//		UUID merchantId = UUID.randomUUID();; 
//		String role = "ROLE_OWNER";
//		String password = "rahul@12345";
//		
//		String token = jwtService.generateAccessToken(email, merchantId, role);
//		System.out.println(token);
//		
//        assertNotNull(token);
//
//        Claims claims = Jwts.parser()
//                .verifyWith(jwtService.getSecretKey()) 
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//
//        assertEquals(email, claims.getSubject());
//        assertEquals(role, claims.get("role", String.class));
//        assertEquals(merchantId.toString(), claims.get("merchant_id", String.class));
//	}
	
	

}
