package org.hrn.account;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("comptes")
public class AccountController {
    private RabbitMQService rabbitMQService;

    public AccountController(RabbitMQService rabbitMQService) {
        this.rabbitMQService=rabbitMQService;
    }


    @PostMapping
    public void save(@RequestBody Account account) {
        this.rabbitMQService.publish(account);
    }
}
