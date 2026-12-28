<template>
	<view class="page">
		<!-- 商城 -->
		<view class="my-top">
			<u-search v-model="keyword" placeholder="药品名称" shape="round" @click="toSearch" disabled="true" height="30px"></u-search>
		</view>

		<view class="commodity-box" :style="{height:windowHeight+'px'}">
			<!-- 左侧滚动 -->
			<scroll-view scroll-y="true" class="scroll-title-Y" :scroll-with-animation="true"
				:scroll-into-view="clickToId">
				<view :class="['commodity-classify',{'bg':selectClass===index}]" v-for="(item,index) in leftData"
					:key="index" @click="classifyClick(index)" :id="'to' + index">
					{{item.typename}}
				</view>
			</scroll-view>

			<!-- 右侧滚动 -->
			<scroll-view :scroll-top="myScrollTop" scroll-y="true" class="scroll-commodity-Y" @touchend="touchend"
				:scroll-into-view="clickId" @scroll="scroll" :scroll-with-animation="true">
				<view class="commodity-list right_title" v-for="(item,index) in rightData" :key="index"
					:id="'po' + index">
					<view class="title">{{ leftData[index].typename }}</view>
					<!-- 每个商品页 -->
					<scroll-view class="content-box" scroll-y="true" @scroll="scroll2(index,$event)"
						:scroll-top="item.scrollTop" :id="'co' + index">
						
							<!-- 每个药品盒子 -->
							<view class="commodity-box-list" v-for="(item2,index2) in item" :key="index2">
								<view class="list-left" style="margin-left: 0;">
									<!-- <image :src="item2.picture" mode="widthFix" ></image> -->
									<!-- <u--image width="90px" height="90px" radius="8px" :src="item2.picture"></u--image> -->
									<image :src="item2.picture" mode="" style="width: 175upx;height: 175upx;border-radius: 15upx;"></image>
								</view>
								<view class="list-right">
									<view class="list-right-head">
										<view class="drug-name">
											{{item2.productName}} 
										</view>
										
									</view>
									<view class="list-right-body" style="">
										{{item2.intro}}
									</view>
									<view class="list-right-foot">
										<view class="drug-price">
											<text class="">￥</text> 
											<text class="price"> {{item2.price}} </text>
										</view>
										<!-- 库存 {{ item2.stock}} -->
										<!-- <view class="drug-inventory" @click="addCar(item2)">
											<image src="../../static/shop/shop_add.png" mode="aspectFit" alt="" />
										</view> -->
										<!-- 商品列表模块 -->
										<view class="num-select">
											<view class="drug-inventory" @click="Minus(item2)"  v-if="cartItemQuantityByName(item2.productName) !=0 "> 
												<image src="../../static/shop/minus.png" mode="aspectFit" alt="" ></image> 
											</view>
											<view style="padding-top: 12upx; margin: 0upx 5upx;font-size: 32upx;" v-if="cartItemQuantityByName(item2.productName) !=0 "> {{cartItemQuantityByName(item2.productName)}} </view>
											<view class="drug-inventory" @click="addCar(item2)"> 
												<image src="../../static/shop/shop_add.png" mode="aspectFit" alt="" />
											</view>
										</view>
									</view>
								</view>
							</view>
						
					</scroll-view>
				</view>
			</scroll-view>
		</view>
	
		<!-- 购物车模块 -->
		<view class="car">
			<view class="car-left" @click="clickCar">
				<view class="car-pice">¥ {{totalPrice}}</view>
			</view>
			<view class="car-right">
				<view class="car-text" @click="goToSettle">去结算</view>	
			</view>			 
		</view>
		<!-- 凸起图标 -->
		<view class="car-img-back" @click="clickCar">
			<image class="car-img" src="../../static/shop/cart-add.png" mode=""></image>
			<!-- 角标 -->
			<view class="car-num" v-if="totalNum>0">
				<text class="car-num-text">{{totalNum}}</text>
			</view>
		</view>		
		<!-- 购物车列表 -->
		<view class="car-list" v-if="isShowList">
			<view class="shop_text">
				<view class="shop_text_left">
					<text>装入购物车</text>
				</view>
				<view class="shop_text_middle" @click="empty()">
					<image src="../../static/shop/trash_can.png" mode="aspectFit" style="width: 40upx;height: 40upx;"></image>
				</view>
				<view class="shop_text_right" @click="empty()">
					<text>清空购物车</text>
				</view>
			</view>
			<hr />
			<scroll-view scroll-y="true" style="height: auto;max-height: 500upx;display: flex;flex-direction: row;">
				<view class="car-box" v-for="(item, index) in carData" :key="index">
					<view class="car-left-image" style="width: 23%;">
						<image class="car-menu-image" :src="item.picture" mode=""></image>
					</view>
					<view class="car-right-text" style="width: 73%;">
						<view class="car-menu-name">{{item.productName}}</view>
						<view class="car-menu-explain">{{item.intro}}</view>
						<view class="car-menu-ps">
							<view class="car-menu-price" >¥{{item.price}}</view>
							<view class="car-num-select" >
								<view @click="clickMinus(index)"> 
									<image style="width: 48upx;height: 48upx;" src="../../static/shop/minus.png" ></image> 
								</view>
								<view style="margin: 0upx 15upx;font-size: 28upx;"> {{item.num}} </view>
								<view @click="clickAdd(index)"> 
									<image style="width: 48upx;height: 48upx;" src="../../static/shop/shop_add.png" ></image> 
								</view>
							</view>
						</view>
					</view>								
				</view>				
			</scroll-view>
		</view>
		<!-- 遮罩层 -->
		<view class="car-mark" v-if="isShowCarMark" @click="clickCarMark"></view>
		
	</view>
