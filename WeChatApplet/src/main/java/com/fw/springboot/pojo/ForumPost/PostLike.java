package com.fw.springboot.pojo.ForumPost;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PostLike {
    private long likeId;
    private long postId;
    private String userId;
    private LocalDateTime likeTime;
}
