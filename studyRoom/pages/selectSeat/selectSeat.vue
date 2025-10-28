<template>
  <view class="content">
    <view 
      v-for="(item, index) in jobListData" 
      :key="index"
      class="shop"
      @click="goToDetail(item.id)"
    >
      <image class="shop-img" :src="item.storeImg || '/static/logo.png'"></image>
      <view class="shop-introduce">
        <text>{{ item.name }}</text>
        <view class="topic_cont_text">
          {{ ellipsisDescription(item.address) }}
        </view>
        <view class="shop-row3">
          <view>营业时间:{{ item.startTime }}</view>
        </view>
      </view>
    </view>
  </view>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue';

const jobListData = ref([]);
const maxLength = 15;

const ellipsisDescription = computed(() => {
  return (address) => {
    return address.length <= maxLength ? address : address.substring(0, maxLength) + '...';
  };
});

onMounted(() => {
  uni.request({
    url: 'http://localhost:8081/api/stores', // 你的API端点
    method: 'GET',
    success: (res) => {
      if (res.statusCode === 200) {
        jobListData.value = res.data;
      } else {
        console.error('Failed to fetch job list data:', res);
      }
    },
    fail: (err) => {
      console.error('Request failed:', err);
    }
  });
});

// 跳转到门店详细页面的方法
const goToDetail = (storeId) => {
  uni.navigateTo({
    url: `/pages/roomDetail/roomDetail?id=${storeId}`
  });
  uni.setStorageSync('storeId', storeId);
};
</script>


<style>
	/* CSS样式，用于文本省略 */
	.topic_cont_text {
	  overflow: hidden;
	  white-space: nowrap;
	  text-overflow: ellipsis;
	  width: 100%; /* 或者具体的宽度 */
	  text-align: left;
	}
.content {
  height: 800px;
}

.shop {
  width: 90%;
  height: 170rpx;
  background-color: aquamarine;
  margin: 0 auto;
  margin-top: 20rpx;
  display: flex;
  flex-direction: row;
  justify-content: space-between;
}
.shop-img {
  width: 200rpx;
  height: 170rpx;
  margin-right: 8rpx;
  border-radius: 20rpx 20rpx 20rpx 20rpx;
}
.shop-introduce {
  width: 300px;
  line-height: 45rpx;
}
.shop-row3{
	display: flex;
	flex-direction: row;
	justify-content: space-around;
}
</style>