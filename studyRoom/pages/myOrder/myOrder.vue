<template>
  <view class="container">
    <view class="order-list">
      <view v-for="(order, index) in orders" :key="index" class="order-item">
        <view class="order-info">
          <text class="order-time">{{ order.purchaseTime }}</text>
          <text class="order-status">{{ order.status }}</text>
        </view>
        <view class="card-info">
          <text class="card-title">{{ order.cardName }}</text>
          <text class="card-duration">{{ order.duration }}</text>
          <text class="card-price">￥{{ order.price }}</text>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue';

const orders = ref([]);
const username = ref('');
const isLoggedIn = ref(false); // 用于跟踪用户是否已登录

// 在组件挂载时加载数据
onMounted(() => {
    username.value = uni.getStorageSync('username');
    isLoggedIn.value = uni.getStorageSync('isLoggedIn') || false; // 假设登录状态存储在本地存储中
    if (isLoggedIn.value) {
        fetchOrders(username.value);
    } else {
        uni.showToast({
            title: '请先登录',
            icon: 'none'
        });
    }
});

// 获取订单数据的函数
const fetchOrders = (username) => {
    uni.request({
        url: `http://localhost:8081/api/user/${username}`, // 假设这是获取订单的API端点
        method: 'GET',
        success: (res) => {
            if (res.statusCode === 200) {
                orders.value = res.data;
            } else {
                console.error('Failed to fetch orders:', res);
            }
        },
        fail: (err) => {
            console.error('Error fetching orders:', err);
            uni.showToast({
                title: '加载失败',
                icon: 'none'
            });
        }
    });
};
</script>


<style scoped>
.container {
  padding: 20rpx;
}

.order-list {
  background-color: #ffffff;
}

.order-item {
  border-bottom: 1rpx solid #eaeaea;
  padding: 20rpx;
}

.order-info {
  display: flex;
  justify-content: space-between;
  margin-bottom: 10rpx;
}

.order-time {
  font-size: 28rpx;
  color: #666666;
}

.order-status {
  font-size: 28rpx;
  color: #ff0000;
}

.card-info {
  display: flex;
  justify-content: space-between;
}

.card-title {
  font-size: 32rpx;
  font-weight: bold;
}

.card-duration {
  font-size: 30rpx;
  color: #333333;
}

.card-price {
  font-size: 30rpx;
  color: #ff0000;
}
</style>

