// 为注册按钮绑定单击事件
document.getElementById("btn").onclick = function () {
    var userName = document.getElementById("userName").value;
    var userEmail = document.getElementById("email").value;
    var password = document.getElementById("pwd").value;
    var repassword = document.getElementById("repwd").value;
    if (password != repassword) {
        alert("两次密码输入不一致");
        return false;
    }
    if (userName != '' && password != '') {
        // 将用户名、密码和邮箱地址存储在userInfo对象中
        var userInfo = {
            userName: userName,
            userEmail: userEmail,
            password: password,
        };
        // 存储到localStorage中
        localStorage.setItem("userInfo", JSON.stringify(userInfo));
        alert("注册成功，跳转到登录页");
        setTimeout("location.href='login.html'", 1000);
    } else {
        alert("请正确注册！")
    }

};