</template>

<script>
	import config from '@/config'
	const baseUrl = config.baseUrl
	export default {
		data() {
			return {
				isFirstLoading: true,
				leftData: [],
				rightData: [],
				windowHeight: null,
				searchStyle: {
					backgroundColor: '#f7f5f6'
				},
				selectClass: 0,
				lineNum: null,
				cal: null,
				clickId: '',
				clickToId: '',
				currentNum: 0,
				topList: [],
				isLeftClick: false,
				timer: null,
				myScrollTop: '',
				old: {
					scrollTop: 0,
					scrollTop2: ''
				},
				touchHeight: '',
				biggerThan: false,
				scroll2Index: '',
				
				totalPrice:0,
				totalNum:0,
				isShowList:false,
				isShowCarMark:false,
				carData:[]
			}
		},
		created() {
			this.fitNav()
			this.getLeftData()
			// this.getRightData()

			uni.$on('updatePharmacyData', (data) => {

				this.getLeftData()
			})
		},
		onReady() {

		},
		computed: {
		  cartItemQuantityByName: {
		    get() {
		      return (productName) => {
		        const item = this.carData.find(item => item.productName === productName);
		        return item ? item.num : 0;
		      };
		    }
		  }
		},
		mounted() {
			this.getNodesInfo();
		},
		methods: {
			// 从服务器获取左侧栏
			getLeftData() {
				var that = this
				uni.request({
					url: baseUrl + '/product/getProductType',
					method: 'GET',
					success(res) {
						console.log('getLeftData执行成功', res)
						that.leftData = res.data.data
						that.getRightData()
					},
					fail() {
						uni.showToast({
							title: '获取失败',
							icon: 'none',
							duration: 2000
						})
					}
				})
			},
			// 从服务器获取右侧栏
			getRightData() {
				var that = this
				uni.request({
					url: baseUrl + '/product/getAllProductWithType',
					method: 'GET',
					success(res) {
						console.log('getRightData执行成功', res)
						var left = that.leftData
						var returnData = res.data.data
						var rightList = []
						for (var i = 0; i < left.length; i++) {
							for (var j = 0; j < returnData.length; j++) {
								if (returnData[j].typeID == left[i].typeid) {
									rightList.push(returnData[j])
								}
							}
							rightList.scrollTop = ''
							that.$set(that.rightData, i, rightList)
							rightList = []
						}
						console.log('getLeftData', that.leftData)
						console.log('getRightData', that.rightData)
					},
					fail() {
						uni.showToast({
							title: '获取失败',
							icon: 'none',
							duration: 2000
						})
					}
				})
			},
			// 获取手机信息及位置
			fitNav() {
				
				// 获取手机信息
				let info = uni.getSystemInfoSync()
				// windowHeight:屏幕高度   statusBarHeight：状态栏高度  67：搜索框高度  45：title高度
				this.windowHeight = info.windowHeight - info.statusBarHeight - 45
				// console.log('尺寸', info)
			},
			search(e) {
				console.log('搜索', e);
			},
			// 左侧的点击
			classifyClick(index) {
				this.selectClass = index
				this.clickId = 'po' + index;
				this.isLeftClick = true;
			},
			// 触摸事件
			touchend(e) {
				console.log('结束', this.biggerThan);
				this.myScrollTop = this.old.scrollTop
				this.$nextTick(() => {
					this.myScrollTop = this.touchHeight
				})
				if (this.biggerThan) {
					clearTimeout(this.timer)
					this.timer = setTimeout(() => {
						this.rightData[this.scroll2Index].scrollTop = this.old.scrollTop2
						this.$nextTick(() => {
							this.rightData[this.scroll2Index].scrollTop = 0
							// console.log('置顶', this.scroll2Index);
							this.biggerThan = false
						})
					}, 400)

				}

			},
			scroll2(index, e) {
				// console.log('have?', index, e);
				this.scroll2Index = index
				this.old.scrollTop2 = e.detail.scrollTop
				this.biggerThan = false
			},
			scroll(e) {
				if (this.isLeftClick) {
					this.isLeftClick = false;
					return;
				}
				let scrollTop = e.target.scrollTop;
				this.old.scrollTop = e.detail.scrollTop
				for (let i = 0; i < this.topList.length; i++) {
					let h1 = this.topList[i];
					let h2 = this.topList[i + 1];
					if (scrollTop >= h1 && scrollTop < h2) {
						if (scrollTop < this.topList[1] / 2 + this.topList[1] * i) {
							this.selectClass = i;
							this.clickToId = 'to' + i;
							this.touchHeight = h1
							// console.log('小于');
						} else {
							this.selectClass = i + 1;
							this.clickToId = 'to' + (i + 1);
							this.touchHeight = h2
							this.biggerThan = true
							// console.log('大于');
						}
						// console.log('执行' + i, scrollTop);
					}
					//解决滚动到最后选项左侧不会选中
					let length = this.topList.length;
					// console.log('滚动', scrollTop);
					if (scrollTop >= this.topList[length - 1]) {
						this.selectClass = length - 1;
						this.clickToId = 'to' + (length - 1);
					}
				}
			},
			getNodesInfo() {
				//获取节点为.right_title距离顶部的距离，返回值放在数组中
				const query = uni.createSelectorQuery().in(this);
				query
					.selectAll('.right_title')
					.boundingClientRect()
					.exec(res => {
						console.log('right_title', res);
						let arr = [];
						res[0].map(item => {
							arr.push(item.top - res[0][0].top);
						});
						console.log(arr);
						this.topList = arr;
					});
			},
			toSearch(){
				console.log('toSearch执行')
				uni.navigateTo({
					url:'/pages/pharmacy/search'
				})
			},
			
			//购物车
			clickCar(){
				if (this.totalNum != 0){
					this.isShowList = !this.isShowList
					this.isShowCarMark = !this.isShowCarMark
				}else{
					uni.showToast({
						title: '购物车为空，请添加商品',
						icon:'none',
						mask:'true',
						duration: 800
					});
				}
			},			
			clickCarMark(){
				this.isShowList = !this.isShowList
				this.isShowCarMark = !this.isShowCarMark
			},
			//  商品加入购物车
			addCar(item2){
				
				//如果购物车里的商品name = 点击数据商品name 则返回此元素下标
				let index = this.carData.findIndex(ev => ev.productName === item2.productName);
				
				//如果购物车不存在相同的商品
				if(index !== -1) {  
					//存在相同的商品则数量叠加
					this.carData[index].num++ 
				    
				} else { 
					let newItem = { ...item2, num: 1 }; // 复制商品对象并添加数量属性
					this.carData.push(newItem)    //把商品追加进购物车
				}
				
				//更新总数与总价
				this.allNum()
				this.allPrice()
				//显示购物车
				// this.isShowCar = true
									
			},
			
			// 减少商品数量
			Minus(item2) {
				let index = this.carData.findIndex(ev => ev.productName === item2.productName);
				if (this.carData[index].num > 1) {
			    this.carData[index].num--;
				} else {
			    // 如果数量为1，则从购物车中移除该商品
					this.carData.splice(index, 1);
				}
			  // 更新总数和总价
				this.allNum();
				this.allPrice();
			},
			
			allNum() {
				// 计算总数
				this.totalNum = this.carData.reduce((total, item2) => total + item2.num, 0);
			},
			allPrice() {
				// 计算总价
				this.totalPrice = this.carData.reduce((total, item2) => {return total + (item2.price * item2.num)}, 0).toFixed(2);
				this.totalPrice = parseFloat(this.totalPrice);
			},
			
			//增加数量
			clickAdd(index){					
				this.carData[index].num = this.carData[index].num + 1
				this.allNum()
				this.allPrice()
			},
			
			clickMinus(index){
				if(this.carData[index].num > 1){
					this.carData[index].num = this.carData[index].num - 1
				} else if(this.totalNum != 1 && this.carData[index].num == 1){
					this.carData[index].num = this.carData[index].num - 1
					this.carData.splice(index,1) //从数组删除元素
				} else if (this.totalNum == 1 && this.carData[index].num == 1){
					this.carData = [];
					this.totalNum = 0;
					this.totalPrice = 0;
					this.isShowList = !this.isShowList
					this.isShowCarMark = !this.isShowCarMark
				}
				this.allNum()
				this.allPrice()
			},
			//清空购物车
			empty() {
				this.carData = [];
				// 重置购物车总数和总价
				this.totalNum = 0;
				this.totalPrice = 0;
				this.isShowList = !this.isShowList
				this.isShowCarMark = !this.isShowCarMark
				this.allNum();
				this.allPrice();
			},
			
			
			
			//结算
			goToSettle() {
			    if (this.totalNum > 0) {
					
					const carDataStr = JSON.stringify(this.carData);
					
					uni.showLoading({
					title: '正在提交订单...',
					mask: true
				});
				// console.log('购物车数据:', this.carData);
				
				// 将carData存储到本地存储
				    uni.setStorage({
				      key: 'carData',
				      data: this.carData,
				      success: () => {
				        // 执行页面跳转
				        uni.navigateTo({
				          url: '/pages/pharmacy/orderSubmission'
				        }).then(() => {
				          // 页面跳转成功后，隐藏加载提示
				          uni.hideLoading();
				        }).catch((error) => {
				          // 页面跳转失败，显示失败提示
				          uni.hideLoading(); 
				          uni.showToast({
				            title: '提交订单失败，请重试',
				            icon: 'none'
				          });
				          console.error('页面跳转失败:', error);
				        });
				      },
				      fail: (error) => {
				        // 存储失败提示
				        uni.hideLoading(); 
				        uni.showToast({
				          title: '存储购物车数据失败，请重试',
				          icon: 'none'
				        });
				        console.error('存储失败:', error);
				      }
				    });
				  } else {
				    uni.showToast({
				      title: '购物车为空，无法结算',
				      icon: 'none'
				    });
				  }
			  },
		}
	}
