package com.example.board.controller;

import com.example.board.dto.*;
import com.example.board.entity.Comment;
import com.example.board.entity.Post;
import com.example.board.service.CommentService;
import com.example.board.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class BoardController {

    private final PostService postService;
    private final CommentService commentService;

    @GetMapping("/posts")
    public ResponseEntity<?> getPosts() {
        List<Post> posts = postService.findAll();
        return ResponseEntity.ok(new PostListResponse(posts));
    }

    @PostMapping("/posts")
    public ResponseEntity<?> createPost(@RequestBody PostCreateRequest request) {
        postService.create(request.getTitle(), request.getContent());
        return ResponseEntity.ok(new MessageResponse("성공적으로 등록됐습니다."));
    }

    @GetMapping("/posts/{postId}")
    public ResponseEntity<?> getPost(@PathVariable Long postId) {
        Post post = postService.findById(postId);
        return ResponseEntity.ok(new PostResponse(post));
    }

    @GetMapping("/posts/{postId}/comment")
    public ResponseEntity<?> getComments(@PathVariable Long postId) {
        List<Comment> comments = commentService.findByPostId(postId);
        return ResponseEntity.ok(new CommentListResponse(comments));
    }

    @PostMapping("/posts/{postId}/comment")
    public ResponseEntity<?> createComment(
            @PathVariable Long postId,
            @RequestBody CommentCreateRequest request
    ) {
        commentService.create(postId, request.getContent());
        return ResponseEntity.ok(new MessageResponse("성공적으로 등록됐습니다."));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handlePostNotFound() {
        return ResponseEntity.status(404).body(
                new ErrorResponse(
                        404,
                        "POST_NOT_FOUND",
                        "존재하지 않는 게시글입니다."
                )
        );
    }
}