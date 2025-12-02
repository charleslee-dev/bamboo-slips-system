let scale = 1;
var boxes;
var currentScale = 1;
var XScale = 0.7;
var YScale = 0.7;
var layer;
$('#closeButton').hide();
$('#closeButton1').hide();
$('#closeButton2').hide();
$('#closeButton3').hide();
$('#closeButton4').hide();
$(function () {
    // 页面加载完成后
    $("#header").load("common/header.html");
    $("#footer").load("common/footer.html");

    //获取数据
    var urlParams = new URLSearchParams(window.location.search);
    var searchInput = urlParams.get('infoId');
    var selectedId = urlParams.get('selectedId');//字体跳转实物详情

    selectInfoById(searchInput, selectedId);

    let selectConditionsing = {};
    selectConditionsing.pageNum = 1;
    selectConditionsing.pageSize = 6;
    selectInfoing(JSON.stringify(selectConditionsing));

    // 页面加载完成后禁用右键
    $(document).on('contextmenu', function(e) {
        e.preventDefault(); // 阻止右键菜单的默认行为
        return false; // 确保在某些浏览器中也能生效
    });
});
// 根据接口获取图片详情
function pictureDetails(element) {
    let selectedId = $(element).attr('id');
    ajaxRequest({
        method: 'get',
        url: '/search/info/bambooSlipsImageMark/' + selectedId,
        // data: data ? data : {},
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            if (success.data.length != 0) {
                var markPositionList = [];
                success.data.forEach((item, index) => {
                    markPositionList.push(item)
                })
                bambooDetail(element, markPositionList);
            } else {
                var pictures = element;
                var viewer = new Viewer(pictures, {
                    // fullscreen:false,
                    keyboard: false,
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
            }
        }
    }).catch(error => {
        console.log(error);
        $("#toastString").text("查詢失敗！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    });
}


//重置详情图片
function bambooDetail(element, markPositionList) {
    // 出现弹窗时禁止滚动页面
    document.documentElement.style.overflowY = 'hidden';

    var width = window.innerWidth;
    var height = window.innerHeight;
    var Xdisplacement = 0;// 水平偏移量
    var Ydisplacement = 0;// 垂直偏移量
    var YDifference = 0; //Y移动位置
    var stage = new Konva.Stage({
        container: 'imageViewer',
        width: width,
        height: height,
    });
    $('#closeButton').show();
    $('#closeButton1').show();
    $('#closeButton2').show();
    $('#closeButton4').show();
    var imageUrl = $(element).children('img').attr('src');
    layer = new Konva.Layer();

    // 将所有的控件放进组
    var group = new Konva.Group({
        draggable: true,
        x: stage.width() / 2,
        y: stage.height() / 18,
        scaleX: XScale,
        scaleY: YScale,
    });


    Konva.Image.fromURL(imageUrl, function (darthNode) {
        darthNode.setAttrs({
            x: Xdisplacement,
            y: Ydisplacement,
            // scaleX: XScale,
            // scaleY: YScale,
        });
        group.add(darthNode);
        markPositionList.forEach((item, index) => {
            var arr = item.markPosition.split(',');
            var rect1 = new Konva.Rect({
                x: parseFloat(arr[0]) + parseFloat(Xdisplacement),
                y: parseFloat(arr[1]) + parseFloat(Ydisplacement),
                width: arr[2],
                height: arr[3],
                stroke: 'red',
                strokeWidth: 2,
                // draggable: true,
            });
            group.add(rect1);

            var labelLeft = new Konva.Label({
                x: parseFloat(arr[0]) + parseFloat(Xdisplacement) + parseFloat(arr[2]),
                y: parseFloat(arr[1]) + 20,
                opacity: 0.75,
            });
            labelLeft.add(
                new Konva.Tag({
                    fill: 'green',
                    pointerDirection: 'left',
                    pointerWidth: 20,
                    pointerHeight: 28,
                    lineJoin: 'round',
                }),
                new Konva.Text({
                    text: item.chineseCharacter,
                    fontFamily: 'Calibri',
                    fontSize: 24,
                    padding: 10,
                    fill: 'white',
                })
            );
            rect1.on('mouseover', function () {
                group.add(labelLeft);
                labelLeft.show()
            });
            rect1.on('mouseout', function () {
                labelLeft.hide()

            });
            document.getElementById('closeButton4').addEventListener(
                'click',
                function () {
                    rect1.hide();
                    layer.draw();
                    $('#closeButton4').hide();
                    $('#closeButton3').show();
                },
            );
            document.getElementById('closeButton3').addEventListener(
                'click',
                function () {
                    rect1.show();
                    layer.draw();
                    $('#closeButton3').hide();
                    $('#closeButton4').show();
                },
            );
        })
        layer.drawHit();

        document.getElementById('closeButton').addEventListener(
            'click',
            function () {
                stage.hide();
                $('#closeButton').hide();
                $('#closeButton1').hide();
                $('#closeButton2').hide();
                $('#closeButton3').hide();
                $('#closeButton4').hide();
                document.documentElement.style.overflowY = 'scroll';
            },

            false
        );

        document.getElementById('closeButton1').addEventListener(
            'click',
            function () {
                var scale = group.scaleX() * 1.1; // 缩放比例增加10%
                group.scaleX(scale);
                group.scaleY(scale);
                // 缩放Group对象，并保持原始位置
                group.position({
                    x: group.x(),
                    y: group.y()
                });
                layer.batchDraw();

            },
        );
        document.getElementById('closeButton2').addEventListener(
            'click',
            function () {

                var scale = group.scaleX() * 0.9; // 缩放比例减少10%
                group.scaleX(scale);
                group.scaleY(scale);
                group.position({
                    x: group.x(),
                    y: group.y()
                });
                layer.batchDraw();
            },
        );


    });
    group.on('mouseover', function () {
        document.body.style.cursor = 'pointer';
    });
    group.on('mouseout', function () {
        document.body.style.cursor = 'default';
    });
    layer.add(group);
    stage.add(layer);
}

//跳转文献详情bambooDetailsing
function bambooDetailsing(element) {
    let selectedId = $(element).attr('id');
    window.open('articleDetails.html?infoId=' + selectedId)
}


//根據id查詢信息
function selectInfoById(data, code) {
    ajaxRequest({
        method: 'get',
        url: '/search/info/bambooSlips?id=' + (data ? data :'') + '&code=' + decodeURIComponent(code),
        data: {}
    }).then(success => {
        if (success.code === 200) {
            $(".carousel-indicators").empty();
            $(".carousel-inner").empty();
            success.data.urlList.forEach((item, index) => {
                if (index === 0) {
                    $(".carousel-inner").append('\n' +
                        '<div class="carousel-item active" onclick="pictureDetails(this)" id="' + item.id + '">\n' +
                        // '<div id="imageContainer">\n' +
                        '     <img decoding="async"\n' +
                        '          src="' + item.url + '" data-original="' + item.url + '">\n' +
                        // '</div>\n' +
                        '</div>');
                    $(".carousel-indicators").append('<li data-target="#carouselBody" data-slide-to="' + index + '" class="active">\n' +
                        '                                            <img src="' + item.url + '" data-original="' + item.url + '">\n' +
                        '                                        </li>');
                } else {
                    $(".carousel-inner").append('\n' +
                        '<div class="carousel-item" onclick="pictureDetails(this)" id="' + item.id + '">\n' +
                        // '<div id="imageContainer">\n' +
                        '     <img decoding="async"\n' +
                        '          src="' + item.url + '" data-original="' + item.url + '">\n' +
                        // '</div>\n' +
                        '</div>');
                    $(".carousel-indicators").append('<li data-target="#carouselBody" data-slide-to="' + index + '">\n' +
                        '                                            <img src="' + item.url + '" data-original="' + item.url + '">\n' +
                        '                                        </li>');
                }
            });
            $(".annotations").empty();

            success.data.annotations.forEach((item, index) => {
                $(".annotations").append('<div class="d-flex annotationA" style="max-width: 98%;align-items: stretch;">\n' +
                    '                                    <div>\n' +
                    '                                        <span>釋文-<span id="annotationTitle">' + item.title + '</span></span>\n' +
                    '                                    </div>\n' +
                    '                                    <div>\n' +
                    // '                                        <span id="annotation">'+ item.annotation +'</span>\n' +
                    '                                        <pre id="annotation">'+ item.annotation +'</pre>\n' +
                    '                                    </div>\n' +
                    '                                </div>');
            });
            // $("#source").text(success.data.record + success.data.code ? success.data.record + '簡號：'+ success.data.code : '暫無');
            $("#source").text((success.data.record ? success.data.record : '') + (success.data.code ? ' 簡號：'+ success.data.code : '暫無'));
            $("#code").text(success.data.code ? success.data.code : '暫無');
            $("#name").text(success.data.name ? success.data.name : '暫無');
            $("#bambooName").text(success.data.name ? success.data.name : '暫無');


            $("#generalCalledDesc").text(success.data.generalCalledDesc ? success.data.generalCalledDesc : '暫無');
            $("#relics").text(success.data.relics ? success.data.relics : '暫無');
            $("#easternEraDesc").text(success.data.easternEraDesc ? success.data.easternEraDesc : '暫無');
            $("#westernEra").text(success.data.westernEra ? success.data.westernEra : '暫無');
            $("#typeDesc").text(success.data.typeDesc ? success.data.typeDesc : '暫無');
            $("#formDesc").text(success.data.formDesc ? success.data.formDesc : '暫無');
            $("#figureDesc").text(success.data.figureDesc ? success.data.figureDesc : '暫無');
            $("#note").text(success.data.note ? success.data.note : '暫無');

            $("#materialDesc").text(success.data.materialDesc ? success.data.materialDesc : '暫無');

            if (!success.data.fontDesc) {
                $("#show3").attr("style", "display:none;");
            } else {
                $("#fontDesc").text(success.data.fontDesc ? success.data.fontDesc : '暫無');
            }
            if (!success.data.annotationProofreading) {
                $("#show4").attr("style", "display:none;");
            } else {
                $("#annotationProofreading").text(success.data.annotationProofreading ? success.data.annotationProofreading : '暫無');
            }
            if (!success.data.length || !success.data.width || !success.data.thickness || !success.data.path || !success.data.weight
                || !success.data.longitude || !success.data.latitude) {
                $("#show1").attr("style", "display:none;");
            } else {
                $("#bambooData").html('長：' + (success.data.length ? success.data.length : '暫無&nbsp;&nbsp;')
                    + '寬：' + (success.data.width ? success.data.width : '暫無&nbsp;&nbsp;')
                    + '厚：' + (success.data.thickness ? success.data.thickness : '暫無&nbsp;&nbsp;')
                    + '經：' + (success.data.path ? success.data.path : '暫無&nbsp;&nbsp;')
                    + '重量：' + (success.data.weight ? success.data.weight : '暫無&nbsp;&nbsp;')
                    + '經度：' + (success.data.longitude ? success.data.longitude : '暫無&nbsp;&nbsp;')
                    + '緯度：' + (success.data.latitude ? success.data.latitude : '暫無&nbsp;&nbsp;'));
            }
            if (!success.data.record) {
                $("#show5").attr("style", "display:none;");
            } else {
                $("#record").text(success.data.record ? success.data.record : '暫無');
            }
            if (!success.data.packageDesc) {
                $("#show6").attr("style", "display:none;");
            } else {
                $("#packageDesc").text(success.data.packageDesc ? success.data.packageDesc : '暫無');
            }
            if (!success.data.associationCode) {
                $("#show7").attr("style", "display:none;");
            } else {
                $("#associationCode").text(success.data.associationCode ? success.data.associationCode : '暫無');
            }
            if (!success.data.collectionLocation) {
                $("#show8").attr("style", "display:none;");
            } else {
                $("#collectionLocation").text(success.data.collectionLocation ? success.data.collectionLocation : '暫無');
            }

            $("#specificMaterial").text(success.data.specificMaterial ? success.data.specificMaterial : '暫無');

            if (!success.data.integrality) {
                $("#show10").attr("style", "display:none;");
            } else {
                $("#integrality").text(success.data.integrality ? success.data.integrality : '暫無');
            }
            $("#releaseTime").text(success.data.releaseTime ? success.data.releaseTime : '暫無');
            $(".expertBox").empty();
        } else if (success.code === 500) {
            $("#toastString").text("未找到相关信息！");
            $('.toast').toast({ animation: true, delay: 3000 });
            $('.toast').toast('show');
            setTimeout(() => {
                window.location.href = 'searchReturnBig.html';
            }, 2000);
        }
    }).catch(error => {
        console.log(error);

    });
}

//查询研究文献
function selectInfoing(data) {
    ajaxRequest({
        method: 'post',
        url: '/search/list/literatureResource',
        data: data ? data : {},
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            $(".meaning").empty();
            success.rows.forEach(item => {
                $(".meaning").append("<a href=\"#\" id=\"" + item.id + "\" onclick=\"bambooDetailsing(this)\" class=\"list-group-item list-group-item-action border rounded mb-2 bg-light\">" + item.name + "</a>")
            });

        }

    }).catch(error => {
        console.log(error);
        $("#toastString").text("查詢失敗！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    });
}
