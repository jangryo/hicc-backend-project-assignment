package com.example.board.dto;

import lombok.Getter;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
    "status_code",
    "error",
    "message"
})

@Getter
public class ErrorResponse {
    private int status_code;
    private String error;
    private String message;

    public ErrorResponse(int status_code, String error, String message) {
        this.status_code = status_code;
        this.error = error;
        this.message = message;
    }
}