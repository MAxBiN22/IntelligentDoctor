package com.fw.springboot.pojo.ForumPost;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PostComment {
    private long commentId;
    private long postId;
    private String userId;
    private String commentContent;
    private LocalDateTime commentTime;
    private String username;
    private String avatar;
}
