let userId = '';
document.addEventListener('DOMContentLoaded', function () {
    // 在这里写入你的代码，它会在页面的DOM内容加载完成后执行，但可能在样式和图片等其他资源加载之前
    userId = JSON.parse(window.localStorage.getItem('user')).id;
    // 获取用户信息
    getPersonalInfo();
});
$(function () {
    // 页面加载完成后
    $("#header").load("common/header.html")
    $("#footer").load("common/footer.html")
});

// 获取个人信息
function getPersonalInfo() {
    ajaxRequest({
        method: 'get',
        url: '/end/user/' + userId,
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            window.localStorage.setItem('user', JSON.stringify(success.data));
            document.getElementById('userName').value = success.data.userName ? success.data.userName : '';
            document.getElementById('realName').value = success.data.realName ? success.data.realName : '';
            document.getElementById('workUnit').value = success.data.workUnit ? success.data.workUnit : '';
            document.getElementById('email').value = success.data.email ? success.data.email : '';
            document.getElementById('phone').value = success.data.phone ? success.data.phone : '';
            document.getElementById('country').value = success.data.country ? success.data.country : '';
            var address = success.data.address;
            if (address) {
                if (success.data.country === '中國大陸（China）'){
                    document.getElementById("addressGroup").innerHTML = '<div class="form-row">\n' +
                        '                            <label for="address"></label>\n' +
                        '                            <select class="form-control col" id="province" onchange="loadCities()" required>\n' +
                        '                            </select>\n' +
                        '                            <select class="form-control col ml-1" id="city" required>\n' +
                        '                            </select>\n' +
                        '                            <div class="invalid-feedback">請選擇單位地址</div>\n' +
                        '                        </div>';
                    loadProvinces()
                    const arr = address.split(',');
                    console.log("arr", arr)
                    $("#province").val(arr[0])
                    $("#province").trigger('change')
                    $("#city").val(arr[1])
                } else {
                    document.getElementById("addressGroup").innerHTML = '<div class="form-row">\n' +
                        '                            <label for="address"></label>\n' +
                        '                            <input class="form-control" id="address" placeholder="請輸入您的工作單位"\n' +
                        '                                   required\n' +
                        '                                   title="請輸入單位地址" type="text">\n' +
                        '                            <div class="invalid-feedback">請選擇單位地址</div>\n' +
                        '                        </div>';
                    document.getElementById('address').value = address;
                }
            }
        }
    }).catch(error => {
        $("#toastString").text("获取失败！");
    });
}

//注册
function doPersonal() {
    var validity = document.getElementById("form").checkValidity();
    if (validity === false)
        return;
    var username = $('#userName').val().trim();
    var phone = $('#phone').val().trim();
    var email = $('#email').val().trim();
    var realName = $('#realName').val().trim();
    var workUnit = $('#workUnit').val().trim();
    var country = $('#country').val().trim();
    let loginData = {};
    loginData.userName = username;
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
    savePersonInfo(JSON.stringify(loginData));

}

function savePersonInfo(data) {
    ajaxRequest({
        method: 'post',
        url: '/end/user/put',
        data: data,
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            $("#toastString").text("用户信息修改成功");
            $('.toast').toast({animation: true, delay: 2000});
            $('.toast').toast('show');
            getPersonalInfo();
            setTimeout(function () {
                window.location.href = 'personal.html';
            }, 2000);
        } else if (success.code === 500) {
            $("#toastString").text(success.msg);
            $('.toast').toast({animation: true, delay: 2000});
            $('.toast').toast('show');
        }
    }).catch(error => {
        console.log(error);
        $("#toastString").text("用户信息修改失敗！");
        setTimeout(function () {
            window.location.href = 'personal.html';
        }, 2000);
    });
}