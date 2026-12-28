<template>
	<view class="page">

		<view :style="dataStyle[0]" @click="handlePageClick">
			<scroll-view class="chatAreaBox" :scroll-y="true" :scroll-top="scrollHeight">
				<u-divider text="聊天区域" textSize="17px"></u-divider>
				<!-- <view class="" style="font-size:35upx;text-align: center;">聊天区域</view> -->
				<view class="chatArea" v-for="(item,index) in text" :key="index">
					<view v-if="item.role === 'user'"
						style="flex-direction: row;display: flex;justify-content: flex-end;">
						<view class="right-user">{{item.content}}</view>
					</view>
					<view v-else style="display: flex;justify-content: flex-start;">
						<view class="left-user">{{item.content}}</view>
					</view>
				</view>
			</scroll-view>

		</view>
		<view v-show="!isRecording" style="height:5vh;">
			<u-scroll-list :indicator="indicator">
				<view v-for="(item,index) in illList" :key="index">
					<view style="margin-left: 10px;">
						<u-button :disabled="disabled" shape="circle" size="small" :text="item" @click="quickMessage(item)"></u-button>
					</view>
				</view>
			</u-scroll-list>
		</view>
		<view v-show="isRecording" style="height: 5vh;margin-left: 20px;padding-top: 1vh;">
			<view v-if="resultStr">{{resultStr}}</view>
			<view v-else style="color: #909399;">倾听中...</view>
		</view>
		<!-- 主模块 -->
		<view class="voiceInput" v-if="mainModule">
			<view class="leftBox">
				<!-- <uni-icons type="bars" size="30" @click="showLeftBox"></uni-icons> -->
				<view @click="showLeftBox">快捷</view>
			</view>

			<!-- 按钮 -->
<!-- 			<view class="middleBox">
				<u-button type="primary " :disabled="disabled" @tap="record">{{isRecording?"结束识别":"语音识别"}}</u-button>
			</view> -->
			
			<!-- AE动画 -->
			<view class="middleBox">
				
				<view id="container" v-if="isRecording" @click="record">
					<view id="one"></view>
					<view id="two"></view>
					<view id="three"></view>
					<view id="four"></view>
					<view id="five"></view>
				</view>
				<view class="box" v-else @click="record">
					<view class="circle" :class="{ 'fadeInScaleUp-animation': triggerAnimation, 'clickAnimation': clickAnimation  }">
						<view class="box-circle" style="--d: 0s;background-color: rgba(109, 205, 243, 0.3);"></view>
						<view class="box-circle" style="--d: 0.5s;background-color: rgba(9, 125, 241, 0.3);"></view>
						<view class="box-circle" style="--d: 1s;background-color: rgba(181, 88, 194, 0.3);"></view>
					</view>
					<view class="a" :class="{ 'fadeInScaleUp-animation': triggerAnimation }"></view>
				</view>
				<!-- <u-button type="primary " :disabled="disabled" @tap="record" v-else>{{isRecording?"结束识别":"语音识别"}}</u-button> -->
			</view>
			
			
			
			<!-- CSS动画 -->
			<!-- <view class="middleBox">
				
				<view id="container" v-if="isRecording" @click="record">
					<view id="one"></view>
					<view id="two"></view>
					<view id="three"></view>
					<view id="four"></view>
					<view id="five"></view>
				</view>
				<u-button type="primary " :disabled="disabled" @tap="record" v-else>{{isRecording?"结束识别":"语音识别"}}</u-button>
			</view> -->



			<view class="rightBox">
				<!-- <uni-icons type="chat" size="30" @click="showkeyboardInput"></uni-icons> -->
				<view @click="showkeyboardInput">键盘</view>
			</view>

		</view>

		<!-- 弹出层模块 -->
		<u-popup overlayOpacity="0.2" :show="show" :round="50" mode="bottom" @close="close" @open="open"
			:closeOnClickOverlay="true" :overlayOpacity="0">
			<view class="popups">
				<!-- <view class="closeButton">
					<uni-icons type="closeempty" size="25" @click="close"></uni-icons>
				</view> -->
				<view class="listBox">
					<view class="textlist" v-for="(item,index) in list" :key="index" hover-class="hover-view"
						hover-stay-time="130" @click="getText(item.sentence)">
						{{item.sentence}}
					</view>
				</view>
			</view>
		</u-popup>



		<!-- 键盘输入模块 -->
		<view class="bottom-textarea" :style="{bottom: inputBottom+'px'}" v-if="keyboardInput">
			<!-- keyboardInput -->
			<view class="textarea-container">
				<textarea v-model="recordInput" :maxlength="40" :auto-height="true" :show-confirm-bar="false"
					:cursor-spacing="0" :fixed="true" :adjust-position="false" :auto-focus="true" @focus="focusTextarea"
					@blur="blurTextarea"></textarea>
			</view>
			<!-- <uni-icons type="paperplane" size="37" class="primary-btn" @click="handleClick"></uni-icons> -->
			<view @click="handleClick">发送</view>
		</view>



	</view>

