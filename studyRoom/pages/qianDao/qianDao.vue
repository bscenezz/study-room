<template>
  <view class="container">
    <view v-if="!isLoggedIn">
      <text class="login-message">请先登录再进行签到</text>
    </view>
    <view v-else>
      <view v-if="signedIn">
        <text class="signed-in-message">您今天已经签到了！</text>
      </view>
      <view v-else>
        <button class="signin-button" @click="signIn">签到</button>
      </view>
    </view>
  </view>
</template>

<script setup>
import { ref ,onMounted} from 'vue';

const signedIn = ref(false); // 初始状态，未签到
const isLoggedIn = ref(false); // 初始状态，未登录

// 假设这个函数用于检查用户是否已经登录
const checkLoginStatus = () => {
  // 这里应该是检查用户登录状态的逻辑，例如检查本地存储或调用API
  // 这里只是一个示例，实际应用中需要替换为实际的登录检查逻辑
  const userToken =uni.getStorageSync('isLoggedIn');
  isLoggedIn.value = userToken; // 如果有token，则认为用户已登录
};

// 签到函数
const signIn = () => {
  if (!isLoggedIn.value) {
    uni.showToast({
      title: '请先登录',
      icon: 'none'
    });
    return; // 如果未登录，则不执行签到逻辑
  }
  
  // 这里可以添加签到逻辑，例如发送请求到服务器
  // 模拟签到成功
  signedIn.value = true;
  // 显示签到成功的提示
  uni.showToast({
    title: '签到成功',
    icon: 'success'
  });
};

// 在组件挂载时检查登录状态
onMounted(() => {
  checkLoginStatus();
});
</script>

<style scoped>
.container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
}

.signin-button {
  padding: 10px 20px;
  font-size: 16px;
  border: none;
  background-color: #007aff;
  color: white;
  border-radius: 4px;
}

.signed-in-message {
  font-size: 18px;
  color: green;
}

.login-message {
  font-size: 18px;
  color: red;
}
</style>
