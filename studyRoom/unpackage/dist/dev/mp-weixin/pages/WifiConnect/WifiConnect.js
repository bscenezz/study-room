"use strict";
const common_vendor = require("../../common/vendor.js");
const _sfc_main = {
  __name: "WifiConnect",
  setup(__props) {
    const wifiList = common_vendor.ref([]);
    const scanWifi = () => {
      common_vendor.index.startWifi({
        success: () => {
          common_vendor.index.getWifiList({
            success: (res) => {
              wifiList.value = res.wifiList;
            },
            fail: (err) => {
              common_vendor.index.__f__("error", "at pages/WifiConnect/WifiConnect.vue:27", "获取Wi-Fi列表失败:", err);
              common_vendor.index.showToast({
                title: "获取Wi-Fi列表失败",
                icon: "none"
              });
            }
          });
        },
        fail: (err) => {
          common_vendor.index.__f__("error", "at pages/WifiConnect/WifiConnect.vue:36", "开启Wi-Fi失败:", err);
          common_vendor.index.showToast({
            title: "开启Wi-Fi失败",
            icon: "none"
          });
        }
      });
    };
    const connectToWifi = (wifi) => {
      common_vendor.index.connectWifi({
        SSID: wifi.SSID,
        BSSID: wifi.BSSID,
        password: "",
        // 这里需要填写Wi-Fi密码，或者提供一个输入密码的界面
        success: () => {
          common_vendor.index.showToast({
            title: "连接成功",
            icon: "success"
          });
        },
        fail: (err) => {
          common_vendor.index.__f__("error", "at pages/WifiConnect/WifiConnect.vue:57", "连接Wi-Fi失败:", err);
          common_vendor.index.showToast({
            title: "连接Wi-Fi失败",
            icon: "none"
          });
        }
      });
    };
    common_vendor.onMounted(() => {
      scanWifi();
    });
    return (_ctx, _cache) => {
      return common_vendor.e({
        a: wifiList.value.length === 0
      }, wifiList.value.length === 0 ? {} : {
        b: common_vendor.f(wifiList.value, (wifi, index, i0) => {
          return {
            a: common_vendor.t(wifi.SSID),
            b: index,
            c: common_vendor.o(($event) => connectToWifi(wifi), index)
          };
        })
      });
    };
  }
};
const MiniProgramPage = /* @__PURE__ */ common_vendor._export_sfc(_sfc_main, [["__scopeId", "data-v-6d8c2045"]]);
wx.createPage(MiniProgramPage);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/WifiConnect/WifiConnect.js.map
