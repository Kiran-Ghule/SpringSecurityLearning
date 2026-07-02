package com.learning.SpringSecurity.Services;

import com.learning.SpringSecurity.DTO.PostDTO;

public interface PostService {
    PostDTO getPostById(Long postId);
    PostDTO createPost(PostDTO postDTO);
}
