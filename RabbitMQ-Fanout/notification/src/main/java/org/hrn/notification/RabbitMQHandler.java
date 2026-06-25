package org.hrn.notification;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQHandler {
    @RabbitListener(queues = "u.notification")
    public void read (Account account){
        System.out.println(account.email());
    }
}
