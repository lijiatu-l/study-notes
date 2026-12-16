// 从localStorage中获取用户名信息
window.onload = function() {
    var userInfo = JSON.parse(localStorage.getItem("userInfo"));
    console.log(userInfo);
    if (userInfo) {
        document.getElementById(
            "welcome"
        ).innerHTML = `${userInfo.userName},欢迎您！`;
    }
};