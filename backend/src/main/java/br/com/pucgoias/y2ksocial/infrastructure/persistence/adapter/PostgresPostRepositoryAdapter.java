package br.com.pucgoias.y2ksocial.infrastructure.persistence.adapter;

import br.com.pucgoias.y2ksocial.domain.model.Post;
import br.com.pucgoias.y2ksocial.domain.port.out.PostRepositoryPort;
import br.com.pucgoias.y2ksocial.infrastructure.persistence.entity.PostEntity;
import br.com.pucgoias.y2ksocial.infrastructure.persistence.repository.SpringDataPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PostgresPostRepositoryAdapter implements PostRepositoryPort {

    private final SpringDataPostRepository repository;

    @Override
    public Post salvar(Post post) {
        PostEntity entity = new PostEntity();
        entity.setId(post.getId());
        entity.setTitulo(post.getTitulo());
        entity.setConteudo(post.getConteudo());
        entity.setAutor(post.getAutor());
        entity.setComunidade(post.getComunidade());
        entity.setCurtidas(post.getCurtidas());
        entity.setDataPublicacao(post.getDataPublicacao());

        PostEntity saved = repository.save(entity);

        return mapToDomain(saved);
    }

    private Post mapToDomain(PostEntity entity) {
        return Post.builder()
                .id(entity.getId())
                .titulo(entity.getTitulo())
                .conteudo(entity.getConteudo())
                .autor(entity.getAutor())
                .comunidade(entity.getComunidade())
                .curtidas(entity.getCurtidas())
                .dataPublicacao(entity.getDataPublicacao())
                .build();
    }
}
