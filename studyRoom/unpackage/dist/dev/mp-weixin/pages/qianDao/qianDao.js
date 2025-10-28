"use strict";
const common_vendor = require("../../common/vendor.js");
const _sfc_main = {
  __name: "qianDao",
  setup(__props) {
    const signedIn = common_vendor.ref(false);
    const isLoggedIn = common_vendor.ref(false);
    const checkLoginStatus = () => {
      const userToken = common_vendor.index.getStorageSync("isLoggedIn");
      isLoggedIn.value = userToken;
    };
    const signIn = () => {
      if (!isLoggedIn.value) {
        common_vendor.index.showToast({
          title: "请先登录",
          icon: "none"
        });
        return;
      }
      signedIn.value = true;
      common_vendor.index.showToast({
        title: "签到成功",
        icon: "success"
      });
    };
    common_vendor.onMounted(() => {
      checkLoginStatus();
    });
    return (_ctx, _cache) => {
      return common_vendor.e({
        a: !isLoggedIn.value
      }, !isLoggedIn.value ? {} : common_vendor.e({
        b: signedIn.value
      }, signedIn.value ? {} : {
        c: common_vendor.o(signIn)
      }));
    };
  }
};
const MiniProgramPage = /* @__PURE__ */ common_vendor._export_sfc(_sfc_main, [["__scopeId", "data-v-4131426d"]]);
wx.createPage(MiniProgramPage);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/qianDao/qianDao.js.map
