$(function () {
    let token = window.localStorage.getItem('token');
    let status = window.localStorage.getItem('status');
    let username = window.localStorage.getItem('username');
    if(!token){
        $("#toastString").text("請登錄后訪問系統資源！");
        $('.toast').toast({ animation: true, delay: 1000 });
        $('.toast').toast('show');
        setTimeout(() => {
            window.location.href = 'login.html';
        }, 1000);
        return false;
    }
    if(status==2){
        $("#toastString").text('賬號暫未激活，請先激活！');
        $('.toast').toast({ animation: true, delay: 1000 });
        $('.toast').toast('show');
        $('.toast').on('hidden.bs.toast', function () {
            window.location.href = 'activation.html';
        });
        return false;
    }
    $("#username").text(username);
});
function exit() {
    window.localStorage.removeItem('token');
    window.localStorage.removeItem('status');
    window.localStorage.removeItem('user');

    $("#toastString").text("退出成功！");
    $('.toast').toast({ animation: true, delay: 2000 });
    $('.toast').toast('show');
    setTimeout(() => {
        window.location.href = 'login.html';
    }, 1000);
}

//返回首页
function Index() {
    window.location.href = '../index.html';
}


