<template>
	<view class="box">
		<!-- 就诊流程图 -->
		<view class="status_png">
			<image src="@/static/order-icon/form0.png" mode="aspectFit"></image>
		</view>
		<form @submit="formSubmit" action="">
			<view class="form-group">
				<view class="form-group-top">
					<image src="@/static/add/form1.png"></image>
					<text>患者姓名</text>
				</view>
				<input v-model="addData.name" name="myname" type="text" placeholder="请填写患者姓名"
					placeholderStyle="color:#A5A5A5;" maxlength="10">
			</view>
			<view class="form-group">
				<view class="form-group-top">
					<image src="@/static/add/form2.png"></image>
					<text>患者性别及年龄</text>
				</view>
				<!--  -->
				<view class="form-group-xb" v-model="addData.gender">
					<radio-group name="gender">
						<label :class="genderItem=='男'?'onon':''" @click="changeSex('男')">
							<image src="@/static/add/form2-1.png"></image>
							<text>男</text>
							<radio style="display:none;" value="1"></radio>
						</label>
						<label :class="genderItem=='女'?'onon':''" @click="changeSex('女')">
							<image src="@/static/add/form2-2.png"></image> 
							<text>女</text>
							<radio style="display:none;" value="0"></radio>
						</label>
					</radio-group>
					<view class="age_box">
						<input v-model="addData.age" name="age" type="number"></input>
						<text>岁</text>
					</view>
				</view>
			</view>
				
				<view class="form-group">
					<view class="form-group-top">
						<image src="@/static/add/form3.png"></image>
						<text>联系电话</text>
					</view>
					<view style="position:relative">
						<input v-model="addData.phone" maxlength="11" name="tel" placeholder="请填写联系方式"
							placeholderStyle="color:#A5A5A5;" type="number"></input>
					</view>
				</view>
				<!--  -->
				<view class="form-group">
					<view class="form-group-top">
						<image src="@/static/add/form6.png"></image>
						<text>就诊医生</text>
					</view>
					<!-- <picker v-model="addData.doctorname" @change="bindPickerChange1" :range="array1" :value="index1"
						range-key="doctor">
						<input name="doctor" disabled="true" type="text" :value="array1[index1]"></input>
					</picker>
					<image class="arrow" src="@/static/order-icon/arrow.png"></image> -->
					<view  @click="showDoctorName = true">
						<view>
							<u--input disabled="true" v-model="addData.doctorname" border="none" disabledColor="#ffffff"></u--input>
						</view>
						<image class="arrow" src="@/static/order-icon/arrow.png"></image>
					</view>
					<u-picker :show="showDoctorName" :columns="array1" :keyName="addData.doctorname" closeOnClickOverlay="true" @close="showDoctorName = false" @cancel="showDoctorName = false" @confirm="selectDoctorName"></u-picker>
					<!-- <button @click="show = true">打开</button> -->
					
				</view>
				<!--  -->
				<view class="form-group">
					<view class="form-group-top">
						<image src="@/static/add/form4.png"></image>
						<text>就诊时间</text>
					</view>
					<!-- <picker v-model="addData.time" @change="bindPickerChange2" :range="array2" :value="index2" range-key="time">
						<input name="doctime" disabled="true" type="text" :value="array2[index2]"></input>
					</picker> -->
					
					<!-- <image class="arrow" src="@/static/order-icon/arrow.png"></image> -->
					<view  @click="showTime = true">
						<view>
							<u--input disabled="true" v-model="addData.time" border="none" disabledColor="#ffffff"></u--input>
						</view>
						<image class="arrow" src="@/static/order-icon/arrow.png"></image>
					</view>
					<u-picker :show="showTime" :columns="array2" :keyName="addData.time" closeOnClickOverlay="true" @close="showTime = false" @cancel="showTime = false" @confirm="selectTime"></u-picker>
					
				</view>
				<view class="tip">
					<text>请当天预定前往校医室</text>
				</view>
				<!--  -->
				<view class="form-group">
					<view class="form-group-top">
						<image src="@/static/add/form5.png"></image>
						<text>病情描述</text>
					</view>
					<!-- <textarea placeholder="请简单描述病情" maxlength="20"></textarea> -->
					<!-- <input v-model="addData.describe" name='description' class="textarea" type="text" placeholder="请简单描述病情" maxlength="25"></input> -->
					<u-textarea maxlength="72" auto-height="true" border="bottom" count="true" placeholder="请输入内容"
						v-model="addData.describe"></u-textarea>
				</view>
				<view class="addBtn">
					<button form-type="submit">确认预约</button>
				</view>


			
		</form>

	</view>

