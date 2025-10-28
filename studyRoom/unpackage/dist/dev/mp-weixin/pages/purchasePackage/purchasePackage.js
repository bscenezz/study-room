"use strict";
const common_vendor = require("../../common/vendor.js");
const _sfc_main = {
  __name: "purchasePackage",
  setup(__props) {
    const tabs = common_vendor.ref([]);
    const username = common_vendor.ref("");
    const activeTab = common_vendor.ref(0);
    common_vendor.onMounted(() => {
      username.value = common_vendor.index.getStorageSync("username");
      if (username.value) {
        fetchTabsData();
      } else {
        common_vendor.index.showToast({
          title: "请先登录",
          icon: "none"
        });
      }
    });
    const fetchTabsData = () => {
      common_vendor.index.request({
        url: "http://localhost:8081/api/vCards",
        // 假设API端点是'/api/tabs'
        method: "GET",
        success: (res) => {
          if (res.statusCode === 200) {
            tabs.value = res.data;
            common_vendor.index.__f__("log", "at pages/purchasePackage/purchasePackage.vue:66", res.data);
          } else {
            common_vendor.index.__f__("error", "at pages/purchasePackage/purchasePackage.vue:68", "Failed to fetch tabs data:", res);
          }
        },
        fail: (err) => {
          common_vendor.index.__f__("error", "at pages/purchasePackage/purchasePackage.vue:72", "Error fetching tabs data:", err);
        }
      });
    };
    const confirmPurchase = (item, tab) => {
      if (!username.value) {
        common_vendor.index.showToast({
          title: "请先登录",
          icon: "none"
        });
        return;
      }
      common_vendor.index.showModal({
        title: "确认购买",
        content: "您确定要购买此商品吗？",
        success: function(res) {
          if (res.confirm) {
            purchaseItem(item, tab);
          } else if (res.cancel) {
            common_vendor.index.__f__("log", "at pages/purchasePackage/purchasePackage.vue:94", "用户取消了购买");
          }
        }
      });
    };
    const purchaseItem = (item, tab) => {
      common_vendor.index.request({
        url: "http://localhost:8081/api/purchase",
        // 假设这是购买商品的API端点
        method: "POST",
        data: {
          // 发送需要购买的商品数据
          id: "",
          userName: username.value,
          // 使用存储的用户名
          cardName: tab,
          duration: item.cardTime,
          price: item.vipPrice,
          status: "未使用"
        },
        success: (res) => {
          if (res.statusCode === 200) {
            common_vendor.index.showToast({
              title: "购买成功",
              icon: "success"
            });
          } else {
            common_vendor.index.showToast({
              title: "购买失败",
              icon: "none"
            });
            common_vendor.index.__f__("error", "at pages/purchasePackage/purchasePackage.vue:125", "Failed to purchase item:", res);
          }
        },
        fail: (err) => {
          common_vendor.index.showToast({
            title: "购买失败",
            icon: "none"
          });
          common_vendor.index.__f__("error", "at pages/purchasePackage/purchasePackage.vue:133", "Error purchasing item:", err);
        }
      });
    };
    return (_ctx, _cache) => {
      return {
        a: common_vendor.f(tabs.value, (tab, index, i0) => {
          return {
            a: common_vendor.t(tab.title),
            b: index,
            c: activeTab.value === index ? 1 : "",
            d: common_vendor.o(($event) => activeTab.value = index, index)
          };
        }),
        b: common_vendor.f(tabs.value, (tab, index, i0) => {
          return {
            a: common_vendor.f(tab.cardsList, (item, index2, i1) => {
              return {
                a: common_vendor.t(item.cardTime),
                b: common_vendor.t(item.tip1),
                c: common_vendor.t(item.tip2),
                d: common_vendor.t(item.tip3),
                e: common_vendor.t(item.vipPrice),
                f: common_vendor.t(item.price),
                g: common_vendor.o(($event) => confirmPurchase(item, tab.title), index2),
                h: index2
              };
            }),
            b: index,
            c: activeTab.value === index
          };
        })
      };
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/purchasePackage/purchasePackage.js.map
