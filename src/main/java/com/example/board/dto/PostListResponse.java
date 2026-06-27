package com.example.board.dto;

import com.example.board.entity.Post;
import lombok.Getter;

import java.util.List;

@Getter
public class PostListResponse {
    private List<PostResponse> posts;

    public PostListResponse(List<Post> posts) {
        this.posts = posts.stream()
                .map(PostResponse::new)
                .toList();
    }
}