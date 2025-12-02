//驗證碼
var captcha = '';
//驗證碼字體
var fontFamily = ['Arial', 'Verdana', 'Tahoma', 'Georgia', 'Times New Roman', 'Courier New', 'Comic Sans MS'];

$(function () {
    // 页面加载完成后
    $("#header").load("common/header.html");
    //$("#footer").load("common/footer.html");

    // 生成初始验证码
    createCodeImg();

    //回显用户保存记住的密码
    $("#userName").val(window.localStorage.getItem('username') ? window.localStorage.getItem('username') : '');
    $("#password").val(window.localStorage.getItem('password') ? window.localStorage.getItem('password') : '');

    $("#code").keyup(function (event){
        if (event.keyCode === 13) {
            doLogin();
        }
    });
});

//刷新驗證碼
function createCodeImg() {
    captcha = generateCaptcha(4);
    drawCaptcha(captcha);
}

//生成驗證碼
function generateCaptcha(length) {
    var characters = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789';
    var result = '';
    for (var i = 0; i < length; i++) {
        result += characters.charAt(Math.floor(Math.random() * characters.length));
    }
    return result;
}

//根據生成的驗證碼進行繪畫
function drawCaptcha(text) {
    var canvas = document.getElementById('captchaCanvas');
    var ctx = canvas.getContext('2d');

    // 清除画布
    ctx.clearRect(0, 0, canvas.width, canvas.height);

    // 绘制背景
    ctx.fillStyle = '#FFFFFF';
    ctx.fillRect(0, 0, canvas.width, canvas.height);

    // 绘制文本
    var fontSize = getFontSize(canvas);
    var letterSpacing = canvas.width / (text.length + 1); // 水平间距

    ctx.textBaseline = 'middle';
    ctx.textAlign = 'center';

    for (var i = 0; i < text.length; i++) {
        var x = (i + 1) * letterSpacing;
        var y = canvas.height / 2;

        ctx.save(); // 保存当前状态

        // 设置文字样式
        ctx.font = fontSize + 'px ' + getRandomArrayElement(fontFamily);
        ctx.fillStyle = getRandomColor();

        // 随机旋转文字
        var rotation = (Math.random() - 0.5) * Math.PI * 0.4;
        ctx.translate(x, y);
        ctx.rotate(rotation);

        // 绘制文字
        ctx.fillText(text[i], 0, 0);

        ctx.restore(); // 恢复到之前的状态
    }
}

function getFontSize(canvas) {
    var availableHeight = canvas.height * 0.5; // 占满画布的50%
    var fontSize = availableHeight; // 初始字体大小
    var text = 'M'; // 用于计算字体高度的示例文本
    var ctx = canvas.getContext('2d');

    while (true) {
        ctx.font = fontSize + 'px ' + getRandomArrayElement(fontFamily);
        var textHeight = ctx.measureText(text).width;

        if (textHeight <= availableHeight) {
            return fontSize;
        }

        fontSize--;
    }
}

function getRandomArrayElement(array) {
    return array[Math.floor(Math.random() * array.length)];
}

function getRandomColor() {
    var letters = '0123456789ABCDEF';
    var color = '#';
    for (var i = 0; i < 6; i++) {
        color += letters[Math.floor(Math.random() * 16)];
    }
    return color;
}

//登录
function doLogin() {
    var username = $('#userName').val().trim();
    var password = $('#password').val().trim();
    var code = $('#code').val().trim();
    if (username === '') {
        $("#toastString").text("賬號不能爲空！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
        return;
    } else if (password === '') {
        $("#toastString").text("密碼不能爲空！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
        return;
    } else if (code === '') {
        $("#toastString").text("驗證碼不能爲空！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
        return;
    } else if (code.toLowerCase() != captcha.toLowerCase()) {
        $("#toastString").text("您輸入的驗證碼不對！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
        return;
    }

    let loginData = {};
    loginData.phone = username;
    loginData.password = password;

    ajaxRequest({
        method: 'post',
        url: '/end/user/login',
        data: JSON.stringify(loginData),
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            window.localStorage.setItem('username', success.data.user.userName);
            window.localStorage.setItem('status', success.data.user.status);
            window.localStorage.setItem('user', JSON.stringify(success.data.user));
            window.localStorage.setItem('token', success.data.token);
            if ($('#rememberPwd').is(':checked')) {
                window.localStorage.setItem('password', password);
            }else{
                window.localStorage.removeItem('password');
            }

            if (success.data.user.status == 2) {
                $("#toastString").text('賬號暫未激活，請先激活');
                $('.toast').toast({ animation: true, delay: 2000 });
                $('.toast').toast('show');
                $('.toast').on('hidden.bs.toast', function () {
                    window.location.href = 'activation.html';
                });
            } else {
                $("#toastString").text("登錄成功，即將跳轉首頁！");
                $('.toast').toast({ animation: true, delay: 2000 });
                $('.toast').toast('show');
                $('.toast').on('hidden.bs.toast', function () {
                    window.location.href = '../index.html';
                });
            }
        }else {
            $("#toastString").text(success.msg);
            $('.toast').toast({ animation: true, delay: 2000 });
            $('.toast').toast('show');
        }
    }).catch (error => {
        console.log(error);
        $("#toastString").text("登錄失敗！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    });

}
