package com.learning.SpringSecurity.Services;

import com.learning.SpringSecurity.DTO.PostDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface PostService {
    PostDTO getPostById(Long postId);
    PostDTO createPost(PostDTO postDTO);

    ResponseEntity<List<PostDTO>> getAllPosts();
}
