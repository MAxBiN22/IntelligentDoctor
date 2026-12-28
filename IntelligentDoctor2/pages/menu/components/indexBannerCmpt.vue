<template>
	<view>
		<view class="background">
			<swiper class="swiper" indicator-dots="true" indicator-color="#FFFFFF" indicator-active-color="#5397E7"
				:autoplay="true" :interval="3000" :duration="500" :circular="true">
				<swiper-item v-for="(item, index) in indexBannerCmpt" :key="index" class="img">
					<image :src="item.img" mode="widthFix" style="width: 100%;"></image>
				</swiper-item>
			</swiper>
		</view>
	</view>
</template>

<script>
	import config from '@/config.js'
	const baseUrl = config.baseUrl
	export default {
		data() {
			return {
				indexBannerCmpt: [{
						"img": baseUrl + '/uploadImage/01.jpg'
					},
					{
						"img": baseUrl + '/uploadImage/02.jpg'
					},
					{
						"img": baseUrl + '/uploadImage/03.jpg'
					}
				]

			};
		},
	};
</script>

<style scoped>
	.background {
		/* border: 1upx solid red; */
		padding-left: 25upx;
		padding-right: 24upx;
		/* width: 725upx;
		margin: 0 auto; */
	}

	.swiper {
		width: 700upx;
		height: 356upx;
		align-items: center;
	}

	.img {
		overflow: hidden;
		border-radius: 44upx;
	}
</style>