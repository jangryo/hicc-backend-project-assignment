package com.example.board.service;

import com.example.board.entity.Comment;
import com.example.board.entity.Post;
import com.example.board.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostService postService;

    public List<Comment> findByPostId(Long postId) {
        postService.findById(postId);
        return commentRepository.findByPostId(postId);
    }

    public void create(Long postId, String content) {
        Post post = postService.findById(postId);
        Comment comment = new Comment(content, post);
        commentRepository.save(comment);
    }
}