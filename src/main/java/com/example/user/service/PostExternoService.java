package com.example.user.service;

import com.example.user.dto.PostExternoDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;


@Service
public class PostExternoService {

    private final WebClient webClient;

    public PostExternoService(WebClient jsonPlaceholderWebClient) {
        this.webClient = jsonPlaceholderWebClient;
    }

    public Flux<PostExternoDTO> obtenerTodosLosPosts() {
        return webClient.get()
                .uri("/posts")
                .retrieve()
                .bodyToFlux(PostExternoDTO.class);
    }

    public Mono<PostExternoDTO> obtenerPostPorId(Long id) {
        return webClient.get()
                .uri("/posts/{id}", id)
                .retrieve()
                .bodyToMono(PostExternoDTO.class);
    }

    public List<PostExternoDTO> obtenerTodosLosPostsSync() {
        return obtenerTodosLosPosts().collectList().block();
    }

    public PostExternoDTO obtenerPostPorIdSync(Long id) {
        return obtenerPostPorId(id).block();
    }

    public Mono<PostExternoDTO> crearPost(PostExternoDTO post) {
        return webClient.post()
                .uri("/posts")
                .bodyValue(post)
                .retrieve()
                .bodyToMono(PostExternoDTO.class);
    }
}
