<template>
	<view>
		<u-collapse accordion="true" v-for="(item,index) in rota" :key="index">
			<u-collapse-item :title="item.workdate">
				<view style="display: flex;width: 100vw;flex-direction: row;">
					<view>
						<u-image width="90px" height="90px" :src="item.photo"></u-image>
					</view>
					<view style="margin-left: 20px;width: 50%;">
						<view style="display: flex;">
							<view style="color: black;">
								姓名：
							</view>
							{{item.name}}
						</view>
						<view style="display: flex;">
							<view style="color: black;">
								擅长：
							</view>
							{{item.vocationalskill}}
						</view>
						<view >
							<view style="color: black;">
								值班时间：
							</view>
							<view style="white-space: nowrap;overflow: hidden;text-overflow: ellipsis;">
								{{item.workdate}}
							</view>
						</view>
					</view>
					<view style="display: flex;justify-content: center;align-items: center;flex-direction: column;">
						<u-button type="primary" @click="open(item)">操作</u-button>
					</view>
				</view>
			</u-collapse-item>
		</u-collapse>
		<view >
			<button  @click="open()">添加值班信息</button>
		</view>
		<u-popup :show="show" mode="center"  @close="close" round="20" closeable="true" >
			<view style="width: 80vw;margin: 20px;">
				<u--form labelPosition="left" >
					<u-form-item label="姓名" labelWidth="80px" borderBottom>
						<view style="width: 60%;">
							<u-input v-model="updateData.name" border="none"></u-input>
						</view>
						
					</u-form-item>
					<u-form-item label="擅长" labelWidth="80px" borderBottom>
						<view style="width: 60%;">
							<u-input v-model="updateData.vocationalskill" border="none"></u-input>
						</view>
					</u-form-item>
					<u-form-item label="值班日期" labelWidth="80px" borderBottom>
						<view style="width: 60%;">
							<u-input v-model="updateData.workdate" border="none"></u-input>
						</view>
					</u-form-item>
					<u-form-item label="图片" labelWidth="80px" borderBottom>
						<view >
							<button style="height: 90px;width: 90px;padding: 0;margin: 0;" @click="getPicture">
								<u--image width="90px" height="90px" :src="updateData.photo"></u--image>
							</button>
						</view>
					</u-form-item>
				</u--form>
				
				<view v-if="isUpdate" style="display: flex;justify-content: center;margin-top: 20px;">
					<view style="margin-left: -20px;">
						<button @click="deleteRota" type="warn">删除</button>
					</view>
					<view style="margin-left: 40px;">
						<button @click="updateSubmit" type="primary">保存</button>
					</view>
				</view>
				<view v-else>
					<button @click="insertRota" >添加</button>
				</view>
			</view>
		</u-popup>
	</view>
</template>

<script>
	import config from '@/config.js'
	const baseUrl = config.baseUrl
	export default {
		data(){
			return{
				rota:[],
				show:false,
				updateData:{
					id:'',
					name:'',
					vocationalskill:'',
					workdate:'',
					photo:' '
				},
				isUpdate:false
			}
		},
		onLoad() {
			this.getRota()
		},
		methods:{
			getRota(){
				var that = this
				uni.request({
					url: baseUrl + '/Rota/getRota',
					method:'GET',
					success(res) {
						that.rota = res.data.data
					}
				})
			},
			open(item){
				if(item){
					this.updateData = JSON.parse(JSON.stringify(item))
					this.isUpdate = true
				}
				this.show = true
			},
			close(){
				this.show = false
				this.isUpdate = false
				this.updateData = {}
			},
			getPicture(){
				var that = this
				uni.chooseImage({
					sourceType: ['camera', 'album'], // 可以选择拍照或从相册中选择图片
					success: function (res) {
					  console.log(res.tempFilePaths); // 选择的图片临时文件路径
					  that.updateData.photo = res.tempFilePaths[0]
					  console.log('updateData',that.updateData)
					},
					fail: function (err) {
					  console.log(err);
					}
				});
			},
			// 商品修改
			updateSubmit(){
				var that = this
				var token = uni.getStorageSync('token')
				if(!this.updateData.photo){//如果原本没有图片
					this.updateRotaWithoutPhoto()
					return false
				}
				
				for (var i = 0; i < that.rota.length; i++) {
					if(that.rota[i].id === that.updateData.id){
						var index = i
					}
				}
				if(that.updateData.photo != that.rota[index].photo){//判断是否改变了图片
					uni.getFileSystemManager().readFile({// 先将图片转换为base64
						filePath: that.updateData.photo,
						encoding:'base64',
						success: function(res){
							const base64Data = res.data
							that.updateRota(base64Data)
						},
						fail: function(err){
							console.log(err)
						}
					})
				}else{
					this.updateRotaWithoutPhoto()//如果没有改变图片
				}
			},
			updateRota(base64Data){
				var that = this
				var token = uni.getStorageSync('token')
				// 进行数据更新
				uni.request({
					url: baseUrl + '/Rota/update',
					data:{
						photo : base64Data,
						name : this.updateData.name,
						vocationalskill : this.updateData.vocationalskill,
						workdate : this.updateData.workdate,
						id : this.updateData.id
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
						that.getRota()
						that.close()
						that.sendSystemMessage()
					}
				})
			},
			updateRotaWithoutPhoto(){
				var that = this
				var token = uni.getStorageSync('token')
				// 进行数据更新
				uni.request({
					url: baseUrl + '/Rota/updateWithoutPhoto',
					data:{
						name : this.updateData.name,
						vocationalskill : this.updateData.vocationalskill,
						workdate : this.updateData.workdate,
						id : this.updateData.id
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
						that.getRota()
						that.close()
						that.sendSystemMessage()
					},
					fail(err) {
						console.log(err)
					}
				})
			},
			deleteRota(){
				let that = this
				var token = uni.getStorageSync('token')
				
				uni.showModal({
					title:'是否确认删除',
					success(res) {
						if(res.confirm){
							uni.request({
								url: baseUrl + '/Rota/deleteRotaById',
								header:{
									'Authorization' : token,
									'id': that.updateData.id
								},
								method:'DELETE',
								success(res) {
									console.log('res',res)
									uni.showToast({
										title:'删除成功',
										duration:2000,
										icon:'success'
									})
									that.getRota()
									that.close()
									that.sendSystemMessage()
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
			insertRota(){
				var that = this
				var token = uni.getStorageSync('token')
				if(this.updateData.name == '' ||
					this.updateData.photo == '' ||
					this.updateData.workdate == '' ||
					this.updateData.vocationalskill == '' ){
						uni.showToast({
							title:'请确保每一项都不为空',
							icon:'none',
							duration:2000
						})
						return false
				}
				uni.getFileSystemManager().readFile({// 先将图片转换为base64
					filePath: that.updateData.photo,
					encoding:'base64',
					success: function(res){
						const base64Data = res.data
						uni.request({
							url: baseUrl + '/Rota/insertRota',
							data:{
								photo : base64Data,
								name : that.updateData.name,
								vocationalskill : that.updateData.vocationalskill,
								workdate : that.updateData.workdate
							},
							header:{
								'Authorization':token
							},
							method:'POST',
							success(res) {
									
								if(res.data.code === 20000){
									uni.showToast({
										title:res.data.message,
										duration:2000,
										icon:'success'
									})
								}else{
									uni.showToast({
										title:res.data.message,
										duration:2000,
										icon:'fail'
									})
								}
								that.getRota()
								that.close()
								that.sendSystemMessage()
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
					message:'updateRota',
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