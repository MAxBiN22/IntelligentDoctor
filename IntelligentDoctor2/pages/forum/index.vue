<template>
	<view style="padding: 20px; background-color: #f5f7fa; min-height: 100vh;">
		<view style="display: flex; align-items: center; margin-bottom: 10px;">
			<button @click="addPost" style="background-color: #19be6b; color: white; border: none; border-radius: 8px;
			 padding: 6px 12px; font-size: 14px; font-weight: bold; box-shadow: 0 1px 3px rgba(25, 190, 107, 0.2); margin-right: 8px; width: 80%;">我要发帖</button>
			<view @click="refresh" style="background-color: white; border-radius: 50%; height: 30px; width: 30px;
			 display: flex; justify-content: center; align-items: center; box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);">
				<image style="height: 15px; width: 15px;" src="/static/image/icon/refresh.png"></image>
			</view>
		</view>
		
		<view style="margin-bottom: 20px; background-color: white; border-radius: 12px; box-shadow: 0 2px 10px rgba(0, 0, 0, 0.05); padding: 20px;" v-for="(item, index1) in forumList" :key="index1">
			<view @click="toPost(item.postId)">
				<view style="margin-bottom: 15px;">
					<view style="font-size: 18px; font-weight: bold; color: #333; margin-bottom: 8px;">{{item.postTitle}}</view>
				</view>
			
				<view style="display: flex; max-width: 100%; overflow: hidden; margin-bottom: 15px;" v-if="item.postIsImage == 1">
					<view style="margin-right: 10px; flex-shrink: 0;" v-for="(value, index2) in item.postImages" :key="index2" v-if="index2 < 3">
						<u-image :src="value.imageUrl" style="width: calc(33.333% - 10px); height: 120px; border-radius: 8px; object-fit: cover;"></u-image>
					</view>
				</view>
			
				<view style="display: flex; justify-content: space-between; color: #909399; font-size: 14px;">
					<view style="display: flex; align-items: center;">
						<view style="margin-right: 15px;">{{item.commentCount}}评论</view>
						<view style="margin-right: 15px;">{{item.postLikesNumber}}点赞</view>
					</view>
					<view>{{item.postCreateTime}}</view>
				</view>
			</view>
		</view>
		
		<u-loading-page fontSize="30" iconSize="30" :loading="loading" loading-text="加载中" style="position: fixed; top: 0; left: 0; width: 100%; height: 100%; background-color: rgba(255, 255, 255, 0.9); z-index: 1000;"></u-loading-page>
	</view>
</template>

<script>
	import config from '@/config.js'
	const baseUrl = config.baseUrl
	export default {
		data() {
			return {
				forumList: [],
				loading: false
			}
		},
		mounted() {
			uni.$on("updatePostList", () => {
				this.selectForumPost()
			})
			this.selectForumPost()
		},
		methods: {
			refresh() {
				this.selectForumPost()
			},
			selectForumPost() {
				this.loading = true
				var token = uni.getStorageSync('token')
				const that = this
				uni.request({
					url: baseUrl + "/ForumPost/selectForumPost",
					method: 'GET',
					header: {
						'Authorization': token
					},
					success(res) {
						if (res.data.code == 20000) {
							that.forumList = res.data.data
							that.loading = false
						}
						console.log('forumList', that.forumList)
					}
				})
			},
			addPost() {
				uni.navigateTo({
					url: "/pages/forum/addPost/index"
				})
			},
			toPost(id) {
				uni.navigateTo({
					url: `/pages/forum/Post/index?postId=${id}`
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
</style>