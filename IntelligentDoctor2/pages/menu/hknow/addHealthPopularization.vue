<template>
	<view class="activityinfoPage">
		<view class="dataArrayPage">
			<view class="title">
				 <u--input placeholder="请输入标题" border="bottom" v-model="addHealthPopularization.activitytitle"></u--input>
			</view>
			<view >
				<view class="img">
					<view v-if="!addHealthPopularization.activityposter" >点击选择图片</view>
					
					<image :src="addHealthPopularization.activityposter" mode="aspectFit" @click="getActivityposter"></image>
				</view>
			</view>
			<view class="content">
				<u-textarea border="bottom" height="30vh" v-model="addHealthPopularization.content"  maxlength="-1" placeholder="请输入内容"></u-textarea>
			</view>
			<view>
				<view>
					是否显示在主页面
				</view>
				<u-switch  size="45" v-model="showBoolean" @change="changeShow"></u-switch>
			</view>
			<view @click="showSelect">
				<u-input disabled="true" value="请选择类型" border="none" v-if="addHealthPopularization.type === 1"></u-input>
				<view v-else>
					<u-input disabled="true" value="医药" v-if="addHealthPopularization.type === 2" border="none" ></u-input>
					<u-input disabled="true" value="生活" v-else-if="addHealthPopularization.type === 3" border="none" ></u-input>
				</view>
			</view>
			<u-picker :show="showSelectType" :columns="columns" closeOnClickOverlay="true" @confirm="changeType" @close="closeType"></u-picker>
			<button @click="insertHealthPopularization()">添加</button>
		</view>
	</view>
</template>

<script>
	import config from '@/config.js'
	const baseUrl = config.baseUrl
	export default {
		data(){
			return{
				showBoolean: false,
				showSelectType:false,
				addHealthPopularization:{
					activitytitle:'',
					activityposter:'',
					content:'',
					isshow:0,
					type:1
				},
				columns:[["医药","生活"]],
			}
		},
		created() {
			
		},
		methods: {
			changeShow(value){
				console.log(value)
				if(value){
					this.addHealthPopularization.isshow = 1
				}else{
					this.addHealthPopularization.isshow = 0
				}
			},
			showSelect(){
				this.showSelectType = true
			},
			changeType(e){
				if(e.indexs[0] === 1){//生活
					this.addHealthPopularization.type = 3
				}else if(e.indexs[0] === 0){//医药
					this.addHealthPopularization.type = 2
				}
				this.closeType()
			},
			closeType(){
				this.showSelectType = false
			},
			getActivityposter(){
				var that = this
				uni.chooseImage({
					sourceType: ['camera', 'album'], // 可以选择拍照或从相册中选择图片
					success: function (res) {
					  console.log(res.tempFilePaths); // 选择的图片临时文件路径
					  that.addHealthPopularization.activityposter = res.tempFilePaths[0]
					},
					fail: function (err) {
					  console.log(err);
					}
				});
			},
			insertHealthPopularization(){
				var that = this
				var token = uni.getStorageSync('token')
				if(this.addHealthPopularization.activitytitle === '' ||
					this.addHealthPopularization.activityposter === '' ||
					this.addHealthPopularization.content === '' ||
					this.addHealthPopularization.type === 1){
						uni.showToast({
							title:'请确保每一项都不为空',
							icon:'none',
							duration:2000
						})
						return false
				}
				uni.getFileSystemManager().readFile({// 先将图片转换为base64
					filePath: that.addHealthPopularization.activityposter,
					encoding:'base64',
					success: function(res){
						const base64Data = res.data
						uni.request({
							url: baseUrl + '/HealthPopularization/addHealthPopularization',
							data:{
								activityposter : base64Data,
								activitytitle : that.addHealthPopularization.activitytitle,
								content : that.addHealthPopularization.content,
								isshow : that.addHealthPopularization.isshow,
								type : that.addHealthPopularization.type
							},
							header:{
								'Authorization':token
							},
							method:'POST',
							success(res) {
								uni.showToast({
									title:'添加成功',
									duration:2000,
									icon:'success'
								})
								that.sendSystemMessage()//发送广播
								uni.navigateBack()
							}
						})
					},
					fail: function(err){
						console.log(err)
					}
				})
			},
			sendSystemMessage(){
				var that = this
				var systemMessage = {
					isSystem:true,
					message:'updateHealthPopularization',
					sendDate:this.getDate()
				}
				uni.sendSocketMessage({
					data:JSON.stringify(systemMessage),
					success() {
						console.log('发送成功')
					}
				})
			},
			getDate() {
			  const date = new Date();
			  const year = date.getFullYear();
			  const month = String(date.getMonth() + 1).padStart(2, '0');
			  const day = String(date.getDate()).padStart(2, '0');
			  const hours = String(date.getHours()).padStart(2, '0');
			  const minutes = String(date.getMinutes()).padStart(2, '0');
			  const seconds = String(date.getSeconds()).padStart(2, '0');
			
			  const formattedDate = `${year}-${month}-${day}T${hours}:${minutes}:${seconds}+00:00`;
			  return formattedDate;
			}
		}
	}
</script>

<style>
	.dataArrayPage{
		padding-left: 20upx;
		padding-right: 20upx;
	}
	.title{
		padding-top: 25upx;
	}
	.date{
		/* float: right; */
		padding:0 10upx;
		font-size: 30rpx;
		color: #5f5f5f;
	}
	.img image{
		/* border: 1upx solid red; */
		margin: 20upx 0;
		width: 100%;
		height: 376upx;
		background-position: 0% 0%;
		background-size: 100% 100%;
		background-color: #f4f4f5;
		
	}
	.content{
		line-height: 55upx;
		letter-spacing:3upx ;
	}
</style>