</template>

<script>
	import {
		Base64
	} from "js-base64";
	import {
		XMLParser
	} from "fast-xml-parser";
	import appVue from '@/App.vue'
	import config from '@/config'
	const wsBaseUrl = config.wsBaseUrl
	const manageRecord = uni.getRecorderManager()


	export default {
		data() {
			return {
				// #ddffff
				dataStyle: ["height: 83vh",
					"height: 12vh;"
				],
				isRecording: false,
				recordDataList: [],




				socketTask: null,
				isRunning: false,
				handlerInterval: null,
				resultStr: '',
				resultTemp: '',
				isBigModelRunning: false,
				text: [],
				disabled: false,
				isShowTable: false,
				scrollHeight: 10000000,
				isBottom: true,
				// scrollTop:'',
				show: false,
				recordInput: "",
				itemAverageHeight: 1000,
				scrollTop: 1000,
				inputBottom: 0,
				keyboardInput: false,
				mainModule: true,
				identifyContent: false,
				list: [{
						id: 1,
						sentence: "我感冒了"
					},
					{
						id: 2,
						sentence: "我发烧了"
					},
					{
						id: 3,
						sentence: "我喉咙痛"
					},
					{
						id: 4,
						sentence: "我喉咙痛"
					},
					{
						id: 5,
						sentence: "我喉咙痛"
					}
				],
				illList:["我发烧了怎么办","头疼有什么解决办法","感冒了要注意什么","喉咙痛是什么引起的"],
				indicator:false,
				canClick: true,
				
				//css动画控制
				animation:false,
				triggerAnimation: false, 
				clickAnimation: false,
				animationTriggered: false,
				animationTriggered2: false,
			}
		},
		onLoad() {
			// this.getList();
			// uni.onKeyboardHeightChange((res) => {
			// 	// 获取视窗的高度
			// 	const viewportHeight = uni.getWindowInfo().screenHeight;
			// 	console.log(res.height); // res.height 即为键盘高度
			// 	if (res.height === 0) {
			// 		this.dataStyle[0] = "height: 88vh;"
			// 		// console.log("height: 88vh")
			// 	} else {
			// 		this.dataStyle[0] = "height: " + ((0.88 * viewportHeight) - res.height) + "px"
			// 		// console.log('this.dataStyle[0]:  ',this.dataStyle[0])
			// 		this.goBottom()
			// 	}
			// })
			// console.log('getWindowInfo: ',uni.getWindowInfo().screenHeight)
			// 为解决uniapp部署为微信小程序后多个socketTask冲突的奇怪bug：使用一个socket连接时断开另外一个连接
			uni.setStorageSync('isDialogue',true)
			appVue.methods.close()
		},
		onUnload() {
			const id = uni.getStorageSync('userInfo').id
			const url = wsBaseUrl + '/webSocket/' + id
			appVue.methods.connect(url)
		},
		watch: {
			scrollTop: function(val, oldVal) {
				// console.log('val: ',val)
				// console.log('oldVal: ',oldVal)
				// console.log('Math.abs(val,oldVal): ',Math.abs(val - oldVal))
				if (this.isBottom && Math.abs(val - oldVal) > 3 && Math.abs(val - oldVal) < 50 && val < oldVal) {
					// console.log('this.isBottom = false')
					this.isBottom = false
				}
			}
		},
		mounted() {
			this.circleAnimation(); // 调用 circleAnimation 方法
		},
		methods: {
			record() {
				uni.showToast({ title: '公开版本未配置语音服务，请通过后端接入', icon: 'none' })
			},
			startRecord() {
				this.record()
			},
			endRecord() {
				if (this.isRecording) {
					console.log('录音结束')
					manageRecord.stop()
				}
			},
			connect() {
				uni.onSocketOpen((res) => {
					console.log("socket open: ", res);
					this.isRunning = true;
					setTimeout(() => {
						this.sendAudioData();
					}, 500);
				})
				uni.onSocketMessage((res) => {
					console.log("返回信息: ", res)
					this.onMessage(res.data);
				})
				uni.onSocketError((err) => {
					this.socketTask = null;
					console.log("socket err: ", err);
					this.isRunning = false;
				})
				uni.onSocketClose(() => {

					this.socketTask = null;
					console.log("socket close");
					this.isRunning = false;
					if (this.resultStr === '') {
						uni.showToast({
							duration: 1000,
							icon: 'error',
							title: '识别内容为空！'
						})
						return false
					}
					this.text.push({
						"role": "user",
						"content": this.resultStr
					})
					this.connectBigModel()
				})
				const socketUrl = this.getWebSocketUrl()

				this.socketTask = uni.connectSocket({
					url: socketUrl,
					method: 'GET',
					// 如果希望返回一个 socketTask 对象，需要至少传入 success / fail / complete 参数中的一个
					success(res) {
						console.log('success: ', res)

					},
					fail(err) {
						console.log('fail: ', err)
					}
				})

			},
			connectBigModel() {

				uni.onSocketOpen((res) => {


					console.log('text:', JSON.stringify(this.text))
					this.resultStr = ''
					this.goBottom()

					this.disabled = true
					console.log("socket open: ", res);
					this.isBigModelRunning = true;
					this.sendContent();
				})
				uni.onSocketMessage((res) => {
					console.log("返回信息: ", res)
					this.onBigModelMessage(res.data);
				})
				uni.onSocketError((err) => {
					this.socketTask = null;
					console.log("socket err: ", err);
					this.isBigModelRunning = false;
				})
				uni.onSocketClose(() => {
					this.disabled = false
					this.socketTask = null;
					console.log("socket close");
					this.isBigModelRunning = false;
					this.goBottom()
				})
				const socketUrl = this.getWebSocketSparkUrl()

				this.socketTask = uni.connectSocket({
					url: socketUrl,
					method: 'GET',
					// 如果希望返回一个 socketTask 对象，需要至少传入 success / fail / complete 参数中的一个
					success(res) {
						console.log('success: ', res)

					},
					fail(err) {
						console.log('fail: ', err)
					}
				})
			},
			getWebSocketUrl() {
				throw new Error('请先实现经过鉴权的后端语音代理')
			},
			getWebSocketSparkUrl() {
				throw new Error('请先实现经过鉴权的后端 AI 代理')
			},
			sendAudioData() {
				const params = {
					common: {
						app_id: null // supplied by the backend integration,
					},
					business: {
						language: 'zh_cn',
						domain: 'iat',
						accent: 'mandarin',
						vad_eos: 6000,
						dwa: 'wpgs',
						// wbest: 5
					},
					data: {
						status: 0,
						format: 'audio/L16;rate=16000',
						encoding: 'raw',
						audio: ''
					}
				}
				console.log("发送ws数据：", JSON.stringify(params));
				this.socketTask.send({
					data: JSON.stringify(params)
				});
				this.handlerInterval = setInterval(() => {
					if (!this.socketTask) {
						this.clearHandlerInterval()
						return false
					}
					// console.log('recordDataList.length: ',this.recordDataList.length)
					// 最后一帧
					if (this.recordDataList.length === 0) {
						if (this.isRunning) {
							return false
						}
						const params = {
							data: {
								status: 2
							}
						}
						console.log("ws数据发送最后一帧: ", JSON.stringify(params));
						this.socketTask.send({
							data: JSON.stringify(params)
						});
						this.recordDataList = [];
						this.clearHandlerInterval();
						return false
					}
					// 中间帧
					const audioData = this.recordDataList.splice(0, 1);
					if (audioData && audioData[0]) {
						const params = {
							data: {
								status: 1,
								format: 'audio/L16;rate=16000',
								encoding: 'raw',
								audio: uni.arrayBufferToBase64(audioData[0])
							},
						}
						// console.log('发送数据: ',params)
						this.socketTask.send({
							data: JSON.stringify(params)
						});
					}
				}, 40)
			},
			sendContent() {
				const params = {
					header: {
						app_id: null // supplied by the backend integration
					},
					parameter: {
						chat: {
							domain: '4.0Ultra',
						}
					},
					payload: {
						message: {
							text: this.text
						}
					}
				}
				this.socketTask.send({
					data: JSON.stringify(params)
				})
				console.log('发送信息：', JSON.stringify(params))
			},
			clearHandlerInterval() {
				if (this.handlerInterval) {
					clearInterval(this.handlerInterval);
					this.handlerInterval = null;
				}
			},
			onMessage(resultData) {
				const jsonData = JSON.parse(resultData);
				console.log("收到消息：", jsonData);
				if (jsonData.data && jsonData.data.result) {
					let data = jsonData.data.result;
					let str = "";
					let ws = data.ws;
					for (let i = 0; i < ws.length; i++) {
						str = str + ws[i].cw[0].w;
					}
					if (jsonData.data.result.pgs === 'rpl') {
						this.resultStr = this.resultTemp + str
						console.log('resultTemp: ', this.resultTemp)
						return false
					}
					this.resultTemp = JSON.parse(JSON.stringify(this.resultStr))
					this.resultStr += str
					console.log('str: ', str)
					console.log('resultTemp: ', this.resultTemp)
				}
				if (jsonData.code === 0 && jsonData.data.status === 2) {
					this.disconnect();
				}
				if (jsonData.code !== 0) {
					this.disconnect();
				}
			},
			onBigModelMessage(resultData) {
				const jsonData = JSON.parse(resultData);
				console.log("收到消息：", jsonData);
				let dataArray = jsonData.payload.choices.text;
				let str = ''
				for (let i = 0; i < dataArray.length; i++) {
					str += dataArray[i].content
				}
				console.log('res:', str)
				if (jsonData.header.status === 0) {
					this.text.push({
						"role": "assistant",
						"content": ""
					})
				}
				let index = this.text.length - 1
				this.text[index].content += str
				if (jsonData.header.status === 2) {
					this.disconnect()
				}

				this.goBottom()
			},
			disconnect() {
				uni.closeSocket()
				this.socketTask = null;
				if (this.isRecording) {
					this.endRecord()
				}
			},
			// showTable(){
			// 	this.isShowTable = !this.isShowTable
			// 	if(this.isShowTable){
			// 		this.dataStyle[0] = "height: 75vh"
			// 		this.dataStyle[1] = "height: 30vh;"
			// 		if(this.isBottom){
			// 			this.goBottom()
			// 		}
			// 	}else{
			// 		this.dataStyle[0] = "height: 85vh"
			// 		this.dataStyle[1] = "height: 20vh;"
			// 		if(this.isBottom){
			// 			this.goBottom()
			// 		}
			// 	}
			// },
			open() {
				// console.log('open');
			},
			close() {
				this.show = false
				this.circleAnimation()
				// console.log('close');
			},
			getText(sentence) {
				if (this.canClick) {
					this.text.push({
						"role": "user",
						"content": sentence
					});
					this.show = false
					this.goBottom()
					this.connectBigModel()
					// console.log('text:',sentence)
					// this.canClick = false;
					// setTimeout(() => {
					// 	this.canClick = true;
					// }, 5000); //设置每5秒才能点击一次
				}
			},
			handleClick() {
				// console.log("handleClick函数触发")
				if (this.recordInput) { //如果recordInput非空再添加
					this.text.push({
						role: 'user',
						content: this.recordInput
					});
					// console.log('textarea值: ' + this.recordInput);
					this.recordInput = ""; //清空textarea
				}
				this.connectBigModel()
			},
			showLeftBox() {
				if (this.isRecording) {
					uni.showToast({
						icon: 'none',
						duration: 500,
						title: '正在语音识别中'
					})
					return false
				}
				if (this.disabled) {
					uni.showToast({
						icon: 'none',
						duration: 500,
						title: 'ai正在回答中...'
					})
					return false
				}
				this.show = true
			},
			showkeyboardInput() {
				if (this.isRecording) {
					uni.showToast({
						icon: 'none',
						duration: 500,
						title: '正在语音识别中'
					})
					return false
				}
				if (this.disabled) {
					uni.showToast({
						icon: 'none',
						duration: 500,
						title: 'ai正在回答中...'
					})
					return false
				}
				this.mainModule = false
				this.keyboardInput = !this.keyboardInput
			},
			goBottom() {
				this.scrollHeight += 1000
			},
			setIsBottom() {
				console.log('@scrolltolower事件触发')
				this.isBottom = true
			},
			getScroll(e) {
				// console.log('e: ',e)
				this.scrollTop = e.detail.scrollTop
			},


			// getList() {
			// 	uni.showNavigationBarLoading();
			// 	//   获取记录信息
			// 	this.$api
			// 	.getRecords()
			// 	.then((res) => {
			// 		this.records = res.reverse().map((item) => ({
			// 		...item,
			// 		content: item.content.replace(/\n/g, "<br/>"),
			// 	}));
			// 	if(this.records.length > 0)
			// 		this.scrollTop = this.itemAverageHeight * this.records.length;
			// 	})
			// 	.finally(() => {
			// 		uni.hideNavigationBarLoading();
			// 	});
			// },

			focusTextarea(e) {
				this.inputBottom = e.detail.height;
				this.scrollTop += 1; //滚到底部
				// 获取视窗的高度
				const viewportHeight = uni.getWindowInfo().screenHeight;

				this.dataStyle[0] = "height: " + ((0.81 * viewportHeight) - e.detail.height) + "px"
				console.log('this.dataStyle[0]: ', this.dataStyle[0])
				this.goBottom()
			},
			handlePageClick() {

			},
			blurTextarea(e) {
				this.inputBottom = 0;
				this.scrollTop += 1; //滚到底部
				this.mainModule = true
				this.keyboardInput = false
				this.dataStyle[0] = "height:83vh"
				this.circleAnimation()
			},
			quickMessage(item){
				if(item){
					this.text.push({
						role: 'user',
						content: item
					});
					this.connectBigModel()
				}
			},
			circleAnimation(){
				if (!this.animationTriggered) {
					this.triggerAnimation = true;
					this.animationTriggered = true; 
					setTimeout(() => {
						this.triggerAnimation = false; 
						this.animationTriggered = false; 
					}, 1000); 
				}
			},
			circleAnimation2(){
				if (!this.animationTriggered2) {
					this.clickAnimation = true;
					this.animationTriggered2 = true; 
					setTimeout(() => {
						this.clickAnimation = false; 
						this.animationTriggered2 = false; 
					}, 1000); 
				}
			}

		}

	}
