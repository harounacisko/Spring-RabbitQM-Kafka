package org.hrn.producer;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("accounts")
public class ProducerController {

    private final AccountProducer accountProducer;

    public ProducerController(AccountProducer accountProducer) {
        this.accountProducer = accountProducer;
    }

    @PostMapping
    public String send(@RequestBody Account account){
        accountProducer.publish(account);
        return "Message send to Kafka";
    }
}
