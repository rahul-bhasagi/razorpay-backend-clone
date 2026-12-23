package com.razorpay.payment.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import com.razorpay.payment.entity.OrderRecord;

import jakarta.persistence.LockModeType;


public interface OrderRepository extends JpaRepository<OrderRecord, UUID> {

	boolean existsByMerchantIdAndReceipt(UUID merchantId, String receipt);

	Optional<OrderRecord> findByIdAndMerchantId(UUID merchantId, UUID orderId);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("select o from OrderRecord o where o.id = :orderId and o.merchantId = :merchantId")
    Optional<OrderRecord> findByIdAndMerchantIdForUpdate(UUID orderId,
            UUID merchantId);

}
