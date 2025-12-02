$(function () {
    // 页面加载完成后
    let status = window.localStorage.getItem('status');
    if(status!=2){
        $("#toastString").text('賬號已激活，不能重復操作！');
        $('.toast').toast({ animation: true, delay: 1000 });
        $('.toast').toast('show');
        $('.toast').on('hidden.bs.toast', function () {
            window.location.href = 'personal.html';
        });
        return false;
    }
    let token = window.localStorage.getItem('token');
    if(!token){
        $("#toastString").text("請登錄後訪問系統資源！");
        $('.toast').toast({ animation: true, delay: 1000 });
        $('.toast').toast('show');
        setTimeout(() => {
            window.location.href = 'login.html';
        }, 2000);
        return false;
    }
    $("#footer").load("common/footer.html")
});
//激活
function getSubmit() {
    var validity = document.getElementById("form").checkValidity();
    if(validity === false)
        return false;
    var userId = JSON.parse(window.localStorage.getItem('user')).id;

    // 检查checkbox是否被选中
    var checkbox = document.getElementById('option');
    if (!checkbox.checked) {
        $("#toastString").text("請查看激活須知！");
        $('.toast').toast({ animation: true, delay: 2000 });
        $('.toast').toast('show');
        return false;
    }
    var phone = $('#phone').val().trim();
    var email = $('#email').val().trim();
    var realName = $('#realName').val().trim();
    var workUnit = $('#workUnit').val().trim();
    var country = $('#country').val().trim();
    let loginData = {}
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
    loginData.id = userId;
    register(JSON.stringify(loginData));
}

function register(data) {
    ajaxRequest({
        method: 'post',
        url: '/end/user/active',
        data: data,
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            window.localStorage.setItem('status', '1');
            $("#toastString").text("恭喜您，妳的賬號激活成功，正在跳轉");
            $('.toast').toast({ animation: true, delay: 2000 });
            $('.toast').toast('show');
            setTimeout(function () {
                window.location.href = '../index.html';
            }, 2000);
        } else if(success.code === 500) {
            $("#toastString").text(success.msg);
            $('.toast').toast({ animation: true, delay: 2000 });
            $('.toast').toast('show');
        }
    }).catch(error => {
        console.log(error);
        $("#toastString").text("激活失敗！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    });
}