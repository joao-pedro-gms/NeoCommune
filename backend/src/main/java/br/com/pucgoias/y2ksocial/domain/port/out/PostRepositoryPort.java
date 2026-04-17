package br.com.pucgoias.y2ksocial.domain.port.out;

import br.com.pucgoias.y2ksocial.domain.model.Post;

public interface PostRepositoryPort {
    Post salvar(Post post);
}
