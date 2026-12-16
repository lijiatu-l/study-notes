var num = Math.floor(Math.random() * 15);
// 设置随机头像
document.querySelector("#avatar").setAttribute("src", "images/" + num + ".jpg");
btn.onclick = function () {
  // 获取目前有的评论信息
  var replyDivs = document.querySelectorAll("div.reply-item");
  // 创建新评论的div
  var reply_div = document.createElement("div");
  // 设置div的class样式
  reply_div.setAttribute("class", "reply-item");
  var userName = document.querySelector("#name").value;
  var content = document.querySelector("#txt").value;
  // 设置div的内容
  reply_div.innerHTML = `        
            <div class="user">
              <div class="user-face">
                <img src="images/${num}.jpg" alt="" />
              </div>
              <div class="user-name">${userName}</div>
              <p>${content}</p>
            </div>
            <div class="info">
              <span>${showTime()}</span>
              <span>1</span>
              <span></span>
              <span><a class="remove" href="#">删除</a></span>
            </div>
      `;
  replyDivs[0].parentNode.appendChild(reply_div);
  // 清空文本框内容
  document.querySelector("#name").value = "";
  document.querySelector("#txt").value = "";
  // 重新获取删除链接，将新增的删除链接添加到removes中
  removes = document.querySelectorAll("a.remove");
  removeInfo();
};
// 用于生成当前时间
function showTime() {
  var now = new Date();
  var year = now.getFullYear();
  var month = now.getMonth() + 1;
  var date = now.getDate();
  var hour = now.getHours();
  var minute = now.getMinutes();
  if (hour < 0) hour = "0" + hour;
  minute = minute < 10 ? "0" + minute : minute;
  return year + "-" + month + "-" + date + " " + hour + ":" + minute;
}

// 实现删除功能
// 将removes定义成全局变量
var removes = document.querySelectorAll("a.remove");
function removeInfo() {
  for (var i = 0; i < removes.length; i++) {
    // 删除链接触发单击事件
    removes[i].onclick = function () {
      this.parentNode.parentNode.parentNode.parentNode.removeChild(
        this.parentNode.parentNode.parentNode
      );
    };
  }
}
// 调用删除函数
removeInfo();
