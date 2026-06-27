package com.example.board.dto;

import com.example.board.entity.Comment;
import lombok.Getter;

import java.util.List;

@Getter
public class CommentListResponse {
    private List<CommentResponse> comments;

    public CommentListResponse(List<Comment> comments) {
        this.comments = comments.stream()
                .map(CommentResponse::new)
                .toList();
    }
}