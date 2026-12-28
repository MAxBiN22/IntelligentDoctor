<template>
	<view class="myactivitybg">
		<view style="display: flex;">
			<view style="width: 85vw;">
				<image class="head" :src="head" ></image>
			</view>
			<view @click="toRotaControl" v-if="role === 1 || role === 2">
				<u-icon name="setting"></u-icon>
			</view>
		</view>
		
		<!-- <text class="title">值班医生</text>
	<button class="button" type="default" @click="goApply">马上问诊</button> -->
		<scroll-view class="scroll" scroll-x="true" scroll-with-animation="true" show-scrollbar='false'>
			<view class="uni-activity">
				<block v-for="(item,index) in rota" :key="index">
					<view class="activityView"><!-- @click="goActivity(item.activityId)" -->
						<view class="box-left">
							<image class="docPhoto" :src="item.photo" mode="widthFix"></image>
						</view>
						<view class="box-right">
							<view class="docName"><text>医生：{{item.name}}</text></view>
							<view class="title-get">擅长：{{item.vocationalskill}}</view>
							<view class="title-time">值班时间：{{item.workdate}}</view>
						</view>
					</view>

				</block>
			</view>
		</scroll-view>


	</view>
</template>

<script>
	import config from '@/config.js'
	const baseUrl = config.baseUrl
	export default {
		// props: {
		//   myActivity: Array
		// },
		data() {
			return {
				role:'',
				rota: [],
				head: baseUrl + '/uploadImage/dutyDoctor.jpg',
				//保存状态
				
			};
		},
		onReady() {
			// console.log('123')
			this.getRota()
			uni.$on('updateRota', (data) => {
				this.getRota()
			})
		},
		created(){
			var userInfo = uni.getStorageSync('userInfo')
			this.role = userInfo.role
		},
		methods: {
			getRota(){
				var that = this
				uni.request({
					url: baseUrl + '/Rota/getRota',
					method:'GET',
					success(res) {
						that.rota = res.data.data
						console.log('rota',that.rota)
					}
				})
			},
			toRotaControl(){
				uni.navigateTo({
					url:'/pages/menu/components/rotaControl'
				})
			}
		}
	};
</script>

<style scoped>
	.myactivitybg {
		width: 725upx;
		height: 376upx;
		background-color: #ffffff;
		border-radius: 33upx;
		position: relative;
		margin: 0 auto;
		margin-top: 15upx;
		padding-top: 28upx;
		padding-left: 20upx;
		box-sizing: border-box;
	}
	

	.head {
		width: 142upx;
		height: 43upx;
	}

	/* .title {
  width: 336upx;
  height: 36upx;
  font-size: 36upx;
  position: absolute;
  top: 157upx;
  left: 183upx;
} */
	/* .button {
  width: 250upx;
  height: 76upx;
  background-color: #418be2;
  color: #ffffff;
  font-size: 30upx;
  border-radius: 38upx;
  font-size: 32upx;
  position: absolute;
  top: 232upx;
  left: 226upx;
} */
	.uni-activity {
		display: flex;
	}

	.activityView {
		width: 500upx;
		height: 250upx;
		box-shadow: 3upx 0upx 22upx rgba(51, 51, 51, 0.12);
		border-radius: 12upx;
		margin-top: 25upx;
		margin-right: 25upx;
		margin-bottom: 30upx;
		display: flex;
	}

	.box-left {
		align-items: center;
		width: 150upx;
		height: 200upx;
		border-radius: 33upx;
		margin: 25upx 15upx
	}

	.box-left image {
		overflow: hidden;
		border-radius: 20rpx;
		width: 150upx;
		height: 200upx;
		/* margin-top: 25upx; */
	}

	.box-right {
		width: 250upx;
		margin-top: 28upx;
	}

	.docName {
		padding-left: 10upx;
		font-size: 30upx;
		font-weight: bold;
		padding-top: 15upx;
	}

	.title-get {
		;
		font-size: 30upx;
		font-family: PingFang SC;
		font-weight: bold;
		padding-left: 10upx;
		padding-top: 15upx;
	}

	.title-time {
		font-size: 30upx;
		font-family: PingFang SC;
		font-weight: bold;
		padding-left: 10upx;
		padding-top: 15upx;
	}
</style>