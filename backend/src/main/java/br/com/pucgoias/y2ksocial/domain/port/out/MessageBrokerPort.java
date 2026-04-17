package br.com.pucgoias.y2ksocial.domain.port.out;

import br.com.pucgoias.y2ksocial.domain.model.Post;

public interface MessageBrokerPort {
    void publicarEventoNovoPost(Post post);
}
