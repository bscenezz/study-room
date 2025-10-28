<template>
  <view class="container">
    <!-- 选项卡标题 -->
    <view class="tab-title">
      <text
        v-for="(tab, index) in tabs"
        :key="index"
        :class="{ active: activeTab === index }"
        @click="activeTab = index"
      >
        {{ tab.title }}
      </text>
    </view>
    
    <!-- 选项卡内容 -->
    <view class="tab-content">
      <view v-for="(tab, index) in tabs" :key="index" v-show="activeTab === index">
        <view v-for="(item, index) in tab.cardsList" :key="index">
          <view class="all-card" @click="confirmPurchase(item,tab.title)">
            <view style="font-size: 40rpx;font-weight: bold;">{{ item.cardTime }}</view>
            <ul>
              <li>{{ item.tip1 }}</li>
              <li>{{ item.tip2 }}</li>
              <li>{{ item.tip3 }}</li>
            </ul>
            <view class="vip-card">
              <view>VIP价:￥{{ item.vipPrice }}</view>
              <view style="text-decoration:line-through;">普通价:￥{{ item.price }}</view>
            </view>
          </view>
        </view>
      </view>
    </view>
  </view>
 
</template>

<script setup>
import { ref, onMounted } from 'vue';

// 选项卡数据
const tabs = ref([]);
const username = ref('');
// 当前激活的选项卡索引
const activeTab = ref(0);
// 在组件挂载时加载数据
onMounted(() => {
  username.value = uni.getStorageSync('username');
  if (username.value) {
    fetchTabsData();
  } else {
    uni.showToast({
      title: '请先登录',
      icon: 'none'
    });
  }
});
// 获取选项卡数据的函数
const fetchTabsData = () => {
  uni.request({
    url: 'http://localhost:8081/api/vCards', // 假设API端点是'/api/tabs'
    method: 'GET',
    success: (res) => {
      if (res.statusCode === 200) {
        tabs.value = res.data;
        console.log(res.data);
      } else {
        console.error('Failed to fetch tabs data:', res);
      }
    },
    fail: (err) => {
      console.error('Error fetching tabs data:', err);
    }
  });
};
// 确认购买函数
const confirmPurchase = (item, tab) => {
  if (!username.value) {
    uni.showToast({
      title: '请先登录',
      icon: 'none'
    });
    return;
  }
  uni.showModal({
    title: '确认购买',
    content: '您确定要购买此商品吗？',
    success: function (res) {
      if (res.confirm) {
        // 用户点击确定
        purchaseItem(item, tab);
      } else if (res.cancel) {
        // 用户点击取消
        console.log('用户取消了购买');
      }
    }
  });
};

// 购买商品函数
const purchaseItem = (item, tab) => {
  uni.request({
    url: 'http://localhost:8081/api/purchase', // 假设这是购买商品的API端点
    method: 'POST',
    data: {
      // 发送需要购买的商品数据
      id: '',
      userName: username.value, // 使用存储的用户名
      cardName: tab,
      duration: item.cardTime,
      price: item.vipPrice,
      status: '未使用'
    },
    success: (res) => {
      if (res.statusCode === 200) {
        uni.showToast({
          title: '购买成功',
          icon: 'success'
        });
      } else {
        uni.showToast({
          title: '购买失败',
          icon: 'none'
        });
        console.error('Failed to purchase item:', res);
      }
    },
    fail: (err) => {
      uni.showToast({
        title: '购买失败',
        icon: 'none'
      });
      console.error('Error purchasing item:', err);
    }
  });
};
</script>



<style>
.container {
  display: flex;
  flex-direction: column;
}

.tab-title {
  display: flex;
  justify-content: space-around;
  background-color: #f8f8f8;
}

.tab-title text {
  padding: 10px 20px;
  cursor: pointer;
}

.tab-title text.active {
  color: #007aff;
  border-bottom: 2px solid #007aff;
}

.tab-content {
  padding: 10px;
}
.all-card{
	width: 90%;
	height: 90%;
	background-color: #23aba0;
	border-radius: 15rpx 15rpx 15rpx 15rpx;   
	padding: 30rpx;
	margin-top: 10rpx;
}
.vip-card{
	width: 25%;
	height: 10%;
	padding: 14rpx;
	margin-top: 20rpx;
	background-color: #1989ab;
	border-radius: 15rpx 15rpx 15rpx 15rpx;   
}
</style>
