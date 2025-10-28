"use strict";
const common_vendor = require("../../common/vendor.js");
const maxLength = 15;
const _sfc_main = {
  __name: "selectSeat",
  setup(__props) {
    const jobListData = common_vendor.ref([]);
    const ellipsisDescription = common_vendor.computed(() => {
      return (address) => {
        return address.length <= maxLength ? address : address.substring(0, maxLength) + "...";
      };
    });
    common_vendor.onMounted(() => {
      common_vendor.index.request({
        url: "http://localhost:8081/api/stores",
        // 你的API端点
        method: "GET",
        success: (res) => {
          if (res.statusCode === 200) {
            jobListData.value = res.data;
          } else {
            common_vendor.index.__f__("error", "at pages/selectSeat/selectSeat.vue:43", "Failed to fetch job list data:", res);
          }
        },
        fail: (err) => {
          common_vendor.index.__f__("error", "at pages/selectSeat/selectSeat.vue:47", "Request failed:", err);
        }
      });
    });
    const goToDetail = (storeId) => {
      common_vendor.index.navigateTo({
        url: `/pages/roomDetail/roomDetail?id=${storeId}`
      });
      common_vendor.index.setStorageSync("storeId", storeId);
    };
    return (_ctx, _cache) => {
      return {
        a: common_vendor.f(jobListData.value, (item, index, i0) => {
          return {
            a: item.storeImg || "/static/logo.png",
            b: common_vendor.t(item.name),
            c: common_vendor.t(ellipsisDescription.value(item.address)),
            d: common_vendor.t(item.startTime),
            e: index,
            f: common_vendor.o(($event) => goToDetail(item.id), index)
          };
        })
      };
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/selectSeat/selectSeat.js.map
