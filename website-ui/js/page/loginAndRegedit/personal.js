$(function () {
    // 页面加载完成后
    $("#header").load("common/header.html")
    $("#footer").load("common/footer.html")

    // 获取用户信息
    register();
});

// 获取个人信息
function register() {
    let userId = JSON.parse(window.localStorage.getItem('user')).id;
    ajaxRequest({
        method: 'get',
        url: '/end/user/' + userId,
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            $("#vipFlag").text(success.data.vipFlag===1 ? 'VIP用户' : '普通用户');
            $("#userName").text(success.data.userName ? success.data.userName : '暫無');
            $("#realName").text(success.data.realName ? success.data.realName : '暫無');
            $("#workUnit").text(success.data.workUnit ? success.data.workUnit : '暫無');
            $("#address").text(success.data.address ? success.data.address.replace(',','') : '暫無');
            $("#email").text(success.data.email ? success.data.email : '暫無');
            $("#phone").text(success.data.phone ? success.data.phone : '暫無');

        }
    }).catch(error => {
        $("#toastString").text("获取失败！");
    });
}

// 跳转个人信息编辑页面
function information(){
    setTimeout(function () {
        window.location.href = 'editPersonal.html';
    }, 20);
}