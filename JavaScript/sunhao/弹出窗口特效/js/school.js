function choose(obj) {
    console.log(obj.innerHTML);
    window.opener.document.getElementById("school").value = obj.innerHTML;
    // 当前窗口关闭
    self.close();
    opener.focus();
}


var links = document.querySelectorAll("table a");
// 监听所有的链接，是否触发单击事件
for (var i in links) {
    links[i].onclick = function () {
        choose(this);
    }
}