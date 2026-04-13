package org.example.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class UserServiceCB {

    private static final Logger logger = LoggerFactory.getLogger(UserServiceCB.class);

    @CircuitBreaker(name = "kafkaProducer", fallbackMethod = "sendEventFallback")
    public void sendUserEventWithCB(Long userId, String email, String eventType) {
        logger.info("Отправка события {} для пользователя {} с email {}", eventType, userId, email);
    }

    private void sendEventFallback(Long userId, String email, String eventType, Throwable t) {
        logger.warn("Circuit breaker открыт. Событие {} для пользователя {} будет обработано позже. Причина: {}",
                eventType, userId, t.getMessage());
    }
}