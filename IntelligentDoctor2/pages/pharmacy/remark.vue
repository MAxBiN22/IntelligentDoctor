<template>
  <view class="container">
    <view class="input-box">
      <input type="text" v-model="remark" placeholder="请输入备注信息" />
    </view>
    <button @click="submitRemark(remark)">确定</button>
  </view>
</template>

<script>
export default {
  data() {
    return {
      remark: '' // 用户输入的备注信息
    };
  },
  methods: {
    
	submitRemark(remark) {
		console.log("111")
	    // 用户点击确定后，返回上一页并传递备注数据
		const pages = getCurrentPages();
		const prevPage = pages[pages.length - 2]; // 获取上一个页面
		if (prevPage && typeof prevPage.receiveRemark === 'function') {
			prevPage.receiveRemark(remark); // 调用上一个页面的receiveRemark方法
			uni.navigateBack({
			delta: 1 // 返回上一页面
			});
		}
	}
  }
};
</script>