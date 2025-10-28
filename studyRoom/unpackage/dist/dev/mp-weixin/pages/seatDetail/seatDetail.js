"use strict";
const common_vendor = require("../../common/vendor.js");
const _sfc_main = {
  __name: "seatDetail",
  setup(__props) {
    const stroename = common_vendor.ref("自习室A");
    const seats = common_vendor.ref([]);
    common_vendor.ref("");
    const storeId = common_vendor.ref(null);
    common_vendor.onMounted(() => {
      storeId.value = common_vendor.index.getStorageSync("storeId");
      stroename.value = common_vendor.index.getStorageSync("stroename");
      fetchSeats(storeId.value);
    });
    const fetchSeats = (storeId2) => {
      common_vendor.index.request({
        url: `http://localhost:8081/api/seat/${storeId2}`,
        method: "GET",
        success: (res) => {
          if (res.statusCode === 200) {
            common_vendor.index.__f__("log", "at pages/seatDetail/seatDetail.vue:43", res);
            seats.value = res.data;
          } else {
            common_vendor.index.__f__("error", "at pages/seatDetail/seatDetail.vue:48", "Error fetching seats:", res);
            common_vendor.index.__f__("log", "at pages/seatDetail/seatDetail.vue:49", storeId2);
          }
        },
        fail: (err) => {
          common_vendor.index.__f__("error", "at pages/seatDetail/seatDetail.vue:53", "Error fetching seats:", err);
          common_vendor.index.__f__("log", "at pages/seatDetail/seatDetail.vue:54", storeId2);
        }
      });
    };
    const selectSeat = (seatId) => {
      const seat = seats.value.find((seat2) => seat2.id === seatId);
      if (seat && !seat.occupied) {
        seat.selected = !seat.selected;
      }
    };
    const confirmReservation = () => {
      common_vendor.index.showToast({
        title: "预定成功",
        icon: "none"
      });
      setTimeout(() => {
        common_vendor.index.switchTab({
          url: "/pages/index/index"
        });
      }, 2e3);
    };
    return (_ctx, _cache) => {
      return {
        a: common_vendor.t(stroename.value),
        b: common_vendor.f(seats.value, (seat, k0, i0) => {
          return {
            a: common_vendor.t(seat.seatName),
            b: `seat-${seat.id}`,
            c: seat.occupied ? 1 : "",
            d: seat.selected ? 1 : "",
            e: common_vendor.o(($event) => selectSeat(seat.id), `seat-${seat.id}`)
          };
        }),
        c: common_vendor.o(($event) => confirmReservation())
      };
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/seatDetail/seatDetail.js.map
