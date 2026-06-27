package com.example.board.dto;

import com.example.board.entity.Post;
import lombok.Getter;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
    "id",
    "title",
    "content",
    "create_date"
})

@Getter
public class PostResponse {
    private Long id;
    private String title;
    private String content;
    private LocalDate create_date;

    public PostResponse(Post post) {
        this.id = post.getId();
        this.title = post.getTitle();
        this.content = post.getContent();
        this.create_date = post.getCreateDate();
    }
}