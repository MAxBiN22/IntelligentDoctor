<template>
	<view style="overflow: auto;" class="">
		<view class="address_Time">
			<view class="address">
				<view class="">
					演示校区（请配置实际配送地址）
				</view>
				<view class="youjiantou1">
					<image style="width: 40upx;height: 40upx;" src="../../static/shop/youjiantou.png" mode="aspectFit"></image>
				</view>
			</view>
			
			<view class="name_tel">
				<view class="name">
					演示用户
				</view>
				<view class="tel">
					00000000000
				</view>
			</view>
			
			<view class="deliveryTime">
				<view class="left-box">
					<view class="">
						送达时间
					</view>
					<view class="left-box1">
						可预订
					</view>
				</view>
				
				<view class="right-box">
					<view class="right-box1">
						立即送出 <!-- {{}} -->
					</view>
					<view class="youjiantou">
						<image style="width: 30upx;height: 30upx;" src="../../static/shop/youjiantou.png" mode="aspectFit"></image>
					</view>
				</view>
				
			</view>
			
		</view>
	
		<view class="productInformation">
			<view class="car-box" v-for="(item, index) in receivedCarData" :key="index">
				<view class="car-left-image" style="width: 23%;">
					<image class="car-menu-image" :src="item.picture" mode=""></image>
				</view>
				<view class="car-right-text" style="width: 73%;">
					<view class="text-right">
						<view class="car-menu-name">{{item.productName}}</view>
						<view class="car-menu-explain">{{item.intro}}</view>
					</view>
					
					<view class="car-menu-ps">
						<view class="car-menu-price" >¥ {{item.price}}</view>
						<view class="car-num-select" >
							<view> x{{item.num}} </view>
						</view>
						
					</view>
				</view>								
			</view>		
		</view>
		
		<view class="packingFee">
			<view class="packingFee-left-box">
				<view style="font-weight: 500;">打包费</view>
				<view >¥1.5</view>
			</view>
			<view class="packingFee-right-box">
				<view style="font-weight: 500;">配送费</view>
				<view >¥1</view>
			</view>
			
		</view>
	
		<view class="actualPayment">
			<view class="actualPayment-box1">
				实付 ¥
			</view>
			<view class="actualPayment-box2">
				{{totalPrice}}
			</view>
		</view>
		
		<view class="remark">
			<view class="">
				备注
			</view>
			
			<view class="remark-right-box">
				<view class="remark-text" @click="goToRemark">
					{{remark}} <!-- 可添加备注信息 --> 
				</view>
				<view class="youjiantou" @click="goToRemark">
					<image style="width: 30upx;height: 30upx;" src="../../static/shop/youjiantou.png" mode="aspectFit"></image>
				</view>
			</view>
		</view>
		
		<view class="paymentMethods">
			支付方式
		</view>
		
		
		
		<!-- <view class="paymentMethods-icon"  v-for="(item,index) in radioItems" :key="index">
			<view  class="paymentMethods-icon-left-box">
				<view style="width: 55upx;height: 55upx;"><image style="width: 55upx;height: 55upx;" :src="item.url" mode="aspectFit"></image></view>
				<view class="name">{{item.name}}</view>
			</view>
			
			<view class="paymentMethods-icon-right-box">
				<radio-group class="uni-list" @change="radioChange">
					<label class="uni-list-cell uni-list-cell-pd" >
						<view>
							<radio :id="item.name" :value="item.name" :checked="item.checked"></radio>
						</view>
					</label>
				</radio-group>
				
			</view>
		</view> -->
		
		
		<radio-group class="uni-list" @change="radioChange">
			<label class="uni-list-cell uni-list-cell-pd" v-for="(item,index) in radioItems" :key="index">
				
				<view class="paymentMethods-icon">
					<view  class="paymentMethods-icon-left-box">
						<view style="width: 55upx;height: 55upx;"><image style="width: 55upx;height: 55upx;" :src="item.url" mode="aspectFit"></image></view>
						<view class="name">{{item.name}}</view>
					</view>
					
					<view class="paymentMethods-icon-right-box">
						<radio :id="item.name" :value="item.name" :checked="item.checked"></radio>
					</view>
					
				</view>
				
			</label>
		</radio-group>
		
		
		
		<view class="pay">
			<view class="pay-left">
				<view class="pay-pice">¥ {{totalPrice}}</view>
			</view>
			<view class="pay-right">
				<view class="pay-text" @click="goToPay">立即支付</view>	
			</view>			 
		</view>
		
		
		<view style="height: 140upx;width: 100%;background-color: transparent;" class="">
			
		</view>
		
	</view>
</template>

