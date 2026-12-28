// interceptor.js

import config from '@/config.js'
import appVue from '@/App.vue'
const baseUrl = config.baseUrl

// 请求拦截器
const List = [baseUrl +'/personalData/getPersonalData'];

export function addRequestInterceptor() {
	uni.addInterceptor('request', {
		invoke: function(config) {
			
			// if(List.includes(config.url)){
			// 	return config
			// }
			// console.log('config.url',config.url)
			// if(appVue.methods.checkToken()){
			// 	// 如果token在时效期限内
			// 	console.log('config')
			// 	return config
			// }
			// // token过期则重新登陆
			// uni.removeStorageSync('token')
			// uni.removeStorageSync('userInfo')
			// uni.reLaunch({
			// 	url:'/pages/user/index'
			// })
			// 在这里可以对请求进行一些处理
			// return new Promise((resolve,reject) =>{
			// 	console.log('Interceptor执行')
			// 	console.log('config',config)
			// 	resolve(config)
			// })
			
			// 直接放行
			return config
		}
	});
}

// 响应拦截器
export function addResponseInterceptor() {
	uni.addInterceptor('response', {
		invoke: function(res) {
			// 在这里可以对响应进行一些处理
			return res;
		}
	});
}