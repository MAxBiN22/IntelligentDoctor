<template>
	<view style="height: 100vh;overflow: hidden;">
		
		<view class="chat-area" style="position: relative;">
			<!-- 聊天显示区 -->
			<scroll-view style="overflow-y: auto;height: 100%; background-color:#f4f4f5;padding-bottom: 10px;position: relative;" scroll-y="true"  :scroll-top="scrollTop" scroll-with-animation="true" >
				<view v-for="(item,index) in historyMessage" :key="index" >
					<view style="margin-top: 10px;">
						<view style="display: flex;flex-direction: row;justify-content:center;" v-if="index == 0" >
							{{analysisDate(item.sendDate)}}
						</view>
						<view style="display: flex;flex-direction: row;justify-content:center" v-else-if="computeDate(historyMessage[index - 1].sendDate,historyMessage[index].sendDate)">
							{{analysisDate(item.sendDate)}}
						</view>
					</view>
					<!-- right 我方 -->
					<view v-if="item.fromId == MyId && item.toId == connectId" style="margin-top: 10px;display: flex;flex-direction: row;justify-content: flex-end;margin-right: 10px;" >
						<view style="position: relative;">
							<!-- 图片类型 -->
							<view class="myMessage" v-if="isImageMessage(item.message)" style="height: 100px;">
								<u-image  height="100px" :src="item.message" @click="previewImage(index)"></u-image>
							</view>
							<!-- 文字类型 -->
							<view class="myMessage" v-else>
								{{item.message}}
							</view>
						</view>
						<view>
							<u-avatar size="80" :src="MyAvatar"></u-avatar>
							<!-- <u-image height="40px" width="40px" :src="MyAvatar"></u-image> -->
						</view>
						
					</view>
					
					<!-- left 对方 -->
					<view v-else-if="item.toId == MyId && item.fromId == connectId" style="margin-top: 10px;display: flex;flex-direction: row;justify-content: flex-start;margin-left: 10px;">
						
						<view>
							<u-avatar size="80" :src="connectAvatar"></u-avatar>
							<!-- <u-image height="40px" width="40px" :src="connectAvatar"></u-image> -->
						</view>
						<view style="position: relative;">
							<!-- 图片类型 -->
							<view class="otherMessage" v-if="isImageMessage(item.message)" style="height: 100px;">
								<u-image :src="item.message" @click="previewImage(index)" height="100px"></u-image>
							</view>
							<!-- 文字类型 -->
							<view class="otherMessage" v-else>
								{{item.message}}
							</view>
						</view>
					
				</view>
				</view>
			</scroll-view>
		</view>
		<view style="position: absolute;bottom: 0;background-color: #ffffff;max-height: 350upx;">
			<!-- 输入框 -->
			<view style="display: flex;padding: 10px;">
				
				<view style="width: 35vh;">
					<u-textarea id="input-box" v-model="sendMessage.message" :showConfirmBar="showConfirm" auto-height="false" adjust-position="true" :max-height="200" maxlength="200">  </u-textarea>
				</view>
				<view style="margin-left: 10px;">
					<u-button color="#19be6b" @click="send">发送</u-button>
				</view>
				<view style="margin-left: 8px;margin-top: 13upx;">
					<u-icon @click="showCollapseItem" name="plus-circle" size="28px"></u-icon>
				</view>
					
			</view>
			<!-- 折叠栏 -->
			<view v-if="collapseItem" style="display: flex; background-color: #f4f4f5;padding-top: 10px;padding-bottom: 10px;">
				<view style="display: flex;flex-direction: column;margin-top: 15px;margin-bottom: 15px;margin-left: 15px;">
					<view style="border-radius: 10px ;border: grey 1px solid;width: 60px;background-color: white;" @click="chooseImage">
						<u-icon name="photo" size="60px" ></u-icon>
					</view>
					<view style="text-align: center;margin-top: 5px;font-weight: 350;font-size: 13px;">相册</view>
				</view>
				<view style="display: flex;flex-direction: column;margin-top: 15px;margin-bottom: 15px;margin-left: 15px;">
					<view style="border-radius: 10px ;border: grey 1px solid;width: 60px;background-color: white;" @click="photo">
						<u-icon name="camera" size="60px"  ></u-icon>
					</view>	
					<view style="text-align: center;margin-top: 5px;font-weight: 350;font-size: 13px;">拍摄</view>
				</view>
			</view>
		</view>
		
	</view>
