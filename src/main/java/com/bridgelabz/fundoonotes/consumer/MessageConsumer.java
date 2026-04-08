package com.bridgelabz.fundoonotes.consumer;

import com.bridgelabz.fundoonotes.config.RabbitMQConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageConsumer {

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receiveMessage(String message) {

        System.out.println("Message Received: " + message);

        // here you can do email / notification logic
    }
}