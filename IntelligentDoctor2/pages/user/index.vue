<template>
	<view >
		<view style="display: flex;padding-top: 25px;padding-bottom: 25px;background-color: #c7dcef;width: 100%;height: 100px;">
			<view style="width: 60px;height: 60px;padding-left: 20px ;">
				<u-avatar size="60px" :src="userInfo.avatar"></u-avatar>
			</view>
			<view style="flex: 1;padding-left: 20px;height: 65px;line-height: 65px;color: white;font-weight: bold;font-size: large;" v-text="userInfo.username" v-if="userInfo"></view>
			<view v-else style="padding-left: 30px;height: 65px;line-height: 65px;">
				<view @click="loginHandle" style="color: white;">登录/注册</view>
			</view>
			<view style="height: 20px; " v-show="userInfo">
				<button  style="background-color: #acc4d3 ;opacity: 0.8;font-size: 11px;border-radius: 20px 0px 0px 20px;display: flex;line-height: 20px;" @click="gotoManagement()">
					<u-icon color="white" name="setting" size="24"></u-icon>
					<text style="color: white;margin-left: 5px;" >账户管理</text>
				</button>
			</view>
		</view>
<!-- 		<view>
			<button	@click="loginHandle">微信登陆</button>
		</view> -->
		<view>
			<u-popup :show="avatarDialog"  mode="center" :round="10"  @open="open">
				<view style="height: 350px;width:300px;">
					<view style="text-align: center;font-size: larger;font-weight: bold;padding-top: 25px;" >
						设置头像和名称
					</view>
					<view style="display: flex; padding-top: 25px;padding-left: 35px;height: 50px;line-height: 50px;margin-top: 20px;">
						<view >
							设置头像
						</view>
						<view style="padding-left: 30px;">
							<button open-type="chooseAvatar" @chooseavatar="onChooseAvatar" style="width: 60px;height: 60px;padding: 0 ;margin: 0;">
								<u-avatar :src="avatarUrl" shape="square" size="60px"></u-avatar>
							</button>
						</view>
					</view>
					<view style="display: flex; padding-top: 25px;padding-left: 35px;height: 50px;line-height: 50px;margin-top: 20px;">
						<view >
							设置昵称
						</view>
						<view style="">
							<input style="padding-left:25px;line-height: 50px;height: 50px;" type="nickname" @blur="blurname" v-model="username" placeholder="请输入名称" />
						</view>
					</view>
					<view style="position: absolute;transform: translate(-50%, -50%);left:50%;margin-top: 40px;width: 30%;justify-content: center;">
						<u-button  @click="submit" size="large" type="success" plain="true" text="设置"></u-button>
					</view>
				</view>
			</u-popup>
		</view>
		
		<view  class="group">
			<view  style="background-color: #ffffff;border-radius: 33upx;">
				
				<u-cell-group>
					<u-cell  icon="account" iconStyle="font-size:22px;color:black" rightIconStyle="font-size:28px;" size="large" title="我的资料" isLink @click="toPersonalData"></u-cell>
				</u-cell-group>
				<u-cell-group  >
					<u-cell  icon="question" iconStyle="font-size:22px;color:black" rightIconStyle="font-size:28px;" size="large" title="关于我们" isLink @click="toAboutUs"></u-cell>
				</u-cell-group>
				<!-- <u-cell-group  >
					<u-cell  icon="kefu-ermai" iconStyle="font-size:22px;color:black" rightIconStyle="font-size:28px;" size="large" title="联系客服" isLink></u-cell>
				</u-cell-group> -->
				<u-cell-group v-if="userInfo.role === 2 || userInfo.role === 1" >
					<u-cell  icon="setting" iconStyle="font-size:22px;color:black" rightIconStyle="font-size:28px;" size="large" title="药房操作" isLink @click="toPharmacyControl"></u-cell>
				</u-cell-group>
				<u-cell-group v-if="userInfo.role === 2 || userInfo.role === 1" >
					<u-cell  icon="setting" iconStyle="font-size:22px;color:black" rightIconStyle="font-size:28px;" size="large" title="预约表操作" isLink @click="toReservationControl"></u-cell>
				</u-cell-group>
				<!-- 只有管理端能使用 -->
				<u-cell-group v-if=" userInfo.role === 1" >
					<u-cell  icon="setting" iconStyle="font-size:22px;color:black" rightIconStyle="font-size:28px;" size="large" title="用户管理" isLink @click="toMemberControl"></u-cell>
				</u-cell-group>
			</view>
		</view>
	</view>
</template>

