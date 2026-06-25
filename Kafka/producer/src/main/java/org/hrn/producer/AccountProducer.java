package org.hrn.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

@Component
public class AccountProducer {

    private static final String TOPIC = "account-topic";
    private final KafkaTemplate<String,Account> kafkaTemplate;

    public AccountProducer(KafkaTemplate<String, Account> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish_old(Account account){
        Message<Account> message = MessageBuilder.withPayload(account)
                        .setHeader(KafkaHeaders.TOPIC,TOPIC)
                                .build();
        kafkaTemplate.send(message).whenComplete((result,ex)->{
            if(ex==null){
                System.out.println("Message envoyé");
            }else{
                ex.printStackTrace();
            }
        });
    }

    public void publish(Account account){
        kafkaTemplate.send(TOPIC,account).whenComplete((result,ex)->{
            if(ex==null){
                System.out.println("Message envoyé");
            }else {
                ex.printStackTrace();
            }
        });
    }
}
