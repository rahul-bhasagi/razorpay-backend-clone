package com.razorpay.payment.outbox;

import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.razorpay.common.enums.EventAggregateType;
import com.razorpay.payment.entity.OutboxEvent;
import com.razorpay.payment.repository.OutboxEventRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class OutboxEventPublisher {

    private final OutboxEventRepository outboxEventRepository;

    public void publish(EventAggregateType aggregateType, UUID aggregateId, String eventType,
                        Map<String, Object> payload) {
        OutboxEvent outboxEvent = OutboxEvent.builder()
                .aggregateType(aggregateType)
                .aggregateId(aggregateId)
                .eventType(eventType)
                .payload(payload)
                .build();
        outboxEventRepository.save(outboxEvent);
    }

}
