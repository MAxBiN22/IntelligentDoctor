<template>
	<view>
		<view>
			<u-subsection mode="subsection" :list="list" :current="curNow" @change="sectionChange()" fontSize="32" bold="false"></u-subsection>
		</view>
		<view>
			<view v-if="curNow === 0">
				<u-list  >
					<u-list-item v-for="(item, index) in productType" :key="index">
						<u-cell :title="item.typename" isLink="true" @click="openType(item)">
						</u-cell>
					</u-list-item>
					<view>
						<button @click="openType()">添加商品类型</button>
					</view>
				</u-list>
				<u-popup :show="showType" mode="center"  @close="closeType" round="20" closeable="true">
					<view style="width: 80vw;margin: 20px;" >
						<u--form labelPosition="left" >
							<u-form-item label="类型名" labelWidth="80px">
								<view style="width: 60%;">
									<u-input  v-model="updateType.typename" border="none"></u-input>
								</view>
							</u-form-item>
						</u--form>
						<view style="display: flex;justify-content: center;margin-top: 10px;" v-if="isUpdate">
							<view style="margin-left: -20px;">
								<button size="mini" type="warn" @click="determineDeleteType()">删除</button>
							</view>
							<view style="margin-left: 40px;">
								<button size="mini" type="primary" @click="updateTypeSubmit()">保存</button>
							</view>
						</view>
						<view style="display: flex;justify-content: center;margin-top: 10px;" v-else>
							<button type="primary" @click="insertType()">添加</button>
						</view>
					</view>
				</u-popup>
			</view>
			<view v-else>
				<u-collapse
					accordion="true"
					v-for="(item,index) in product"
					:key="index"
				>
					<u-collapse-item :title="item.productName" name="Docs guide" >
						<view style="display: flex;width: 100vw;flex-direction: row;">
							<view>
								<u-image width="90px" height="90px" :src="item.picture"></u-image>
							</view>
							<view style="margin-left: 20px;width: 50%;">
								<view style="display: flex;">
									<view style="color: black;">
										库存：
									</view>
									{{item.stock}}
								</view>
								<view style="display: flex;">
									<view style="color: black;">
										单价：
									</view>
									{{item.price}}
								</view>
								<view style="display: flex;">
									<view style="color: black;">
										商品类型：
									</view>
									{{item.typeName}}
								</view>
								<view >
									<view style="color: black;">
										商品简介：
									</view>
									<view style="white-space: nowrap;overflow: hidden;text-overflow: ellipsis;">
										{{item.intro}}
									</view>
								</view>
							</view>
							<view style="display: flex;justify-content: center;align-items: center;flex-direction: column;">
								<u-button type="primary" @click="openProduct(item)">操作</u-button>
							</view>
						</view>
				    </u-collapse-item>
				    
				</u-collapse>
				<view >
					<button  @click="openProduct()">添加商品</button>
				</view>
				<u-popup :show="show" mode="center"  @close="closeProduct" round="20" closeable="true" >
					<view style="width: 80vw;margin: 20px;">
						<u--form labelPosition="left" >
							<u-form-item label="商品名" labelWidth="80px" borderBottom>
								<view style="width: 60%;">
									<u-input v-model="updateData.productName" border="none"></u-input>
								</view>
								
							</u-form-item>
							<u-form-item label="库存" labelWidth="80px" borderBottom>
								<view style="width: 60%;">
									<u-input v-model.number="updateData.stock" border="none"></u-input>
								</view>
							</u-form-item>
							<u-form-item label="单价" labelWidth="80px" borderBottom>
								<view style="width: 60%;">
									<u-input v-model.number="updateData.price" border="none"></u-input>
								</view>
							</u-form-item>
							<u-form-item label="简介" labelWidth="80px" borderBottom>
								<view style="width: 60%;">
									<u--textarea v-model="updateData.intro" autoHeight="true"  maxlength="36" count="true"></u--textarea>
								</view>
							</u-form-item>
							<u-form-item label="商品类型" labelWidth="80px" borderBottom>
								<view style="width: 80%;display: flex;">
									<u-input v-model="updateData.typeName" disabled="true" disabledColor="#ffffff" border="none"></u-input> 
									<u-icon name="arrow-right" @click="showType = true"></u-icon>
								</view>
							</u-form-item>
							<u-form-item label="图片" labelWidth="80px" borderBottom>
								<view >
									<button style="height: 90px;width: 90px;padding: 0;margin: 0;" @click="getProductPicture">
										<u--image width="90px" height="90px" :src="updateData.picture"></u--image>
									</button>
								</view>
							</u-form-item>
						</u--form>
						<u-action-sheet :show="showType" :actions="productTypeSelect" title="请选择类型" @close="showType = false" @select="typeSelect"></u-action-sheet>
						<view v-if="isUpdate" style="display: flex;justify-content: center;margin-top: 20px;">
							<view style="margin-left: -20px;">
								<button @click="deleteProduct" type="warn">删除</button>
							</view>
							<view style="margin-left: 40px;">
								<button @click="updateSubmit" type="primary">保存</button>
							</view>
						</view>
						<view v-else>
							<button @click="insertProduct" >添加</button>
						</view>
					</view>
				</u-popup>
			</view>
		</view>
	</view>
		