</template>

<script>
	import config from '@/config'
	const baseUrl = config.baseUrl
	import {mapState,mapActions} from 'vuex'
	import appVue from '@/App.vue';
	import dayjs from 'dayjs'
	import utc from 'dayjs/plugin/utc'
	import timezone from 'dayjs/plugin/timezone'
	dayjs.extend(utc);
	dayjs.extend(timezone);
	// 设置时区
	dayjs.tz.setDefault('Asia/Shanghai'); // 设置为上海时区	
	export default {
		data() {
			return {
				showConfirm:false,
				MyId:'',
				MyAvatar:'',
				connectId:'',
				connectAvatar:'',
				sendMessage:{
					fromName:'',
					fromId:'',
					toId:'',
					toName:'',
					isSystem:false,
					message:'',
					sendDate:''
				},
				scrollTop: '',
				collapseItem:false,
			}
		},
		computed:{
			...mapState(['historyMessage'])
		},
		watch:{
			historyMessage(newValue){
				this.setScroll()
			}
		},
		onLaunch() {
			console.log('onlaunch执行')
		},
		created() {
			this.connectId = uni.getStorageSync('connectId')//对方的id
			this.connectAvatar = uni.getStorageSync('connectAvatar')//对方的头像
			var userInfo = uni.getStorageSync('userInfo')
			this.MyId = userInfo.id
			this.MyAvatar = userInfo.avatar
			this.sendMessage.fromName = userInfo.username
			this.sendMessage.fromId = userInfo.id
			this.sendMessage.toName = uni.getStorageSync('connectName')
			this.sendMessage.toId = this.connectId
			// 向服务器发送请求,加载用户历史聊天数据
			this.getHistoryMessage()
			
		},
		onUnload() {
			// 子页面退出时清空该用户发送消息的未读记录
			// uni.$store.state.unReadMsg[this.connectId] = 0
			// uni.$store.commit('setUnReadMsg',this.connectId)
			this.$set(uni.$store.state.unReadMsg,this.connectId,0)
			appVue.methods.setUnReadMsgCount()
			// 清除connectId和connectName
			uni.removeStorageSync('connectId')
			uni.removeStorageSync('connectName')
			uni.removeStorageSync('connectAvatar')
			// 清除历史记录
			uni.$store.state.historyMessage = []
			uni.reLaunch({
				url:'/pages/message/index'
			})
		},
		methods: {
			...mapActions(['insertHistoryMessage','insertOrUpdateSessionRecording','setUnReadMsg']),
			
			send(){
				if(this.sendMessage.message.trim() === ''){
					return false
				}
				// 获取当前时间
				this.sendMessage.sendDate = this.getDate()
				var Message = JSON.parse(JSON.stringify(this.sendMessage))
				Message.fromAvatar = this.MyAvatar
				Message.toAvatar = this.connectAvatar
				let that = this
				//发送消息
				uni.sendSocketMessage({
					data:JSON.stringify(Message),
					success() {
						//添加本地记录
						
						// Message.sendDate = that.analysisDate(Message.sendDate)
						that.insertHistoryMessage(Message)
						that.insertOrUpdateSessionRecording(Message)
						// 清除输入框内容
						that.sendMessage.message = ''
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
			// 从服务器获取历史信息数据
			getHistoryMessage(){
				let that = this
				var token = uni.getStorageSync('token')
				uni.request({
					url: baseUrl + '/webSocket/getHistoryMessage',
					method:"GET",
					data:{
						MyId:that.MyId,
						otherId:that.connectId
					},
					header:{
						'Authorization' : token
					},
					success(res) {
						uni.$store.state.historyMessage = res.data.data
						for (var i = 0; i < uni.$store.state.historyMessage.length; i++) {
							uni.$store.state.historyMessage[i].sendDate = that.analysisDate(uni.$store.state.historyMessage[i].sendDate)
						}
						
						that.setScroll()
					}
				})
			},
			computeDate(date1,date2){
				// 将2023-11-13 16:59:42格式转换为yyyy-MM-ddTHH:mm:ss格式
				let newDate1 = date1.replace(/\s/g, "T");
				let newDate2 = date2.replace(/\s/g, "T");
				let dateOne = new Date(newDate1)
				let dateTwo = new Date(newDate2)
				if(dateTwo - dateOne >= 600000){
					return true
				}
				return false
			},
			// 设置scroll-info-view的值
			setScroll(){
				var len = uni.$store.state.historyMessage.length
				// 简单粗暴
				this.scrollTop = 999999 + len * 1000
			},
			showCollapseItem(){
				this.collapseItem = !this.collapseItem
			},
			chooseImage(){
				let that = this
				uni.chooseImage({
					// 最多可选择的图片数量
					count:1,
					sourceType: ['album'], 
					success(res) {
						// 用户选择的图片文件路径
						const tempFilePaths = res.tempFilePaths
						// 遍历文件路径数组
						tempFilePaths.forEach(filePath =>{
							that.uploadImage(filePath)
						})
					}
				})
			},
			// 解析date数据
			analysisDate(sendDate) {
				let formattedDate = dayjs.utc(sendDate)
				return formattedDate.format('MM-DD HH:mm ');
			},
			// 图片上传
			uploadImage(filePath){
				const url = baseUrl + '/webSocket/upload'
				let that = this
				var token = uni.getStorageSync('token')
				uni.uploadFile({
					url:url,
					filePath: filePath,
					name: 'file',
					header: {
						'Authorization': token
					},
					success(res) {
						that.sendMessage.message = res.data
						that.send()
					},
					fail(err) {
						console.log(err)
					}
				})
			},
			 // 判断消息是否为图片消息
			isImageMessage(message) {
				// 使用正则表达式或其他方式判断消息是否为图片URL
				const urlRegex = /\.(jpeg|jpg|gif|png|ico)$/i;
				return urlRegex.test(message);
			},
			// 点击图片预览
			previewImage(index) {
				const imageUrls = []
				for (var i = 0; i < uni.$store.state.historyMessage.length; i++) {
					if(this.isImageMessage(uni.$store.state.historyMessage[i].message)){
						imageUrls.push(uni.$store.state.historyMessage[i].message)
					}
				}
			    uni.previewImage({
					urls: imageUrls,
					current: imageUrls.indexOf(uni.$store.state.historyMessage[index].message)
			    });
			},
			photo(){
				let that = this
				var token = uni.getStorageSync('token')
				uni.chooseImage({
					count: 1,
					sourceType: ['camera'],
					success: function(res) {
						const tempFilePaths = res.tempFilePaths; // 获取拍摄得到的临时文件路径
				
						// 将照片上传到后端
						uni.uploadFile({
							url: baseUrl +'/webSocket/photoUpload', // 后端接口地址
							filePath: tempFilePaths[0], // 选择第一张照片进行上传
							name: 'file',
							header: {
								'Authorization': token
							},
							success: function(res) {
								// 处理上传成功的回调
								that.sendMessage.message = res.data
								that.send()
							},
							fail: function(err) {
								// 处理上传失败的回调
								console.log(err);
							}
						});
					},
					fail: function(err) {
					// 处理调起拍照功能失败的情况
					console.log(err);
					}
				});
			}
		}
	}
</script>

<style>
	.chat-area{
		height: 90%;
	}
	.myMessage{
		background-color: #18b566;
		max-width: 300px;
		min-height: 20px;
		border-radius: 10px;
		word-wrap: break-word;
		padding: 8px;
		margin-right: 15px;
	}
	.myMessage::before{
		position: absolute;
		content: "\00a0";
		width: 0px;
		height: 0px;
		border-width: 5px 0px 5px 10px;
		border-style: solid;
		border-color: transparent transparent transparent #18b566;
		top: 10px;
		right: 5px;
	}
	.otherMessage{
		background-color: #1799DE;
		max-width: 300px;
		min-height: 20px;
		border-radius: 10px;
		word-wrap: break-word;
		padding: 8px;
		margin-left: 15px;
	}
	.otherMessage:before{
		position: absolute;
		content: "\00a0";
		width: 0px;
		height: 0px;
		border-width: 5px 10px 5px 0;
		border-style: solid;
		border-color: transparent #1799DE transparent transparent;
		top: 10px;
		left: 5px;
	}
	.u-textarea {
		max-height: 40px; /* 设置最大高度为200px，超过这个高度时不再增加高度 */
		overflow-y: auto; /* 当内容溢出时显示垂直滚动条 */
	}

</style>