// 为登录按钮绑定单击事件
document.getElementById("loginButton").onclick = function() {
    // 获取用户输入用户名和密码
    var userName = document.getElementById("userName").value;
    var password = document.getElementById("pwd").value;

    // 获取本地存储信息 并转换为JSON对象
    var userInfo = JSON.parse(localStorage.getItem("userInfo"));
    if (!userInfo) {
        // 如果没有存储信息，则跳转到注册页面
        alert("请先注册信息！");
        location.href = "register.html";
        return true;
    } else {
        // 如果有存储信息，则比较用户名和密码是否正确
        // 判断用户输入的信息与存储信息是否一致
        if (userName != userInfo.userName || password != userInfo.password) {
            alert("你输入的用户名和密码有误！");
            return false;
        }
    }
    var session = JSON.parse(sessionStorage.getItem("userInfo"));
    if (session != null && session) {
        // 1.用户已经登录过
        alert(userInfo.userName + "已登录！");
        location.href = "index.html";
    } else {
        sessionStorage.setItem("userInfo", JSON.stringify(userInfo));
        // 跳转到主页
        location.href = "index.html";
    }
};