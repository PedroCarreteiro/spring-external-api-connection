package com.externalapi.backend.messaging;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class ProductConsumer {

    @RabbitListener(queues = "product.queue")
    public void consume(ProductMessage message){

        log.info(message.name());

    }

}
