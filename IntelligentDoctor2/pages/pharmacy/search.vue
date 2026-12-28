<template>
	<view>
		<!-- 搜索 -->
		<view>
			<!-- 搜索框 -->
			<view  class="my-top">
				<u-search placeholder="药品查询" shape="round" focus="true" v-model="searchContent" clearabled="true"
					@clear="clear" @change="fuzzySearch(searchContent,productData)" @search="search(searchContent)" @custom="search"
					@focus="searching" @blur="unSearching" height="30px"></u-search>
			</view>
			<!-- 搜索提示栏 -->
			<view v-for="(item,index) in searchResult" :key="index" v-show="searchFocus" class="search-list">
				<view v-if="item.productname" @click="search(item)" style="display: flex;width: 100vw;">
					<uni-icons type="search" size="20"></uni-icons>
					<view >
						{{item.productname}}
					</view>
				</view>
				<view v-else-if="item.typename" @click="search(item)" style="display: flex;width: 100vw;">
					<uni-icons type="search" size="20"></uni-icons>
					<view >
						{{item.typename}}
					</view >
				</view>
				
			</view>
		</view>
		<!-- 显示搜索出的商品 -->
		<view v-show="!searchFocus && searchProduct">
			<view v-for="(item,index) in searchProduct" :key="index" style="display: flex;"  class="commodity-box-list">
				<view class="list-left">
					<u-image width="90px" height="90px" radius="8px" :src="item.picture"></u-image>
				</view>
				<view style="flex-direction: column;" class="list-right">
					
					<view class="list-right-head">
						<view class="drug-name">
							{{item.productname}} 
						</view>
						
					</view>
					<view class="list-right-body" style="">
						{{item.intro}}
					</view>
					<view class="list-right-foot">
						<view class="drug-price">
							<text class="">￥</text> 
							<text class="price"> {{item.price}} </text>
						</view>
						<view class="drug-inventory">
							库存 {{ item.stock}}
						</view>
					</view>
					
					<!-- <view>
						{{item.productname}}
					</view>
					<view>
						库存：{{item.stock}}
					</view> -->
				</view>
				
			</view>
		</view>
	</view>
</template>

