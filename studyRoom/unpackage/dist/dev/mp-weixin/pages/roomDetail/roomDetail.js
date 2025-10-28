"use strict";
const common_vendor = require("../../common/vendor.js");
const _sfc_main = {
  __name: "roomDetail",
  setup(__props) {
    common_vendor.ref({});
    const loading = common_vendor.ref(true);
    const roomId = common_vendor.ref(null);
    const storeList = common_vendor.ref([]);
    const isLoggedIn = common_vendor.ref(false);
    common_vendor.onMounted(() => {
      roomId.value = common_vendor.index.getStorageSync("storeId");
      isLoggedIn.value = common_vendor.index.getStorageSync("isLoggedIn") || false;
      if (isLoggedIn.value) {
        fetchRoomDetails(roomId.value);
      } else {
        common_vendor.index.showToast({
          title: "请先登录",
          icon: "none"
        });
      }
    });
    const fetchRoomDetails = async (roomId2) => {
      try {
        const response = await common_vendor.index.request({
          url: `http://localhost:8081/api/rooms/${roomId2}`,
          method: "GET"
        });
        common_vendor.index.__f__("log", "at pages/roomDetail/roomDetail.vue:68", response);
        if (response.statusCode === 200 && response.errMsg === "request:ok") {
          storeList.value = response.data;
        } else {
          common_vendor.index.__f__("error", "at pages/roomDetail/roomDetail.vue:73", "Failed to fetch room details:", response);
        }
      } catch (err) {
        common_vendor.index.__f__("error", "at pages/roomDetail/roomDetail.vue:76", "Request failed:", err);
        common_vendor.index.showToast({
          title: "加载失败",
          icon: "none"
        });
      } finally {
        loading.value = false;
      }
    };
    const reserveRoom = (storeId, name) => {
      if (!isLoggedIn.value) {
        common_vendor.index.showToast({
          title: "请先登录",
          icon: "none"
        });
        common_vendor.index.navigateTo({
          url: "/pages/userLogin/userLogin"
        });
        return;
      }
      common_vendor.index.navigateTo({
        url: "/pages/seatDetail/seatDetail"
      });
      common_vendor.index.setStorageSync("storeId", storeId);
      common_vendor.index.setStorageSync("storeName", name);
    };
    return (_ctx, _cache) => {
      return common_vendor.e({
        a: loading.value
      }, loading.value ? {} : {
        b: common_vendor.f(storeList.value, (store, k0, i0) => {
          return {
            a: common_vendor.t(store.name),
            b: store.storeImg || "/static/logo.png",
            c: common_vendor.t(store.description),
            d: common_vendor.t(store.openTime),
            e: common_vendor.t(store.closeTime),
            f: common_vendor.t(store.address),
            g: common_vendor.o(($event) => reserveRoom(store.storeId, store.name), store.storeId),
            h: store.storeId
          };
        })
      });
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/roomDetail/roomDetail.js.map
