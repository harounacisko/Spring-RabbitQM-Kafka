package org.hrn.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class AccountConsumer {
    @KafkaListener(topics = "account-topic")
    public void consume(Account account) {
        System.out.println(account.email());
    }
}
