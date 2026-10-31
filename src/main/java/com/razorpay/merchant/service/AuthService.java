package com.razorpay.merchant.service;


import com.razorpay.merchant.dto.request.LoginRequest;
import com.razorpay.merchant.dto.request.MerchantSignUpRequest;
import com.razorpay.merchant.dto.response.LoginResponse;
import com.razorpay.merchant.dto.response.MerchantResponse;


public interface AuthService {

	MerchantResponse signUp(MerchantSignUpRequest signUpRequest);

	LoginResponse login(LoginRequest request);
}
