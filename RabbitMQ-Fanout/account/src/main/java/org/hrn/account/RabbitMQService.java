package org.hrn.account;


import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQService {
    private RabbitTemplate rabbitTemplate;



    public RabbitMQService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate=rabbitTemplate;
    }



    public void publish(Account account) {
        this.rabbitTemplate.convertAndSend(account);
    }
}
