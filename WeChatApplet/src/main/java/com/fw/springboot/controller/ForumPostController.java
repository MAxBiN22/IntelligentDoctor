package com.fw.springboot.controller;

import com.fw.springboot.common.vo.Result;
import com.fw.springboot.pojo.ForumPost.ForumPost;
import com.fw.springboot.pojo.ForumPost.PostComment;
import com.fw.springboot.pojo.ForumPost.PostLike;
import com.fw.springboot.service.ForumPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/ForumPost")
public class ForumPostController {

    @Autowired
    private ForumPostService forumPostService;

    @GetMapping("/selectForumPost")
    public Result<?> selectForumPost() {
        List<ForumPost> forumPosts = forumPostService.selectForumPost();
        return Result.success(forumPosts);
    }

    @PostMapping("/addPost")
    public Result<?> addPost(@RequestBody ForumPost forumPost) {
        int i = forumPostService.addForumPost(forumPost);

        if(i>0){
            return Result.success("成功");
        }
        return Result.fail("失败");
    }

    @GetMapping("selectForumPostById")
    public Result<?> selectForumPostById(@RequestParam("postId") Integer id) {
        ForumPost forumPost = forumPostService.selectForumPostById(id);
        return Result.success(forumPost);
    }

    @PostMapping("/addComment")
    public Result<?> addComment(@RequestBody PostComment postComment) {
        int i = forumPostService.addComment(postComment);
        if(i>0){
            return Result.success();
        }
        return Result.fail();
    }

    @PostMapping("/addLike")
    public Result<?> addLike(@RequestBody PostLike postLike) {
        int i = forumPostService.addLike(postLike);
        if(i>0){
            return Result.success(i);
        }
        return Result.fail();
    }


    @GetMapping("/isLike")
    public Result<?> isLike(@RequestParam("postId") Integer postId, @RequestParam("userId") String userId) {
        int like = forumPostService.isLike(postId, userId);
        return Result.success(like);
    }
}
