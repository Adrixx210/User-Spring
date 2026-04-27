package com.example.user.controller;

import com.example.user.dto.PostExternoDTO;
import com.example.user.service.PostExternoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/externos")
public class PostExternoController {

    private final PostExternoService postExternoService;

    public PostExternoController(PostExternoService postExternoService) {
        this.postExternoService = postExternoService;
    }

    @GetMapping("/posts")
    public ResponseEntity<List<PostExternoDTO>> getAllPosts() {
        List<PostExternoDTO> posts = postExternoService.obtenerTodosLosPostsSync();
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/posts/{id}")
    public ResponseEntity<PostExternoDTO> getPostById(@PathVariable Long id) {
        PostExternoDTO post = postExternoService.obtenerPostPorIdSync(id);
        return ResponseEntity.ok(post);
    }

    @GetMapping(value = "/posts/reactivo", produces = "application/json")
    public Flux<PostExternoDTO> getAllPostsReactivo() { return postExternoService.obtenerTodosLosPosts();}

    @PostMapping("/posts")
    public Mono<PostExternoDTO> crearPost(@RequestBody PostExternoDTO post) {
        return postExternoService.crearPost(post);
    }

}
