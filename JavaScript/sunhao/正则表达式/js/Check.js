function $(elementId) {
	return document.getElementById(elementId);
}
/*用户名验证*/
function checkUser() {
	var user = $("user").value;
	var userId = $("user_prompt");
	userId.innerHTML = "";
	var reg = /^[a-zA-Z][a-zA-Z0-9]{3,15}$/;
	if (reg.test(user) == false) {
		userId.innerHTML = "<img src='images/error.png'/>用户名不正确";
		return false;
	}
	userId.innerHTML = "<img src='images/ok.png'/>";
	return true;
}
/*密码验证*/
function checkPwd() {
	var pwd = $("pwd").value;
	var pwdId = $("pwd_prompt");
	pwdId.innerHTML = "";
	var reg = /^[a-zA-Z0-9]{4,10}$/;
	if (reg.test(pwd) == false) {
		pwdId.innerHTML = "<img src='images/error.png'/>密码长度在4-10之间";
		return false;
	}
	pwdId.innerHTML = "<img src='images/ok.png'/>";
	return true;
}

function checkRepwd() {
	var repwd = $("repwd").value;
	var pwd = $("pwd").value;
	var repwdId = $("repwd_prompt");
	repwdId.innerHTML = "";
	if (pwd != repwd) {
		repwdId.innerHTML = "<img src='images/error.png'/>两次输入的密码不一致";
		return false;
	}
	repwdId.innerHTML = "<img src='images/ok.png'/>";
	return true;
}

/*验证邮箱*/
function checkEmail() {
	var email = $("email").value;
	var email_prompt = $("email_prompt");
	email_prompt.innerHTML = "";

	var reg = /^\w+@\w+\.(com)$|(cn)$/;
	if (reg.test(email) == false) {
		email_prompt.innerHTML = "<img src='images/error.png'/>Email格式不正确，例如web@sohu.com";
		return false;
	}
	email_prompt.innerHTML = "<img src='images/ok.png'/>";
	return true;
}
/*验证手机号码*/
function checkMobile() {
	var mobile = $("mobile").value;
	var mobileId = $("mobile_prompt");
	var regMobile = /^1\d{10}$/;
	if (regMobile.test(mobile) == false) {
		mobileId.innerHTML = "<img src='images/error.png'/>手机号码不正确，请重新输入";
		return false;
	}
	mobileId.innerHTML = "<img src='images/ok.png'/>";
	return true;
}
/*生日验证*/
function checkBirth() {
	var birth = $("birth").value;
	var birthId = $("birth_prompt");
	var reg = /^((19\d{2})|(200\d)|(201[0-5]))-(0?[1-9]|1[0-2])-(0?[1-9]|[1-2]\d|3[0-1])$/;
	if (reg.test(birth) == false) {
		birthId.innerHTML = "生日格式不正确，例如1980-5-12或1988-05-04";
		return false;
	}
	birthId.innerHTML = "<img src='images/ok.png'/>";
	return true;
}
function checkAll(){
  var ok = checkUser() & checkPwd() & checkRepwd() & checkEmail() & checkMobile() & checkBirth();
  if(ok){
    document.getElementById("register_form").style.display = "none";
    var box = document.getElementById("register_success");
    box.hidden = false;
    box.style.display = "block";
    return false;
  }
  return false;
}