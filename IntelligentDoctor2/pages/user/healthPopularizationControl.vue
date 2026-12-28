<template>
	<view>
		<view>
			<u-subsection mode="subsection" :list="list" :current="curNow" @change="sectionChange()" fontSize="32" bold="false"></u-subsection>
		</view>
		<view>
			
		</view>
	</view>
</template>

<script>
	export default {
		data(){
			return{
				list:['科普类型','健康科普'],
				curNow: 0
				
			}
		},
		methods:{
			sectionChange(index) {
				this.curNow = index;
			}
		}
	}
</script>

<style>
</style>