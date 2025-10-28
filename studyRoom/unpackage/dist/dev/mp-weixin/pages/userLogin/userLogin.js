"use strict";
const common_vendor = require("../../common/vendor.js");
const _sfc_main = {
  __name: "userLogin",
  setup(__props) {
    const username = common_vendor.ref("");
    const password = common_vendor.ref("");
    const login = async () => {
      common_vendor.index.request({
        url: "http://localhost:8081/api/login",
        method: "POST",
        data: {
          username: username.value,
          password: password.value
        },
        success: (res) => {
          if (res.data.success) {
            common_vendor.index.showToast({
              title: "登录成功",
              icon: "success"
            });
            common_vendor.index.setStorageSync("token", res.data.data);
            common_vendor.index.setStorageSync("username", username.value);
            common_vendor.index.setStorageSync("isLoggedIn", true);
            common_vendor.index.__f__("log", "at pages/userLogin/userLogin.vue:50", res.data);
            common_vendor.index.reLaunch({ url: "/pages/mine/mine" });
          } else {
            common_vendor.index.showToast({
              title: res.data.message || "登录失败",
              icon: "none"
            });
          }
        },
        fail: (err) => {
          common_vendor.index.showToast({
            title: "网络请求失败",
            icon: "none"
          });
        }
      });
    };
    return (_ctx, _cache) => {
      return {
        a: username.value,
        b: common_vendor.o(($event) => username.value = $event.detail.value),
        c: password.value,
        d: common_vendor.o(($event) => password.value = $event.detail.value),
        e: common_vendor.o(login)
      };
    };
  }
};
const MiniProgramPage = /* @__PURE__ */ common_vendor._export_sfc(_sfc_main, [["__scopeId", "data-v-0063dc23"]]);
wx.createPage(MiniProgramPage);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/userLogin/userLogin.js.map
