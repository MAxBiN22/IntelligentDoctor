import Vue from 'vue'
import Vuex from 'vuex'

Vue.use(Vuex);//vue的插件机制
//Vuex.Store 构造器选项
const store = new Vuex.Store({
	state:{//存放状态
		historyMessage:[],
		sessionRecording:[],
		onlineMembers:[],
		unReadMsg:{},
		unReadMsgCount:0
	},
	actions:{
		updateOnlineMembers(context,value){
			context.commit('updateOnlineMembers',value)
		},
		insertHistoryMessage(context,value){
			context.commit('insertHistoryMessage',value)
		},
		insertOrUpdateSessionRecording(context,value){
			context.commit('insertOrUpdateSessionRecording',value)
		},
		setSessionRecording(context,value){
			context.commit('setSessionRecording',value)
		}
	},
	mutations:{
		// 更新在线用户数组
		updateOnlineMembers(state,value){
			state.onlineMembers = value
		},
		// 聊天记录插入历史数据
		insertHistoryMessage(state,value){
			var message = JSON.parse(JSON.stringify(value))
			state.historyMessage.push(message)
			// uni.setStorageSync('historyMessage',state.historyMessage)
		},
		insertOrUpdateSessionRecording(state,value){
			// 判断是否插入或更新显示栏的用户会话
			if(state.sessionRecording.length === 0){
				console.log('value',value)
				state.sessionRecording.unshift(value)
			}else{
				for (var i = 0; i < state.sessionRecording.length; i++) {
					// 如果显示栏已经有该用户,更新消息内容、时间
					// 因为第一次发消息由普通用户发出，所以sessionRecording的fromId必定为普通用户的id，后续消息的fromId可能为doctorId也可能为用户Id，因此后续消息只需要fromId或者toId其中一个是普通用户的Id就进行更新数据操作
					if((state.sessionRecording[i].fromId === value.fromId && state.sessionRecording[i].toId === value.toId ) || (state.sessionRecording[i].fromId === value.toId && state.sessionRecording[i].toId === value.fromId)){
						state.sessionRecording[i].message = value.message
						state.sessionRecording[i].sendDate = value.sendDate
						console.log('value',value)
						//删除旧数据并在数组头插入新数据
						var newData = JSON.parse(JSON.stringify(state.sessionRecording[i]))
						state.sessionRecording.splice(i,1)
						state.sessionRecording.unshift(newData)
						console.log('newData',newData)
						console.log('state.sessionRecording[i]',state.sessionRecording[i])
						return false
					}
				}
				// 否则添加新的数据
				state.sessionRecording.unshift(value)
			}
			
		},
		// 使某个消息会话中的未读消息记录归零
		setUnReadMsg(state,value){
			console.log('setUnReadMsg执行')
			state.unReadMsg[value] = 0
		},
		// 从数据库中获取SessionRecording并保存
		setSessionRecording(state,value){
			state.sessionRecording = value
			// console.log('sessionRecording',state.sessionRecording)
		}
	},
	getters:{
	}
})

export default store
