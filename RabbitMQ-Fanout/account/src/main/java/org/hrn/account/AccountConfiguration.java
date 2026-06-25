package org.hrn.account;



import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class AccountConfiguration {

    public static final String QUEUE_CRM = "u.crm";
    public static final String QUEUE_NOT = "u.notification";
    public static final String EXCHANGE_FANOUT = "u.new";

    @Bean
    public RabbitAdmin rabbitAdmin(ConnectionFactory connectionFactory) {
        RabbitAdmin admin = new RabbitAdmin(connectionFactory);
        admin.setAutoStartup(true);
        return admin;
    }

    @Bean
    ApplicationRunner runner(RabbitAdmin rabbitAdmin){
        return args ->
                rabbitAdmin.initialize();
    }

    @Bean
    public Queue queue_crm(){
        return new Queue(QUEUE_CRM);
    }

    @Bean
    public Queue queue_not(){
        return new Queue(QUEUE_NOT);
    }

    @Bean
    public FanoutExchange exchange(){
        return new FanoutExchange(EXCHANGE_FANOUT);
    }

    @Bean
    public Binding binding_crm(){
        return BindingBuilder.bind(queue_crm()).to(exchange());
    }

    @Bean
    public  Binding binding_not(){
        return  BindingBuilder.bind(queue_not()).to(exchange());
    }

    @Bean
    public MessageConverter jsonMessageConverter(){
        /**
         * --
         * --
         * convertir les messages en JSON
         * --
         * --
         * import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
         * import tools.jackson.databind.ObjectMapper;
         * --
         *  ObjectMapper objectMapper = new ObjectMapper();
         *  return new Jackson2JsonMessageConverter(objectMapper);
         */
        return new JacksonJsonMessageConverter();
    }
}
