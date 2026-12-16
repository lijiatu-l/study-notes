// 增加订单
document.querySelector("#addBtn").onclick = function () {
  // 获取用户输入的书名、数量和单价
  var bookName = document.querySelector("#bookName").value;
  var num = document.querySelector("#num").value;
  var price = document.querySelector("#price").value;
  // 获取表格对象
  var table = document.querySelector(".style-table");
  // 使用表格对象的插入行方法插入新行到表格末尾
  var newRow = table.insertRow(-1);
  var newTd1 = newRow.insertCell(0);
  var newTd2 = newRow.insertCell(1);
  var newTd3 = newRow.insertCell(2);
  var newTd4 = newRow.insertCell(3);
  var newTd5 = newRow.insertCell(4);
  newTd1.innerHTML = bookName;
  newTd2.innerHTML = num;
  newTd3.innerHTML = "￥" + price;
  newTd4.innerHTML = num * price;
  newTd5.innerHTML = `
            <input
                type="button"
                name=""
                id=""
                value="修改数量"
                onclick="changeOper(this)"
              />
              <input
                type="button"
                name=""
                id=""
                value="删除信息"
                onclick="delectOper(this)"
              />
    `;
  // 清空文本框的值
  document.querySelector("#bookName").value = "";
  document.querySelector("#num").value = "";
  document.querySelector("#price").value = "";
};

function changeOper(obj) {
  var index = obj.parentNode.parentNode.rowIndex;
  obj.parentNode.parentNode.className = "active-row";
  if (obj.value == "修改数量") {
    var num = obj.parentNode.parentNode.cells[1].innerHTML;
    obj.parentNode.parentNode.cells[1].innerHTML =
      "<input type='text' class='modify' value='" + num + "'/>";
    obj.value = "确定修改";
  } else {
    var num = obj.parentNode.parentNode.cells[1].firstElementChild.value;
    obj.parentNode.parentNode.cells[1].innerHTML = num;
    obj.parentNode.parentNode.cells[3].innerHTML =
      num * obj.parentNode.parentNode.cells[2].innerHTML.substr(1);
    obj.value = "修改数量";
    obj.parentNode.parentNode.className = "";
  }
}
function delectOper(obj) {
  var delRow = obj.parentNode.parentNode;
  delRow.parentNode.removeChild(delRow);
}
