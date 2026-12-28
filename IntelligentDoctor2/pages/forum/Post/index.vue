<template>
	<view style="padding: 20px; background-color: #f5f7fa; min-height: 100vh; box-sizing: border-box;">
		<view style="margin-bottom: 20px; background-color: white; border-radius: 12px; box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05); padding: 20px;">
			<view style="margin-bottom: 15px;">
				<view style="font-size: 20px; font-weight: bold; color: #333; margin-bottom: 10px;">{{postInfo.postTitle}}</view>
				<view style="font-size: 16px; color: #606266; line-height: 1.6;">{{postInfo.postContent}}</view>
			</view>
			
			<view style="display: flex; flex-wrap: wrap; margin-bottom: 20px;">
				<view style="margin-right: 10px; margin-bottom: 10px;" v-for="(item, index) in postInfo.postImages" :key="index">
					<u-image :src="item.imageUrl" style="width: calc(33.333% - 10px); height: 150px; border-radius: 8px; object-fit: cover;"></u-image>
				</view>
				
				<!-- 如果图片少于3张，添加空白占位符 -->
				<view v-for="i in (3 - postInfo.postImages.length)" :key="'placeholder-' + i" style="margin-right: 10px; margin-bottom: 10px;">
					<view style="width: calc(33.333% - 10px); height: 150px; border-radius: 8px; background-color: #f0f0f0;"></view>
				</view>
			</view>
		</view>
		
		<view style="margin-bottom: 20px; background-color: white; border-radius: 12px; box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05); padding: 20px;">
			<view style="font-size: 18px; font-weight: bold; color: #333; margin-bottom: 15px;">评论区</view>
			
			<view style="margin-bottom: 15px; padding-bottom: 15px; border-bottom: 1px solid #f0f0f0;" v-for="(item, index) in postInfo.postComments" :key="index">
				<view style="display: flex; margin-bottom: 8px;">
					<view style="margin-right: 10px;">
						<u-image shape="circle" width="40px" height="40px" :src="item.avatar" style="border-radius: 50%;"></u-image>
					</view>
					<view style="display: flex; flex-direction: column;">
						<view style="font-weight: bold; color: #333;">{{item.username}}</view>
						<view style="font-size: 12px; color: #909399;">{{item.commentTime}}</view>
					</view>
				</view>
				<view style="font-size: 14px; color: #333; line-height: 1.5;">{{item.commentContent}}</view>
			</view>
		</view>
		
		<view style="position: fixed; bottom: 10%; right: 5%; background-color: white; border-radius: 12px; box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1); padding: 15px; width: 60%;">
			<u-textarea v-model="comment.commentContent" placeholder="写下你的评论..." style="width: 100%; margin-bottom: 10px; border-radius: 8px; padding: 10px; border: 1px solid #e4e7ed;"></u-textarea>
			
			<view style="display: flex; justify-content: space-between; align-items: center;">
				<u-button @click="addComment" type="success" style="width: 100%; margin-bottom: 10px; background-color: #19be6b; border: none; border-radius: 8px; padding: 10px; font-size: 14px; font-weight: bold; color: white;">我要评论</u-button>
				
				<u-button v-if="isLiked == 0" @click="addLike" type="primary" style="background-color: #409eff; border: none; border-radius: 8px; padding: 8px 0; font-size: 12px; font-weight: bold; color: white; width: 100%;">我要点赞</u-button>
				<u-button v-else :disabled="true" style="background-color: #c6e2ff; border: none; border-radius: 8px; padding: 8px 0; font-size: 12px; font-weight: bold; color: #409eff; width: 100%;">已点赞</u-button>
			</view>
		</view>
	</view>
</template>

<script>
	import config from '@/config.js'
	const baseUrl = config.baseUrl
	
	export default {
		data() {
			return {
				postInfo: {
					postImages: [] // 确保 postImages 是一个数组
				},
				comment: {
					userId: '',
					postId: '',
					commentContent: ''
				},
				isLiked: 0, // 是否已点赞(0未点赞)
			}
		},
		onLoad(e) {
			this.selectForumPostById(e.postId)
		},
		methods: {
			selectForumPostById(id) {
				var token = uni.getStorageSync('token')
				const that = this
				uni.request({
					url: baseUrl + '/ForumPost/selectForumPostById',
					method: 'GET',
					header: {
						'Authorization': token
					},
					data: {
						postId: id
					},
					success(res) {
						that.postInfo = res.data.data
						// 确保 postImages 是一个数组
						if (!that.postInfo.postImages) {
							that.postInfo.postImages = []
						}
						that.checkIsLiked()
					},
					fail(err) {
						console.log(err)
					}
				})
			},
			addComment() {
				if (this.comment.commentContent == '') {
					uni.showToast({
						title: '请填写评论内容',
						icon: 'none'
					})
					return
				}
				const userInfo = uni.getStorageSync("userInfo")
				if (!userInfo.id) {
					uni.showToast({
						icon: 'error',
						title: '用户信息不存在'
					})
					return
				}
				var token = uni.getStorageSync('token')
				const that = this
				this.comment.postId = this.postInfo.postId
				this.comment.userId = userInfo.id
				uni.request({
					url: baseUrl + '/ForumPost/addComment',
					data: this.comment,
					method: 'POST',
					header: {
						'Authorization': token
					},
					success(res) {
						if (res.data.code == 20000) {
							that.selectForumPostById(that.postInfo.postId)
							that.comment = {
								userId: '',
								postId: '',
								commentContent: ''
							}
							uni.showToast({
								title: '评论成功',
								icon: 'success',
								duration: 1000
							})
						}
					}
				})
			},
			addLike() {
				const userInfo = uni.getStorageSync("userInfo")
				if (!userInfo.id) {
					uni.showToast({
						icon: 'error',
						title: '用户信息不存在'
					})
					return
				}
				var token = uni.getStorageSync('token')
				const that = this
				uni.request({
					url: baseUrl + "/ForumPost/addLike",
					data: {
						postId: this.postInfo.postId,
						userId: userInfo.id
					},
					method: 'POST',
					header: {
						'Authorization': token
					},
					success(res) {
						if (res.data.code == 20000) {
							uni.showToast({
								title: '点赞成功',
								icon: 'success',
								duration: 1000
							})
							that.isLiked = res.data.data
						}
					}
				})
			},
			checkIsLiked() {
				const userInfo = uni.getStorageSync("userInfo")
				if (!userInfo.id) {
					uni.showToast({
						icon: 'error',
						title: '用户信息不存在'
					})
					return
				}
				var token = uni.getStorageSync('token')
				const that = this
				uni.request({
					url: baseUrl + "/ForumPost/isLike",
					data: {
						postId: this.postInfo.postId,
						userId: userInfo.id
					},
					method: 'GET',
					header: {
						'Authorization': token
					},
					success(res) {
						that.isLiked = res.data.data
					}
				})
			}
		}
	}
</script>

<style>
view {
	box-sizing: border-box;
}

button {
	cursor: pointer;
	transition: all 0.3s;
}

button:hover {
	transform: scale(1.05);
}

/* 响应式设计 */
@media (max-width: 600px) {
	:root {
		--padding: 10px;
	}
}
</style>