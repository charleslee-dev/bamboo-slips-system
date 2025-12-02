// 页面加载完成后
$(function () {
    libraryNum();
    previewTotal();
    //鉴定宽度变化
    $(window).resize(function () {
        // 随机定位子元素
        $(".item").each(function (index) {
            var position = getRandomPosition($(this), index);
            $(this).css(position);
        });
    });
    $(document).ready(function () {
        $('[data-toggle="popover"]').popover();
    });

    //历史搜索添加动态效果
    $("#searchHistory a").hover(function () {
        $(this).children("img").attr('src', 'images/index/circle-checked.png');
        $(this).css("transform", "scale(1.1)");
    }, function () {
        $(this).children("img").attr('src', 'images/index/circle-no-checked.png');
        $(this).css("transform", "none");
    })

    var windowWidth = window.innerWidth;
    var startPosition = windowWidth * 0.4;

    var mapBody = $("#1");

    // 动态添加子元素
    for (var i = 1; i <= 4; i++) {
        var itemElement = $("<div>").addClass("item").attr("id", "item" + i);
        var TogetherElement = $("<div>").addClass("itemTogether");
        var hiddenItemsElement = $("<div>").addClass("hidden-items");
        let hiddenItemElement = $("<div>").addClass("hidden-item-first");
        hiddenItemsElement.append(hiddenItemElement);
        itemElement.append(TogetherElement);
        itemElement.append(hiddenItemsElement);
        mapBody.append(itemElement);
    }

    // 随机定位子元素
    $(".item").each(function (index) {
        var position = getRandomPosition($(this), index);
        $(this).css(position);
    });

    // 鼠标悬浮时显示隐藏元素
    $(".itemTogether1").hover(function () {

        $(".hidden-items").empty();

        var hiddenItemsElement = $(this).parent().find(".hidden-items");
        for (var j = 1; j <= 5; j++) {
            let hiddenItemElement = $("<div><span class='text-align-admin'></span></div>").addClass("hidden-item topFloor");
            hiddenItemsElement.append(hiddenItemElement);
        }

        $(this).parent().css({ 'width': '300px', 'height': '150px' });
        $(this).parent().find(".hidden-item").each(function (index) {
            $(this).queue(function () {
                $(this).addClass("active").dequeue();
            });
        });
    }, function () {
        // $(this).parent().find(".hidden-item").each(function (index) {
        //     $(this).queue(function () {
        //         $(this).removeClass("active").dequeue();
        //     });
        // });
    });

    $(".item1").mouseleave(function () {
        $(this).find(".hidden-item").each(function (index) {
            if (index !== 0) {
                $(this).queue(function () {
                    $(this).removeClass("active").dequeue();
                });
            }
            $(this).remove();
        });
    });

    // 鼠标悬浮在隐藏元素上时移动
    $(".hidden-item").hover(function () {
        $(this).css("transform", "translateY(-10px)");
        $(this).addClass("selected");
    }, function () {
        $(this).css("transform", "translateY(0)");
        $(this).removeClass("selected");
    });

    // 输入框点击和按键事件处理
    $("#searchInput").keyup(function (event) {
        let token = window.localStorage.getItem('token');
        if (token) {
            if (event.keyCode === 13) {
                searchInfo();
            }
        } else {
            $("#toastString").text("您未登錄此系統，請登錄后使用!");
            $('.toast').toast({ animation: true, delay: 2000 });
            $('.toast').toast('show');
        }
    });
    //验证登录
    userOnLogin();
});
//检测用户是否登录
function userOnLogin() {
    let token = window.localStorage.getItem('token');
    console.log(token)
    if (token) {
        $("#username").text("歡迎您，"+window.localStorage.getItem('username'));
        $("#username").removeClass();

    } else {
        $("#username").text('登錄');
        $(".text-logout").css("display", "none");
    }
}
function personInfo(){
    let token = window.localStorage.getItem('token');
    if (token) {
        window.location.href = 'html/personal.html';
    } else {
        window.location.href = 'html/login.html';
    }
}

function exitLogin() {
    window.localStorage.removeItem('token');
    window.localStorage.removeItem('status');
    window.localStorage.removeItem('user');
    window.location.href = 'index.html';
}

//返回首页
function Index() {
    window.location.href = 'index.html';
}


