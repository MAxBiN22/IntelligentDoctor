<template >
	<view style="background-color: #f3f4f6;">
		<view style="padding: 10px 20px 20px 20px;">
			<view style="background-color: #FFEEEE;padding: 0px 0px 20px 0px;border-radius: 8px;border: 1px solid red;">
				<view style="height: 15px;display: flex;font-size: 12px;flex-direction: row;justify-content:flex-end;">
					<view style="display: flex;background-color: #FFAAAA;color:red; padding: 3px 6px 3px 10px;border-radius: 0px 8px 0px 13px;height: 15px;line-height: 15px;">
						当前账号
					</view>
				</view>
				<view style="display: flex;padding-top: 10px;padding-left: 20px;">
					<u-avatar size="60px" :src="userInfo.avatar"></u-avatar>
					<view style="padding-left: 20px;font-weight: bold;font-size: large;" v-text="userInfo.username"></view>
					<u-tag text="超级管理员" size="mini" plain shape="circle" v-if="userInfo.role === 1"></u-tag>
					<u-tag text="校医" size="mini" plain shape="circle" v-if="userInfo.role === 2"></u-tag>
					<u-tag text="普通用户" size="mini" plain shape="circle" v-if="userInfo.role === 3"></u-tag>
					<view style="width: 100px;display: flex;align-items: center;margin-left: 10%;font-weight: bold;">
						<u-button shape="circle" @click="logout" text="退出"></u-button>
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	var that = this;
	export default {
		data() {
			return {
				userInfo:{}
			}
		},
		mounted() {
			this.getUserInfo()
			console.log('userinfo',this.userInfo)
		},
		methods: {
			getUserInfo(){
				this.userInfo = uni.getStorageSync('userInfo')
			},
			logout(){
				uni.clearStorage()
				uni.closeSocket()
				uni.reLaunch({
					url:'/pages/menu/index'
				})
			}
		}
	}
</script>

<style>
</style>