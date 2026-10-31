package com.razorpay.merchant.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.razorpay.merchant.entity.Merchant;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

public interface MerchantRepository extends JpaRepository<Merchant, UUID> {

	boolean existsByEmail(String email);
	

}
