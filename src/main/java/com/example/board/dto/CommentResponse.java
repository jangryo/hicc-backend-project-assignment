package com.example.board.dto;

import com.example.board.entity.Comment;
import lombok.Getter;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
    "id",
    "content",
    "create_date",
    "post"
})

@Getter
public class CommentResponse {
    private Long id;
    private String content;
    private LocalDate create_date;
    private Long post;

    public CommentResponse(Comment comment) {
        this.id = comment.getId();
        this.content = comment.getContent();
        this.create_date = comment.getCreateDate();
        this.post = comment.getPost().getId();
    }
}