<script>
	import config from '@/config.js'
	const baseUrl = config.baseUrl
	export default {
		data() {
			return {
				searchFocus: false,
				searchContent: '',
				searchResult: [],
				productData: [],
				productType:[],
				searchProduct: []
			}
		},
		onReady() {

		},
		onLoad() {

		},
		created() {
			this.getProductType()
			this.getAllProduct()
		},
		methods: {
			getProductType() {
				var that = this
				uni.request({
					url: baseUrl + '/product/getProductType',
					method: 'GET',
					success(res) {
						that.productType = res.data.data
						console.log('productType',that.productType)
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
			getAllProduct() {
				var that = this
				uni.request({
					url: baseUrl + '/product/getAllProduct',
					method: 'GET',
					success(res) {
						that.productData = res.data.data
						console.log('productData', that.productData)
					}
				})
			},
			clear() {
				this.searchContent = ''
			},
			// 计算两个字符串之间的编辑距离，即Levenshtein距离
			levenshteinDistance(a, b) {
				// 如果字符串 a 为空，返回字符串 b 的长度
				if (a.length === 0) return b.length;

				// 如果字符串 b 为空，返回字符串 a 的长度
				if (b.length === 0) return a.length;

				// 初始化编辑距离矩阵，矩阵的第一列为 0 到 b.length
				const matrix = [];
				for (let i = 0; i <= b.length; i++) {
					matrix[i] = [i];
				}

				// 矩阵的第一行为 0 到 a.length
				for (let j = 0; j <= a.length; j++) {
					matrix[0][j] = j;
				}

				// 填充编辑距离矩阵
				for (let i = 1; i <= b.length; i++) {
					for (let j = 1; j <= a.length; j++) {
						if (b.charAt(i - 1) === a.charAt(j - 1)) {
							// 字符相等，取左上角的值
							matrix[i][j] = matrix[i - 1][j - 1];
						} else {
							// 字符不相等，取左上角、左、上三个方向的最小值加 1
							matrix[i][j] = Math.min(
								matrix[i - 1][j - 1] + 1,
								matrix[i][j - 1] + 1,
								matrix[i - 1][j] + 1
							);
						}
					}
				}

				// 返回编辑距离矩阵的右下角值，即两个字符串的编辑距离
				return matrix[b.length][a.length];
			},

			// 模糊搜索函数，根据关键词在数据集中进行模糊匹配
			fuzzySearch(keyword, data) {
				if (keyword != '') {
					//商品
					const result1 = data.filter(item => item.productname.includes(keyword))//关键词
					// 使用编辑距离小于 3 作为匹配条件，可以根据实际需求调整阈值
					const result2 = data.filter(item => this.levenshteinDistance(item.productname, keyword) < 3);//模糊
					
					//商品类型
					const result3 = this.productType.filter(item => item.typename.includes(keyword))//关键词
					const result4 = this.productType.filter(item => this.levenshteinDistance(item.typename, keyword) < 2);//模糊
					
					//变为set类，便于求并集
					const set1 = new Set(result1);
					const set2 = new Set(result2);
					const set3 = new Set(result3);
					const set4 = new Set(result4);
					const resultSet = new Set([...set1, ...set2,...set3,...set4]);
					this.searchResult = Array.from(resultSet);
				} else {
					this.searchResult = []
					this.searchProduct = []
				}
			},
			search(item){
				var that = this
				console.log('search执行')
				if(item.productname){//查询产品
					this.searchContent = item.productname
					const result1 = this.productData.filter(item => item.productname.includes(this.searchContent))
					const result2 = this.productData.filter(item => item.intro.includes(this.searchContent))
					const set1 = new Set(result1);
					const set2 = new Set(result2);
					const resultSet = new Set([...set1, ...set2]);
					this.searchProduct = Array.from(resultSet);
					console.log('searchProduct',this.searchProduct)
				}else if(item.typename){
					this.searchContent = item.typename
					uni.request({
						url: baseUrl + '/product/getProductByType',
						method:'GET',
						data:{
							typeid : item.typeid
						},
						success(res) {
							that.searchProduct = res.data.data
						}
					})
					console.log('searchProduct',this.searchProduct)
				}else{
					if(this.searchContent != ''){
						const result1 = this.productData.filter(item => item.productname.includes(this.searchContent))
						const result2 = this.productData.filter(item => item.intro.includes(this.searchContent))
						const resultType = this.productType.filter(item => item.typename === this.searchContent);//模糊
						if(resultType != ''){
							var that = this
							uni.request({
								url: baseUrl + '/product/getProductByType',
								method:'GET',
								data:{
									typeid : resultType[0].typeid
								},
								success(res) {
									const result3 = res.data.data
									const set1 = new Set(result1);
									const set2 = new Set(result2);
									const set3 = new Set(result3);
									const resultSet = new Set([...set1, ...set2,...set3]);
									that.searchProduct = Array.from(resultSet);
									console.log('searchProduct',that.searchProduct)
								}
							})
						}else{
							const set1 = new Set(result1);
							const set2 = new Set(result2);
							const resultSet = new Set([...set1, ...set2]);
							this.searchProduct = Array.from(resultSet);
							console.log('searchProduct',this.searchProduct)
						}
						
						
					}else{
						this.searchProduct = this.productData
					}
				}
			},
			// 聚焦搜索框时
			searching(){
				this.searchFocus = true
			},
			unSearching(){
				this.searchFocus = false
			}
		}
	}
</script>


<style>
	page {
		background-color: rgb(237, 240, 249);
		max-width: 100%;
	}
</style>
<style>
	.my-top {
		height: 40upx;
		padding: 10upx 0;
		margin-left: 10upx;
		margin-bottom: 25upx;
	}
	
	.search-list{
		/* background-color: #ffffff; */
		display: flex;
		align-items: center;
		height: 80upx;
		padding-left: 10upx ;
		margin-left: 10upx;
		margin-right: 10upx;
		border-bottom: 0.1upx solid #d3d3d3 ;
		
	}
	
	
	.commodity-box-list {
		height: 255upx;
		background-color: #ffffff;
		height: 230upx;
		/* border: 0.1upx solid #d3d3d3 ; */
		/* box-shadow: 3upx 0upx 22upx rgba(51, 51, 51, 0.12); */
		border-radius: 15upx;
		margin-top: 15upx;
		margin-left: 15upx;
		margin-right: 15upx;
		padding-bottom: 0upx;
		padding-right: 15upx;
		display: flex;
	}
	 
	.list-left{
		/* align-items: center; */
		width: 170upx;
		border-radius: 15upx;
		margin: 20upx 15upx
	}
	
	
	.list-right{
		display: flex;
		flex-direction: column;
		flex: 1;
		width: 350rpx;
		margin: 10upx 5upx 0upx 10upx;
		// letter-spacing: 2upx;
	}
	.list-right-head{
		// border: 1px solid red;
		width: 100%;
		margin: 5upx 2upx 10upx 0upx;
		// border-bottom: 2upx solid #646464;
		
	}
	
	.drug-name{
		// border: 1px solid blue;
		width: 100%;
		/* height: 75upx; */
		text-align: left;
		font-weight: bold;
		font-size: 35upx;
		line-height: 1.1;
		white-space: pre-wrap;
	}
	
	
	.list-right-body{
		// border: 1upx solid #646464;
		width: 100%;
		/* height: 120upx; */
		padding-left: 10upx;
		font-size: 32upx;
		white-space: pre-wrap;
		color: #a6a6a6;
		overflow: hidden;
		text-overflow: ellipsis;
	}
	
	.list-right-foot{
		// border: 1px solid green;
		// align-self: flex-end;
		margin-bottom: 5upx;
		margin-top: auto;
	}
	
	.drug-price{
		// border: 1px solid red;
		// width: 80upx;
		color: #df0000 ;
		height: 40upx;
		float: left;
	}
	
	.drug-price .price{
		font-size: 40upx;
		
		font-weight: bold;
		margin-top: 10upx;
	}
	
	.drug-inventory{
		// border: 1px solid red;
		// width: 120upx;
		height: 40upx;
		float: right;
		margin-top: 10upx;
		text-align: left;
	}
</style>