<script>
export default {
	 data() {
		return {
			receivedCarData: [],
			totalPrice:0,
			remark: '',
			radioItems: [
				{
					id:0,
					name: '校园一卡通',
					checked: true,
					url:'../../static/shop/yikatong.png'
				},
				{
					id:1,
					name: '微信',
					url:'../../static/shop/wechatPay.png'
				},
				
			],
		};
	},
	  onLoad() {
		// 获取存储的carData
		    uni.getStorage({
		      key: 'carData',
		      success: (res) => {
		        this.receivedCarData = res.data;
				this.allPrice()
		        console.log('接收到的购物车数据:', this.receivedCarData);
		      },
		      fail: (error) => {
		        console.error('获取存储的carData失败:', error);
		        uni.showToast({
		          title: '获取购物车数据失败，请重试',
		          icon: 'none'
		        });
		      }
		    });
			
		
	},
	methods:{
		allPrice() {
			// 计算总价
			this.totalPrice = this.receivedCarData.reduce((total, item2) => {return total + (item2.price * item2.num)}, 0).toFixed(2);
			this.totalPrice = parseFloat(this.totalPrice);
		},
		
		goToRemark() {
			// 跳转到新页面，并传递当前页面的路由信息
		      uni.navigateTo({
		        url: '/pages/pharmacy/remark?route=' + encodeURIComponent(JSON.stringify(this.$route))
		      });
		    },
		    // 接收从新页面返回的备注数据
		receiveRemark(remark) {
		  this.remark = remark;
		},
		
		
		radioChange: function(e) {
			var checked = e.target.value
			var changed = {}
			for (var i = 0; i < this.radioItems.length; i++) {
				if (checked.indexOf(this.radioItems[i].name) !== -1) {
					changed['radioItems[' + i + '].checked'] = true
				} else {
					changed['radioItems[' + i + '].checked'] = false
				}
			}
		}
		
		
	}
};
</script>

