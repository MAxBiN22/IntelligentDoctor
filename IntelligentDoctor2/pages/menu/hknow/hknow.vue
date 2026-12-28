<template>
	<view v-cloak style="background-color: #fff;">
		<block v-if="show" v-cloak>
			<u-tabs :list="tab" @click="changTab">
				<view slot="right" style="padding-left: 4px;margin-right: 20px;" @tap="control" v-show="userRole === 1 || userRole === 2">
					<u-icon name="plus" size="38"  @click="toAddHealthPopularization"></u-icon>
				</view>
			</u-tabs>
			<scroll-view scroll-with-animation v-if="!noList" style="width: 100%;padding: 0upx 20upx;box-sizing: border-box;background-color: #ffffff;">
				
				<block v-for="(item, index) in healthPopularization" :key="index">
					<view @click="goActivityInfo(item.id)" style="display: flex;height: 180upx;width: 100%;margin-top: 20upx;" v-if=" tabIndex === 1">
						<view style="width:180upx;height: 180upx;align-items: center;overflow: hidden;border-radius: 12upx;">
							<image :src="item.activityposter" mode="scaleToFill" style="width: 180upx; height: 180upx;background-color: #333333;"></image>
						</view>
						<view>
							<view style="font-size: 30upx; color: #333333; padding-left: 21upx; width: 480upx; height: 150upx;overflow: hidden;text-overflow: ellipsis;white-space: nowrap;line-height: 1.3;
					white-space: pre-wrap;letter-spacing: 1px;">
								<text>{{ item.activitytitle }}</text>
							</view>
							<view class="te2" style="display: flex; float: right;position: relative;bottom: 0;right: 0; ">
								<text>{{item.updatedate}}</text>
							</view>
						</view>
					</view>
					
					<view @click="goActivityInfo(item.id)" style="display: flex;height: 180upx;width: 100%;margin-top: 20upx;" v-if="item.type === 2 && tabIndex === 2">
						<view style="width:180upx;height: 180upx;align-items: center;overflow: hidden;border-radius: 12upx;">
							<image :src="item.activityposter" mode="scaleToFill"
								style="width: 180upx; height: 180upx;background-color: #333333;"></image>
						</view>
						<view>
							<view style="font-size: 30upx; color: #333333; padding-left: 21upx; width: 480upx; height: 150upx;overflow: hidden;text-overflow: ellipsis;white-space: nowrap;line-height: 1.3;
					white-space: pre-wrap;letter-spacing: 1px;">
								<text>{{ item.activitytitle }}</text>
							</view>
							<view class="te2" style="display: flex; float: right;position: relative;bottom: 0;right: 0; ">
								<text>{{item.updatedate}}</text>
							</view>
						</view>
					</view>
					
					<view @click="goActivityInfo(item.id)" style="display: flex;height: 180upx;width: 100%;margin-top: 20upx;" v-else-if="item.type === 3 && tabIndex === 3">
						<view style="width:180upx;height: 180upx;align-items: center;overflow: hidden;border-radius: 12upx;">
							<image :src="item.activityposter" mode="scaleToFill" style="width: 180upx; height: 180upx;background-color: #333333;"></image>
						</view>
						<view>
							<view style="font-size: 30upx; color: #333333; padding-left: 21upx; width: 480upx; height: 150upx;overflow: hidden;text-overflow: ellipsis;white-space: nowrap;line-height: 1.3;
					white-space: pre-wrap;letter-spacing: 1px;">
								<text>{{ item.activitytitle }}</text>
							</view>
							<view class="te2" style="display: flex; float: right;position: relative;bottom: 0;right: 0; ">
								<text>{{item.updatedate}}</text>
							</view>
						</view>
					</view>
					
				</block>
				<!-- <uni-load-more showIcon :status="more"></uni-load-more> -->
			</scroll-view>
			<!-- 没有数据的提示 -->
			<view v-else style="width: 100%;position: absolute;top:210upx;bottom: 0;background-color: #ffffff;">
				<view style="margin: 201upx auto 0; text-align: center;font-size: 40upx;font-family: PingFang SC;font-weight: 500;color: rgba(204, 204, 204, 1);">
					暂无活动
				</view>
			</view>
		</block>
		<view class="scroll_top" @tap="topScrollTap" v-bind:class="[scrollTop ? 'active' : '', '']"
			style="bottom: 56px;">
			<!-- <img style="width: 100%;height: 100%;background-color: #fff;" src="/static/index-else-icon/dutyDoctor.jpg" alt="" srcset="" /> -->
		</view>
	</view>
