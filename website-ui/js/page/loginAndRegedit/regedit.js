//驗證碼
var captcha = '';
//驗證碼字體
var fontFamily = ['Arial', 'Verdana', 'Tahoma', 'Georgia', 'Times New Roman', 'Courier New', 'Comic Sans MS'];
var option = '';
$(function () {
    // 页面加载完成后
    $("#footer").load("common/footer.html")
});

//密码验证
function checkpassword() {
    var password = document.getElementById("password").value;
    var passwordTwo = document.getElementById("passwordTwo").value;
    if (password == passwordTwo) {
        document.getElementById("tishi").innerHTML = "";
        return true;
    } else {
        document.getElementById("tishi").innerHTML = "<br><font color='red'>兩次輸入密碼不壹致!</font>";
        return false;
    }
    return false;
}

let countdownTimer;

function startCountdown() {
    let count = 60; // 倒计时60秒
    const button = document.getElementById('sendButton');
    button.disabled = true;
    button.textContent = '倒計時 ' + count + 's';
    countdownTimer = setInterval(() => {
        if (count <= 0) {
            clearInterval(countdownTimer);
            button.textContent = '獲取郵箱驗證碼';
            button.disabled = false;
        } else {
            button.textContent = '倒計時 ' + count + 's';
            count--;
        }
    }, 1000);

}

//获取注册邮箱验证码
function sendRegisterCode() {
    const email = document.getElementById('email').value;
    if (!email) {
        alert("請輸入郵件地址!");
        return;
    }
    ajaxRequest({
        method: 'get',
        url: '/end/user/sendRegisterCode/' + email,
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            alert("郵箱驗證碼已發送，可能會有延後，請耐心等待！");
        } else {
            alert(success.msg);
        }
    }).catch(error => {
        console.log(error);
        alert("登錄失敗！");
    });
    startCountdown(); // 开始倒计时
}

//获取注册邮箱验证码
function sendForgetPwdCode() {
    const email = document.getElementById('email').value;
    if (!email) {
        alert("請輸入郵件地址!");
        return;
    }
    ajaxRequest({
        method: 'get',
        url: '/end/user/sendForgetPwdCode/' + email,
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            alert("郵箱驗證碼已發送，可能會有延後，請耐心等待！");
        } else {
            alert(success.msg);
        }
    }).catch(error => {
        console.log(error);
        alert("登錄失敗！");
    });
    startCountdown(); // 开始倒计时
}

//注册
function doRegedit() {
    // 获取checkbox元素
    var checkbox = document.getElementById('option');
    // 检查checkbox是否被选中
    if (!checkbox.checked) {
        alert("請查看申請須知！");
        return;
    }
    var validity = document.getElementById("form").checkValidity();
    console.log("validity", validity)
    if (validity === false)
        return false;
    var username = $('#userName').val().trim();
    var password = $('#password').val().trim();
    var phone = $('#phone').val().trim();
    var email = $('#email').val().trim();
    var realName = $('#realName').val().trim();
    var workUnit = $('#workUnit').val().trim();
    var country = $('#country').val().trim();
    var validateCode = $('#validateCode').val().trim();
    let loginData = {};
    loginData.userName = username;
    loginData.password = password;
    loginData.realName = realName;
    loginData.workUnit = workUnit;
    loginData.country = country;
    if (country === '中國大陸（China）') {
        var province = document.getElementById("province").value.trim();
        var city = document.getElementById("city").value.trim();
        loginData.address = province + ',' + city;
    } else {
        loginData.address = document.getElementById("address").value.trim();
    }
    loginData.phone = phone;
    loginData.email = email;
    loginData.validateCode = validateCode;
    ajaxRequest({
        method: 'post',
        url: '/end/user/register',
        data: JSON.stringify(loginData),
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            alert("賬號已提交審核，審核通過後我們會郵件通知您，請注意查收！");
            window.location.href = 'login.html';
        } else {
            alert(success.msg);
        }
    }).catch(error => {
        console.log(error);
        alert("登錄失敗！");
    });
}

function findPassword() {
    var validity = document.getElementById("form").checkValidity();
    if (validity === false)
        return false;
    var password = $('#password').val().trim();
    var passwordTwo = $('#passwordTwo').val().trim();
    var email = $('#email').val().trim();
    var code = $('#validateCode').val().trim();
    if (!code) {
        alert("請輸入郵箱驗證碼!");
        return false;
    }
    if (password !== passwordTwo) {
        alert("兩次輸入密碼不壹致!");
        return false;
    }
    ajaxRequest({
        method: 'get',
        url: '/end/user/forgetPwd',
        data: 'email=' + email + '&password=' + password + '&code=' + code,
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            alert("密碼修改成功，祝您工作愉快！");
            window.location.href = 'login.html';
        } else {
            alert(success.msg);
        }
    }).catch(error => {
        console.log(error);
        alert("登錄失敗！");
    });
}