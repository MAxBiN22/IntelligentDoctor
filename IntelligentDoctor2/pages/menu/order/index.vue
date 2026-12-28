<template>
	<view style="height: 100vh;">
		<!-- <view class="box">
			<view class="search-box">
				<image class="search-span" src="@/static/order-icon/search.png" mode="aspectFit"></image>
				<input class="search-text" type="text" placeholder="搜索标题" maxlength="10" focus="">
				<button class="search-btn">搜索</button>
			</view>
			<view class="add-box">
				<uni-icons type="plus" size="24" color="white"></uni-icons>
				<view class="add-btn" @click="add">添加预约</view>
			</view>
		</view> -->

		<view class="tab" style="padding-top: 10upx;display: flex;">
			<view :class="tabItem==0?'activite':''" @click="checkItem(0)">全部</view>
			<view :class="tabItem==1?'activite':''" @click="checkItem(1)">进行中</view>
			<view :class="tabItem==2?'activite':''" @click="checkItem(2)">已完成</view>
			<view class="" style="width: 20vh;"></view>
			<view @click="toggleDropdown" style="text-align: right;">筛选<uni-icons :type="icontype"
					size="18"></uni-icons></view>
		</view>


		<!-- 弹出层组件 -->
		<view class="filter-mask" v-show="showPopup" @click="toggleDropdown"></view>
		<view class="filter-panel" :class="{ 'anim': showPopup }">
			<view class="example-body">
				<uni-datetime-picker v-model="range" type="daterange" @maskClick="maskClick" />
			</view>
			<view class="btns">
				<view class="btn" @click="toggleDropdown">取消</view>
				<view @click="checkTimeRange" class="btn" style="background-color: rgba(249, 80, 75, 100);color:white">
					确定</view>
			</view>
		</view>
		<!--  -->

		<view class="list-box" style="z-index: -2;position: relative;">
			<swiper class="content" :current="tabItem">
				<swiper-item @touchmove.stop="" class="swiper-item">
					<view class="form-group" v-for="item in reservation" :key="item.id">
						<view class="form-item">
							<view class="inbox">
								<view>患者姓名：</view>
								<view>{{ item.name }}</view>
							</view>
							<view class="state" :style="item.state === 0 ? 'color: #ff0000' : 'color: #808080 '">
								<text v-if="item.state === 0"> 未完成</text>
								<text v-if="item.state === 1"> 已完成</text>
							</view>
						</view>
						<view class="form-item">
							<view>就诊医生：</view>
							<view>{{ item.doctorname }}</view>
						</view>
						<view class="form-item">
							<view>预约时间：</view>
							<view>{{ item.time }}</view>
						</view>
						<view class="form-item">
							<view>病情描述：</view>
							<view style="width: 30vh;">
								<u-input disabledColor="white" border="none" disabled="true"
									v-model="item.describe"></u-input>
							</view>
							<!-- <u-textarea disabled="true" border="none" auto-height="true" v-model="item.describe"></u-textarea> -->

						</view>
						<view class="form-item">
							<view class="date">{{ dateUtils(item.createtime) }}</view>
						</view>

					</view>
				</swiper-item>
				<swiper-item @touchmove.stop="" class="swiper-item">
					<view class="form-group" v-for="item in reservation" :key="item.id" v-if="item.state === 0">
						<view class="form-item">
							<view class="inbox">
								<view>患者姓名：</view>
								<view>{{ item.name }}</view>
							</view>
							<view class="state" style="color: #ff0000">
								<text v-if="item.state === 0"> 未完成</text>
								<text v-if="item.state === 1"> 已完成</text>
							</view>
						</view>
						<view class="form-item">
							<view>就诊医生：</view>
							<view>{{ item.doctorname }}</view>
						</view>
						<view class="form-item">
							<view>预约时间：</view>
							<view>{{ item.time }}</view>
						</view>
						<view class="form-item">
							<view>病情描述：</view>
							<view style="width: 30vh;">
								<u-input disabledColor="white" border="none" disabled="true"
									v-model="item.describe"></u-input>
							</view>
							<!-- <u-textarea disabled="true" border="none" auto-height="true" v-model="item.describe"></u-textarea> -->
						</view>
						<view class="form-item">
							<view class="date">{{ dateUtils(item.createtime) }}</view>
						</view>

					</view>
				</swiper-item>
				<swiper-item @touchmove.stop="" class="swiper-item">
					<view class="form-group" v-for="item in reservation" :key="item.id" v-if="item.state === 1">
						<view class="form-item">
							<view class="inbox">
								<view>患者姓名：</view>
								<view>{{ item.name }}</view>
							</view>
							<view class="state" style="'color: #808080 '">
								<text v-if="item.state === 0"> 未完成</text>
								<text v-if="item.state === 1"> 已完成</text>
							</view>
						</view>
						<view class="form-item">
							<view>就诊医生：</view>
							<view>{{ item.doctorname }}</view>
						</view>
						<view class="form-item">
							<view>预约时间：</view>
							<view>{{ item.time }}</view>
						</view>
						<view class="form-item">
							<view>病情描述：</view>
							<view style="width: 30vh;">
								<u-input disabledColor="white" border="none" disabled="true"
									v-model="item.describe"></u-input>
							</view>
							<!-- <u-textarea disabled="true" border="none" auto-height="true" v-model="item.describe"></u-textarea> -->
						</view>
						<view class="form-item">
							<view class="date">{{ dateUtils(item.createtime) }}</view>
						</view>
					</view>
				</swiper-item>

			</swiper>

		</view>

		<view class="add-btn" @click="add">
			<button>添加预约</button>
		</view>
	</view>
