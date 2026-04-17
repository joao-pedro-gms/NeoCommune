package br.com.pucgoias.y2ksocial.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Post {
    private UUID id;
    private String titulo;
    private String conteudo;
    private String autor; // Simplificando para String apenas como o nome/username no Hello World
    private String comunidade; // Simplificando para o nome da comunidade
    private int curtidas;
    private LocalDateTime dataPublicacao;

    public void curtir() {
        this.curtidas++;
    }
}
