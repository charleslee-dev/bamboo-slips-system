const active = 'docker';
//获取配置信息
function getHostConfig() {
    let serverAddress = '';
    switch (active) {
        case 'local':
            serverAddress = 'http://192.168.0.24:8080';
            break;
        case 'test':
            serverAddress = 'http://127.0.0.1:8080';
            break;
        case 'docker':
            serverAddress = 'https://jdsjgl.nwnu.edu.cn/prod-api';
            break;
    }
    return serverAddress;
}
//请求后台接口通用方法
function ajaxRequest(config) {
    if (config.url.slice(0, 8) === '/search/') {
        if (config.url.slice(8, 13) === 'index') {
            return new Promise((resolve, reject) => {
                $.ajax({
                    type: config.method,
                    url: getHostConfig() + config.url,
                    data: config.data,
                    contentType: config.contentType,
                    success: function (response) {
                        resolve(response);
                    },
                    error: function (xhr, status, error) {
                        if (xhr.status === 411) {
                            locking();
                            return false;
                        }
                        reject(error);
                    }
                });
            });

        } else {
            return new Promise((resolve, reject) => {
                $.ajax({
                    type: config.method,
                    url: getHostConfig() + config.url,
                    data: config.data,
                    contentType: config.contentType,
                    headers: { Authorization: "Bearer " + window.localStorage.getItem('token') },
                    success: function (response) {
                        if (response.code === 401) {
                            window.localStorage.removeItem('token');
                            window.localStorage.removeItem('status');
                            window.localStorage.removeItem('user');
                            $("#toastString").text("登錄過期，請先登錄！");
                            $('.toast').toast({ animation: true, delay: 3000 });
                            $('.toast').toast('show');
                            setTimeout(function () {
                                window.location.href = 'login.html';
                            }, 1000);
                            return false;
                        }
                        resolve(response);
                    },
                    error: function (xhr, status, error) {
                        if (xhr.status === 411) {
                            locking();
                            return false;
                        }
                        reject(error);
                    }
                });
            });
        }
    }else {
        return new Promise((resolve, reject) => {
            $.ajax({
                type: config.method,
                url: getHostConfig() + config.url,
                data: config.data,
                contentType: config.contentType,
                headers: { Authorization: "Bearer " + window.localStorage.getItem('token') },
                success: function (response) {
                    if (response.code === 401) {
                        window.localStorage.removeItem('token');
                        window.localStorage.removeItem('status');
                        window.localStorage.removeItem('user');
                        $("#toastString").text("登錄過期，請先登錄！");
                        $('.toast').toast({ animation: true, delay: 3000 });
                        $('.toast').toast('show');
                        setTimeout(function () {
                            window.location.href = 'login.html';
                        }, 1000);
                        return false;
                    }
                    resolve(response);
                },
                error: function (xhr, status, error) {
                    if (xhr.status === 411) {
                        locking();
                        return false;
                    }
                    reject(error);
                }
            });
        });
    }
}
//加锁
function locking() {
    ajaxRequest({
        method: 'get',
        url: '/captchaImage',
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200){
            $("#unlockCodeImg").attr("src","data:image/gif;base64," + success.img);
            $("#unlockUUID").val(success.uuid);
        }
    });
    $("#lockModal").modal('show');
}
//重新获取加锁验证码
function resetLockCode() {
    ajaxRequest({
        method: 'get',
        url: '/captchaImage',
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200){
            $("#unlockCodeImg").attr("src","data:image/gif;base64," + success.img);
            $("#unlockUUID").val(success.uuid);
        }
    });
}

//解锁
function unlockConfine() {
    let code =  $("#unlockCode").val();
    let uuid =  $("#unlockUUID").val();
    if(!code){
        $("#errorMsg").text('请輸入驗證碼！');
        resetLockCode();
        return;
    }
    ajaxRequest({
        method: 'get',
        url: '/end/user/unlock/'+code+'/'+uuid,
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200){
            location.reload();
        }else{
            $("#errorMsg").text('驗證碼輸入錯誤！');
            resetLockCode();
        }
    });

}