<style>
	page{
		background-image: linear-gradient(to bottom, #c7dcef 10%, #e7e7e7 30%);
		width: 100%;
	}
	
	.address_Time{
		/* border: 1upx solid red; */
		background-color: #ffffff;
		border-radius: 10upx;
		height: 300upx;
		margin-top: 40upx;
		margin-left: 20upx;
		margin-right: 20upx;
		display: flex;
		flex-direction: column;
		position: relative;
	}
	
	.address{
		padding-top: 15upx;
		padding-left: 25upx;
		padding-right: 25upx;
		display: flex;
		flex-direction: row;
		font-size: 38upx;
		font-weight: 550;
		line-height: 1.3;
	}
	
	.youjiantou1{
		margin-left: 12upx;
		display: flex;
		align-items: flex-end;
	}
	
	.name_tel{
		display: flex;
		flex-direction: row;
		padding-top: 5upx;
		padding-left: 20upx;
		color: #707070;
	}
	
	.name{
		margin-right: 12upx;
		padding-left: 20upx;
		align-items: center;
	}
	
	.deliveryTime{
		width: 98%;
		display: flex;
		position: absolute;
		bottom: 0;
		flex-direction: row;
		padding-left: 30upx;
		padding-bottom: 30upx;
		font-size: 35upx;
		letter-spacing: 3upx;
	}
	
	.left-box{
		display: flex;
		flex-direction: row;
	}
	
	.left-box1{
		margin-top: 5upx;
		margin-left: 10upx;
		height: 35upx;
		width: 100upx;
		padding-top: 5upx;
		background-color: #c7dcef;
		text-align: center;
		align-items: center;
		border-radius: 100upx;
		font-size: 25upx;
		color: #ffffff;
	}
	
	.right-box{
		display: flex;
		flex-direction: row;
		float: right;
		position: absolute;
		right: 50upx; 
	}
	
	.right-box1{
		align-items: center;
		font-size: 30upx;
	}
	
	
	.productInformation{
		/* border: 1upx solid red; */
		background-color: #ffffff;
		border-top-left-radius: 10upx;
		border-top-right-radius: 10upx;
		/* height: 500upx; */
		margin-top: 15upx;
		margin-left: 20upx;
		margin-right: 20upx;
		display: flex;
		flex-direction: column;
	}
	
	.car-box {
		width: 98%;
		height: 120upx;
		display: flex;
		flex-direction: row;
		align-items: center;
		padding: 20upx 10upx;
	}
	.car-menu-image {
		width: 100upx;
		height: 100upx;
		margin-left: 35upx;
	}
	
	.car-right-text{
		display: flex;
		flex-direction: row;
	}
	
	.text-right{
		display: flex;
		flex-direction: column;
		width: 83%;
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
		width: 12%;
		display: flex;
		flex-direction: column;
		position: absolute;
		right: 40upx;
		text-align: right;
		
	}
	.car-menu-price{
		font-size: 30upx;
		font-weight: 600;
	}
	.car-num-select{	
		color: #888888;
		height: 36upx;
		margin-right: 10upx;
		font-size: 28upx;
		text-align: center;
	}
	
	.packingFee{
		background-color: #ffffff;
		height: 100upx;
		margin-top: 5upx;
		margin-left: 20upx;
		margin-right: 20upx;
		padding-top: 20upx;
		padding-bottom: 10upx;
		padding-right: 20upx;
		display: flex;
		flex-direction: column;
	}
	
	.packingFee-left-box{
		display: flex;
		flex-direction: row;
		padding-left: 20upx;
		font-size: 30upx;
		font-weight: 600;
		letter-spacing: 4upx;
		line-height: 1.5;
		justify-content: space-between;
	}
	
	.packingFee-right-box{
		display: flex;
		flex-direction: row;
		padding-left: 20upx;
		font-size: 30upx;
		font-weight: 600;
		letter-spacing: 4upx;
		line-height: 1.5;
		justify-content: space-between;
	}

	.actualPayment{
		background-color: #ffffff;
		height: 50upx;
		margin-top: 5upx;
		margin-left: 20upx;
		margin-right: 20upx;
		padding-top: 20upx;
		padding-bottom: 20upx;
		padding-right: 20upx;
		display: flex;
		flex-direction: row;	
		justify-content: flex-end;
	}
	
	.actualPayment-box1{
		display: flex;
		font-size: 26upx;
		font-weight: 500;
		letter-spacing: 4upx;
		padding-top: 18upx;
		padding-right: 5upx;
	}
	
	.actualPayment-box2{
		display: flex;
		font-size: 40upx;
		font-weight: 600;
		letter-spacing: 4upx;
		padding-top: 5upx;
	}
	
	.remark{
		background-color: #ffffff;
		height: 50upx;
		margin-top: 15upx;
		margin-left: 20upx;
		margin-right: 20upx;
		padding-left: 20upx;
		padding-top: 20upx;
		padding-bottom: 20upx;
		padding-right: 20upx;
		display: flex;
		flex-direction: row;
		align-items: center;
		font-size: 35upx;
		letter-spacing: 3upx;
		border-radius: 10upx;
	}
	
	.remark-right-box{
		display: flex;
		flex-direction: row;
		float: right;
		position: absolute;
		right: 50upx; 
		align-items: center;
	}
	
	.remark-text{
		width: 280upx;
		text-align: right;
		align-items: center;
		font-size: 30upx;
		color: #acacac;
		overflow: hidden;         
		white-space: nowrap;      
		text-overflow: ellipsis; 
	}
	
	.paymentMethods{
		background-color: #ffffff;
		height: 50upx;
		margin-top: 15upx;
		margin-left: 20upx;
		margin-right: 20upx;
		padding-left: 20upx;
		padding-top: 20upx;
		padding-bottom: 20upx;
		padding-right: 20upx;
		display: flex;
		flex-direction: row;
		align-items: center;
		font-size: 35upx;
		letter-spacing: 3upx;
		border-top-left-radius: 10upx;
		border-top-right-radius: 10upx;
		margin-bottom: 5upx;
	}
	
	.paymentMethods-icon{
		background-color: #ffffff;
		height: 50upx;
		margin-left: 20upx;
		margin-right: 20upx;
		padding-left: 20upx;
		padding-top: 20upx;
		padding-bottom: 20upx;
		padding-right: 20upx;
		display: flex;
		flex-direction: row;
		align-items: center;
		font-size: 35upx;
		letter-spacing: 3upx;
	}
	
	.paymentMethods-icon:last-child{
		border-bottom-left-radius: 10upx;
		border-bottom-right-radius: 10upx;
	}
	
	.paymentMethods-icon-left-box{
		display: flex;
		flex-direction: row;
	}
	
	.paymentMethods-icon-right-box{
		display: flex;
		flex-direction: row;
		float: right;
		position: absolute;
		right: 40upx; 
		align-items: center;
	}
	
	.pay{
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
	
	.pay-left{
		/* 平均分布元素,父元素display: flex; 子元素flex:1; */
		flex: 1;
	}
	.pay-pice{	
		padding-left: 40upx;
		font-size: 45upx;
		font-weight: 700;
	}
	.pay-num{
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
	.pay-num-text{
		font-size: 20upx;
	}
	.pay-right{
		/* 平均分布元素,父元素display: flex; 子元素flex:1; */
		height: 100upx;
		width: 200upx;
		justify-content: space-between;
	}
	
	.pay-text{
		height: 100upx;
		width: 200upx;
		line-height: 100upx;
		text-align: center;
		background-color: #c7dcef;
		color: #ffffff;
	}
	
</style>