// 查询各类库文件数量
function libraryNum() {
    ajaxRequest({
        method: 'get',
        url: '/search/index/totalNum',
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            $("#searchHistory").empty();
            $("#searchHistory").append('<div id="searchHistory" class="d-flex justify-content-center align-items-center flex-wrap">\n' +
                '                        <a class="d-inline-flex vertical-center text-dark" data-toggle="tooltip" data-placement="right" onclick="jumpPage(1)" style="cursor: pointer;" title="收錄：' + success.data.bambooSlipsNum + '個">\n' +
                '                            <img src="images/index/circle-no-checked.png"\n' +
                '                                 class="searchHistoryItem"\n' +
                '                                 alt="">\n' +
                '                            </img>\n' +
                '                            實物庫\n' +
                '                        </a>\n' +
                '                        <a class="d-inline-flex vertical-center text-dark" data-toggle="tooltip" data-placement="right" onclick="jumpPage(2)" style="cursor: pointer;" title="收錄：' + success.data.annotationNum + '個">\n' +
                '                            <img src="images/index/circle-no-checked.png"\n' +
                '                                 class="searchHistoryItem"\n' +
                '                                 alt="">\n' +
                '                            </img>\n' +
                '                            釋文庫\n' +
                '                        </a>\n' +
                '                        <a class="d-inline-flex vertical-center text-dark" data-toggle="tooltip" data-placement="right" onclick="jumpPage(3)" style="cursor: pointer;" title="收錄：' + success.data.characterPatternNum + '個">\n' +
                '                            <img src="images/index/circle-no-checked.png"\n' +
                '                                 class="searchHistoryItem"\n' +
                '                                 alt="">\n' +
                '                            </img>\n' +
                '                            字形庫\n' +
                '                        </a>\n' +
                '                        <a class="d-inline-flex vertical-center text-dark" data-toggle="tooltip" data-placement="right" onclick="jumpPage(4)" style="cursor: pointer;" title="收錄：' + success.data.electronicRecordInfoNum + '個">\n' +
                '                            <img src="images/index/circle-no-checked.png"\n' +
                '                                 class="searchHistoryItem"\n' +
                '                                 alt="">\n' +
                '                            </img>\n' +
                '                            著錄庫\n' +
                '                        </a>\n' +
                '                        <a class="d-inline-flex vertical-center text-dark" data-toggle="tooltip" data-placement="right" onclick="jumpPage(5)" style="cursor: pointer;" title="收錄：' + success.data.literatureResourceNum + '個">\n' +
                '                            <img src="images/index/circle-no-checked.png"\n' +
                '                                 class="searchHistoryItem"\n' +
                '                                 alt="">\n' +
                '                            </img>\n' +
                '                            文獻庫\n' +
                '                        </a>\n' +
                '                        <a class="d-inline-flex vertical-center text-dark" data-toggle="tooltip" data-placement="right" onclick="jumpPage(6)" style="cursor: pointer;" title="收錄：' + success.data.expertNum + '個">\n' +
                '                            <img src="images/index/circle-no-checked.png"\n' +
                '                                 class="searchHistoryItem"\n' +
                '                                 alt="">\n' +
                '                            </img>\n' +
                '                            專家庫\n' +
                '                        </a>\n' +
                '                    </div>');
        }
    }).catch(error => {
        console.log(error);
    });
}
// 预览总数
function previewTotal(){
    ajaxRequest({
        method: 'get',
        url: '/search/index/searchTotal',
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            $("#preview").text(success.data ? success.data : '暫無');
        }
    }).catch(error => {
        $("#preview").text('暫無');
        console.log(error);
    });

}


// 查詢信息
function searchInfo(element) {
    let token = window.localStorage.getItem('token');
    if (token) {
        var searchInput = $("#searchInput").val();
        if (searchInput === "") {
            $('.toast').toast({ animation: true, delay: 3000 });
            $('.toast').toast('show');
        } else {
            goToWhere(searchInput);
        }
    } else {
        $("#toastString").text("您未登錄此系統，請登錄后使用!");
        $('.toast').toast({ animation: true, delay: 2000 });
        $('.toast').toast('show');
    }
}

// 查詢下拉菜單變化
function selectModeChange() {
    var selectVal = $("#selectMode").val();
    var children = $("#searchHistory").children("a");

    children.each(function (index, item) {
        if (index === parseInt(selectVal) - 1) {
            $(item).children("img").attr('src', 'images/index/circle-checked.png');
        } else {
            $(item).children("img").attr('src', 'images/index/circle-no-checked.png');
        }
    });
}

