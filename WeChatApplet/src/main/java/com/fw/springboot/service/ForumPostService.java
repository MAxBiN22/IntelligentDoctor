package com.fw.springboot.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.fw.springboot.pojo.ForumPost.ForumPost;
import com.fw.springboot.pojo.ForumPost.PostComment;
import com.fw.springboot.pojo.ForumPost.PostLike;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ForumPostService extends IService<ForumPost> {
    List<ForumPost> selectForumPost();
    int addForumPost(ForumPost forumPost);
    int updateForumPost(ForumPost forumPost);
    int deleteForumPost(int forumPostId);
    ForumPost selectForumPostById(int forumPostId);
    int addComment(PostComment postComment);
    int addLike(PostLike postLike);
    int isLike(int forumPostId, String userId);
}
