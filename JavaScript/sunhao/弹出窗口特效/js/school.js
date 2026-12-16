function choose(obj) {
    console.log(obj.innerHTML);
    window.opener.document.getElementById("school").value = obj.innerHTML;
    self.close();
    opener.focus();
}


var links = document.querySelectorAll("table a");
for (var i in links) {
    links[i].onclick = function () {
        choose(this);
    }
}