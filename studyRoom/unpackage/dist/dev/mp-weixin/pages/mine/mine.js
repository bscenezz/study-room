"use strict";
const common_vendor = require("../../common/vendor.js");
const common_assets = require("../../common/assets.js");
const _sfc_main = {
  __name: "mine",
  setup(__props) {
    const userDisplayName = common_vendor.ref("点击我登录");
    const logout = async () => {
      common_vendor.index.removeStorageSync("token");
      common_vendor.index.removeStorageSync("username");
      common_vendor.index.showToast({
        title: "退出登录成功",
        icon: "success"
      });
      common_vendor.index.reLaunch({ url: "/pages/mine/mine" });
    };
    common_vendor.onMounted(() => {
      const userToken = common_vendor.index.getStorageSync("token");
      if (userToken) {
        userDisplayName.value = common_vendor.index.getStorageSync("username") || "";
      }
    });
    return (_ctx, _cache) => {
      return {
        a: common_assets._imports_0$1,
        b: common_vendor.t(userDisplayName.value),
        c: common_vendor.o((...args) => _ctx.goToProfile && _ctx.goToProfile(...args)),
        d: common_assets._imports_1$1,
        e: common_assets._imports_2,
        f: common_vendor.o(logout)
      };
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/mine/mine.js.map
