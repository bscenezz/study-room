"use strict";
const common_vendor = require("../../common/vendor.js");
const common_assets = require("../../common/assets.js");
const _sfc_main = {
  __name: "index",
  setup(__props) {
    common_vendor.ref("Hello");
    common_vendor.ref(true);
    common_vendor.ref(23.145619);
    common_vendor.ref(113.335203);
    common_vendor.ref(14);
    common_vendor.ref([
      // 设置标记点
      {
        id: 0,
        latitude: 23.145619,
        longitude: 113.335203,
        title: "New York City",
        width: "30",
        // 标记点图标宽度
        height: "50"
        // 标记点图标高度
      }
    ]);
    const bannerData = common_vendor.ref([
      {
        "id": 1,
        "banner_url": "/static/img/home/introduce1.jpg"
      },
      {
        "id": 2,
        "banner_url": "/static/img/home/introduce2.jpg"
      },
      {
        "id": 3,
        "banner_url": "/static/img/home/introduce3.jpg"
      }
    ]);
    common_vendor.ref([{
      id: 1,
      shopname: "【天河店】水利联盟自习室",
      address: "广东省广州市天河区天寿路",
      worktime: "7:30-23:01",
      inventory: "39/59"
    }]);
    return (_ctx, _cache) => {
      return {
        a: common_vendor.f(bannerData.value, (item, k0, i0) => {
          return {
            a: item.banner_url,
            b: item.id
          };
        }),
        b: common_assets._imports_0,
        c: common_assets._imports_1,
        d: common_assets._imports_1$1,
        e: common_assets._imports_3,
        f: common_assets._imports_4
      };
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/index/index.js.map