</template>

<script>
	import config from '@/config'
	const baseUrl = config.baseUrl
	export default {
		data(){
			return{
				list:['商品类型','商品'],
				curNow:0,
				productType:[],
				product:[],
				showType:false,
				show:false,
				showType:false,
				updateType:{
					typeid:'',
					typename:''
				},
				updateData:{//请注意：后端返回的product数据和productType数据中的一些属性大小写不同
					productID:'',
					productName:'',
					stock:'',
					price:'',
					intro:'',
					typeID:'',
					typeName:'',
					picture:''
				},
				productTypeSelect:[],
				isUpdate : true,
				userInfo:{}
			}
		},
		created() {
			this.userInfo = uni.getStorageSync('userInfo')
			this.getProductType()
			this.getProduct()
		},
		methods: {
			sectionChange(index) {
				this.curNow = index;
				// if(this.curNow == 1){
				// 	this.getProduct()
				// }else{
				// 	this.getProductType()
				// }
			},
			getProduct(){
				const that = this
				uni.request({
					url: baseUrl + '/product/getAllProductWithType',
					method:'GET',
					success(res) {
						that.product = res.data.data
					}
				})
			},
			getProductType(){
				const that = this
				uni.request({
					url: baseUrl + '/product/getProductType',
					method:'GET',
					success(res) {
						that.productType = res.data.data
						that.productTypeSelect = []
						that.getProductTypeSelect()
					}
				})
			},
			openType(e){
				if(e){
					this.updateType = JSON.parse(JSON.stringify(e))
					this.isUpdate = true
				}else{
					this.isUpdate = false
				}
				this.showType = true
			},
			openProduct(e) {
				if(e){
					this.updateData = JSON.parse(JSON.stringify(e))
					this.isUpdate = true
				}else{
					this.isUpdate = false
				}
				this.show = true
			},
			closeType(){
				this.updateType.typeid = ''
				this.updateType.typename = ''
				this.showType = false
			},
			closeProduct() {
				this.clearUpdateData()
				this.show = false
				// console.log('close');
			},
			clearUpdateData(){
				this.updateData.productName = ''
				this.updateData.stock = ''
				this.updateData.price = ''
				this.updateData.intro = ''
				this.updateData.picture = ''
				this.updateData.typeName = ''
				this.updateData.typeID = ''
				this.updateData.productID = ''
			},
			typeSelect(e){
				this.updateData.typeName = e.name
				for (var i = 0; i < this.productType.length; i++) {
					if(e.name === this.productType[i].typename){
						this.updateData.typeID = this.productType[i].typeid
					}
				}
			},
			getProductTypeSelect(){
				for (var i = 0; i < this.productType.length; i++) {
					this.productTypeSelect.push({name : this.productType[i].typename}) 
				}
			},
			getProductPicture(){
				var that = this
				uni.chooseImage({
					sourceType: ['camera', 'album'], // 可以选择拍照或从相册中选择图片
					success: function (res) {
					  console.log(res.tempFilePaths); // 选择的图片临时文件路径
					  that.updateData.picture = res.tempFilePaths[0]
					},
					fail: function (err) {
					  console.log(err);
					}
				});
			},
			// 修改商品类型
			updateTypeSubmit(){
				var that = this
				var token = uni.getStorageSync('token')
				uni.request({
					url: baseUrl + '/product/updateType',
					method:'PUT',
					data:{
						typeid: that.updateType.typeid,
						typename: that.updateType.typename
					},
					header:{
						'Authorization':token
					},
					success(res) {
						console.log('res.data',res.data)
						if(res.data.code === 20000){
							uni.showToast({
								title:res.data.message,
								icon:'success',
								duration:2000
							})
						}else{
							uni.showToast({
								title:res.data.message,
								icon:'error',
								duration:2000
							})
						}
						that.getProductType()
						that.getProduct()
						that.closeType()
						that.sendSystemMessage()//发送广播
					}
				})
			},
			// 商品修改
			updateSubmit(){
				var that = this
				var token = uni.getStorageSync('token')
				if(!that.updateData.picture){
					uni.showToast({
						title:'请导入图片',
						icon:'none',
						duration:2000
					})
					return false
				}
				if(!Number.isInteger(Number(this.updateData.stock))){//判断是否为整数类型
					uni.showToast({
						title:'库存数量必须为整数',
						icon:'none',
						duration:2000
					})
					return false
				}
				for (var i = 0; i < that.product.length; i++) {
					if(that.product[i].productID === that.updateData.productID){
						var index = i
					}
				}
				if(that.updateData.picture != that.product[index].picture){//判断是否改变了图片
					uni.getFileSystemManager().readFile({// 先将图片转换为base64
						filePath: that.updateData.picture,
						encoding:'base64',
						success: function(res){
							const base64Data = res.data
							that.updateProduct(base64Data)
						},
						fail: function(err){
							console.log(err)
						}
					})
				}else{
					that.updateProductWithoutPicture()//如果没有改变图片
				}
			},
			updateProduct(base64Data){
				var that = this
				var token = uni.getStorageSync('token')
				// 进行数据更新
				uni.request({
					url: baseUrl + '/product/update',
					data:{
						picture : base64Data,
						productname : this.updateData.productName,
						typeid : this.updateData.typeID,
						intro : this.updateData.intro,
						stock : this.updateData.stock,
						price : this.updateData.price,
						productid : this.updateData.productID
					},
					header:{
						'Authorization':token
					},
					method:'PUT',
					success(res) {
						console.log(res)
						uni.showToast({
							title:'保存成功',
							duration:2000,
							icon:'success'
						})
						that.getProduct()
						that.closeProduct()
						that.sendSystemMessage()//发送广播
					}
				})
			},
			updateProductWithoutPicture(){
				var that = this
				var token = uni.getStorageSync('token')
				console.log('typeID',this.updateData.typeID)
				// 进行数据更新
				uni.request({
					url: baseUrl + '/product/updateWithoutPicture',
					data:{
						productname : this.updateData.productName,
						typeid : this.updateData.typeID,
						intro : this.updateData.intro,
						stock : this.updateData.stock,
						price : this.updateData.price,
						productid : this.updateData.productID
					},
					header:{
						'Authorization':token
					},
					method:'PUT',
					success(res) {
						uni.showToast({
							title:'保存成功',
							duration:2000,
							icon:'success'
						})
						that.getProduct()
						that.closeProduct()
						that.sendSystemMessage()//发送广播
					},
					fail(err) {
						console.log(err)
					}
				})
			},
			// 在基础上加了判断，类型下是否有商品
			determineDeleteType(){
				var that = this
				var token = uni.getStorageSync('token')
				uni.showModal({
					title:'是否确认删除',
					success(res) {
						if(res.confirm){
							//为了防止删除的种类底下有一个或多个商品导致删除出错
							// 进行一个判断：查询是否有该类型的商品
							var productHaveTheType = false;
							for (var i = 0; i < that.product.length ;i++) {
								if(that.updateType.typeid === that.product[i].typeID){
									productHaveTheType = true
								}
							}
							if(productHaveTheType){//如果有一个或多个该类型的商品
								uni.showModal({
									title:'该类型下有一个或多个商品，确认以将其全部删除',
									success(res) {
										if(res.confirm){//确认删除,删除商品后再执行删除类型
											// 根据类型id删除所有拥有该类型id的商品
											uni.request({
												url: baseUrl + '/product/deleteProductByTypeId',
												header:{
													'Authorization' : token,
													'productTypeId': that.updateType.typeid
												},
												method:'DELETE',
												success(res) {
													if(res.data.code === 20000){
														// 根据类型id删除商品类型
														that.deleteType()
														uni.showToast({
															title:res.data.message,
															icon:'success',
															duration:2000
														})
													}else{
														uni.showToast({
															title:res.data.message,
															icon:'error',
															duration:2000
														})
													}
												}
											})
										}else if(res.cancel){
											uni.showToast({
												title:'取消删除',
												icon:'none',
												duration:2000
											})
										}
									}
								})
							}else{
								//该类型下没有商品的情况
								that.deleteType()
							}
						}else if(res.cancel){
							uni.showToast({
								title:'取消删除',
								icon:'none',
								duration:2000
							})
						}
					}
				})
			},
			// 根据类型id删除商品类型
			deleteType(){
				var that = this
				var token = uni.getStorageSync('token')
				uni.request({
					url: baseUrl + '/product/deleteTypeById',
					header:{
						'Authorization' : token,
						'productTypeId': that.updateType.typeid
					},
					method:'DELETE',
					success(res) {
						if(res.data.code === 20000){
							uni.showToast({
								title:res.data.message,
								duration:2000,
								icon:'success',
							})
						}else{
							uni.showToast({
								title:res.data.message,
								duration:2000,
								icon:'error'
							})
						}
						that.getProductType()
						that.getProduct()
						that.closeType()
						that.sendSystemMessage()//发送广播
					},
					fail(err) {
						console.log(err)
					}
				})
			},
			deleteProduct(){
				let that = this
				var token = uni.getStorageSync('token')
				
				uni.showModal({
					title:'是否确认删除',
					success(res) {
						if(res.confirm){
							uni.request({
								url: baseUrl + '/product/deleteProductById',
								header:{
									'Authorization' : token,
									'productid': that.updateData.productID
								},
								method:'DELETE',
								success(res) {
									console.log('res',res)
									uni.showToast({
										title:'删除成功',
										duration:2000,
										icon:'success'
									})
									that.getProduct()
									that.closeProduct()
									that.sendSystemMessage()//发送广播
								},
								fail(err) {
									console.log(err)
								}
							})
						}else if(res.cancel){
							uni.showToast({
								title:'取消删除',
								icon:'none',
								duration:2000
							})
						}
					}
				})
			},
			insertType(){
				var that = this
				var token = uni.getStorageSync('token')
				if(this.updateType.typename == ''){
					uni.showToast({
						title:'内容不能为空',
						icon:'none',
						duration:2000
					})
					return false
				}
				console.log('updateType',that.updateType)
				uni.request({
					url: baseUrl + '/product/insertType',
					data:{
						typename : that.updateType.typename
					},
					method:'POST',
					header:{
						'Authorization':token
					},
					success(res) {
						if(res.data.code === 20000){
							uni.showToast({
								title:res.data.message,
								icon:'success',
								duration:2000
							})
						}else{
							uni.showToast({
								title:res.data.message,
								icon:'error',
								duration:2000
							})
						}
						that.getProductType()
						that.getProduct()
						that.closeType()
						that.sendSystemMessage()//发送广播
					}
				})
			},
			insertProduct(){
				var that = this
				var token = uni.getStorageSync('token')
				if(this.updateData.productName == '' ||
					this.updateData.stock == '' ||
					this.updateData.price == '' ||
					this.updateData.intro == '' ||
					this.updateData.picture == '' ||
					this.updateData.typeName == '' ||
					this.updateData.typeid == '' ){
						uni.showToast({
							title:'请确保每一项都不为空',
							icon:'none',
							duration:2000
						})
						return false
				}
				uni.getFileSystemManager().readFile({// 先将图片转换为base64
					filePath: that.updateData.picture,
					encoding:'base64',
					success: function(res){
						const base64Data = res.data
						uni.request({
							url: baseUrl + '/product/insertProduct',
							data:{
								picture : base64Data,
								productname : that.updateData.productName,
								typeid : that.updateData.typeID,
								intro : that.updateData.intro,
								stock : that.updateData.stock,
								price : that.updateData.price
							},
							header:{
								'Authorization':token
							},
							method:'POST',
							success(res) {
								console.log(res)
								if(res.data.code == 20000){
									uni.showToast({
										title:'添加成功',
										duration:2000,
										icon:'success'
									})
									that.getProduct()
									that.closeProduct()
									that.sendSystemMessage()//发送广播
								}else{
									uni.showToast({
										title:'添加失败',
										duration:2000,
										icon:'error'
									})
								}
								
							}
						})
					},
					fail: function(err){
						console.log(err)
					}
				})
			},
			getDate() {
			  const date = new Date();
			  const year = date.getFullYear();
			  const month = String(date.getMonth() + 1).padStart(2, '0');
			  const day = String(date.getDate()).padStart(2, '0');
			  const hours = String(date.getHours()).padStart(2, '0');
			  const minutes = String(date.getMinutes()).padStart(2, '0');
			  const seconds = String(date.getSeconds()).padStart(2, '0');
			
			  const formattedDate = `${year}-${month}-${day}T${hours}:${minutes}:${seconds}+00:00`;
			  return formattedDate;
			},
			sendSystemMessage(){
				var that = this
				var systemMessage = {
					isSystem:true,
					message:'updatePharmacyData',
					sendDate:this.getDate()
				}
				uni.sendSocketMessage({
					data:JSON.stringify(systemMessage),
					success() {
						console.log('发送成功')
					}
				})
			}
		}
	}
</script>

<style>
</style>