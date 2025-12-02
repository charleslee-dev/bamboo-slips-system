//驗證碼
var captcha = '';
//驗證碼字體
var fontFamily = ['Arial', 'Verdana', 'Tahoma', 'Georgia', 'Times New Roman', 'Courier New', 'Comic Sans MS'];
var option = '';
$(function () {
    // 页面加载完成后
    $("#header").load("common/header.html")
    $("#footer").load("common/footer.html")

    // 生成初始验证码
    createCodeImg();
});

var imgUrl;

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

//密码验证
function checkpassword() {
    var password = document.getElementById("password").value;
    var passwordTwo = document.getElementById("passwordTwo").value;

    if (password == passwordTwo) {
        document.getElementById("tishi").innerHTML = "<br><font color='green'>两次密码输入一致</font>";
        return true;

    } else {
        document.getElementById("tishi").innerHTML = "<br><font color='red'>两次输入密码不一致!</font>";
        return false;
    }
}
  
//注册
function doLogin() {
    var name = $('#name').val().trim();
    if(name==''){
        alert('aaaa');
        return false
    }
    token

    return true;
    var author = $('#author').val().trim();
    var authorUnit = $('#authorUnit').val().trim();
    var source = $('#source').val().trim();
    var publishDate = $('#publishDate').val().trim();
    var excerpt = $('#excerpt').val().trim();
    var keyWord = $('#keyWord').val().trim();
    var typeId = $('#typeId').val().trim();
    var categoryNumber = $('#categoryNumber').val().trim();

    let loginData = {};
        loginData.name = name;
        loginData.author = author;
        loginData.authorUnit = authorUnit;
        loginData.source = source;
        loginData.publishDate = publishDate;
        loginData.excerpt = excerpt;
        loginData.keyWord = keyWord;
        loginData.typeId = typeId;
        loginData.categoryNumber = categoryNumber;
        loginData.annex = '123';
        register(JSON.stringify(loginData))

}

function register(data) {
    ajaxRequest({
        method: 'post',
        url: '/literatureResource/literatureResource/contribute',
        data: data,
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            $("#toastString").text("投稿成功！");
            $('.toast').toast({ animation: true, delay: 2000 });
            $('.toast').toast('show');
            setTimeout(function () {
                window.location.href = 'submission.html';
            }, 2000);
        }
    }).catch(error => {
        console.log(error);
        $("#toastString").text("投稿失敗！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    });
}
// function doLogin() {   
    // const file = document.querySelector('input[type=file]').files[0];
    // const chunkSize = 1024 * 1024; // 每个切片的大小为1MB
    // const chunkCount = Math.ceil(file.size / chunkSize);
    // console.log(file);
    // for (let i = 0; i < chunkCount; i++) {
    //     const chunk = file.slice(chunkSize * i, i === chunkCount - 1 ? file.size : chunkSize * (i + 1));
    //     const formData = new FormData();
    //     formData.append('file', chunk);
    //     formData.append('filename', file.name);
    //     formData.append('chunkIndex', i);
    //     formData.append('chunkCount', chunkCount);
    //     // console.log(formData);
    //     // ajaxRequest({
    //     //     method: 'post',
    //     //     url: '/search/upload',
    //     //     data: formData
    //     // }).then(response => {
    //     //     $("#toastString").text("文件上传成功");
    //     //     $('.toast').toast({ animation: true, delay: 2000 });
    //     //     $('.toast').toast('show');
    //     // }).catch(error => {
    //     //     console.error(error);
    //     // });
    // }
// }