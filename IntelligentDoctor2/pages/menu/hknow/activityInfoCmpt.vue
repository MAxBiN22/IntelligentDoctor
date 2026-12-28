<template>
	<view class="activityinfoPage">
		<view style="display: flex;justify-content: flex-end;flex-direction: row;padding-right: 20px;padding-top: 10px;" v-show="userRole === 1 || userRole === 2">
			
			<u-icon name="setting" size="38" @click="setting" v-if="!isSetting && (role === 1 || role === 2)"></u-icon>
			<view style="display: flex;" v-else-if="isSetting">
				<view>
					<u-button size="mini" type="error" @click="deleteHealthPopularization">删除</u-button>
				</view>
				<view>
					<u-button size="mini" type="primary" @click="updateSubmit()">保存</u-button>
				</view>
			</view>
			
		</view>
		<view class="dataArrayPage" v-if="!isSetting" >
			<view class="title">
				<h2 style="margin-bottom: 15upx;">{{healthPopularization.activitytitle}}</h2>
			</view>
			<view class="date">
				<text>{{healthPopularization.updatedate}}</text>
			</view>
			<view class="img">
				<image :src="healthPopularization.activityposter" mode="aspectFit"></image>
			</view>
			<view class="content" >
				<text style="word-break: break-all;">{{'&nbsp;&nbsp;&nbsp;'+healthPopularization.content}}</text>
			</view>
		</view>
		<view class="dataArrayPage" v-else style="height: 100vh;">
			<view class="title">
				 <u--input placeholder="请输入标题" border="bottom" v-model="updateHealthPopularization.activitytitle"></u--input>
			</view>
			<view class="date">
				<text>{{updateHealthPopularization.updatedate}}</text>
			</view>
			<view >
				<view style="font-size: 15px;">点击图片进行更换</view>
				<view class="img">
						<image :src="updateHealthPopularization.activityposter" mode="aspectFit" @click="getActivityposter"></image>
				</view>
			</view>
			<view class="content">
				<u-textarea border="bottom" maxlength="-1" height="30vh" v-model="updateHealthPopularization.content"  placeholder="请输入内容"></u-textarea>
			</view>
			<view>
				<view>
					是否显示在主页面
				</view>
				<u-switch  size="45" v-model="showBoolean" @change="changeShow"></u-switch>
			</view>
			<view @click="showSelect">
				<u-input disabled="true" value="医药" v-if="updateHealthPopularization.type === 2" border="none" ></u-input>
				<u-input disabled="true" value="生活" v-else-if="updateHealthPopularization.type === 3" border="none" ></u-input>
			</view>
			<u-picker :show="showSelectType" :columns="columns" closeOnClickOverlay="true" @confirm="changeType" @close="closeType"></u-picker>
		</view>
		
	</view>
</template>

