package br.com.pucgoias.y2ksocial.presentation.rest;

import br.com.pucgoias.y2ksocial.domain.model.Post;
import br.com.pucgoias.y2ksocial.domain.port.in.PublicarPostUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Permitindo frontend local
public class PostController {

    private final PublicarPostUseCase publicarPostUseCase;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Post criarPost(@RequestBody Post post) {
        return publicarPostUseCase.publicar(post);
    }
}
