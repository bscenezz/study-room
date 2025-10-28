<template>
	<view>
		<view class="top-part">
			<view class="tp-row1">
						<navigator url="/pages/userLogin/userLogin" open-type="navigate">
				<view class="top-part-row1">
					<view class="v-img-touxiang">
						    <image class="img-touxiang" src="../../static/img/image/头像.jpg"></image>
					</view>
					  <view class="v-grade" @click="goToProfile">{{userDisplayName}}</view>
					<view></view>
					<view></view>
					<view></view>
				</view>
				</navigator>
			</view>
		</view>
		<view class="center-part">
			<view class="center-part-row1">
				<view class="center-part-row1-content">我的订单</view>
				
			</view>
			<view style="width: 100%;height: 3rpx;background-color: grey;"></view>
			<view class="center-part-row2">
				<view class="center-part-row2-content">
					<navigator url="/pages/myOrder/myOrder" open-type="navigate">
					<view class="icon-button-container">
						<image class="icon" src="/static/img/image/购买套餐2.png"></image>
						<button class=".sbutton">我的订单</button>
					</view>
				</navigator>
				</view>
				
			</view>
		</view>
		<view class="bottom-part">
			<view class="bottom-part-row" @click="logout"><view><image class="img-bottom-row" src="../../static/img/image/退出登录.png"></image></view><view>退出登录</view></view>
		</view>
	</view>
</template>

<script setup>
import { ref, onMounted } from 'vue';

const userDisplayName = ref('点击我登录'); // 默认显示“点击我登录”

const logout = async () => {
    // 清除本地存储中的token和用户名
    uni.removeStorageSync('token');
    uni.removeStorageSync('username');

    // 显示退出登录成功的提示
    uni.showToast({
        title: '退出登录成功',
        icon: 'success'
    });

    // 重定向到登录页面，这里假设登录页面的路径是/pages/login/login
    uni.reLaunch({ url: '/pages/mine/mine' });
};


// 检查用户登录状态
onMounted(() => {
 const userToken = uni.getStorageSync('token');
  if (userToken) {
   userDisplayName.value =uni.getStorageSync('username') || ''; // 假设登录后获取的用户名是“用户名”
	
  }
});
</script>

<style>
	.tp-row1 {
		display: flex;
		flex-direction: column;
		justify-content: space-around;
	}
	.icon-button-container {
		width: 300rpx;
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
	

	.v-img-touxiang {}

	/* 头像样式 */
	.img-touxiang {
		width: 150rpx;
		height: 150rpx;
	}

	.v-grade {
		/* background-color: blue; */
		height: 90rpx;
		padding: 30rpx;
		font-size: 40rpx;
	}

	.top-part {
		width: 98%;
		height: 200rpx;
		/* background-color: aqua; */
		margin: 0 auto;
		border: 1px solid gray;
		border-radius: 10px 10px 10px 10px;
	}

	.top-part-row1 {
		height: 150rpx;
		margin-top: 30rpx;
		display: flex;
		flex-direction: row;
		justify-content: space-around;
	}

	.top-part-row3 {
		display: flex;
		flex-direction: row;
		justify-content: space-around;
		text-align: center;
	}

	.top-part-row2-content {
		width: 30%;
		text-align: center;
	}

	.center-part {
		width: 98%;
		height: 300rpx;
		margin: 0 auto;
		border: 1px solid gray;
		border-radius: 10px 10px 10px 10px;
		margin-top: 30rpx;
	}

	.center-part-row1{
		display: flex;
		flex-direction: row;
		justify-content: space-between;
		margin-left: 20rpx;
		margin-right: 20rpx;
		margin-top: 20rpx;
		margin-bottom: 10rpx;
	}
	.center-part-row2{
		width: 60%;
		display: flex;
		flex-direction: row;
		justify-content: space-between;
		padding-left: 30rpx;
		padding-right: 30rpx;
		margin-top: 20rpx;
	}
	.center-part-row1-content{
	
	}
	.center-part-row1-content2{
		font-size: 24rpx;
		color: grey;
	}
	.center-part-row2-content{
		
		height: 200rpx;
	}
	.bottom-part {
		width: 98%;
		height: 150rpx;
		margin: 0 auto;
		border: 1px solid gray;
		border-radius: 10px 10px 10px 10px;
		margin-top: 30rpx;
		padding-top: 30rpx;
		padding-left:20rpx;
	}
	.img-bottom-row{
		width: 40rpx;
		height: 40rpx;
		margin-right: 10rpx;
	}
	.bottom-part-row{
		display: flex;
		flex-direction: row;
		justify-content: flex-start;
		margin-top: 5rpx;
		font-size: 30rpx;
	}
</style>
