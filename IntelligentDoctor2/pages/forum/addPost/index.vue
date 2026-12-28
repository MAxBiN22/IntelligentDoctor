<template>
	<view style="display: flex; flex-direction: column; align-items: center; padding: 20px; background-color: #f8f9fa; min-height: 100vh; box-sizing: border-box;">
		<view style="width: 100%; max-width: 700px; background-color: white; border-radius: 12px; box-shadow: 0 2px 15px rgba(0, 0, 0, 0.1); padding: 30px; margin-bottom: 20px;">
			<!-- 标题输入框 -->
			<view style="margin-bottom: 25px;">
				<view style="display: flex; align-items: center; margin-bottom: 10px;">
					<text style="font-size: 16px; font-weight: bold; color: #333; margin-right: 8px;">标题</text>
					<text style="font-size: 14px; color: #f56c6c;">*</text>
				</view>
				<u-input v-model="postTitle" placeholder="请输入帖子标题（限30字内）" border="bottom" style="width: 100%; background-color: #f5f7fa; border-radius: 8px; padding: 12px 16px; font-size: 16px; color: #333; border: 1px solid #e4e7ed; transition: border-color 0.3s; box-sizing: border-box;"></u-input>
			</view>
			
			<!-- 内容输入框 -->
			<view style="margin-bottom: 25px;">
				<view style="display: flex; align-items: center; margin-bottom: 10px;">
					<text style="font-size: 16px; font-weight: bold; color: #333; margin-right: 8px;">内容</text>
					<text style="font-size: 14px; color: #f56c6c;">*</text>
				</view>
				<u-textarea v-model="postContent" placeholder="请详细描述你的想法或问题..." height="200px" style="width: 100%; background-color: #f5f7fa; border-radius: 8px; padding: 12px 16px; font-size: 15px; color: #333; border: 1px solid #e4e7ed; resize: none; transition: border-color 0.3s; box-sizing: border-box;"></u-textarea>
			</view>
			
			<!-- 图片上传组件 -->
			<view style="margin-bottom: 25px;">
				<view style="display: flex; align-items: center; margin-bottom: 10px;">
					<text style="font-size: 16px; font-weight: bold; color: #333; margin-right: 8px;">图片</text>
					<text style="font-size: 14px; color: #909399;">(可选)</text>
				</view>
				<shmily-drag-image v-model="imageList" :addImage="addImage" :delImage="delImage" style="padding: 0;">
					<view style="margin-bottom: 10px;">点击或拖拽上传图片（最多9张）</view>
					<view style="font-size: 12px;">支持 JPG、PNG 格式，单张图片不超过5MB</view>
				</shmily-drag-image>
			</view>
			
			<!-- 发布按钮 -->
			<view style="text-align: center;">
				<u-button @click="add" type="success" style="width: 100%; background-color: #19be6b; border: none; border-radius: 8px; padding: 14px 0; font-size: 16px; font-weight: bold; color: white; box-shadow: 0 4px 6px rgba(25, 190, 107, 0.2); transition: all 0.3s; cursor: pointer; box-sizing: border-box;">我要发布</u-button>
			</view>
		</view>
		
		<!-- 底部提示 -->
		<view style="text-align: center; color: #909399; font-size: 12px; margin-top: 20px;">
			<text>请遵守社区规范，文明发帖</text>
		</view>
	</view>
</template>

<script>
	import config from '@/config.js'
	const baseUrl = config.baseUrl
	export default {
		data() {
			return {
				postTitle: '',
				postContent: '',
				imageList: []
			}
		},
		onBackPress() {
			console.log("返回")
			this.postTitle = ''
			this.postContent = ''
			this.imageList = []
		},
		methods: {
			addImage() {
				const that = this;
				// 将图片地址添加到图片数组
				uni.chooseImage({
					count: 1,
					sourceType: ['album'],
					success: function(res) {
						uni.getImageInfo({
							src: res.tempFilePaths[0],
							success: function(image) {
								console.log('image:',image)
								that.imageList.push(image.path)
								// console.log(image.width);
								// console.log(image.height);
							}
						});
					}
				});
				console.log("imageList:",this.imageList)
			},
			delImage(done) {
				uni.showModal({
					content: '是否删除?',
					success: (res) => {
						if (res.confirm) {
							// 执行 done() 删除
							done()
						}
					}
				})
			},
			add(){
				const that = this
				if(this.postTitle == '' ){
					uni.showToast({
						icon:'none',
						title:'请填写标题'
					})
					return
				}else if(this.postContent == '' ){
					uni.showToast({
						icon:'none',
						title:'请填写内容'
					})
					return
				}
				const userInfo = uni.getStorageSync("userInfo")
				if(!userInfo.id){
					uni.showToast({
						icon:'error',
						title:'用户信息不存在'
					})
					return
				}
				let tempList = [];
				if(this.imageList.length >0){
					this.imageList.map(item =>{
						uni.getFileSystemManager().readFile({// 先将图片转换为base64
							filePath: item,
							encoding:'base64',
							success: function(res){
								const base64Data = res.data
								tempList.push(base64Data)
								if(tempList.length == that.imageList.length){
									console.log("tempList:",tempList)
									var token = uni.getStorageSync('token')
									uni.request({
										url:baseUrl + '/ForumPost/addPost',
										data:{
											postTitle:that.postTitle,
											postContent:that.postContent,
											imageList64:tempList,
											postUserId:userInfo.id
										},
										method:'POST',
										header:{
											'Authorization' : token
										},
										success(res) {
											console.log("res:",res)
											if(res.data.code == 20000){
												uni.showToast({
													title:"发布成功",
													icon:'success',
												})
												uni.$emit("updatePostList")
												uni.navigateBack()
											}else{
												uni.showToast({
													title:"发布失败",
													icon:'error',
												})
											}
										},fail(err) {
											console.log('err:',err)
										}
									})
								}
							},
							fail: function(err){
								console.log(err)
							}
						})
					})
				}
				
			}
		}
	}
</script>

<style>
/* 添加全局样式 */
view {
	box-sizing: border-box;
}
</style>