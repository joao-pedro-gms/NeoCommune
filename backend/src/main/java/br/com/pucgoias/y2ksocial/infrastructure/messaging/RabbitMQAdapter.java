package br.com.pucgoias.y2ksocial.infrastructure.messaging;

import br.com.pucgoias.y2ksocial.domain.model.Post;
import br.com.pucgoias.y2ksocial.domain.port.out.MessageBrokerPort;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RabbitMQAdapter implements MessageBrokerPort {

    private final RabbitTemplate rabbitTemplate;

    @Override
    public void publicarEventoNovoPost(Post post) {
        // Envia o ID do post, poderia enviar o DTO
        rabbitTemplate.convertAndSend("y2k.exchange", "post.novo", post);
    }
}