</template>

<script>
	import config from '@/config.js'
	const baseUrl = config.baseUrl
	export default {
		data() {
			return {
				array1: [[]],
				index1: null,
				showDoctorName:false,
				showTime:false,
				array2: [
					['上午 8:00 - 9:00',
					'上午 9:00 - 10:00',
					'上午 10:00 - 11:00',
					'下午 14:00 - 15:00',
					'下午 15:00 - 16:00',
					'下午 16:00 - 17:00',
					'晚上 19:00 - 20:00',
					'晚上 20:00 - 21:00',
					'晚上 21:00 - 22:00']
				],
				index2: null,
				myname: '',
				genderItem: '男',
				age: '',
				tel: '',
				description: '',
				addData: {
					name: '',
					gender: 1,
					age: '',
					phone: '',
					doctorname: '',
					time: '',
					describe: '',
					state: 1,
					userid: ''
				}
			}
		},

		created() {
			this.getAllDoctor()
		},
		methods: {
			getAllDoctor(){
				var token = uni.getStorageSync('token')
				var that = this
				uni.request({
					url: baseUrl + '/userInfo/getAllDoctor',
					method:'GET',
					header:{
						'Authorization' : token
					},
					success(res) {
						for (var i = 0; i < res.data.data.length; i++) {
							that.array1[0].push(res.data.data[i].username)
						}
						console.log('array1',that.array1)
					}
				})
			},
			selectDoctorName(e){
				console.log(e)
				this.addData.doctorname = e.value[0]
				this.showDoctorName = false
			},
			selectTime(e){
				this.addData.time = e.value[0]
				this.showTime = false
			},
			changeSex(value) {
				// console.log(index)
				this.genderItem = value;
				this.addData.gender = (value === '男'?1:0)
				console.log('gender',this.addData.gender)
			},
			bindPickerChange1(e) {
				this.index1 = e.detail.value;
			},
			bindPickerChange2(e) {
				this.index2 = e.detail.value;
			},

			//表单验证
			formSubmit(e) {
				// // 创建当前日期对象
				// const currentDate = new Date();
				// // 获取年份、月份和日期
				// const year = currentDate.getFullYear();
				// const month = currentDate.getMonth() + 1; // 注意：月份从 0 开始，需要加1
				// const day = currentDate.getDate();
				// // 构造只包含年月日的日期对象
				// const formattedDate = new Date(year, month - 1, day); // 月份从0开始，需要减1
				// // 格式化日期为指定格式
				// const formattedDateString = formattedDate.toISOString().substring(0, 10);
				// console.log('formattedDateString',formattedDateString)

				const that = this

				if (this.addData.name === '' | !/^[\u4e00-\u9fa5a-zA-Z]+$/.test(this.addData.name)) {
					uni.showToast({
						title: '请正确输入患者姓名',
						icon: 'none',
						duration: 1000,
						mask: true
					})
				} else if (this.addData.age === '' | !/^([1-9]|[1-9][0-9]|1[01][0-9]|120)$/.test(this.addData.age)) {
					uni.showToast({
						title: '正确请输入年龄',
						icon: 'none',
						duration: 1000,
						mask: true
					})
				} else if (this.addData.phone === '' | !/^1\d{10}$/.test(this.addData.phone)) {
					uni.showToast({
						title: '请正确填写联系电话',
						icon: 'none',
						duration: 1000,
						mask: true
					})
				} else if (this.addData.doctorname === null) {
					uni.showToast({
						title: '请选择就诊医生',
						icon: 'none',
						duration: 1000,
						mask: true
					})
				} else if (this.addData.time === null) {
					uni.showToast({
						title: '请选择就诊时间',
						icon: 'none',
						duration: 1000,
						mask: true
					})
				} else if (this.addData.describe === '') {
					uni.showToast({
						title: '请填写病情描述',
						icon: 'none',
						duration: 1000,
						mask: true
					})
				} else {
					console.log('form发生了submit事件，携带数据为：' + JSON.stringify(e.detail.value))
					uni.showModal({
						content: '确定提交？',
						success(e) {
							if (e.confirm) {
								var token = uni.getStorageSync('token')
								var userInfo = uni.getStorageSync('userInfo')
								uni.request({
									url: baseUrl + '/reservation/addReservation',
									method:'POST',
									header:{
										'Authorization' : token
									},
									data:{
										name: that.addData.name,
										gender: that.addData.gender,
										age: that.addData.age,
										phone: that.addData.phone,
										doctorname: that.addData.doctorname,
										time: that.addData.time,
										describe: that.addData.describe,
										userid: userInfo.id
									},
									success(res) {
										if(res.data.code === 20000){
											uni.showToast({
												title: res.data.message,
												icon: 'success',
												mask: true,
												duration:2000
											})
											setTimeout(() => {
												// uni.$emit('dataFromFirstPage',that.addData ); // 通过自定义事件传递数据
												uni.navigateBack({
													delta: 1
												}); // 返回上一页
											
											}, 2000);
										}else{
											uni.showToast({
												title: res.data.message,
												icon: 'error',
												mask: true,
												duration:2000
											})
										}
									}
								})
							}
						},
						fail(e) {
							return;
						}
					})
				}
			}
		}
	}
