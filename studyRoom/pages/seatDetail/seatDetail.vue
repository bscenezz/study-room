<template>
  <view class="container">
    <view class="store-info">
      <text style="font-size:40rpx;">自习室名称：{{ stroename }}</text>
    </view>
    <view class="seats-container">
   
        <view
          v-for="seat in seats"
          :key="`seat-${seat.id}`"
          class="seat"
          :class="{ 'seat-occupied': seat.occupied, 'seat-selected': seat.selected }"
          @click="selectSeat(seat.id)"
        >
          {{ seat.seatName }}
        </view>
   
    </view>
    <button class="confirm-button" @click="confirmReservation()">确认预订</button>
  </view>
</template>

<script setup>
import { ref, onMounted } from 'vue';

const stroename = ref('自习室A');
const seats = ref([]);
const occupied = ref('');
const storeId=ref(null)
onMounted(() => {
  
  // 获取上一个页面传递的参数
  storeId.value=uni.getStorageSync('storeId');
  stroename.value=uni.getStorageSync('stroename');
   fetchSeats(storeId.value);
});
const fetchSeats = (storeId) => {
  uni.request({
    url: `http://localhost:8081/api/seat/${storeId}`,
    method: 'GET',
    success: (res) => {
      if (res.statusCode === 200) {
		  console.log(res)
		  
        seats.value = res.data;
		// 假设后端返回的是座位数据的二维数组
      } else {
        console.error('Error fetching seats:', res);
		console.log(storeId)
      }
    },
    fail: (err) => {
      console.error('Error fetching seats:', err);
	  console.log(storeId)
    }
  });
};

const selectSeat = (seatId) => {
  const seat = seats.value.find(seat => seat.id === seatId);
  if (seat && !seat.occupied) {
    seat.selected = !seat.selected;
  }
};

const confirmReservation = () => {
	uni.showToast({
	  title: '预定成功',
	  icon: 'none'
	});
	 setTimeout(() => {
	        // 延迟3秒后执行的操作
	       uni.switchTab({
	       	url:'/pages/index/index'
	       })
	        // 假设你有一个方法来处理登录后的逻辑
	      }, 2000)
  // const selectedSeats = seats.value.flat().filter(seat => seat.selected);
  // uni.request({
  //   url: 'http://localhost:8081/api/update-occupied/',
  //   method: 'POST',
  //   data: {
  //       seats: selectedSeats.map(seat => ({ id: seat.id})),
		
  //   },
  //   success: (res) => {
  //     if (res.statusCode === 200) {
  //       console.log('预订成功！');
  //       // 这里可以处理预订成功后的逻辑，例如重置座位选择或跳转到其他页面
  //     } else {
  //       console.error('Error confirming reservation:', res);
  //       console.log('预订失败，请重试。');
		
  //     }
  //   },
  //   fail: (err) => {
  //     console.error('Error confirming reservation:', err);
  //     console.log('预订失败，请重试。');
  //   }
  // });
};


</script>


<style>
.container {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 20px;
}

.store-info {
  margin-bottom: 20px;
}

.seats-container {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.seat-row {
  display: flex;
  margin-bottom: 10px;
}

.seat {
  width: 40px;
  height: 40px;
  border: 1px solid #ccc;
  margin: 5px;
  display: flex;
  justify-content: center;
  align-items: center;
  cursor: pointer;
}

.seat-occupied {
  background-color: #aaa;
  cursor: not-allowed;
}

.seat-selected {
  background-color: #00cf5d;
}

.confirm-button {
  margin-top: 20px;
  padding: 10px 20px;
  font-size: 16px;
  color: white;
  background-color: #007bff;
  border: none;
  border-radius: 5px;
  cursor: pointer;
}
</style>
