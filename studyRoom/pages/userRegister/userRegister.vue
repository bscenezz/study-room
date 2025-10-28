<template>
  <view class="container">
	  <view style="margin-bottom: 30rpx;font-size: 40rpx;font-weight: bold;">用户注册</view>
    <view class="form-group">
      <input type="text" v-model="username" placeholder="请输入用户名" />
    </view>
    <view class="form-group">
      <input type="password" v-model="password" placeholder="请输入密码" />
    </view>
	<view class="form-group">
		<input type="text" v-model="nickname" placeholder="请输入姓名" />
	</view>
	<view class="form-group">
		<input type="number" v-model="phone" placeholder="请输入电话号码" />
	</view>
	<view class="form-group">
		<input type="email" v-model="email" placeholder="请输入邮箱" />
	</view>
	  <view class="form-group">
	        <text>出生年月</text>
	        <picker mode="date" :value="birthdate" @change="bindDateChange">
	          <view class="picker">
	            当前选择：{{ birthdate }}
	          </view>
	        </picker>
	      </view>
	      <view class="form-group">
	        <text>地址</text>
	        <picker mode="region" :value="address" @change="bindRegionChange">
	          <view class="picker">
	            当前选择：{{address.join(' ') }}
	          </view>
	        </picker>
	      </view>
    <view class="form-group">
      <button @click="register">注册</button>
    </view>
  </view>
</template>

<script setup>
import { ref} from 'vue';

const username = ref('');
const password = ref('');
const nickname = ref('');
const phone = ref('');
const email = ref('');
const birthdate= ref('请选择出生年月');
const address = ref(['请选择省', '请选择市', '请选择区']);
const bindDateChange = (e) => {
  birthdate.value = e.detail.value;
};

const bindRegionChange = (e) => {
  address.value = e.detail.value;
};
const register = async () => {
  // 发送注册请求
  uni.request({
    url: 'http://localhost:8081/api/register',
    method: 'POST',
    data: {
      username: username.value,
      password: password.value,
	  nickname: nickname.value,
	  phone: phone.value,
	  email: email.value,
	  birthdate: birthdate.value,
	  address: address.value.join('-'),
	  
    },
    success: (res) => {
      // 处理成功响应
      if (res.data.success) {
        // 注册成功，可以进行页面跳转或显示成功消息
        uni.showToast({
          title: '注册成功',
          icon: 'success'
        });
        // 可以在这里进行页面跳转，例如跳转到登录页面
         uni.navigateTo({ url: '/pages/userLogin/userLogin' });
      } else {
        // 注册失败，显示错误消息
        uni.showToast({
          title: res.data.message || '注册失败',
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
  height: 80vh;
  padding: 20px;
}
.tou-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 20px;
}
.picker {
  padding: 10rpx;
  background-color: #f8f8f8;
}

.upload-btn {
  background-color: #007aff;
  color: white;
  border: none;
  padding: 10px 20px;
  margin-bottom: 20px;
  border-radius: 5px;
  font-size: 16px;
}

.avatar-preview {
  width: 200rpx;
  height: 200rpx;
  border-radius: 50%;
  overflow: hidden;
  border: 4rpx solid #ffffff;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.avatar-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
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
  box-sizing: border-box; /* 防止边框和内边距撑大盒子 */
}

button {
  width: 100%;
  padding: 10px;
  background-color: #007aff;
  color: white;
  border: none;
  border-radius: 4px;
  cursor: pointer;
}

button:active {
  background-color: #0056b3;
}
</style>