package com.fw.springboot.pojo.ForumPost;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class ForumPost {
    private Long postId;
    private String postTitle;
    private String postContent;
    private String postUserId;
    private int postLikesNumber;
    private int postCollectNumber;
    private int postIsImage;//帖子是否有图片(0否1是)
    private int postImageNumber;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime postCreateTime;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime postUpdateTime;
    private int postIsdelete;//帖子是否逻辑删除(0未删1已删)
    @TableField(exist = false)
    private List<PostImage> postImages;
    @TableField(exist = false)
    private List<String> imageList64;
    @TableField(exist = false)
    private List<PostComment> postComments;
    @TableField(exist = false)
    private int commentCount;
}
