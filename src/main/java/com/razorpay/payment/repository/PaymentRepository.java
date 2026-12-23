package com.razorpay.payment.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import com.razorpay.common.enums.PaymentStatus;
import com.razorpay.payment.entity.OrderRecord;
import com.razorpay.payment.entity.Payment;

import jakarta.persistence.LockModeType;

public interface PaymentRepository extends JpaRepository<Payment, UUID>{

	List<Payment> findByOrder_Id(OrderRecord order);

	Optional<Payment> findByIdAndMerchantId(UUID paymentId, UUID merchantId);

	List<Payment> findByPaymentStatusAndCreatedAtBefore(PaymentStatus authorizing, LocalDateTime globalWindow);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("select p from payment p where p.id = :paymentId and p.merchantId = :merchcantId")
    Optional<Payment> findByIdAndMerchantIdForUpdate(UUID paymentId, UUID merchantId);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("select p from payment p where p.id = :paymentId")
    Optional<Payment> findByIdForUpdate(UUID paymentId);

}