<script>
	import appVue from '@/App.vue'
	import config from '@/config'
	const baseUrl = config.baseUrl
	const wsBaseUrl = config.wsBaseUrl
	var that = this
	const defaultAvatarUrl = 'https://mmbiz.qpic.cn/mmbiz/icTdbqWNOwNRna42FI242Lcia07jQodd2FJGIYQfG0LAJGFxM4FbnQP6yfMxBgJ0F3YRqJCJ1aPAK2dQagdusBZg/0'
	const defaultUsername = '微信用户'
	export default {
		data() {
			return {
				title: 'Hello',
				userInfo:{},
				avatarDialog: false,
				avatarUrl: defaultAvatarUrl,
				username : defaultUsername
			}
		},
		created() {
			that = this
			console.log('初始化')
			this.userInfo = uni.getStorageSync('userInfo')
			// that.updateUserInfo()
		},
		onLaunch() {
			console.log('onLaunch被调用')
			var token = uni.getStorageSync('token')
			if(!token){
				this.loginHandle()
			}
		},
		methods: {
			loginHandle(){
				var that = this
				uni.login({
					success(login) {
						console.log(login,'请求微信登录返回的数据')
						uni.request({
							url: baseUrl + "/userInfo/login",
							data:{
								code:login.code
							},
							method:"POST",
							success(res) {
								console.log(res,"返回的数据")
								if(res.errMsg == "request:ok"){
	
									// 将数据进行存储
									that.userInfo = res.data.data
									console.log(that.userInfo,"userInfo")
									// 存储用户信息到vuex中
									uni.setStorageSync('userInfo',res.data.data)
									// 存储token到vuex中
									uni.setStorageSync('token',res.header.Authorization)
									//如果头像和姓名都为初始默认则进行头像昵称设置
									if(that.userInfo.avatar == defaultAvatarUrl || that.userInfo.username == defaultUsername){
										//弹出设置头像名称窗口
										that.open()
									}else{
										// 登陆成功连接websocket
										let url = wsBaseUrl + '/webSocket/' + that.userInfo.id
										appVue.methods.connect(url)
									}
									that.updateUserInfo()
									uni.$emit('updateMenu', '')
									
								}else{
									uni.showToast({
										title:'登陆失败',
										duration:2000,
										icon: 'error'
									})
								}
							}
						})
					}
				})
			},
			open() {
				this.avatarDialog = true
			  // console.log('open');
			},
			close() {
				this.avatarDialog = false
			  // console.log('close');
			},
			async onChooseAvatar(e){
				console.log(e.detail.avatarUrl,'avatarUrl')
				that.$data.avatarUrl = e.detail.avatarUrl
			},
			blurname(e){
				that.$data.username = e.detail.value
			},
			async submit(){

				if(that.$data.avatarUrl != defaultAvatarUrl && that.$data.username != defaultUsername){
					uni.getFileSystemManager().readFile({
						filePath: that.avatarUrl,
						encoding:'base64',
						success: function(res){
							const base64Data = res.data
							
							// 调用上传头像和名字的参数
							that.uploadAvatarInfo(base64Data, that.username)
						}
					})
				}else{
					uni.showToast({
						title:'请选择头像和用户名',
						duration:2000,
						icon: 'error'
					})
				}
				
			},
			uploadAvatarInfo(base64Data,username){
				uni.request({
					url: baseUrl + '/userInfo/upLoadAvatarUsername',
					method:'POST',
					data:{
						avatar: base64Data,
						username: username,
						id: that.userInfo.id
					},
					success(res) {
						uni.showToast({
							duration:2000,
							title:'登陆成功'
						}),
						that.close()
						// 将数据更新
						uni.setStorageSync('userInfo',res.data.data)
						that.updateUserInfo()
						// 登陆成功连接websocket
						let url = wsBaseUrl + '/webSocket/' + that.userInfo.id
						appVue.methods.connect(url)
					}
				})
			},
			updateUserInfo(){
				let userInfo = uni.getStorageSync('userInfo')
				if(userInfo){
					that.$data.userInfo = userInfo
				}else{
					that.open()
				}
			},
			gotoManagement(){
				uni.navigateTo({
					url:'/pages/user/management'
				})
			},
			// 跳转至药房操作页面
			toPharmacyControl(){
				uni.navigateTo({
					url: '/pages/user/pharmacyControl'
				})
			},
			// 跳转至预约表操作页面
			toReservationControl(){
				uni.navigateTo({
					url: '/pages/user/reservationControl'
				})
			},
			// 跳转至我的资料界面
			toPersonalData(){
				uni.navigateTo({
					url: '/pages/user/personalData'
				})
			},
			// 跳转至关于我们界面
			toAboutUs(){
				uni.navigateTo({
					url: '/pages/user/about-us'
				})
			},
			toMemberControl(){
				uni.navigateTo({
					url: '/pages/user/MemberControl'
				})
			}
		}
	}
</script>

<style>
	.functionBar{
		height: 60px;
		line-height: 60px;
		font-size: large;
		display: flex;
		padding-left: 20px;
	}
	.group{
		margin: 0upx 20upx;
		position: relative;
		top: -40upx;
	}
</style>
