<template>

	<view class="container">
		<view style="margin-bottom: 30rpx;font-size: 40rpx;font-weight: bold;">用户登录</view>
		<view class="form-group">
			<input type="text" v-model="username" placeholder="请输入用户名" />
		</view>
		<view class="form-group">
			<input type="password" v-model="password" placeholder="请输入密码" />
		</view>
		
		<view class="form-group">
			<button @click="login">登录</button>
		</view>
		<view class="reg"><navigator url="/pages/userRegister/userRegister" open-type="navigate">进行注册</navigator></view>
	</view>
	
</template>

<script setup>
	import {
		ref
	} from 'vue';

	const username = ref('');
	const password = ref('');

	const login = async () => {	
       
		// 发送登录请求
		uni.request({
			url: 'http://localhost:8081/api/login',
			method: 'POST',
			data: {
				username: username.value,
				password: password.value
			},
			success: (res) => {
				// 处理成功响应
				if (res.data.success) {
					// 登录成功，可以进行页面跳转或保存token等操作
					uni.showToast({
						title: '登录成功',
						icon: 'success'
					});
					// 保存token到本地存储或状态管理
					uni.setStorageSync('token', res.data.data);
					uni.setStorageSync('username', username.value);
					uni.setStorageSync('isLoggedIn', true);
					console.log(res.data)
					// 进行页面跳转，例如跳转到主页
					uni.reLaunch({ url: '/pages/mine/mine' });
				} else {
					// 登录失败，显示错误消息
					uni.showToast({
						title: res.data.message || '登录失败',
						icon: 'none'
					});
				}
			},
			fail: (err) => {
				// 处理请求失败
				uni.showToast({
					title: '网络请求失败',
					icon: 'none'
				});
			}
		});
	};
</script>

<style scoped>
	.container {
		display: flex;
		flex-direction: column;
		align-items: center;
		justify-content: center;
		height: 50vh;
		padding: 20px;
	}
	.reg:hover {
	  text-decoration: underline; /* 添加下划线 */
	  color: #55aaff; /* 改变字体颜色，假设默认颜色不是白色 */
	}

	.form-group {
		width: 100%;
		margin-bottom: 20px;
	}

	input {
		width: 100%;
		height: 100rpx;
		padding: 10px;
		border: 1px solid #ccc;
		border-radius: 4px;
		box-sizing: border-box;
	}

	button {
		width: 100%;
		padding: 10px;
		background-color: #4cd964;
		color: white;
		border: none;
		border-radius: 4px;
		cursor: pointer;
	}

	button:active {
		background-color: #2ac845;
	}
</style>