</script>

<style>
	page {
		background-color: rgb(237, 240, 249);
		width: 100%;
		max-width: 100%;
	}
</style>
<style scoped lang="scss">
	.page {
		width: 100%;
		// height: auto; // 使用自适应高度
		height: 100vh; // 设置最小高度为视窗高度
		// overflow: hidden; // 防止内容溢出
		bottom: 0;
	}
	
	.my-top {
		// position: fixed;
		// background-color: #ffffff;
		// z-index: 999;
		height: 40upx;
		padding: 10upx 0;
		margin-left: 10upx;
		margin-bottom: 25upx;
	}

	.commodity-box {
		overflow: hidden;
		width: 100%;
		display: flex;
		
		.title{
			padding-left: 20upx;
			padding-bottom: 20upx;
			margin-bottom: 10upx;
			font-size: 32upx;
			// border-bottom: 0.5upx solid #8a8a8a;
		}
 
		.scroll-title-Y {
			width: 120upx;
			height: 100vh;
			background-color: #f7f4f8;
 
			.commodity-classify {
				width: 100%;
				height: 100upx;
				line-height: 100upx;
				color: #646464;
				font-size: 26upx;
				padding-left: 30upx;
				padding-right: 10upx;
			}
 
			.bg {
				color: #b8d9e7;
				background-color: #fff;
				position: relative;
			}
 
			.bg::before {
				content: '';
				width: 10upx;
				height: 30upx;
				background-color: #b8d9e7;
				border-radius: 2upx;
				position: absolute;
				left: 1%;
				top: 50%;
				transform: translateY(-50%);
			}
		}
 
 
		.scroll-commodity-Y {
			flex: 1;
			height: 100%;
			background-color: #fff;
 
			.commodity-list {
				width: 100%;
				height: 100%;
				padding-top: 40upx;
				padding-bottom: 20upx;
				display: flex;
				flex-direction: column;
				position: relative; 
 
				.content-box {
					width: 100%;
					height: 95%;
				}
				
				.commodity-box-list {
					height: 230upx;
					border-bottom: 0.1upx solid #d3d3d3 ;
					margin-left: 20upx;
					margin-right: 15upx;
					padding-bottom: 10upx;
					margin-bottom: 5upx;
					display: flex;
				}
 
				.list-left{
					// border: 1upx red solid;
					position: relative;
					align-items: center;
					width: 175upx;
					height: 175upx;
					border-radius: 15upx;
					margin: 40upx 15upx
				}
				
				
				
				
				.list-right{
					position: relative;
					display: flex;
					flex-direction: column;
					flex: 1;
					width: 350upx;
					margin: 10upx 0upx 0upx 10upx;
					// letter-spacing: 2upx;
				}
				.list-right-head{
					// border: 1px solid red;
					width: 100%;
					margin: 5upx 2upx 10upx 0upx;
					
				}
				
				.drug-name{
					// border: 1px solid blue;
					width: 100%;
					text-align: left;
					font-weight: bold;
					font-size: 33upx;
					line-height: 1.1;
					white-space: pre-wrap;
				}
				
				
				.list-right-body{
					// border: 1upx solid #646464;
					width: 100%;
					height: 90upx;
					padding-left: 10upx;
					font-size: 32upx;
					white-space: pre-wrap;
					color: #a6a6a6;
					overflow: hidden;
					text-overflow: ellipsis;
				}
				
				.list-right-foot{
					width: 100%;
					position: absolute; //设置为绝对定位
					bottom: 0; //距离父容器底部0
					display: flex; // 设置为flex布局
					align-items: center; // 垂直方向上居中对齐
					justify-content: space-between;
				}
				
				.drug-price{
					width: 180upx;
					color: #df0000 ;
					height: 40upx;
					float: left;
				}
				
				.drug-price .price{
					font-size: 40upx;
					font-weight: bold;
					margin-top: 10upx;
				}
				
				.num-select{
					display: flex;
					flex-direction: row;
				}
				
				.drug-inventory{
					// border: 1px solid red;
					width: 50upx;
					height: 50upx;
					margin-top: 10upx;
					margin-right: 5upx;
					margin-left: 5upx;
					float: right;
				}
				
				.drug-inventory image{
					// border: 1px solid red;
					width: 50upx;
					height: 50upx;
				}
				
				
				
				
			}
		}
	}
	
	.car{
		// border: 1upx solid red;
		display: flex;	
		flex-direction: row;
		align-items: center;	
		height: 100upx;
		width: 100%;
		position: fixed;	
		bottom: 0;
		background-color:#ffffff ;
		z-index: 79;
	}
	.car-img-back{
		display: flex;
		flex-direction: row;
		align-items: center;
		justify-content: center;	
		height: 100upx;
		width: 100upx;
		position: fixed;
		bottom: 35upx;
		left: 30upx;
		background-color: #c7dcef;
		border-radius: 50%;
		z-index: 79;
	}
	.car-img{
		height: 60upx;
		width: 60upx;
	}
	.car-left{
		/* 平均分布元素,父元素display: flex; 子元素flex:1; */
		flex: 1;
	}
	.car-pice{	
		padding-left: 160upx;
		font-size: 34upx;
		font-weight: 700;
	}
	.car-num{
		display: flex;
		flex-direction: row;
		align-items: center;
		justify-content: center;
		height: 30upx;
		width: 30upx;
		position: fixed;
		bottom: 100upx;
		left: 100upx;
		color: #ffffff;
		background-color: #ff0000;
		border-radius: 50%;
		z-index: 79;
	}
	.car-num-text{
		font-size: 20upx;
	}
	.car-right{
		/* 平均分布元素,父元素display: flex; 子元素flex:1; */
		height: 100upx;
		width: 200upx;
		justify-content: space-between;
	}
	.car-text{	
		height: 100upx;
		width: 200upx;
		line-height: 100upx;
		text-align: center;
		background-color: #c7dcef;
		color: #ffffff;
	}
	
	.car-list{
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		max-height: 550upx;
		padding-top: 10upx;
		width: 100%;
		position: fixed;
		bottom: 100upx;
		background-color: #ffffff;	
		border-radius: 10px 10px 0px 0px;
		z-index: 78;
	}
	
	.shop_text{
		height: 40upx;
		width: 100%;
		display: flex;
		position: relative;
		flex-direction: row;
		padding-top: 10upx;
		padding-bottom: 10upx;
		border-bottom: 0.8upx solid #8a8a8a;
	}
	
	.shop_text_left{
		margin-left: 35upx;
		margin-right: 395upx;
		float: left;
		font-size: 27upx;
	}
	
	.shop_text_right{
		font-size: 27upx;
		color: #8a8a8a;
	}
	
	.car-container {
		display: flex;
		flex-direction: column;
		width: 100%;
	}
	.car-box {
		width: 100%;
		height: 120upx;
		display: flex;
		flex-direction: row;
		align-items: center;
		padding: 20upx 10upx;
		border-bottom: solid #f4f4f4 1px;
	}
	.car-menu-image {
		width: 100upx;
		height: 100upx;
		margin-left: 35upx;
	}
	.car-menu-name {
		font-weight: normal;
		font-size: 28upx;
		margin-bottom: 10upx;
	}
	.car-menu-explain{
		font-size: 20upx;
		margin-bottom: 10upx;
		/* 下方四项配合使用,超出范围的显示... */
		width: 400upx;
		overflow: hidden;
		text-overflow: ellipsis;  
		white-space: nowrap;
	}
	.car-menu-ps{
		display: flex;
		flex-direction: row;
		justify-content: space-between; /*两边对齐*/	
	}
	.car-menu-price{
		font-size: 26upx;
		font-weight: 600;
	}
	.car-num-select{	
		display: flex;
		flex-direction: row;
		width: 160upx;
		height: 36upx;	
	}
	
	/* 遮罩层 */
	.car-mark{
		position: fixed;
		left:0;
		top:0;
		width:100%;
		height:100%;
		z-index:77;
		background-color: rgba(0, 0, 0, 0.4);
		transition: all 0.3s ease-in 0s;
	}
</style>