</script>

<style>
	.box {
		width: 100%;
		/* padding: 10upx; */
		padding-left: 10upx;
		padding-right: 10upx;
		background: #fff;
	}

	.status_png image {
		margin: 20upx auto;
		height: 75upx;
		align-items: center;
		width: 100%;
		
	}

	.form-group {
		margin-bottom: 20upx;
		overflow: hidden;
		position: relative;
		padding-right: 20upx;
	}

	.form-group-top image {
		display: inline-block;
		width: 35upx;
		height: 35upx;
	}

	.form-group-top text {
		display: inline-block;
		font-size: 30upx;
		color: #444;
		font-weight: bold;
		position: relative;
		margin-left: 10upx;
	}

	.form-group input {
		width: 100%;
		height: 60upx;
		line-height: 60upx;
		padding: 0 20upx;
		box-sizing: border-box;
		border-radius: 10upx;
		border: 1upx solid #eee;
		font-size: 26upx;
		color: #444;
	}

	.form-group .textarea {
		width: 100%;
		height: 150upx;
		line-height: 60upx;

		padding-top: 0;
		box-sizing: border-box;
		border-radius: 10upx;
		border: 1upx solid #eee;
		font-size: 26upx;
		color: #444;
	}

	.form-group-xb {
		width: 100%;
		margin-top: 5upx;
		overflow: hidden;
	}

	.form-group-xb label {
		float: left;
		width: 10%;
		padding: 10upx 20upx;
		border: 1upx solid #eee;
		border-radius: 10upx;
		overflow: hidden;
		margin-right: 20upx;
	}

	.form-group-xb .age_box {
		display: inline-block;
		font-size: 28upx;
		width: 160upx;
		text-align: center;
	}

	.form-group-xb .age_box input {
		width: 66%;
		display: inline-block;
		vertical-align: middle;
		margin-right: 10upx;
		padding: 0;
	}

	.form-group-xb label image {
		float: left;
		width: 35upx;
		height: 35upx;
		margin-top: 2upx;
	}

	.form-group-xb label text {
		float: left;
		font-size: 28upx;
		color: #A5A5A5;
		margin-left: 5upx;
	}

	.form-group-xb label.onon {
		background: #4ACAB3;
	}

	.form-group-xb label.onon text {
		color: #fff;
	}

	.arrow {
		position: absolute;
		top: 55upx;
		right: 40upx;
		width: 25upx;
		height: 30upx;
	}

	.tip {
		font-size: 20upx;
		padding-bottom: 10upx;
		color: #A5A5A5;
	}

	.addBtn {
		/* padding-left: 20upx; */
		/* padding-right: 20upx; */
		margin-right: 20upx;
	}

	.addBtn button {
		background-color: #4ACAB3;
		letter-spacing: 5upx;
		font-size: 35upx;
	}
</style>