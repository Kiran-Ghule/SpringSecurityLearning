package com.learning.SpringSecurity.Services;

import com.learning.SpringSecurity.DTO.PostDTO;
import com.learning.SpringSecurity.Entities.Post;
import com.learning.SpringSecurity.Exceptions.ResourceNotFoundException;
import com.learning.SpringSecurity.Repositories.PostRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.sql.ast.tree.expression.XmlTableOrdinalityColumnDefinition;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    @Override
    public PostDTO getPostById(Long postId) {
        Post post= postRepository.findById(postId)
                .orElseThrow(
                        ()->new ResourceNotFoundException("Post not found with Id: "+postId)
        );
        return modelMapper.map(post, PostDTO.class);
    }

    @Override
    public PostDTO createPost(PostDTO postDTO) {
        Post post = modelMapper.map(postDTO, Post.class);
        System.out.println(post);
        post=postRepository.save(post);
        return modelMapper.map(post, PostDTO.class);
    }

    @Override
    public ResponseEntity<List<PostDTO>> getAllPosts() {
        List<Post> posts=postRepository.findAll();
        List<PostDTO> postDTOList = posts.stream()
                .map(post -> modelMapper.map(post,PostDTO.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(postDTOList);

    }


}
