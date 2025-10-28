<template>
	<view class="page">
		<view class="show-swiper">
			<swiper class="swiper" :indicator-dots="true" :indicator-color="'#fff'" :indicator-active-color="'#00cf5d'"
				:autoplay="true" :interval="3000">
				<swiper-item class="swiper-item" v-for="item in bannerData" :key="item.id">
					<image mode="widthFix" class="swiper-item-img" :src="item.banner_url"></image>
				</swiper-item>
			</swiper>
		</view>
		<view class="content">
			<image class="tip-img" src="/static/img/home/tip-img.png"></image>
		</view>

		<view class="bottom-part">
			<view class="show-functions">
				<navigator url="/pages/qianDao/qianDao" open-type="navigate">
					<view class="icon-button-container">

						<image class="icon" src="/static/img/image/签到2.png"></image>
						<button class="sbutton">签到</button>

					</view>
				</navigator>
				<navigator url="/pages/purchasePackage/purchasePackage" open-type="switchTab">
					<view class="icon-button-container">
						<image class="icon" src="/static/img/image/购买套餐2.png"></image>
						<button class="sbutton">购买套餐</button>
					</view>
				</navigator>

				<navigator url="/pages/WifiConnect/WifiConnect" open-type="navigate">
					<view class="icon-button-container">
						<image class="icon" src="/static/img/image/wifi连接2.png"></image>
						<button class="sbutton">WiFi连接</button>
					</view>
				</navigator>
			</view>
			<navigator url="/pages/selectSeat/selectSeat" open-type="switchTab">
			<view class="show-booking">
				<button class="bt-booking">预定自习室</button>
			</view>
			</navigator>
			<navigator url="/pages/selectSeat/selectSeat" open-type="switchTab">
				<view class="show-other-position">
					<image style="float: left; width: 50rpx; height: 50rpx;" src="/static/img/home/smallmark1.png">
					</image><text style="float: left; font-size:30rpx; ">其他门店</text>
					<text style="float: right; font-size: 25rpx;">更多></text>
				</view>
			</navigator>
		</view>
	</view>
</template>

<script setup>
	import {
		ref
	} from 'vue';
	const title = ref('Hello');

	const showText = ref(true);
	const latitude = ref(23.145619);
	const longitude = ref(113.335203);
	const scale = ref(14); // 设置地图的缩放级别
	const markers = ref([ // 设置标记点
		{
			id: 0,
			latitude: 23.145619,
			longitude: 113.335203,
			title: 'New York City',
			width: '30', // 标记点图标宽度
			height: '50' // 标记点图标高度
		},
	]);
	const bannerData = ref([{
			"id": 1,
			"banner_url": "/static/img/home/introduce1.jpg"
		},
		{
			"id": 2,
			"banner_url": "/static/img/home/introduce2.jpg"
		},
		{
			"id": 3,
			"banner_url": "/static/img/home/introduce3.jpg"
		},
	]);
	const jobListData = ref([{
		id: 1,
		shopname: '【天河店】水利联盟自习室',
		address: '广东省广州市天河区天寿路',
		worktime: '7:30-23:01',
		inventory: '39/59'
	}, ]);

	// 定义跳转函数
	const navigateToSignIn = () => {
		uni.navigateTo({
			url: '/pages/signIn/signIn'
		});
	};

	const navigateToPackage = () => {
		uni.navigateTo({
			url: '/pages/package/package'
		});
	};

	const navigateToWiFi = () => {
		uni.navigateTo({
			url: '/pages/wiFi/wiFi'
		});
	};
</script>

<style>
	.page {
		background-color: #e7e2e1;
	}

	.content {
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		margin-top: 15rpx;
	}

	.icon-button-container {
		display: flex;
		flex-direction: column;
		
		/* 子元素垂直排列 */
		align-items: center;
		/* 子元素水平居中 */
	}
	.sbutton{
	background-color: white;
	 border: none; }

	.icon {
		width: 50px;
		/* 图标宽度 */
		height: 50px;
		/* 图标高度 */
		margin-bottom: 10px;
		/* 图标与按钮之间的间隔 */
	}

	.button {
		width: 100px;
		/* 按钮宽度 */
		height: 40px;
		/* 按钮高度 */
		line-height: 40px;
		/* 按钮文字垂直居中 */
		text-align: center;
		/* 按钮文字水平居中 */
		background-color: white;
		/* 按钮背景颜色 */
		color: #ffffff;
		/* 按钮文字颜色 */
		border-radius: 5px;
		/* 按钮圆角 */
	}

	/* 	map {
	  width: 100%;
	  height: 300rpx;
	} */
	.show-position {
		width: 90%;
		margin: auto;
		height: 220rpx;
		border: 1px solid red;
		margin-top: 15rpx;
		border-radius: 20rpx 20rpx 20rpx 20rpx;
	}

	.show-functions {
		width: 90%;
		margin: auto;
		height: 180rpx;
		border: 1px solid gray;
		margin-top: 20rpx;
		border-radius: 20rpx 20rpx 20rpx 20rpx;
		display: flex;
		flex-direction: row;
		justify-content: space-between;
		padding: 10rpx;

	}

	.show-booking {
		width: 90%;
		margin: auto;
		height: 150rpx;
		/* border: 1px solid red; */
		margin-top: 15rpx;
		border-radius: 20rpx 20rpx 20rpx 20rpx;
	}

	.bt-booking {
		width: 90%;
		height: 80%;
		font-size: 50rpx;
		color: white;
		text-align: center;
		line-height: 240%;
		background-color: blue;
		border-radius: 60rpx 60rpx 60rpx 60rpx;
	}

	.show-other-position {
		width: 90%;
		margin: auto;
		height: 50rpx;
		/* background-color: #8f8f94; */
		/* border: 1px solid red; */
		margin-top: 15rpx;
		/* border-radius: 20rpx 20rpx 20rpx 20rpx; */
	}

	.tip-img {
		width: 90%;
		height: 300rpx;
		border: 1rpx solid red;
		border-radius: 20rpx 20rpx 20rpx 20rpx;
	}

	/* 广告栏样式 */
	.swiper {
		height: calc(750rpx*56/128);
	}

	.swiper-item-img {
		width: 100%;
	}

	.text-area {
		display: flex;
		justify-content: center;
	}

	.title {
		font-size: 36rpx;
		color: #8f8f94;
	}

	.shop {
		width: 98%;
		height: 200rpx;
		/* background-color: aquamarine; */
		display: flex;
		flex-direction: row;
		justify-content: space-between;
		text-align: center;
		margin-left: 8rpx;
	}

	.shop-left-part {
		width: 60%;
		/* background-color: bisque; */
	}

	.shop-right-part {
		width: 30%;
		/* background-color: bisque; */
	}

	.bt-shop-right-part {
		width: 100rpx;
		height: 100rpx;
		font-size: 25rpx;
		line-height: 100rpx;
		margin-top: 50rpx;
	}

	.shop-introduce {
		width: 200px;
		line-height: 45rpx;
		margin-top: 15rpx;
	}

	.shop-row3 {
		display: flex;
		flex-direction: row;
		justify-content: space-around;
		font-size: 23rpx;
		color: blue;
	}

	.bottom-part {
		background-color: white;
		border-radius: 20px 20px;
	}

	.bt-show-functions {
		width: 140rpx;
		height: 140rpx;
		font-size: 25rpx;
		line-height: 140rpx;
		background-color: white;
	}
</style>