// 根據選擇的内容, 跳轉去相應界面
function goToWhere(searchInput) {
    switch ($("#selectMode").val()) {
        case '1':
            if (searchInput) {
                window.location.href = "html/searchReturnBig.html?searchInput=" + searchInput;
            } else {
                window.location.href = 'html/searchReturnBig.html?advancedQuery=1';
            }
            break;
        case '2':
            if (searchInput) {
                window.location.href = "html/searchReturnLittle.html?searchInput=" + searchInput;
            } else {
                window.location.href = 'html/searchReturnLittle.html?advancedQuery=1';
            }
            break;
        case '3':
            if (searchInput) {
                window.location.href = "html/searchReturnLittleFont.html?searchInput=" + searchInput;
            } else {
                window.location.href = 'html/searchReturnLittleFont.html?advancedQuery=1';
            }
            break;
        case '4':
            if (searchInput) {
                window.location.href = "html/searchReturnDescription.html?searchInput=" + searchInput;
            } else {
                window.location.href = 'html/searchReturnDescription.html?advancedQuery=1';
            }
            break;
        case '5':
            if (searchInput) {
                window.location.href = "html/searchReturnTable.html?searchInput=" + searchInput;
            } else {
                window.location.href = 'html/searchReturnTable.html?advancedQuery=1';
            }
            break;
        case '6':
            if (searchInput) {
                window.location.href = "html/searchReturnProfessor.html?searchInput=" + searchInput;
            } else {
                window.location.href = 'html/searchReturnProfessor.html?advancedQuery=1';
            }
            break;
    }
}

//首页点击快捷搜索 Homepage
function Homepage(homeId) {
    let token = window.localStorage.getItem('token');
    if (token) {
        window.location.href = 'html/searchReturnBig.html?homeId=' + homeId;
    } else {
        $("#toastString").text("您未登錄此系統，請登錄后使用!");
        $('.toast').toast({ animation: true, delay: 2000 });
        $('.toast').toast('show');
    }
}
function jumpPage(val) {
    let token = window.localStorage.getItem('token');
    if (token) {
        pageIump(val);
    } else {
        $("#toastString").text("您未登錄此系統，請登錄后使用!");
        $('.toast').toast({ animation: true, delay: 2000 });
        $('.toast').toast('show');
    }
}
function pageIump(val) {
     if (val === 1) {
        window.location.href = 'html/searchReturnBig.html';
    }else if (val === 2) {
        window.location.href = 'html/searchReturnLittle.html';
    }else if (val === 3) {
        window.location.href = 'html/searchReturnLittleFont.html';
    }else if (val === 4) {
        window.location.href = 'html/searchReturnDescription.html';
    }else if (val === 5) {
        window.location.href = 'html/searchReturnTable.html';
    }else if (val === 6) {
        window.location.href = 'html/searchReturnProfessor.html';
    }
}
//簡牘地圖位置計算
function getRandomPosition(element, index) {
    var mapBodyWidth = $("#mapBody").width();
    var mapBodyHeight = $("#mapBody").height();
    var elementWidth = element.outerWidth();
    var elementHeight = element.outerHeight();
    var startPositionX = mapBodyWidth * 0.2;
    var startPositionY = mapBodyHeight * 0.5;
    var itemPosition = [];

    if (mapBodyWidth > 991) {
        startPositionX = mapBodyWidth * 0.4;
        startPositionY = mapBodyHeight * 0.5;
        itemPosition = [
            {
                top: startPositionY,
                left: startPositionX
            },
            {
                top: startPositionY - 70,
                left: startPositionX + 160
            },
            {
                top: startPositionY - 55,
                left: startPositionX + 225
            },
            {
                top: startPositionY - 30,
                left: startPositionX + 500
            },
        ]
    } else {
        startPositionX = 0;
        startPositionY = 22;
        itemPosition = [
            {
                top: startPositionY,
                left: startPositionX
            },
            {
                top: startPositionY + 150,
                left: startPositionX
            },
            {
                top: startPositionY + 300,
                left: startPositionX
            },
            {
                top: startPositionY + 450,
                left: startPositionX
            },
        ]
        let child = $(element).children()[1];
        $.each($(child).children(), function (index, child) {
            if (index === 0) {
                $(child).css({
                    top: itemPosition[0].top + 10,
                    left: itemPosition[0].left + 5
                });
            } else {
                $(child).css({
                    top: itemPosition[0].top + 52,
                    left: itemPosition[0].left + 5
                });
            }
        })
    }

    var posX = Math.floor(Math.random() * (mapBodyWidth - elementWidth));
    var posY = Math.floor(Math.random() * (mapBodyHeight - elementHeight));
    return itemPosition[index];
}
