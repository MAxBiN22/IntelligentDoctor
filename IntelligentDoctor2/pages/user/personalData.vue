<template>
	<view class="mydata">
		<view class="datagroup" @click="changeName">
			<view class="msg"><text>姓名</text></view>
			<view class="name">
				<text v-if="!(personalData.name === null)">{{ personalData.name }}</text>
				<text v-else>空</text>
			</view>
			<image src="@/static/user/arrow.png" mode="aspectFit"></image>
		</view>
		
		<view class="datagroup" @click="showGender = true">
			<view class="msg"><text>性别</text></view>
			<view class="name">
				<text v-if="personalData.gender === 1">男</text>
				<text v-else-if="personalData.gender === 0">女</text>
				<text v-else>空</text>
			</view>
			<image src="@/static/user/arrow.png" mode="aspectFit"></image>
		</view>
		<u-picker :show="showGender" :columns="columns" closeOnClickOverlay="true" @close="showGender = false" @cancel="showGender = false" @confirm="changeSex"></u-picker>

		<!-- <view class="datagroup" @click="showAge = true">
			<view class="msg"><text>年龄</text></view>
			<view class="name">
				<text v-if="personalData.gender === 1">男</text>
				<text v-else-if="personalData.gender === 0">女</text>
				<text v-else>空</text>
			</view>
			<image src="@/static/user/arrow.png" mode="aspectFit"></image>
		</view>
		 -->
			
		<picker @change="changeDate" :value="setDate" mode="date" :start="startDate" :end="endDate">
			<view class="datagroup" >
				<view class="msg"><text>出生日期</text></view>
				<view class="name">
					<text
						v-if="!(personalData.birthdate === undefined || personalData.birthdate === null)">{{ personalData.birthdate }}</text>
					<text v-else>空</text>
				</view>
				<image src="@/static/user/arrow.png" mode="aspectFit"></image>
			</view>
		</picker>

	</view>
</template>

<script>
	import appVue from '@/App.vue'
	import config from '@/config.js'
	import {addRequestInterceptor, addResponseInterceptor} from '@/utils/interceptor.js'
	const baseUrl = config.baseUrl
	export default {
		data() {
			return {
				personalData: {},//从数据库获取的用户信息
				userInfo: {},
				setDate:'',
				columns: [
					['男', '女']
				],
				showGender: false,
				setGender: ''
			}
		},
		created() {
			addRequestInterceptor()
			addResponseInterceptor()
		},
		onLoad() {
			this.userInfo = uni.getStorageSync('userInfo')
			this.getPersonalData()
		},
		methods: {
			changeName(e) {
				var that = this
				uni.showModal({
					title: "输入你的名字",
					content: this.personalData.name === null?"":this.personalData.name ,
					editable: true,
					success(res) {
						if(res.confirm){
							if(!res.content){
								uni.showToast({
									title:'请输入内容',
									icon:'none',
									duration:2000
								})
								return false
							}
							console.log('res.content',res.content)
							that.updateName(res.content)
						}else if(res.cancel){
							
						}
					}
				})
			},
			changeSex(e) {
				if (e.value[0] === '男') {
					this.setGender = 1
				} else if (e.value[0] === '女') {
					this.setGender = 0
				}
				console.log('setGender', this.setGender)
				this.updateGender()
				this.showGender = false
			},
			changeDate(e) {
				this.setDate = e.detail.value;
				this.updateDate()
			},
			getPersonalData() {
				var token = uni.getStorageSync('token')
				var that = this
				uni.request({
					url: baseUrl + '/personalData/getPersonalData',
					method: 'GET',
					data: {
						userid: this.userInfo.id
					},
					header: {
						'Authorization': token
					},
					success(res) {
						console.log('res', res)
						that.personalData = res.data.data
						if(that.personalData.birthdate != null){
							that.personalData.birthdate = that.dateUtils(that.personalData.birthdate)
						}
						console.log('personalData', that.personalData)
					}
				})
			},
			updateGender() {
				var token = uni.getStorageSync('token')
				var that = this
				uni.request({
					url: baseUrl + '/personalData/setGender',
					header:{
						'Authorization': token
					},
					data:{
						gender : this.setGender,
						userid: this.userInfo.id
					},
					method:'PUT',
					success(res) {
						if(res.data.code === 20000){
							uni.showToast({
								title:res.data.message,
								icon:'success',
								duration: 2000
							})
						}else{
							uni.showToast({
								title:res.data.message,
								icon:'fail',
								duration: 2000
							})
						}
						that.getPersonalData()
					}
				})
			},
			updateDate(){
				var token = uni.getStorageSync('token')
				var that = this
				uni.request({
					url: baseUrl + '/personalData/setBirthDate',
					header:{
						'Authorization': token
					},
					data:{
						birthdate : this.setDate,
						userid: this.userInfo.id
					},
					method:'PUT',
					success(res) {
						if(res.data.code === 20000){
							uni.showToast({
								title:res.data.message,
								icon:'success',
								duration: 2000
							})
						}else{
							uni.showToast({
								title:res.data.message,
								icon:'fail',
								duration: 2000
							})
						}
						that.getPersonalData()
					}
				})
			},
			dateUtils(e){
				// 将时间字符串转换为 Date 对象
				const date = new Date(e);
				// 获取年、月、日、时、分、秒
				const year = date.getFullYear();
				const month = ("0" + (date.getMonth() + 1)).slice(-2);
				const day = ("0" + date.getDate()).slice(-2);
				
				// 构建新的时间字符串
				const formattedDate = `${year}-${month}-${day}`;
				
				// console.log(formattedDate); // 输出：2023-11-21 21:21:06
				return formattedDate
			},
			updateName(name){
				var token = uni.getStorageSync('token')
				var that = this
				uni.request({
					url: baseUrl + '/personalData/setName',
					header:{
						'Authorization': token
					},
					data:{
						name : name,
						userid: this.userInfo.id
					},
					method:'PUT',
					success(res) {
						if(res.data.code === 20000){
							uni.showToast({
								title:res.data.message,
								icon:'success',
								duration: 2000
							})
						}else{
							uni.showToast({
								title:res.data.message,
								icon:'fail',
								duration: 2000
							})
						}
						that.getPersonalData()
					}
				})
			}
		}
	}
</script>

<style>
	.mydata {
		margin: 10rpx 0rpx;
		background-color: #fff;
		border-radius: 4rpx;
	}

	.datagroup {
		display: flex;
		align-items: center;
		width: 100%;
		height: 80rpx;
		line-height: 60rpx;
		padding: 0 20rpx;
		box-sizing: border-box;
		border-radius: 10rpx;
		border-bottom: 1rpx solid #eee;
		font-size: 30rpx;
		font-weight: bold;
		color: #444;
	}

	.datagroup image {
		display: inline-block;
		width: 35rpx;
		height: 35rpx;
	}

	.msg {
		width: 20%;
	}

	.name {
		float: right;
		width: 75%;
		text-align: right;
		color: #A5A5A5;
		font-size: 30rpx;
	}
</style>