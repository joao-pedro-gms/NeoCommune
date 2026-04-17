package br.com.pucgoias.y2ksocial.infrastructure.persistence.repository;

import br.com.pucgoias.y2ksocial.infrastructure.persistence.entity.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface SpringDataPostRepository extends JpaRepository<PostEntity, UUID> {
}
