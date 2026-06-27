package com.externalapi.backend.messaging;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductProducer {

    private final RabbitTemplate rabbitTemplate;

    @Scheduled(cron = "0 * * * * *")
    public void sendProduct() {

        ProductMessage message = new ProductMessage("Product");

        rabbitTemplate.convertAndSend(
                "product.queue",
                message
        );

    }

}
