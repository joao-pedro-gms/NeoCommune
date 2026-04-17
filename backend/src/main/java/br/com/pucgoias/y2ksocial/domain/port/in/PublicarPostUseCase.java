package br.com.pucgoias.y2ksocial.domain.port.in;

import br.com.pucgoias.y2ksocial.domain.model.Post;

public interface PublicarPostUseCase {
    Post publicar(Post post);
}
