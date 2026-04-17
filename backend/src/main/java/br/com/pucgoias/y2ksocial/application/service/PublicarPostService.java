package br.com.pucgoias.y2ksocial.application.service;

import br.com.pucgoias.y2ksocial.domain.model.Post;
import br.com.pucgoias.y2ksocial.domain.port.in.PublicarPostUseCase;
import br.com.pucgoias.y2ksocial.domain.port.out.MessageBrokerPort;
import br.com.pucgoias.y2ksocial.domain.port.out.PostRepositoryPort;
import lombok.RequiredArgsConstructor;
import java.time.LocalDateTime;
import java.util.UUID;

@RequiredArgsConstructor
public class PublicarPostService implements PublicarPostUseCase {

    private final PostRepositoryPort postRepositoryPort;
    private final MessageBrokerPort messageBrokerPort;

    @Override
    public Post publicar(Post post) {
        post.setId(UUID.randomUUID());
        post.setDataPublicacao(LocalDateTime.now());
        post.setCurtidas(0);

        Post postSalvo = postRepositoryPort.salvar(post);
        
        messageBrokerPort.publicarEventoNovoPost(postSalvo);
        
        return postSalvo;
    }
}
