package org.hrn.crm;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQHandler {
    @RabbitListener(queues = "u.crm")
    public void lire (Account account){
        System.out.println(account.name());
    }
}
