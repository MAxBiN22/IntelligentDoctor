<template>
	<view>
		<view>
			<u-subsection mode="subsection" :list="list" :current="curNow" @change="sectionChange()" fontSize="32" bold="false"></u-subsection>
		</view>
		<view>
			<view >
				<!-- 全部 -->
				<u-collapse accordion="true" v-for="(item,index) in reservation" :key="index">
					<u-collapse-item :title="item.name" v-if="curNow === 0 ">
						<view >
							<view>
								<view style="display: flex;">
									<view >
										患者姓名：
									</view>
									{{item.name}}
								</view>
								<view style="display: flex;">
									<view >
										就诊医生：
									</view>
									{{item.doctorname}}
								</view>
								<view style="display: flex;">
									<view >
										预约时间：
									</view>
									{{item.time}}
								</view>
								<view style="display: flex;">
									<view >
										病情描述：
									</view>
									<view style="width: 70vw;">
										<u-textarea v-model="item.describe" disabled="true" auto-height="true" border="none"></u-textarea>
									</view>
								</view>
								<view style="display: flex;">
									<view>
										创建时间：
									</view>
									<view>
										{{item.createtime}}
									</view>
								</view>
								<view style="display: flex;">
									<view>
										状态 
									</view>
									<view style="margin-left: 10vw;">
										<view style="color: red;" v-if="item.state === 0">
											未完成
										</view >
										<view style="color: green;" v-else-if="item.state === 1">
											已完成
										</view>
									</view>
									<view style="color: blue;margin-left: 50vw;" @click="showSelect(item.id)">
										修改
									</view>
								</view>
							</view>
						</view>
					</u-collapse-item>
					<u-collapse-item :title="item.name" v-if="curNow === 1 && item.state === 0">
						<view >
							<view>
								<view style="display: flex;">
									<view >
										患者姓名：
									</view>
									{{item.name}}
								</view>
								<view style="display: flex;">
									<view >
										就诊医生：
									</view>
									{{item.doctorname}}
								</view>
								<view style="display: flex;">
									<view >
										预约时间：
									</view>
									{{item.time}}
								</view>
								<view style="display: flex;">
									<view >
										病情描述：
									</view>
									<view >
										{{item.describe}}
									</view>
								</view>
								<view style="display: flex;">
									<view>
										创建时间：
									</view>
									<view>
										{{item.createtime}}
									</view>
								</view>
								<view style="display: flex;">
									<view>
										状态 
									</view>
									<view style="margin-left: 10vw;">
										<view style="color: red;" v-if="item.state === 0">
											未完成
										</view >
										<view style="color: green;" v-else-if="item.state === 1">
											已完成
										</view>
									</view>
									<view style="color: blue;margin-left: 50vw; " @click="showSelect(item.id)">
										修改
									</view>
								</view>
							</view>
						</view>
					</u-collapse-item>
					<u-collapse-item :title="item.name" v-if="curNow === 2 && item.state === 1">
						<view >
							<view>
								<view style="display: flex;">
									<view >
										患者姓名：
									</view>
									{{item.name}}
								</view>
								<view style="display: flex;">
									<view >
										就诊医生：
									</view>
									{{item.doctorname}}
								</view>
								<view style="display: flex;">
									<view >
										预约时间：
									</view>
									{{item.time}}
								</view>
								<view style="display: flex;">
									<view >
										病情描述：
									</view>
									<view >
										{{item.describe}}
									</view>
								</view>
								<view style="display: flex;">
									<view>
										创建时间：
									</view>
									<view>
										{{item.createtime}}
									</view>
								</view>
								<view style="display: flex;">
									<view>
										状态 
									</view>
									<view style="margin-left: 10vw;">
										<view style="color: red;" v-if="item.state === 0">
											未完成
										</view >
										<view style="color: green;" v-else-if="item.state === 1">
											已完成
										</view>
									</view>
									<view style="color: blue;margin-left: 50vw;" @click="showSelect(item.id)" >
										修改
									</view>
								</view>
							</view>
						</view>
					</u-collapse-item>
					
				</u-collapse>
			</view>
			<view>
				<u-picker :show="show" :columns="columns" :keyName="updateState" closeOnClickOverlay="true" @close="close()" @cancel="close()" @confirm="changeState()"></u-picker>
			</view>
		</view>
		
	</view>
</template>

<script>
	import config from '@/config.js'
	const baseUrl = config.baseUrl
	export default {
		data() {
			return{
				list:['全部','未完成','已完成'],
				columns:[['未完成','已完成']],
				curNow:0,
				reservation:[],
				show : false,
				updateState:{
					id:'',
					state:''
				}
			}
		},
		created() {
			this.getReservation()
		},
		methods: {
			showSelect(id){
				this.updateState.id = id
				this.show = true
			},
			close(){
				this.updateState.id = ''
				this.updateState.state = ''
				this.show = false
			},
			sectionChange(index) {
				this.curNow = index;
			},
			getReservation(){
				var token = uni.getStorageSync('token')
				const that = this
				uni.request({
					url: baseUrl + '/reservation/getReservation',
					method:'GET',
					header:{
						'Authorization' : token
					},
					success(res) {
						console.log(res.data.data)
						that.reservation = res.data.data
						for (var i = 0; i < that.reservation.length; i++) {
							that.reservation[i].createtime = that.dateUtils(that.reservation[i].createtime)
						}
					}
				})
			},
			dateUtils(e){
				// 将时间字符串转换为 Date 对象
				const date = new Date(e);
				// 获取年、月、日、时、分、秒
				const year = date.getFullYear();
				const month = ("0" + (date.getMonth() + 1)).slice(-2);
				const day = ("0" + date.getDate()).slice(-2);
				const hour = ("0" + date.getHours()).slice(-2);
				const minute = ("0" + date.getMinutes()).slice(-2);
				const second = ("0" + date.getSeconds()).slice(-2);
				
				// 构建新的时间字符串
				const formattedDate = `${year}-${month}-${day} ${hour}:${minute}:${second}`;
				
				// console.log(formattedDate); // 输出：2023-11-21 21:21:06
				return formattedDate
			},
			// 选择
			changeState(e){
				if(e.value[0] === '未完成'){
					this.updateState.state = 0
					this.update()
				}else if(e.value[0] === '已完成'){
					this.updateState.state = 1
					this.update()
				}
				
			},
			// 修改state
			update(){
				var that = this
				var token = uni.getStorageSync('token')
				uni.request({
					url: baseUrl + '/reservation/updateState',
					method:'PUT',
					data:{
						id : this.updateState.id,
						state : this.updateState.state
					},
					header:{
						'Authorization' : token
					},
					success(res) {
						if(res.data.code === 20000){
							uni.showToast({
								title: res.data.message,
								icon:'success',
								duration: 2000
							})
							that.getReservation()
						}else{
							uni.showToast({
								title: res.data.message,
								icon:'fail',
								duration: 2000
							})
						}
						// 执行后关闭选择框
						that.close()
						that.sendSystemMessage()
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
					message:'updateReservation',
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