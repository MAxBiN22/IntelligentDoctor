<template>
	<view>
		<view>
			<u-list @scrolltolower="scrolltolower">
				<u-list-item v-for="(item, index) in MemberList" :key="index">
					<u-cell :title="item.username" value="校医 " v-if="item.role === 2" @click="openPicker(item.id)">
						<u-avatar slot="icon" shape="square" size="35" :src="item.avatar"
							customStyle="margin: -3px 5px -3px 0"></u-avatar>
					</u-cell>
					<u-cell :title="item.username" value="普通用户 " v-else-if="item.role === 3" @click="openPicker(item.id)">
						<u-avatar slot="icon" shape="square" size="35" :src="item.avatar"
							customStyle="margin: -3px 5px -3px 0"></u-avatar>
					</u-cell>
				</u-list-item>
				<u-picker :show="show" :columns="columns" @confirm="updateRole" @close="closePicker" closeOnClickOverlay="true"></u-picker>
			</u-list>
		</view>
	</view>
</template>

<script>
	import config from '@/config.js'
	const baseUrl = config.baseUrl
	export default {
		data(){
			return{
				MemberList:[],
				show:false,
				updateData:{
					id:'',
					role:''
				},
				columns:[
					['校医','普通用户']
				]
			}
		},
		created() {
			this.getMemberList()
		},
		methods:{
			getMemberList(){
				var that = this
				var token = uni.getStorageSync('token')
				uni.request({
					url: baseUrl + '/userInfo/getMembersWithoutAdmin',
					header:{
						'Authorization' : token
					},
					method:'GET',
					success(res) {
						if(res.data.code === 20000){
							that.MemberList = res.data.data
							console.log('memberlist',that.MemberList)
						}else{
							uni.showToast({
								title:'获取用户列表失败',
								duration:2000,
								icon:'error'
							})
						}
					}
				})
			},
			openPicker(id){
				this.updateData.id = id
				this.show = true
			},
			closePicker(){
				this.updateData.id = ''
				this.updateData.role = ''
				this.show = false
			},
			updateRole(e){
				if(e.value[0] === '校医'){
					this.updateData.role = 2
				}else if(e.value[0] === '普通用户'){
					this.updateData.role = 3
				}else{
					return false
				}
				var that = this
				var token = uni.getStorageSync('token')
				uni.request({
					url: baseUrl + '/userInfo/updateMemberRole',
					method:'PUT',
					header:{
						'Authorization' : token
					},
					data:{
						id : this.updateData.id,
						role : this.updateData.role
					},
					success(res) {
						if(res.data.code === 20000){
							uni.showToast({
								title: res.data.message,
								duration:2000,
								icon:'success'
							})
							that.getMemberList()
							that.sendSystemMessage()
							that.closePicker()
						}else{
							uni.showToast({
								title: res.data.message,
								duration:2000,
								icon:'error'
							})
						}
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
					message:'updateMemberRole',
					sendDate:this.getDate(),
					toId: this.updateData.id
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