</template>

<script>
	import config from '@/config'
	import dayjs from 'dayjs'
	import utc from 'dayjs/plugin/utc'
	import timezone from 'dayjs/plugin/timezone'
	dayjs.extend(utc);
	dayjs.extend(timezone);
	// 设置时区
	dayjs.tz.setDefault('Asia/Shanghai'); // 设置为上海时区
	const baseUrl = config.baseUrl
	export default {
		data() {
			return {
				showPopup: false,
				range: [],
				cs: true,
				id: '',
				tabItem: 0,
				reservation: [],
				formData: {},
				icontype: 'down'
			}
		},

		watch: {
			range(newval) {
				console.log('范围选:', this.range);
			},
		},
		created() {
			var userInfo = uni.getStorageSync('userInfo')
			this.id = userInfo.id
			this.getReservationById()
			uni.$on('updateReservation', (data) => {
				this.getReservationById()
			})

		},
		onShow() {
			var userInfo = uni.getStorageSync('userInfo')
			let id = userInfo.id
			this.getReservationById(id)
		},
		methods: {
			// 切换弹出层显示/隐藏
			toggleDropdown(e) {
				this.showPopup = !this.showPopup;
				if (this.icontype == 'down') {
					this.icontype = 'up';
				} else {
					this.icontype = 'down';
				}
			},
			maskClick(e) {
				// console.log('maskClick事件:', e);
			},
			checkTimeRange(e) {

				if (this.range[0] && this.range[1]) {
					var token = uni.getStorageSync('token')
					const that = this
					uni.request({
						url: baseUrl + '/reservation/getReservationById',
						method: 'GET',
						data: {
							userid: this.id
						},
						header: {
							'Authorization': token
						},
						success(res) {
							console.log(res.data.data)
							that.reservation = res.data.data
							that.reservation = that.reservation.filter(item => {
								const reservationDate = new Date(item.createtime);
								const rangeStartDate = new Date(that.range[0]);
								const rangeEndDate = new Date(that.range[1]);
								return reservationDate >= rangeStartDate && reservationDate <= rangeEndDate
							});
							that.reservation = that.reservation.sort((a, b) => { //根据时间先后进行排序
								return new Date(b.createtime) - new Date(a.createtime)
							})
						}
					})
				} else {
					this.getReservationById()
				}
				this.showPopup = !this.showPopup;
				console.log('reservation', this.reservation)
			},



			checkItem(index) {
				// console.log(index)
				this.tabItem = index;
			},
			add() {
				uni.navigateTo({
					url: '/pages/menu/add/index'
				})
			},
			getReservationById() {
				var token = uni.getStorageSync('token')
				const that = this
				uni.request({
					url: baseUrl + '/reservation/getReservationById',
					method: 'GET',
					data: {
						userid: this.id
					},
					header: {
						'Authorization': token
					},
					success(res) {
						console.log(res.data.data)
						that.reservation = res.data.data
						that.reservation = that.reservation.sort((a, b) => { //根据时间先后进行排序
							return new Date(b.createtime) - new Date(a.createtime)
						})
					}
				})
			},
			dateUtils(e) {
				let formattedDate = dayjs.utc(e)
				return formattedDate.format('YYYY-MM-DD HH:mm ');
			}

		},
		onLoad() {

		},
		mounted() {
			const vm = this;
			//监听来自第一个页面的自定义事件
			uni.$on('dataFromFirstPage', function(formData) {
				console.log(formData); // 打印接收到的数据
				vm.userlist.unshift(formData); // 将接收到的数据 push 到数组中
				console.log(vm.userlist); // 打印更新后的数组

			});
		}



	}
