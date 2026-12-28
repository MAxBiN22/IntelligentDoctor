<template>
	<view style="height: 100vh;background-color: #d9dadd;">
		
		<view style="background-color: #82848a;" v-if="sessionRecording != ''">
			<view v-for="(item,index) in sessionRecording" :key="index">
				<!-- 我是发送者 -->
				<view style="background-color: #f4f4f5;padding: 10px;border-bottom: solid 1px #d9dadd;" @click="toChat(item.toId,item.toName,item.toAvatar)" v-if="item.fromId === userInfo.id">
					<view style="display: flex;flex-direction: row;">
						<view style="width: 70px;height: 70px;display: flex;">
							<view style="display: flex;justify-content: center;">
								<u-image width="70px" height="70px" radius="10px" :src="item.toAvatar" ></u-image>
							</view>
							<view style="margin-left: -15px;">
								<u-badge :value="unReadMsg[item.toId]" bg-color="red" absolute="true" :show="unReadMsg[item.toId] != 0"></u-badge>
							</view>
						</view>
						<view style="display: flex;flex-direction: column;margin-left: 10px;">
							<view style="display: flex;flex-direction: row;">
								<view style="font-size: 16px;">
									{{item.toName}}
								</view>
								<!-- 在线状态 -->
								<view style="margin-left: 20px;">
									<view  v-if="isOnline(item.toId)" style="font-size: 12px;">
										<image src="../../static/image/icon/online.png" style="width: 10px;height: 10px;margin-right: 5px; "></image>
										在线
									</view>
									<view  v-else style="font-size: 12px;">
										<image src="../../static/image/icon/unOnline.png" style="width: 10px;height: 10px;margin-right: 5px;"></image>
										离线
									</view>
								</view>
								<!-- <view style="margin-left: 10px;display: flex;" >
									<view>未读消息：</view>
									<view v-if="unReadMsg[item.toId] != 0">{{unReadMsg[item.toId]}}</view>
								</view> -->
								
							</view>
							<view style="display: flex;flex-direction: row;margin-top: auto;font-size: 14px;">
								<view style="margin-right: 30px;width: 100px;" v-if="isImageMessage(item.message)">
									[图片]
								</view>
								<view style="margin-right: 30px;white-space: nowrap;overflow: hidden;text-overflow: ellipsis;width: 100px;" v-else>
									{{item.message}}
								</view>
								<view style="justify-content: flex-end;margin-left: auto;overflow: hidden;text-overflow: ellipsis;width: 100px;">
									{{date(item.sendDate)}}
								</view>
							</view>
						</view>
					</view>
				</view>
				<!-- 我是接收者 -->
				<view style="background-color: #f4f4f5;padding: 10px;border-bottom: solid 1px #d9dadd;" @click="toChat(item.fromId,item.fromName,item.fromAvatar)" v-else>
					<view style="display: flex;flex-direction: row;">
						<view style="width: 70px;height: 70px;display: flex;">
							<view style="display: flex;justify-content: center;">
								<u-image width="70px" height="70px" radius="10px" :src="item.fromAvatar" ></u-image>
							</view>
							<view style="margin-left: -15px;">
								<u-badge :value="unReadMsg[item.fromId]" bg-color="red" absolute="true" :show="unReadMsg[item.fromId] != 0"></u-badge>
							</view>
							
						</view>
						<view style="display: flex;flex-direction: column;margin-left: 10px;">
							<view style="display: flex;flex-direction: row;">
								
								<view style="font-size: 16px;">
									{{item.fromName}}
								</view>
								<!-- 在线状态 -->
								<view style="margin-left: 20px;">
									<view  v-if="isOnline(item.fromId)" style="font-size: 12px;">
										<image src="../../static/image/icon/online.png" style="width: 10px;height: 10px;margin-right: 5px;"></image>
										在线
									</view>
									<view  v-else style="font-size: 12px;">
										<image src="../../static/image/icon/unOnline.png" style="width: 10px;height: 10px;margin-right: 5px;"></image>
										离线
									</view>
								</view>
								<!-- <view style="margin-left: 10px;display: flex;" >
									<view>未读消息：</view>
									<view v-if="unReadMsg[item.fromId] != 0">{{unReadMsg[item.fromId]}}</view>
								</view> -->
								
							</view>
							<view style="display: flex;flex-direction: row;margin-top: auto;font-size: 14px;color: #606266;">
								<view style="margin-right: 30px;width: 100px;" v-if="isImageMessage(item.message)">
									[图片]
								</view>
								<view style="margin-right: 30px;white-space: nowrap;overflow: hidden;text-overflow: ellipsis;width: 100px;" v-else>
									{{item.message}}
								</view>
								<view style="justify-content: flex-end;margin-left: auto;overflow: hidden;text-overflow: ellipsis;width: 100px;">
									{{date(item.sendDate)}}
								</view>
							</view>
						</view>
						
					</view>
					
				</view>
			</view>
		</view>
		<view style="position: absolute;left: 0%;top: 0%;right: 0%;bottom: 20%;margin: auto;height: 50px;font-size: 20px;text-align: center;" v-else>
			无聊天对话
		</view>
	</view>
</template>

<script>
	import config from '@/config'
	const baseUrl = config.baseUrl
	import {mapState,mapGetters,mapMutations} from 'vuex'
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
				userInfo:{}
			}
		},
		computed: {
			...mapState(['onlineMembers','sessionRecording','unReadMsg'])
			
		},
		onLoad() {
			this.userInfo = uni.getStorageSync('userInfo')
			if(uni.$store.state.sessionRecording === '' && this.userInfo){
				appVue.methods.getSessionRecording()
			}
		},
		onShow() {
			console.log(this.sessionRecording)
			this.userInfo = uni.getStorageSync('userInfo')
		},
		methods: {
			// ...mapMutations(['setUnReadMsg']),
			toChat(connectId,connectName,connectAvatar){
				uni.setStorageSync('connectId',connectId)
				uni.setStorageSync('connectName',connectName)
				uni.setStorageSync('connectAvatar',connectAvatar)
				uni.navigateTo({
					url:'/pages/message/chat'
				})
			},
			isOnline(Id){
				const set = new Set(uni.$store.state.onlineMembers)
				return set.has(Id)
			},
			 // 判断消息是否为图片消息
			isImageMessage(message) {
				// 使用正则表达式或其他方式判断消息是否为图片URL
				const urlRegex = /\.(jpeg|jpg|gif|png|ico)$/i;
				return urlRegex.test(message);
			},
			date(sendDate){
				// console.log(sendDate)
				let formattedDate = dayjs.utc(sendDate)
				// console.log(formattedDate.format('MM-DD HH:mm '))
				return formattedDate.format('MM-DD HH:mm ');
			}
		}
	}
</script>

<style>
	.box{
		width: 100px; 
		height: 100px;
		background-color: #909193;
		border-radius: 15px;
	}
</style>