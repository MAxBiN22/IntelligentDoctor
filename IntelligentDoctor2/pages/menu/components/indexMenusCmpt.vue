<template>
	<view>
		<view class="menus">
			<block v-for="(item, index) in menus" :key="index">
				<view>
					<image :src="item.icon" mode="widthFix" @click="menusInfo(index)"></image>
					<text>{{ item.text }}</text>
				</view>
			</block>
		</view>
		<view>
			<u-popup :show="show" mode="center" @close="show = false" @open="open" round="15">
				<view style="width: 80vw;height: 80vw;">
					<view class="popupbtn" @click="intelligentVoice">
						智能助手
					</view>
					<view style="height: 10vw;text-align: center;line-height: 10vw;">
						当前在线医生
					</view>
					<u-list @scrolltolower="scrolltolower">
						<u-list-item v-for="(item, index) in doctorList" :key="index">
							<u-cell :title="item.username" @click="toChat(item.id,item.username,item.avatar)">
								<u-avatar slot="icon" shape="square" size="66" :src="item.avatar"
									customStyle="margin: -3px 5px -3px 0"></u-avatar>
							</u-cell>
						</u-list-item>
					</u-list>
				</view>
			</u-popup>
		</view>
	</view>
</template>

<script>
	import config from '@/config'
	const baseUrl = config.baseUrl
	export default {
		data() {
			return {
				menus: [{
						"icon": '/static/index-icon/order-i.png',
						"text": '预约'
					},
					{
						"icon": '/static/index-icon/chat-i.png',
						"text": '问诊'
					},
					{
						"icon": '/static/index-icon/shop-i.png',
						"text": '药房'
					},
					{
						"icon": '/static/index-icon/more-i.png',
						"text": '更多'
					}
				],
				doctorList: '',
				doctorName: 'null',
				doctorId: 'null',
				show: false
			}
		},
		methods: {
			menusInfo(e) {
				if (e === 0) {
					uni.navigateTo({
						url: '/pages/menu/order/index'
					})
				} else if (e === 1) {
					this.consult()
				} else if (e === 2) {
					uni.navigateTo({
						url: '/pages/pharmacy/index'
					});
				} else if (e === 3) {
					uni.navigateTo({
						url: '/pages/menu/more/index'
					})
				}
			},
			consult() {
				var token = uni.getStorageSync('token')
				this.getDoctor()
				
			},
			getDoctor() {
				var that = this
				var token = uni.getStorageSync('token')
				uni.request({
					url: baseUrl + '/userInfo/getAllDoctor',
					method: 'GET',
					header: {
						'Authorization': token
					},
					success(res) {
						var doctorList = res.data.data
						console.log('res.data.data',res.data.data)
						that.doctorList = doctorList.filter(item => uni.$store.state.onlineMembers.includes(item.id))
						console.log('doctorList',that.doctorList)
						if(that.doctorList.length > 0){
							that.open()
						}else{
							uni.showToast({
								title:'当前没有医生在线',
								duration:2000,
								icon:'none'
							})
						}
					}
				})
			},
			open() {
				this.show = true
			},
			toChat(id,name,avatar){
				uni.setStorageSync('connectId',id)
				uni.setStorageSync('connectName',name)
				uni.setStorageSync('connectAvatar',avatar)
				uni.navigateTo({
					url:'/pages/message/chat'
				})
			},
			intelligentVoice(){
				uni.navigateTo({
					url:'/pages/voiceDetect/index'
				})
			}
		}
	}
</script>

<style scoped>
	.menus image {
		width: 90upx;
		height: 90upx;
	}

	.menus {
		/* border: 1upx red solid; */
		width: 725upx;
		border-radius: 33upx;
		background-color: #ffffff;
		padding: 30upx 0;
		display: flex;
		justify-content: space-around;
		text-align: center;
		margin: 0 auto;
		margin-top: 15upx;
	}

	.menus text {
		font-size: 24upx;
		display: block;
		color: #333333;
	}
	
	.popupbtn{
		border: 1upx solid #cccccc;
		/* background-color: #c7dcef; */
		/* background: linear-gradient(90deg,#c7dcef,#f4819c); */
		background: linear-gradient(90deg,#e0e4fd 60%, #e0f0ff);
		border-radius: 20upx;
		margin: 20upx 30upx;
		height: 10vw;
		text-align: center;
		line-height: 10vw;
		color: #ffffff;
		letter-spacing: 0.5em;
	}
</style>