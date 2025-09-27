package com.codewithsanto.msposts.posts.domain.model;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PostCommand {
    private String userId;
    private String body;
    private String title;
}
