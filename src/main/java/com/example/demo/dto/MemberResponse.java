package com.example.demo.dto;

import java.time.LocalDateTime;

public record MemberResponse (
        long id,
        String name,
        String email,
        LocalDateTime createdAt
){
}
