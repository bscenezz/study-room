"use strict";
Object.defineProperty(exports, Symbol.toStringTag, { value: "Module" });
const common_vendor = require("./common/vendor.js");
if (!Math) {
  "./pages/index/index.js";
  "./pages/selectSeat/selectSeat.js";
  "./pages/purchasePackage/purchasePackage.js";
  "./pages/mine/mine.js";
  "./pages/seatDetail/seatDetail.js";
  "./pages/userLogin/userLogin.js";
  "./pages/userRegister/userRegister.js";
  "./pages/roomDetail/roomDetail.js";
  "./pages/myOrder/myOrder.js";
  "./pages/qianDao/qianDao.js";
  "./pages/WifiConnect/WifiConnect.js";
}
const _sfc_main = {
  onLaunch: function() {
    common_vendor.index.__f__("log", "at App.vue:4", "App Launch");
  },
  onShow: function() {
    common_vendor.index.__f__("log", "at App.vue:7", "App Show");
  },
  onHide: function() {
    common_vendor.index.__f__("log", "at App.vue:10", "App Hide");
  }
};
function createApp() {
  const app = common_vendor.createSSRApp(_sfc_main);
  return {
    app
  };
}
createApp().app.mount("#app");
exports.createApp = createApp;
//# sourceMappingURL=../.sourcemap/mp-weixin/app.js.map
