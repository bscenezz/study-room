<template>
  <view class="container">
    <view v-if="loading">
      <text>加载中...</text>
    </view>
    <view v-else v-for="store in storeList" :key="store.storeId">
      <view class="room-header">
        <text class="room-title">{{ store.name }}</text>
      </view>
	  <image class="shop-img" :src="store.storeImg || '/static/logo.png'"></image>
      <view class="room-content">
        <view class="room-info">
          <text class="info-label">描述：</text>
          <text class="info-value">{{ store.description }}</text>
        </view>
        <view class="room-info">
          <text class="info-label">开放时间：</text>
          <text class="info-value">{{ store.openTime }}</text>
        </view>
		<view class="room-info">
		  <text class="info-label">关闭时间：</text>
		  <text class="info-value">{{ store.closeTime }}</text>
		</view>
        <view class="room-info">
          <text class="info-label">位置：</text>
          <text class="info-value">{{ store.address }}</text>
        </view>
    
      </view>
      <view class="room-footer">
        <button @click="reserveRoom(store.storeId,store.name)">预约座位</button>
      </view>
    </view>
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue';

const room = ref({});
const loading = ref(true);
const roomId = ref(null); // 初始化roomId为null
const storeList = ref([]);
const isLoggedIn = ref(false); // 假设有一个变量来跟踪登录状态

onMounted(() => {
  // 获取上一个页面传递的参数
  roomId.value = uni.getStorageSync('storeId');
  // 检查用户是否已登录
  isLoggedIn.value = uni.getStorageSync('isLoggedIn') || false;
  if (isLoggedIn.value) {
    fetchRoomDetails(roomId.value);
  } else {
    uni.showToast({
      title: '请先登录',
      icon: 'none'
    });
	
  }
});

const fetchRoomDetails = async (roomId) => {
  try {
    const response = await uni.request({
      url: `http://localhost:8081/api/rooms/${roomId}`,
      method: 'GET',
    });
    console.log(response);
    // 检查响应状态码
    if (response.statusCode === 200 && response.errMsg === 'request:ok') {
      storeList.value = response.data;
    } else {
      console.error('Failed to fetch room details:', response);
    }
  } catch (err) {
    console.error('Request failed:', err);
    uni.showToast({
      title: '加载失败',
      icon: 'none'
    });
  } finally {
    loading.value = false;
  }
};

const reserveRoom = (storeId, name) => {
  if (!isLoggedIn.value) {
    uni.showToast({
      title: '请先登录',
      icon: 'none'
    });
	uni.navigateTo({
	  url: '/pages/userLogin/userLogin'
	});
    return;
  }
  uni.navigateTo({
    url: '/pages/seatDetail/seatDetail'
  });
  uni.setStorageSync('storeId', storeId);
  uni.setStorageSync('storeName', name);
  // 预约自习室逻辑
  // uni.showToast({
  //   title: '预约成功',
  //   icon: 'success'
  // });
};
</script>


<style>
.container {
  padding: 20px;
}

.room-header {
  margin-bottom: 20px;
}

.room-title {
  font-size: 24px;
  font-weight: bold;
}

.room-info {
  margin-bottom: 10px;
}

.info-label {
  font-size: 18px;
  color: #666;
}

.info-value {
  font-size: 18px;
  color: #333;
}

.room-footer {
  margin-top: 20px;
}

button {
  background-color: #007aff;
  color: white;
  border: none;
  border-radius: 5px;
  font-size: 16px;
  padding: 10px 20px;
}
.shop-img{
	width:400rpx;
	height: 300rpx;
}
</style>