</script>

<style>
	.page {
		background-image: linear-gradient(to bottom right, #e0e4fd 25%, #e0f0ff 60%);
	}

	.chatAreaBox {
		height: 100%;
		font-size: 17px;
	}

	.chatArea {
		display: flex;
		flex-direction: column;
	}

	.right-user {
		padding: 13px;
		margin: 10px;
		/* border: 2px solid #fab6b6; */
		background-color: #d3defd;

		border-top-left-radius: 30upx;
		border-top-right-radius: 30upx;
		border-bottom-left-radius: 30upx;
		border-bottom-right-radius: 8upx;
		max-width: 70%;
	}

	.left-user {
		padding: 13px;
		margin: 10px;
		/* border: 2px solid #ffffff; */
		background-color: #f8f8f8;
		border-top-left-radius: 30upx;
		border-top-right-radius: 30upx;
		border-bottom-left-radius: 8upx;
		border-bottom-right-radius: 30upx;
		max-width: 70%;
	}

	.voiceInput {
		/* border: 1upx solid #ff0000; */
		height: 12vh;
		display: flex;
		flex-direction: row;
		padding: 0upx 20upx 0 20upx;
		align-items: space-between;
		background-color: transparent;
	}

	.leftBox {
		/* border: 1upx solid #ff0000; */
		width: 22%;
		display: flex;
		justify-content: center;
		align-items: center;
	}

	.middleBox {
		/* border: 1upx solid #ff0000; */
		width: 56%;
		display: flex;
		justify-content: center;
		align-items: center;
	}
		
		
	.videoBox{
		width: 160upx;
		height: 120upx;
	}
	
	video{
		width:100%;
		height: 100%;
	}
	

	u-button {
		margin-right: 10upx;
	}

	.rightBox {
		/* border: 1upx solid #ff0000; */
		width: 22%;
		display: flex;
		justify-content: center;
		align-items: center;
	}

	.bottom-textarea {
		height: 9vh;
		position: fixed;
		/* bottom: 0upx; */
		left: 0upx;
		right: 0upx;
		background-color: #f2f2f2;
		padding: 15upx 20upx;
		display: flex;
		align-items: center;
		/* border-top-left-radius: 40upx; */
		/* border-top-right-radius: 40upx; */
	}

	.textarea-container {
		margin-left: 10upx;
		flex: 1;
		min-height: 80upx;
		background: rgba(255, 255, 255, 1);
		border-radius: 10upx;
		box-sizing: border-box;
		padding: 20upx 16upx;
		padding-bottom: 10upx;
	}

	textarea {
		max-height: 250upx;
		font-size: 36upx;
		color: rgba(8, 8, 8, 1);
		width: auto;
		/* margin-bottom: 10upx; */
	}

	.primary-btn {
		margin-left: 15upx;
	}

	.popups {
		border-top-left-radius: 50upx;
		border-top-right-radius: 50upx;
		height: 300upx;
		/* border: 1upx solid #ff0000; */
		/* padding: 10upx 10upx; */
	}

	.closeButton {
		margin-top: 10upx;
		margin-left: 10upx;
	}

	.listBox {
		height: 90%;
		display: flex;
		flex-direction: row;
		flex-wrap: wrap;
		align-content: flex-start;
		justify-content: flex-start;
		padding: 18upx;
	}

	.textlist {
		/* background-color: #f2f2f2; */
		/* border: 1upx solid #ff0000; */
		display: flex;
		min-width: 300upx;
		height: 70upx;
		line-height: 1.5;
		font-size: 30upx;
		letter-spacing: 4upx;
		justify-content: center;
		align-items: center;
		margin: 10upx 20upx;
		border-radius: 40upx;
	}

	.hover-view {
		background-color: #e8e8e8;
	}

	
	/* css动画 */
	@keyframes yuying{
		0%{
			height: 0%;
		}
		20%{
			height: 50%;
		}
		50%{
			height: 100%;
		}
		80%{
			height: 50%;
		}
		100%{
			height: 0%;
		}
	}	

	#container{
		width: 200upx;
		height: 50upx;
		display: flex;
		justify-content: center;
		align-items: center;
	}
	#container #one{
		animation:yuying 0.9s infinite 0.1s;
	}
	#container #two{
		animation:yuying 0.9s infinite 0.2s;
	}
	#container #three{
		animation:yuying 0.9s infinite 0.3s;
	}
	#container #four{
		animation:yuying 0.9s infinite 0.4s;

	}
	#container #five{
		animation:yuying 0.9s infinite 0.5s;
	}
	
	#one,#two,#three,#four,#five{
		width:6px;
		height: 100%;
		margin-left: 10px;
		border-radius: 50px;
		background-color: #999;
		vertical-align: middle;
		display: inline-block;
	}




	.box{
	        width: 100%;
	        height: 100%;
	        display: flex;
	        justify-content: center;
	        align-items: center;
	        
	    }
	    
	.circle{
		display: flex;
		justify-content: center;
		align-items: center;
		position: absolute;
		
		
		width: 120upx;
		height: 120upx;
		border-radius: 50%;
		background: linear-gradient(90deg,#03a9f4,#f441a5,#03a9f4);
		background-size: 300%; 
		animation: animate 5s linear infinite;

	}

	.a{
		
		position: absolute;
		width: 122upx;
		height: 122upx;
		border-radius: 50%;
		background: linear-gradient(90deg,#03a9f4,#f441a5,#ffeb3b,#03a9f4);
		z-index: -1;
		animation: rotate 3s linear infinite; 
	}

	.circle::after{
		content: "";
		position: absolute;
		width: 120upx;
		height: 120upx;
		border-radius: 50%;
		background: linear-gradient(90deg,#03a9f4,#f441a5,#03a9f4);
		background-size: 200%;
		filter: blur(25px);
		/* animation: animate 8s linear infinite; */

	}
	
	.box-circle {
		background-color: var(--color);
		opacity: 0.9;
		border-radius: 50%;
		position: absolute;
		width: 120upx;
		height: 120upx;
		animation: rotate1 7s linear infinite;
		animation-delay: var(--d);
	}

	@keyframes animate {
		0%{
			background-position: 0%;
		}
		100%{
			background-position: 300%;
		}
	}

	@keyframes rotate {
		0%{
			transform: rotate(0deg);
		}
		100%{
			transform: rotate(360deg);
		}
	}
	
	@keyframes rotate1 {
		100% {
			transform:  rotate3d(0.5, 0.5, 0.5, -720deg);
		}
	}
	
	@keyframes fadeInScaleUp {
		0% {
			opacity: 0;
			transform: scale(0.6);
		}
		100% {
			opacity: 1;
			transform: scale(1);
		}
	}
	
	@keyframes clickAnimation {
		0% {
			opacity: 1;
			transform: scale(1);
			
		}
		100% {
			opacity: 0;
			transform: scale(0.6);
		}
	}
	
	.fadeInScaleUp-animation {
		animation: fadeInScaleUp 0.7s ease forwards;
	}
	
	.clickAnimation {
	  animation: clickAnimation 0.5s ease;
	}


</style>