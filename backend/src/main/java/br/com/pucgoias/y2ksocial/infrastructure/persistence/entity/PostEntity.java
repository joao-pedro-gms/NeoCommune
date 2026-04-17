package br.com.pucgoias.y2ksocial.infrastructure.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "posts")
@Data
public class PostEntity {
    @Id
    private UUID id;
    private String titulo;
    private String conteudo;
    private String autor;
    private String comunidade;
    private int curtidas;
    private LocalDateTime dataPublicacao;
}
