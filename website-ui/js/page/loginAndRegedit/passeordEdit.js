let userId = '';
document.addEventListener('DOMContentLoaded', function () {
    // 在这里写入你的代码，它会在页面的DOM内容加载完成后执行，但可能在样式和图片等其他资源加载之前
    userId = JSON.parse(window.localStorage.getItem('user')).id;
});
$(function () {
    // 页面加载完成后
    $("#header").load("common/header.html")
    $("#footer").load("common/footer.html")    
});
//修改密码
function doLogin() {
    var oldPwd = $('#oldPwd').val().trim();
    var newPwd = $('#newPwd').val().trim();
    var passwordTwo = document.getElementById("passwordTwo").value.trim();
    if(newPwd != passwordTwo){
        alert("两次输入密码不一致!");
        return false;
    }
    if(newPwd.length<6){
        alert('新密码必须是大于6位的字符与数字组合');
        return false;
    }
    if(checkpassword()){
        let loginData = {};
        loginData.oldPwd = oldPwd;
        loginData.newPwd = newPwd;
        loginData.userId = userId;
        editRegister(JSON.stringify(loginData));
    }

}
function editRegister(data) {
    ajaxRequest({
        method: 'post',
        url: '/end/user/updatePwd',
        data: data,
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            alert("密码修改成功！");
            window.location.href = 'personal.html';

        } else if(success.code === 500) {
            alert(success.msg);
        }
    }).catch(error => {
        alert("密码修改失敗！");
        window.location.href = 'personal.html';
    });
}

//密码验证
function checkpassword() {
    var newPwd = document.getElementById("newPwd").value;
    var passwordTwo = document.getElementById("passwordTwo").value;

    if (newPwd == passwordTwo) {
        document.getElementById("tishi").innerHTML = "";
        return true;

    } else {
        document.getElementById("tishi").innerHTML = "<br><font color='red'>两次输入密码不一致!</font>";
        return false;
    }
}