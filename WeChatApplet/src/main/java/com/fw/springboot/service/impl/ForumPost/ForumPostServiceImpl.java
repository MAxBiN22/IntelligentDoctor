package com.fw.springboot.service.impl.ForumPost;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fw.springboot.WS.pojo.Message;
import com.fw.springboot.mapper.ChatMessageMapper;
import com.fw.springboot.mapper.ForumPostMapper;
import com.fw.springboot.pojo.ForumPost.ForumPost;
import com.fw.springboot.pojo.ForumPost.PostComment;
import com.fw.springboot.pojo.ForumPost.PostImage;
import com.fw.springboot.pojo.ForumPost.PostLike;
import com.fw.springboot.service.ForumPostService;
import com.fw.springboot.utils.Base64ToFileConverter;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@Slf4j
public class ForumPostServiceImpl  extends ServiceImpl<ForumPostMapper, ForumPost> implements ForumPostService {

    @Autowired
    private ForumPostMapper forumPostMapper;

    @Autowired
    Base64ToFileConverter base64ToFileConverter;

    @Value("${server.PublicAddress}")//ip
    private String address;

    @Override
    public List<ForumPost> selectForumPost() {
        LambdaQueryWrapper<ForumPost> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(ForumPost.class,info -> !info.getColumn().equals("post_images")  && !info.getColumn().equals("image_list64"));
        List<ForumPost> forumPosts = forumPostMapper.selectList(queryWrapper);
        for (ForumPost forumPost :forumPosts) {
            if(forumPost.getPostIsImage() == 1){
                List<PostImage> postImages = forumPostMapper.selectImageByPostId(forumPost.getPostId());
                forumPost.setPostImages(postImages);
            }
            int i = forumPostMapper.selectCommentCountByPostId(forumPost.getPostId());
            forumPost.setCommentCount(i);

            int postLikeCount = forumPostMapper.getPostLikeCount(forumPost.getPostId());
            forumPost.setPostLikesNumber(postLikeCount);
        }



        return forumPosts;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int addForumPost(ForumPost forumPost) {
        List<String> ImageList64 = forumPost.getImageList64();

        log.info("forumPost:{}",forumPost.toString());
        if(!Objects.isNull(forumPost)){
            try {

                if(ImageList64.size() >0){
                    forumPost.setPostIsImage(1);
                    forumPost.setPostImageNumber(ImageList64.size());
                    int insert = forumPostMapper.insertForumPost(forumPost);
                    forumPost.getImageList64().forEach(image64 -> {
                        String fileName = base64ToFileConverter.convertBase64ToFile(image64);
                        String imageUrl = "http://" + address + "/uploadImage/" + fileName + ".jpg";
                        PostImage postImage = new PostImage(null, imageUrl, forumPost.getPostId(), null);
                        log.info("postImage:{}",postImage.toString());
                        forumPostMapper.insertPostImage(postImage);
                    });
                    if(insert > 0){
                        return insert;
                    }
                }else{
                    int insert = forumPostMapper.insertForumPost(forumPost);
                    if(insert > 0){
                        return insert;
                    }
                }

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        return 0;
    }

    @Override
    public int updateForumPost(ForumPost forumPost) {
        return 0;
    }

    @Override
    public int deleteForumPost(int forumPostId) {
        return 0;
    }

    @Override
    public ForumPost selectForumPostById(int forumPostId) {
        ForumPost forumPost = forumPostMapper.selectPostById(forumPostId);
        if(forumPost.getPostIsImage() == 1){
            List<PostImage> postImages = forumPostMapper.selectPostImageByPostId(forumPostId);
            forumPost.setPostImages(postImages);
        }
        List<PostComment> postComments = forumPostMapper.selectPostCommentByPostId(forumPostId);
        forumPost.setPostComments(postComments);
        return forumPost;
    }

    @Override
    public int addComment(PostComment postComment) {
        int i = forumPostMapper.addComment(postComment);
        if (i > 0) {
            return i;
        }
        return 0;
    }

    @Override
    public int addLike(PostLike postLike) {
        int i = forumPostMapper.addLike(postLike);
        if (i > 0) {
            return i;
        }
        return 0;
    }

    @Override
    public int isLike(int forumPostId, String userId) {
        int like = forumPostMapper.isLike(forumPostId, userId);
        if (like > 0) {
            return like;
        }
        return 0;
    }


}
