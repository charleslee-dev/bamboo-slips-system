let scale = 1;

$(function () {
    // 页面加载完成后
    $("#header").load("common/header.html");
    $("#footer").load("common/footer.html");

    //获取数据
    var urlParams = new URLSearchParams(window.location.search);
    var searchInput = urlParams.get('infoId');
    selectInfoById(searchInput);

    $("#bambooImg img").bind('mousewheel', function (event) {
        if (event.originalEvent.deltaY > 0) {
            scale -= 0.05;
            if (scale < 0.05) {
                scale = 0.05;
            }
            $(this).css('transform', 'scale(' + scale + ')');
        } else {
            scale += 0.05;
            $(this).css('transform', 'scale(' + scale + ')');
        }
    });
    $(document).on('contextmenu', 'img', function(e) {
        e.preventDefault();
        return false;
    });

});

//重置详情图片
function imgBoxClose () {
    scale = 1;
    $("#bambooImg img").css('transform', 'scale(' + scale + ')');
}
//简牍详情
function bambooDetail (element) {
    var pictures = element;
    var options = {
        // inline: true,
        url: 'data-original',
    };
    var viewer = new Viewer(pictures,options,{
        // fullscreen:false,
        keyboard:false,
        button: true,
        inline: false,
        zoomable: true,
        title: true,
        // toolbar:false,
        tooltip: false,
        minZoomRatio: 0.5,
        maxZoomRatio: 100,
        movable: true,
        interval: 2000,
        navbar: false,
        loading: true,
        show: function () {
            viewer.update();
        }
  })
    // var attrSrc = $(element).children('img').attr('src');
    // $("#bambooImg").children('img').attr('src', attrSrc);
    // $(".modal").modal('show');
}

//点击简号跳转查询
function associatedNumber(data){
    let selectedId = document.getElementById("associationCode").innerHTML;
    window.location.href = 'bambooDetails.html?selectedId=' + selectedId;
};
//根據id查詢信息
function selectInfoById (data) {
    ajaxRequest({
        method: 'get',
        url: '/search/info/characterPattern/' + data,
        data: {}
    }).then(success => {
        if (success.code === 200) {
            $(".carousel-indicators").empty();
            $(".carousel-inner").empty();
            $(".carousel-inner").append('\n' +
                '<div class="carousel-item active" onclick="bambooDetail(this)">\n' +
                '     <img decoding="async"\n' +
                '          src="' + success.data.image + '" data-original="' + success.data.image + '">\n' +
                '</div>');
            // $(".carousel-indicators").append('<li data-target="#carouselBody" data-slide-to="' + 0 + '" class="active">\n' +
            //     '                                            <img src="' + success.data.image + '" >\n' +
            //     '                                        </li>');
            $("#source").text(success.data.generalCalledDesc + success.data.code ? success.data.generalCalledDesc + '簡號：'+ success.data.code : '暫無');
            $("#code").text(success.data.code ? success.data.code : '暫無');
            $("#chineseCharacter").text(success.data.chineseCharacter ? success.data.chineseCharacter : '暫無');
            $("#annotation").text(success.data.annotation ? success.data.annotation : '暫無');
            $("#pinyin").html(success.data.pinyin ? success.data.pinyin : '暫無');
            $("#fontDesc").text(success.data.fontDesc ? success.data.fontDesc : '暫無');
            $("#associationCode").text(success.data.associationCode ? success.data.associationCode : '暫無');
            // $("#source").text(success.data.associationCode ? '[来源]： 《简牍》' + success.data.associationCode : '暫無');
            $("#releaseTime").text(success.data.releaseTime ? success.data.releaseTime : '暫無');
            $("#chineseName").text(success.data.chineseCharacter ? success.data.chineseCharacter : '暫無');
        }
    }).catch(error => {
        console.log(error);
    });
}
