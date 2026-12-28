<template>
	<view style="background-color: rgb(237, 240, 249);">
		<!-- 轮播区域 -->
	  <indexBannerCmpt></indexBannerCmpt>
	  <!-- 菜单功能区域 -->
	  <indexMenusCmpt v-if="userInfo.role != 2"></indexMenusCmpt>
	  <!-- 今日值班区域 -->
	  <indexDutyIndex></indexDutyIndex>
	  <!-- 健康科普区域 -->
	  <hknowCmpt></hknowCmpt>
	</view>
</template>

<script>
import indexBannerCmpt from './components/indexBannerCmpt.vue';
import indexMenusCmpt from './components/indexMenusCmpt.vue';
import indexDutyIndex from './components/indexDutyIndex.vue';
import hknowCmpt from './components/hknowCmpt.vue';
export default {
	components: {
		indexBannerCmpt,
		indexMenusCmpt,
		indexDutyIndex,
		hknowCmpt
	},
	data() {
		return {
			indexBannerCmpt: [],
			hknowListCmpt: [],
			userInfo:{}
		};
	},
	created() {
		this.userInfo = uni.getStorageSync('userInfo')
		uni.$on('updateMenu', (data) => {
			this.userInfo = uni.getStorageSync('userInfo')
		})
	},
	onShow() {
		
	},
	methods: {
		
	}
}
</script>

<style scoped>
	
</style>
