"use strict";
const common_vendor = require("../../common/vendor.js");
const _sfc_main = {
  __name: "userRegister",
  setup(__props) {
    const username = common_vendor.ref("");
    const password = common_vendor.ref("");
    const nickname = common_vendor.ref("");
    const phone = common_vendor.ref("");
    const email = common_vendor.ref("");
    const birthdate = common_vendor.ref("请选择出生年月");
    const address = common_vendor.ref(["请选择省", "请选择市", "请选择区"]);
    const bindDateChange = (e) => {
      birthdate.value = e.detail.value;
    };
    const bindRegionChange = (e) => {
      address.value = e.detail.value;
    };
    const register = async () => {
      common_vendor.index.request({
        url: "http://localhost:8081/api/register",
        method: "POST",
        data: {
          username: username.value,
          password: password.value,
          nickname: nickname.value,
          phone: phone.value,
          email: email.value,
          birthdate: birthdate.value,
          address: address.value.join("-")
        },
        success: (res) => {
          if (res.data.success) {
            common_vendor.index.showToast({
              title: "注册成功",
              icon: "success"
            });
            common_vendor.index.navigateTo({ url: "/pages/userLogin/userLogin" });
          } else {
            common_vendor.index.showToast({
              title: res.data.message || "注册失败",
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
        e: nickname.value,
        f: common_vendor.o(($event) => nickname.value = $event.detail.value),
        g: phone.value,
        h: common_vendor.o(($event) => phone.value = $event.detail.value),
        i: email.value,
        j: common_vendor.o(($event) => email.value = $event.detail.value),
        k: common_vendor.t(birthdate.value),
        l: birthdate.value,
        m: common_vendor.o(bindDateChange),
        n: common_vendor.t(address.value.join(" ")),
        o: address.value,
        p: common_vendor.o(bindRegionChange),
        q: common_vendor.o(register)
      };
    };
  }
};
const MiniProgramPage = /* @__PURE__ */ common_vendor._export_sfc(_sfc_main, [["__scopeId", "data-v-85aa8f1c"]]);
wx.createPage(MiniProgramPage);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/userRegister/userRegister.js.map
