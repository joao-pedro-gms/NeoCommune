package br.com.pucgoias.y2ksocial.infrastructure.messaging;

import br.com.pucgoias.y2ksocial.domain.model.Post;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import br.com.pucgoias.y2ksocial.config.RabbitMQConfig;

@Component
@RequiredArgsConstructor
public class NotificationWebSocketListener {

    private final SimpMessagingTemplate messagingTemplate;

    @RabbitListener(queues = RabbitMQConfig.QUEUE_POST_NOVO)
    public void receberEventoNovoPost(Post post) {
        // Quando uma msg cai na fila, ele envia via websocket para todos os clientes inscritos em /topic/posts
        messagingTemplate.convertAndSend("/topic/posts", post);
    }
}
