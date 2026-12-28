<script>
	import {
		mapMutations,
		mapState,
		mapActions
	} from 'vuex'
	import jwt from 'jsonwebtoken';
	import config from '@/config'
	const baseUrl = config.baseUrl
	const wsBaseUrl = config.wsBaseUrl
	export default {
		data() {
			return {
				socketTask: null,
				members: [],
				userInfo: {},
				connectUrl: wsBaseUrl + '/webSocket/',
				connected: false,
				connecting: false
			}
		},
		onLaunch: function() {
			console.log('App.vue的onLaunch方法被调用')
			if (!this.checkToken()) {
				uni.removeStorageSync('token')
				uni.removeStorageSync('userInfo')
				uni.reLaunch({
					url: '/pages/user/index'
				})
			}
			let userInfo = uni.getStorageSync('userInfo')
			if (userInfo) {
				this.userInfo = userInfo
				this.connect(this.connectUrl + this.userInfo.id)

			}
		},
		onShow: function() {
			console.log('App Show')
			// if (!this.checkToken()) {
			// 	uni.removeStorageSync('token')
			// 	uni.removeStorageSync('userInfo')
			// 	uni.reLaunch({
			// 		url: '/pages/user/index'
			// 	})
			// }
			// var userInfo = uni.getStorageSync('userInfo')
			// console.log(userInfo)
			// if (userInfo) {
			// 	this.userInfo = userInfo
			// 	this.connect(this.connectUrl + this.userInfo.id)
			// 	console.log('connect')
			// }

		},
		onHide: function() {
			console.log('App Hide')
		},
		onUnload() {
			this.close()
			// uni.closeSocket()
		},
		methods: {
			...mapActions(['updateOnlineMembers', 'insertHistoryMessage', 'insertOrUpdateSessionRecording']),
			connect(url) {
				const that = this
				if (this.connected || this.connecting) {
					uni.showModal({
						content: '正在连接或者已经连接，请勿重复连接',
						showCancel: false
					})
					return false
				}
				this.connecting = true
				uni.showLoading({
					title: '连接中...'
				})
				this.socketTask = uni.connectSocket({
					url: url,

					// #ifdef MP
					header: {
						'content-type': 'application/json'
					},
					// #endif
					// #ifdef MP-WEIXIN
					method: 'GET',
					// #endif
					success(res) {
						// 这里是接口调用成功的回调，不是连接成功的回调，请注意
						console.log('接口调用成功: ',res)
					},
					fail(err) {
						// 这里是接口调用失败的回调，不是连接失败的回调，请注意
						console.log('接口调用失败: ',err)
						console.log('err')
					}
				})

				uni.onSocketOpen((res) => {
					this.connecting = false
					this.connected = true
					uni.hideLoading()
					uni.showToast({
						icon: 'none',
						title: '连接成功'
					})
					this.getSessionRecording()
				})
				uni.onSocketError((err) => {
					this.connecting = false
					this.connected = false
					uni.hideLoading()
					uni.showModal({
						content: '连接失败，可能是websocket服务不可用，请稍后再试',
						showCancel: false
					})
					console.log('onError', err);
				})
				uni.onSocketMessage((evt) => {
					let that = this
					console.log(evt, 'evt')
					var dataStr = evt.data
					console.log(dataStr, 'dataStr')
					var res = JSON.parse(dataStr)
					//将res中的sendDate解析并返回
					// res.sendDate = this.analysisDate(res.sendDate)
					// 判断是否为系统信息
					if (res.isSystem || res.system) {
						if (res.message === 'updatePharmacyData') { //判断是否为更新库存的消息
							uni.$emit('updatePharmacyData', '')
							console.log('updatePharmacyData')
							return false
						} else if (res.message === 'updateHealthPopularization') {
							uni.$emit('updateHealthPopularization', '')
							return false
						} else if (res.message === 'updateRota') {
							uni.$emit('updateRota', '')
							return false
						} else if (res.message === 'updateReservation') {
							uni.$emit('updateReservation', '')
							return false
						} else if (res.message === 'updateMemberRole') {
							uni.showModal({
								showCancel: false,
								title: '用户状态已改变,请重新登录',
								success(res) {
									if (res.confirm) {
										uni.clearStorage()
										that.close()
										// uni.closeSocket()
										uni.reLaunch({
											url: '/pages/user/index'
										})
									}
								}
							})
							return false
						}
						//存储在线的用户信息
						uni.$store.state.onlineMembers = res.message
					} else {
						// 若不是系统消息，则判断为私人聊天
						uni.$store.dispatch('insertHistoryMessage', res) //保存接收的聊天消息
						console.log('res', res)
						uni.$store.dispatch('insertOrUpdateSessionRecording', res)
						// 接收的消息为未读消息,添加未读消息数量
						const fromUserId = res.fromId;
						if (!uni.$store.state.unReadMsg[fromUserId]) {
							uni.$store.state.unReadMsg[fromUserId] = 0
						}
						uni.$store.state.unReadMsg[fromUserId]++

						that.setUnReadMsgCount()

						console.log('unReadMsg', uni.$store.state.unReadMsg)
						// that.insertOrUpdateSessionRecording(res)
					}
					console.log('onMessage', res)
				})
				uni.onSocketClose((res) => {
					this.connected = false
					uni.$store.state.historyMessage = []
					uni.$store.state.sessionRecording = []
					console.log('onClose', res)
					if(uni.getStorageSync('userInfo')){
						this.reconnectWebSocket()
					}
					
				})
			},
			// 重连 WebSocket
			reconnectWebSocket() {
				console.log('userInfo',this.userInfo)
				if(this.userInfo === undefined){//判断用户是否登录状态
					return false
				}
				if(uni.getStorageSync('isDialogue')){//判断用户是否在智能对话页面
					return false
				}
				// 避免频繁重连，可以引入一些延时和重试策略
				setTimeout(() => {
					console.log('尝试重连 WebSocket');
					this.connect(this.connectUrl + this.userInfo.id);
				}, 1000); // 1秒后尝试重连，可以根据实际情况调整延时时间
			},
			close() {
				uni.closeSocket()
				this.socketTask = null
			},
			checkToken() {
				console.log('checkToken方法被调用')
				// 在请求中验证Token的时效性
				const token = uni.getStorageSync('token');
				if (token) {
					// 解析Token中的过期时间戳
					const expireTime = this.decodeJWT(token);
					console.log(expireTime, 'expireTime')
					// 判断Token是否过期
					if (expireTime > Date.now()) {
						// Token未过期，继续请求
						return true
					} else {
						console.log('Token已过期，重新登录或重新获取Token')
						// Token已过期，重新登录或重新获取Token
						uni.showToast({
							title: '登录信息过期，请重新登录',
							duration: 2000,
							icon: 'none'
						})
						return false
					}
				} else {
					console.log('Token不存在，重新登录或重新获取Token')
					// Token不存在，重新登录或重新获取Token
					uni.showToast({
						title: '请先登录',
						duration: 2000,
						icon: 'none'
					})
					return false
				}
			},
			decodeJWT(token) {
				const [header, payload, signature] = token.split('.');

				// 解码载荷
				const decodedPayload = JSON.parse(this.atob(payload));

				// 获取过期时间
				const expireDate = new Date(decodedPayload.exp * 1000);

				return expireDate;
			},
			// 解析date数据
			analysisDate(sendDate) {
				let date = new Date(sendDate);

				let year = date.getFullYear(); // 获取年份
				let month = date.getMonth() + 1; // 获取月份，注意月份是从0开始的，所以要加1
				let day = date.getDate(); // 获取日期
				let hours = date.getHours(); // 获取小时
				let minutes = date.getMinutes(); // 获取分钟
				let seconds = date.getSeconds(); // 获取秒数
				return year + '-' + month + '-' + day + ' ' + hours + ':' + minutes + ':' + seconds
				// console.log(`${year}-${month}-${day} ${hours}:${minutes}:${seconds}`); // 输出 2023-11-01 22:23:58
			},
			getSessionRecording() {
				let that = this
				var token = uni.getStorageSync('token')
				var userInfo = uni.getStorageSync('userInfo')
				// 向后端发送请求，获取该用户的消息会话记录 
				uni.request({
					url: baseUrl + '/webSocket/getSessionRecording',
					data: {
						userId: userInfo.id
					},
					header: {
						'Authorization': token
					},
					method: "GET",
					success(res) {
						// console.log('success,getSessionRecording: ',res.data.data)
						uni.$store.dispatch('setSessionRecording', res.data.data)
					},
					fail() {
						console.log('fail')
					}
				})
			},
			setUnReadMsgCount() {
				// 计算所有未读消息的和
				uni.$store.state.unReadMsgCount = 0
				var unReadMsgCount = uni.$store.state.unReadMsgCount
				for (let key in uni.$store.state.unReadMsg) {
					if (typeof uni.$store.state.unReadMsg[key] === 'number') {
						unReadMsgCount += uni.$store.state.unReadMsg[key]
					}
				}
				if (unReadMsgCount != 0) {
					uni.setTabBarBadge({
						index: 1,
						text: unReadMsgCount + ""

					})
				} else {
					uni.removeTabBarBadge({
						index: 1
					})
				}
			},
			atob(input) {
				const chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=';
				let str = input.replace(/=+$/, '');
				let output = '';

				if (str.length % 4 === 1) {
					throw new Error('InvalidLengthError');
				}

				for (let i = 0, len = str.length; i < len; i += 4) {
					const a = chars.indexOf(str.charAt(i));
					const b = chars.indexOf(str.charAt(i + 1));
					const c = chars.indexOf(str.charAt(i + 2));
					const d = chars.indexOf(str.charAt(i + 3));
					const sum = (a << 18) | (b << 12) | (c << 6) | d;
					output += String.fromCharCode((sum >> 16) & 0xFF, (sum >> 8) & 0xFF, sum & 0xFF);
				}

				return output;
			}
		}
	}
</script>

<style lang="scss">
	/* 注意要写在第一行，同时给style标签加入lang="scss"属性 */
	@import "uview-ui/index.scss";
</style>