</script>

<style>
	.filter-panel {
		background-color: #ffffff;
		width: 100vw;
		height: 180upx;
		color: rgba(16, 16, 16, 100);
		position: fixed;
		/* top: 7upx; */
		top: -125upx;
		z-index: 100;
	}

	.filter-mask {
		position: fixed;
		top: 0;
		left: 0;
		width: 100vw;
		background-color: rgba(0, 0, 0, 0.4);
		z-index: 99;
		display: none;
	}

	.btns {
		position: absolute;
		bottom: 0;
		display: flex;
		width: 100%;

	}

	.btn {
		display: block;
		width: 50%;
		height: 80upx;
		border-radius: 10upx;
		background-color: rgba(255, 241, 241, 100);
		color: rgba(249, 80, 75, 100);
		display: flex;
		justify-content: center;
		align-items: center;
	}

	.anim {
		animation: tobottom 0.1s ease-in;
		animation-fill-mode: forwards;

	}

	@keyframes tobottom {
		from {
			top: -125px;
		}

		to {
			top: 35px;
		}
	}

	.example-body {
		background-color: #fff;
		padding: 20upx;
	}


	.tab {
		display: flex;
		height: 60rpx;
		align-items: center;
		columns: #cccccc;
		padding-left: 20rpx;
		border-bottom: 6rpx solid lightgray;
		background-color: #ffffff;
		position: relative;
		z-index: 999;

	}

	.tab view {
		flex-direction: row;
		font-size: 30rpx;
		text-align: center;
		line-height: 60rpx;
		margin-right: 5px;
		width: 100rpx;
	}

	.activite {
		color: #4ACAB3;
		border-bottom: 6rpx solid #4ACAB3;
	}


	.content {
		height: 1250rpx;
	}

	.form-group {
		border: 1rpx solid #bbbbbd;
		background-color: #ffffff;
		height: 300rpx;
		margin: 20rpx;
		box-shadow: 3upx 0upx 22upx rgba(51, 51, 51, 0.12);
		border-radius: 12upx;
		position: relative;

	}

	.swiper-item {
		/* border: 1rpx solid red; */
		position: relative;
		height: 1300rpx;
		overflow: scroll;
	}

	.form-item {
		display: flex;
		flex-direction: row;
		margin-bottom: 5rpx;
		margin-left: 20rpx;
	}

	.form-item:first-of-type {
		justify-content: space-between;
	}

	.inbox {
		display: flex;
		flex-direction: row;
		margin-top: 20rpx;
	}

	.state {
		margin-top: 5rpx;
		margin-right: 8rpx;
		font-size: 30rpx;
	}

	.description {
		height: 100rpx;
		width: 420rpx;
		font-size: 27rpx;
		padding-left: 5rpx;
		border-radius: 12upx;
		background-color: #f9f9fa;
	}

	.date {
		position: absolute; //设置为绝对定位
		bottom: 0; //距离父容器底部0
		display: flex; // 设置为flex布局
		font-size: 25rpx;
		color: #808080;
		padding-bottom: 5upx;
	}

	.add-btn {
		padding-left: 20upx;
		padding-right: 20upx;
		bottom: 0;
	}

	.add-btn button {
		background-color: #4ACAB3;
		letter-spacing: 8upx;
		font-size: 35rpx;
	}
</style>