<script>
	import config from '@/config.js'
	const baseUrl = config.baseUrl
	export default{
		data(){
			return{
				role:'',
				receiveId:'',
				isSetting: false,
				showBoolean: false,
				userRole:'',
				dataArray:{},
				healthPopularization:{},
				updateHealthPopularization:{},
				columns:[["医药","生活"]],
				showSelectType:false
			}
		},
		onLoad(options) {
			var userInfo = uni.getStorageSync('userInfo')
			this.role = userInfo.role
			var receiveId = JSON.parse(options.id);
			this.receiveId = receiveId
			this.getHealthPopularizationById(receiveId)
			var userInfo = uni.getStorageSync('userInfo')
			this.userRole = userInfo.role
			console.log('role',this.role)
			// 在页面中使用接收到的数组值
			// console.log(this.receivedArray); 
			// 打印接收到的数组值
		},
		methods:{
			getHealthPopularizationById(receiveId){
				var that = this
				uni.request({
					url: baseUrl + '/HealthPopularization/getHealthPopularizationById',
					method:'GET',
					data:{
						id : receiveId
					},
					success(res) {
						that.healthPopularization = res.data.data
						that.healthPopularization.updatedate = that.analysisDate(that.healthPopularization.updatedate)
						// console.log('healthPopularization',that.healthPopularization)
					}
				})
			},
			changeShow(value){
				console.log(value)
				if(value){
					this.updateHealthPopularization.isshow = 1
				}else{
					this.updateHealthPopularization.isshow = 0
				}
			},
			showSelect(){
				this.showSelectType = true
			},
			changeType(e){
				if(e.indexs[0] === 1){//生活
					this.updateHealthPopularization.type = 3
				}else if(e.indexs[0] === 0){//医药
					this.updateHealthPopularization.type = 2
				}
				this.closeType()
			},
			closeType(){
				this.showSelectType = false
			},
			// 解析date数据
			analysisDate(sendDate){
				let date = new Date(sendDate);
				
				let year = date.getFullYear(); // 获取年份
				let month = date.getMonth() + 1; // 获取月份，注意月份是从0开始的，所以要加1
				let day = date.getDate(); // 获取日期
				// let hours = date.getHours(); // 获取小时
				// let minutes = date.getMinutes(); // 获取分钟
				// let seconds = date.getSeconds(); // 获取秒数
				return year + '/' + month + '/' + day 
			},
			setting(){
				this.updateHealthPopularization = JSON.parse(JSON.stringify(this.healthPopularization))
				this.isSetting = !this.isSetting
				if(this.updateHealthPopularization.isshow === 0){
					this.showBoolean = false
				}else{
					this.showBoolean = true
				}
			},
			getActivityposter(){
				var that = this
				uni.chooseImage({
					sourceType: ['camera', 'album'], // 可以选择拍照或从相册中选择图片
					success: function (res) {
					  console.log(res.tempFilePaths); // 选择的图片临时文件路径
					  that.updateHealthPopularization.activityposter = res.tempFilePaths[0]
					},
					fail: function (err) {
					  console.log(err);
					}
				});
			},
			// 修改
			updateSubmit(){
				var that = this
				var token = uni.getStorageSync('token')
				if(!that.healthPopularization.activityposter){
					uni.showToast({
						title:'请导入图片',
						icon:'none',
						duration:2000
					})
					return false
				}
				if(that.updateHealthPopularization.activityposter != that.healthPopularization.activityposter){//判断是否改变了图片
					uni.getFileSystemManager().readFile({// 先将图片转换为base64
						filePath: that.updateHealthPopularization.activityposter,
						encoding:'base64',
						success: function(res){
							const base64Data = res.data
							that.update(base64Data)
						},
						fail: function(err){
							console.log(err)
						}
					})
				}else{
					that.updateWithoutPicture()//如果没有改变图片
				}
			},
			update(base64Data){
				var that = this
				var token = uni.getStorageSync('token')
				// 进行数据更新
				uni.request({
					url: baseUrl + '/HealthPopularization/updateHealthPopularization',
					data:{
						activityposter : base64Data,
						activitytitle : this.updateHealthPopularization.activitytitle,
						content : this.updateHealthPopularization.content,
						type : this.updateHealthPopularization.type,
						isshow : this.updateHealthPopularization.isshow,
						id : this.updateHealthPopularization.id
					},
					header:{
						'Authorization':token
					},
					method:'PUT',
					success(res) {
						console.log(res)
						uni.showToast({
							title:'保存成功',
							duration:2000,
							icon:'success'
						})
						that.getHealthPopularizationById(that.receiveId)
						that.close()
						that.sendSystemMessage()//发送广播
					}
				})
			},
			updateWithoutPicture(){
				var that = this
				var token = uni.getStorageSync('token')
				// 进行数据更新
				uni.request({
					url: baseUrl + '/HealthPopularization/updateWithoutPicture',
					data:{
						activitytitle : this.updateHealthPopularization.activitytitle,
						content : this.updateHealthPopularization.content,
						type : this.updateHealthPopularization.type,
						isshow : this.updateHealthPopularization.isshow,
						id : this.updateHealthPopularization.id
					},
					header:{
						'Authorization':token
					},
					method:'PUT',
					success(res) {
						uni.showToast({
							title:'保存成功',
							duration:2000,
							icon:'success'
						})
						that.getHealthPopularizationById(that.receiveId)
						that.close()
						that.sendSystemMessage()//发送广播
					},
					fail(err) {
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
			},
			close(){
				this.isSetting = !this.isSetting
				
			},
			deleteHealthPopularization(){
				let that = this
				var token = uni.getStorageSync('token')
				
				uni.showModal({
					title:'是否确认删除',
					success(res) {
						if(res.confirm){
							uni.request({
								url: baseUrl + '/HealthPopularization/deleteHealthPopularization',
								header:{
									'Authorization' : token,
									'id': that.updateHealthPopularization.id
								},
								method:'DELETE',
								success(res) {
									that.close()
									that.sendSystemMessage()//发送广播
									uni.showToast({
										title:'删除成功',
										duration:2000,
										icon:'success'
									})
									setTimeout(()=>{
										uni.navigateBack()
									},2000)
									
									
								},
								fail(err) {
									console.log(err)
								}
							})
						}else if(res.cancel){
							uni.showToast({
								title:'取消删除',
								icon:'none',
								duration:2000
							})
						}
					}
				})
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
		font-size: 45upx;
		font-weight: bold;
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
	}
	.content{
		line-height: 55upx;
		letter-spacing:3upx ;
		padding-bottom: 30px;
	}
</style>