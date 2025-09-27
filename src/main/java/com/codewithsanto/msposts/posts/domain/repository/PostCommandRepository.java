package com.codewithsanto.msposts.posts.domain.repository;

import com.codewithsanto.msposts.posts.domain.model.PostCommand;
import com.codewithsanto.msposts.posts.domain.model.PostQuery;

import java.util.Optional;

public interface PostCommandRepository {
    Optional<PostQuery> createPost(PostCommand postCommand);
    Optional<PostQuery> updatePost(PostCommand postCommand);
    void deletePost(int id);
}
