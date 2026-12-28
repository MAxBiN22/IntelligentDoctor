package com.fw.springboot.pojo.ForumPost;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PostImage {
    public PostImage(Long imageId, String imageUrl, Long postId, LocalDateTime imageCreateTime) {
        this.imageId = imageId;
        this.imageUrl = imageUrl;
        this.postId = postId;
        this.imageCreateTime = imageCreateTime;
    }

    private Long imageId;
    private String imageUrl;
    private Long postId;
    private LocalDateTime imageCreateTime;
}
