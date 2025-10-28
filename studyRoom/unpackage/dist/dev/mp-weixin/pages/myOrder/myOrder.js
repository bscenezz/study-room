"use strict";
const common_vendor = require("../../common/vendor.js");
const _sfc_main = {
  __name: "myOrder",
  setup(__props) {
    const orders = common_vendor.ref([]);
    const username = common_vendor.ref("");
    const isLoggedIn = common_vendor.ref(false);
    common_vendor.onMounted(() => {
      username.value = common_vendor.index.getStorageSync("username");
      isLoggedIn.value = common_vendor.index.getStorageSync("isLoggedIn") || false;
      if (isLoggedIn.value) {
        fetchOrders(username.value);
      } else {
        common_vendor.index.showToast({
          title: "请先登录",
          icon: "none"
        });
      }
    });
    const fetchOrders = (username2) => {
      common_vendor.index.request({
        url: `http://localhost:8081/api/user/${username2}`,
        // 假设这是获取订单的API端点
        method: "GET",
        success: (res) => {
          if (res.statusCode === 200) {
            orders.value = res.data;
          } else {
            common_vendor.index.__f__("error", "at pages/myOrder/myOrder.vue:49", "Failed to fetch orders:", res);
          }
        },
        fail: (err) => {
          common_vendor.index.__f__("error", "at pages/myOrder/myOrder.vue:53", "Error fetching orders:", err);
          common_vendor.index.showToast({
            title: "加载失败",
            icon: "none"
          });
        }
      });
    };
    return (_ctx, _cache) => {
      return {
        a: common_vendor.f(orders.value, (order, index, i0) => {
          return {
            a: common_vendor.t(order.purchaseTime),
            b: common_vendor.t(order.status),
            c: common_vendor.t(order.cardName),
            d: common_vendor.t(order.duration),
            e: common_vendor.t(order.price),
            f: index
          };
        })
      };
    };
  }
};
const MiniProgramPage = /* @__PURE__ */ common_vendor._export_sfc(_sfc_main, [["__scopeId", "data-v-52f76854"]]);
wx.createPage(MiniProgramPage);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/myOrder/myOrder.js.map
