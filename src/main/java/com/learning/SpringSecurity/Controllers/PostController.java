package com.learning.SpringSecurity.Controllers;

import com.learning.SpringSecurity.DTO.PostDTO;
import com.learning.SpringSecurity.Services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/MediaPosts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping("/All")
    public ResponseEntity<List<PostDTO>> getAllPosts() {
        return postService.getAllPosts();
    }

    @GetMapping("/{PostId}")
    public ResponseEntity<PostDTO> findById(@PathVariable Long PostId) {
        return ResponseEntity.ok(postService.getPostById(PostId));
    }

    @PostMapping( )
    public ResponseEntity<PostDTO> savePost(@RequestBody PostDTO postDTO) {
        return ResponseEntity.accepted().body(postService.createPost(postDTO));
    }
}
