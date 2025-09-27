package com.codewithsanto.msposts.posts.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class PostQuery {
    private Long userId;
    private String body;
    private String title;
    private Long id;
}
