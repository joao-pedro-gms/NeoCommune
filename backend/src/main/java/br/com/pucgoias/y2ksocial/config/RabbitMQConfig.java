package br.com.pucgoias.y2ksocial.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE_NAME = "y2k.exchange";
    public static final String QUEUE_POST_NOVO = "queue.post.novo";
    public static final String ROUTING_KEY_POST_NOVO = "post.novo";

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue queuePostNovo() {
        return new Queue(QUEUE_POST_NOVO, true); // durable
    }

    @Bean
    public Binding bindingPostNovo(Queue queuePostNovo, TopicExchange exchange) {
        return BindingBuilder.bind(queuePostNovo).to(exchange).with(ROUTING_KEY_POST_NOVO);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
