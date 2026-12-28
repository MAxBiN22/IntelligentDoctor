<template>
	<view>
		<view class="hotbackgroud">
			<view class="head">
				<view>
					<image class="headicon" :src="icon1"></image>
				</view>
				<view class="headtitle" @click="localCont">
					<image :src="icon2" style="width: 18upx; height: 18upx;"></image>
					<text style="font-size: 24upx; color: #888888; margin-left: 9upx;">换一换</text>
				</view>
			</view>
			<view class="activityinfo">
				<block v-for="(item, index) in HealthPopularization" :key="index" v-if="index < 5">
					<view @click="goActivityInfo(item.id)"
						style="display: flex; height: 180upx; width: 100%; padding-top: 40upx;">
						<view
							style="width: 180upx; height: 180upx; align-items: center; overflow: hidden; border-radius: 12upx; margin-left: 20upx; background-color: #333333;">
							<image :src="item.activityposter" mode="scaleToFill"
								style="width: 180upx; height: 180upx;"></image>
						</view>
						<view style="position: relative;">
							<view style="font-size: 30upx; color: #333333; padding-left: 21upx; width: 461upx; height: 150upx;overflow: hidden;text-overflow: ellipsis;white-space: nowrap;line-height: 1.3;
					white-space: pre-wrap;letter-spacing: 1px;">
								<text>{{ item.activitytitle }}</text>
							</view>
							<view style="display: flex; float: right;position: absolute;bottom: 0;right: 0; ">
								<!-- <view style="width: 100upx; font-size: 22upx; color: #888888;"><text class="te1">{{ item.city }}</text></view> -->
								<!-- <view class="te2"><text>{{ ((item.activityStartTime.split(' '))[0]).split('-')[1]+'/'+
								 ((item.activityStartTime.split(' '))[0]).split('-')[2]+' '+
								 (((item.activityStartTime.split(' '))[1]).split(':'))[0]+':'+
								 (((item.activityStartTime.split(' '))[1]).split(':'))[1]+'-'+
								 ((item.activityEndTime.split(' '))[0]).split('-')[1]+'/'+
								  ((item.activityEndTime.split(' '))[0]).split('-')[2]+' '+
								  (((item.activityEndTime.split(' '))[1]).split(':'))[0]+':'+
								  (((item.activityEndTime.split(' '))[1]).split(':'))[1]
								 }}</text></view> -->
								<view class="te2"><text>{{item.updatedate}}</text></view>
							</view>
						</view>
					</view>
				</block>
				<view class="more" @click="more">
					<text style="font-size: 28upx;">更多科普&nbsp;</text>
					<image :src="icon3" style="width: 13upx; height: 22upx; position: relative;top: 2upx;left: 10upx;">
					</image>
				</view>
			</view>
		</view>
	</view>
</template>

<script>
	import config from '@/config'
	const baseUrl = config.baseUrl
	export default {
		data() {
			return {
				icon1: baseUrl + '/uploadImage/hknow1.jpg',
				icon2: baseUrl + '/uploadImage/huan.png',
				icon3: baseUrl + '/uploadImage/more1.png',
				// activityListCmpt: null,
				HealthPopularization:[],
				//活动总条数
				total: null,
				pageSize: 3,
				pageNum: 1,
				pageNums: null,
				dataArray: {},
			};
		},
		created() {
			// this.getActivityListCmpt();
			uni.$on('updateHealthPopularization', (data) => {
			
				this.getHealthPopularzationShow()
			})
			this.getHealthPopularzationShow()
		},
		methods: {
			// getActivityListCmpt() {
			// 	var that = this;
			// 	uni.request({
			// 		url: this.server_url +
			// 			`/activity/activity/list?pageNum=${that.pageNum}&pageSize=${that.pageSize}`,
			// 		success: res => {
			// 			if (res.data.msg == "success") {
			// 				that.activityListCmpt = res.data.rows;
			// 				that.total = res.data.total;
			// 				that.pageNums = Math.ceil(this.total / this.pageSize);
			// 			}
			// 		}
			// 	});
			// },
			getHealthPopularzationShow(){
				var that = this
				uni.request({
					url: baseUrl + '/HealthPopularization/getHealthPopularizationShow',
					method:'GET',
					success(res) {
						console.log('res.data.data',res.data.data)
						that.HealthPopularization = res.data.data
						for (var i = 0; i < that.HealthPopularization.length; i++) {
							that.HealthPopularization[i].updatedate = that.analysisDate(that.HealthPopularization[i].updatedate)
						}
						
						if (res.data.data == "success") {
							that.HealthPopularization = res.data.rows;
							that.total = res.data.total;
							that.pageNums = Math.ceil(this.total / this.pageSize);
						}
						// 
					}
				})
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
			goActivityInfo(id) {
				uni.navigateTo({
					// url: '/pages/hknow/components/activityInfoCmpt'
					url: '/pages/menu/hknow/activityInfoCmpt?id=' + JSON.stringify(id)
				});
			},
			more() {
				wx.navigateTo({
					url: '/pages/menu/hknow/hknow'
				});
				// const currentDate = new Date();
				// console.log(currentDate)
			},
			//换一换
			localCont() {
				var that = this;
				if (this.pageNum > this.pageNums) {
					this.pageNum = 1;
					wx.showToast({
						title: '没有更多了哟!',
						duration: 2000,
						icon: 'none',
						success() {
							that.getHealthPopularzationShow();
						}
					})
				} else {
					this.pageNum++
					this.getHealthPopularzationShow();
				}
			}
		}
	};
</script>

<style scoped>
	.te2 {
		font-size: 22upx;
		color: #888888;
		margin-left: 20upx;
	}

	.hotbackgroud {
		background-color: #ffffff;
		width: 725upx;
		border-radius: 33upx;
		margin: 0 auto;
		margin-top: 15upx;
		position: relative;
	}

	.head {
		display: flex;
		width: 100%;
		height: 69upx;
	}

	.headicon {
		padding-top: 28upx;
		padding-left: 20upx;
		width: 142upx;
		height: 40upx;
	}

	.headtitle {
		/* padding-top: 20upx;
  padding-left: 420upx; */
		position: absolute;
		top: 20upx;
		right: 25upx;
	}

	.activityinfo {
		width: 100%;
		height: 100;
	}

	.more {
		padding-top: 61upx;
		padding-bottom: 40upx;
		text-align: center;
		box-sizing: border-box;
	}
</style>