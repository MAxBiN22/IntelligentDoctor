package com.fw.springboot.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.fw.springboot.WS.pojo.Message;
import com.fw.springboot.pojo.ForumPost.ForumPost;
import com.fw.springboot.pojo.ForumPost.PostComment;
import com.fw.springboot.pojo.ForumPost.PostImage;
import com.fw.springboot.pojo.ForumPost.PostLike;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ForumPostMapper extends BaseMapper<ForumPost> {
    @Select("select * from post_image where post_id = #{postId}")
    List<PostImage> selectImageByPostId(long postId);

    @Insert("insert into post_image(image_url,post_id) value(#{imageUrl},#{postId})")
    int insertPostImage(PostImage postImage);

    @Insert("insert into forum_post(post_user_id,post_title,post_content,post_likes_number,post_collect_number,post_is_image,post_image_number,post_isdelete)" +
            " value(#{postUserId},#{postTitle},#{postContent},0,0,#{postIsImage},#{postImageNumber},0)")
    @Options(useGeneratedKeys = true, keyProperty = "postId")
    int insertForumPost(ForumPost forumPost);

    @Select("select * from forum_post where post_id = #{postId}")
    ForumPost selectPostById(long postId);

    @Select("select * from post_image where post_id = #{postId}")
    List<PostImage> selectPostImageByPostId(long postId);

    List<PostComment> selectPostCommentByPostId(long postId);

    @Insert("insert into post_comment(post_id,user_id,comment_content) value(#{postId},#{userId},#{commentContent})")
    int addComment(PostComment postComment);

    @Select(" SELECT COUNT(*) FROM post_comment WHERE post_id = #{postId}")
    int selectCommentCountByPostId(long postId);

    @Insert("insert into post_like(post_id,user_id) value(#{postId},#{userId})")
    int addLike(PostLike postLike);

    @Select("select count(*) from post_like where post_id = #{postId} and user_id = #{userId}")
    int isLike(long postId, String userId);

    @Select("select count(*) from post_like where post_id = #{postId}")
    int getPostLikeCount(long postId);
}