</template>
<script>
	import config from '@/config.js'
	const baseUrl = config.baseUrl
	// import uniLoadMore from '@/components/uni-load-more/uni-load-more.vue';
	export default {
		// components: {
		// 	uniLoadMore
		// },
		data() {
			return {
				userRole:'',
				tabIndex:1,
				healthPopularization: [],
				isFixed: false,
				tab: [{
					id: 1,
					name: '全部'
				}, {
					id: 2,
					name: '医药'
				}, {
					id: 3,
					name: '生活'
				}],
				page: 1,
				tabId: 1,
				noList: false,
				pageSize: 6,
				pageNum: 1,
				total: null,
				show: true,
				scrollTop: false,
				scrollTops: false,
				more: ''
			};
		},
		created() {
			this.getHealthPopularization()
			var userInfo = uni.getStorageSync('userInfo')
			this.userRole = userInfo.role
			// this.getActivityListTab();
			uni.$on('updateHealthPopularization', (data) => {
				this.getHealthPopularization()
			})
		},
		methods: {
			getHealthPopularization() {
				var that = this
				uni.request({
					url: baseUrl + '/HealthPopularization/getHealthPopularization',
					method: 'GET',
					success(res) {
						that.healthPopularization = res.data.data
						for (var i = 0; i < that.healthPopularization.length; i++) {
							that.healthPopularization[i].updatedate = that.analysisDate(that.healthPopularization[i].updatedate)
						}
						// console.log('healthPopularization', that.healthPopularization)
					}
				})
			},
			changTab(index){
				console.log(index)
				if(index.id === 2){
					this.tabIndex = 2
				}else if(index.id === 3){
					this.tabIndex =3
				}else{
					this.tabIndex =1
				}
			},
			control(){
				
			},
			topScrollTap() {
				uni.pageScrollTo({
					scrollTop: 0,
					duration: 300
				});
			},
			tabs(id, nav) {
				this.tabId = id;
			},
			goActivityInfo(id) {
				uni.navigateTo({
					// url: '/pages/hknow/components/activityInfoCmpt'
					url: '/pages/menu/hknow/activityInfoCmpt?id=' + JSON.stringify(id)
				});
			},
			onPageScroll(e) {
				this.scrollTop = e.scrollTop > 200;
				this.scrollTops = e.scrollTop > 720;
			},
			// 解析date数据
			analysisDate(sendDate) {
				let date = new Date(sendDate);

				let year = date.getFullYear(); // 获取年份
				let month = date.getMonth() + 1; // 获取月份，注意月份是从0开始的，所以要加1
				let day = date.getDate(); // 获取日期
				// let hours = date.getHours(); // 获取小时
				// let minutes = date.getMinutes(); // 获取分钟
				// let seconds = date.getSeconds(); // 获取秒数
				return year + '/' + month + '/' + day
			},
			toAddHealthPopularization(){
				uni.navigateTo({
					url:'/pages/menu/hknow/addHealthPopularization'
				})
			}
		}
	}
</script>

<style lang="scss" scoped>
	.input-wrap {
		display: flex;
		height: 100upx;
		padding: 18upx;
		background-color: #ffffff;
		box-sizing: border-box;
		position: relative;

		&::before,
		&::after {
			height: 44upx;
			line-height: 1;
			background-image: url(https://static.botue.com/ugo/images/icon_search%402x.png);
			background-size: 32upx;
			background-position: 6upx center;
			background-repeat: no-repeat;
			position: absolute;
			top: 28upx;
			z-index: 9;
		}

		&::before {
			content: '搜索';
			display: block;
			width: 100upx;
			padding: 11upx 0 10upx 44upx;
			box-sizing: border-box;
			color: #999999;
			font-size: 24upx;
			left: 325upx;
		}

		input {
			flex: 1;
			height: 100%;
			padding: 0 20upx 0 64upx;
			background-color: #f8f8f8;
			border-radius: 50upx;
			border: 1upx solid #c0c0c0;
			font-size: $uni-font-size-base;
			color: $uni-text-color;
			border-style: solid;
		}
	}

	.te2 {
		font-size: 22upx;
		color: #888888;
		margin-left: 20upx;
	}
	// .te2 {
	// 	font-size: 22upx;
	// 	color: #888888;
	// 	margin-left: 20upx;
	// 	display: flex;
	// 	float: right;
	// 	bottom: 0;
	// 	right: 0;
	// }

	.is_fixed {
		position: fixed;
		left: 0;
		right: 0;
		top: 0;
	}

	.load-more {
		height: 160upx;
		display: flex;
		align-items: center;
		justify-content: center;
	}

	.scroll {
		white-space: nowrap;
		background-color: #fff;
		padding: 20upx 0 0upx 24upx;
		box-sizing: border-box;
		display: inline-block;
	}

	.styleCss {
		display: inline-block;
	}

	.con-text {
		color: #888888;
		font-size: 30upx;
		text-align: center;
	}

	.list-cont {
		display: inline-block;
		margin-right: 56upx;
	}

	.active .con-text {
		color: #333333;
		font-weight: bold;
	}

	.active .swiper-tab-line {
		border-bottom: 6upx solid #5598e7;
		width: 100%;
		margin: 20upx auto 0;
		border-top: 6upx solid #5598e7;
		border-radius: 20upx;
	}
</style>