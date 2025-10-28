<template>
  <view class="container">
    <view v-if="wifiList.length === 0">
      <text>正在扫描Wi-Fi...</text>
    </view>
    <view v-else>
      <view v-for="(wifi, index) in wifiList" :key="index" class="wifi-item" @click="connectToWifi(wifi)">
        <text>{{ wifi.SSID }}</text>
      </view>
    </view>
  </view>
</template>

<script setup>
import { ref,onMounted} from 'vue';

const wifiList = ref([]);

const scanWifi = () => {
  uni.startWifi({
    success: () => {
      uni.getWifiList({
        success: (res) => {
          wifiList.value = res.wifiList;
        },
        fail: (err) => {
          console.error('获取Wi-Fi列表失败:', err);
          uni.showToast({
            title: '获取Wi-Fi列表失败',
            icon: 'none'
          });
        }
      });
    },
    fail: (err) => {
      console.error('开启Wi-Fi失败:', err);
      uni.showToast({
        title: '开启Wi-Fi失败',
        icon: 'none'
      });
    }
  });
};

const connectToWifi = (wifi) => {
  uni.connectWifi({
    SSID: wifi.SSID,
    BSSID: wifi.BSSID,
    password: '', // 这里需要填写Wi-Fi密码，或者提供一个输入密码的界面
    success: () => {
      uni.showToast({
        title: '连接成功',
        icon: 'success'
      });
    },
    fail: (err) => {
      console.error('连接Wi-Fi失败:', err);
      uni.showToast({
        title: '连接Wi-Fi失败',
        icon: 'none'
      });
    }
  });
};

// 在页面加载时扫描Wi-Fi
onMounted(() => {
  scanWifi();
});
</script>

<style scoped>
.container {
  padding: 20px;
}

.wifi-item {
  margin: 10px;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 5px;
}
</style>
