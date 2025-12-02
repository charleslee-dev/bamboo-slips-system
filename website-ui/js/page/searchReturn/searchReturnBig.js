//基本数据
let currentPage = 1;
let pageSize = 8;
let totalPages = 10;
let dataList;
let leftMenu='';

// 页面加载完成后
$(function () {

    $("#header").load("common/header.html");
    $("#footer").load("common/footer.html");

    selectLeftMenu();
    //获取数据
    var urlParams = new URLSearchParams(window.location.search);
    var searchInput = urlParams.get('searchInput');
    var advancedQuery = urlParams.get('advancedQuery');
    var homeId = urlParams.get('homeId');

    //觸發高级查询
    if (advancedQuery) {
        $('#collapseBox').collapse();
    } else if (searchInput) {
        let selectConditions = {};
        selectConditions.pageNum = currentPage;
        selectConditions.pageSize = pageSize;
        selectConditions.annotation = searchInput;
        selectConditions.annotationType = 2;
        selectInfo(JSON.stringify(selectConditions));
        $('#searchInput').val(searchInput);
    } else if (homeId) {
        let selectConditions = {};
        selectConditions.pageNum = currentPage;
        selectConditions.pageSize = pageSize;
        selectConditions.generalCalledId = homeId;
        selectInfo(JSON.stringify(selectConditions));


    } else {
        let selectConditions = {};
        selectConditions.pageNum = currentPage;
        selectConditions.pageSize = pageSize;
        selectInfo(JSON.stringify(selectConditions));
    }

    // 输入框点击和按键事件处理
    $("#searchInput").keyup(function (event) {
        if (event.keyCode === 13) {
            searchInfo();
        }
    });

    // 跳转页码输入框点击和按键事件处理
    $("#goToPage").keyup(function (event) {
        if (event.keyCode === 13) {
            goToPageNum($(this).val());
        }
    });
    // 设置延迟时间，单位为毫秒
    $('.detailsEvent').tooltip({
        delay: { "show": 100, "hide": 100 } // 设置延迟时间，单位为毫秒
    });

    $(document).on('contextmenu', 'img', function(e) {
        e.preventDefault();
        return false;
    });
});

//查詢條件下拉框切換
function selectConditionChange(element) {
    console.log(element);
    var selectVal = $(element).val();
    switch (selectVal) {
        case 'generalCalledId':
            selectDictData('bamboo_slips_general_called', element);
            break;
        case 'relicsId':
            selectDictData('bamboo_slips_relics', element);
            break;
        case 'easternEraId':
            selectDictData('bamboo_slips_eastern_era', element);
            break;
        case 'typeId':
            selectDictData('bamboo_slips_type', element);
            break;
        case 'formId':
            selectDictData('bamboo_slips_form', element);
            break;
        case 'figureId':
            selectDictData('bamboo_slips_figure', element);
            break;
        case 'materialId':
            selectDictData('bamboo_slips_material', element);
            break;
        case 'fontId':
            selectDictData('bamboo_slips_font', element);
            break;
        case 'packageId':
            selectDictData('bamboo_slips_package', element);
            break;
        default:
            $(element).parent().siblings().remove();
            $(element).parent().after('<input type="text" class="form-control form-control-sm" aria-label="查詢" placeholder="請輸入需要查詢的内容">');
            $(element).parent().next().after('<div class="input-group-append">\n' +
                '                                            <select class="form-control form-control-sm">\n' +
                '                                                <option value="1">精確</option>\n' +
                '                                                <option value="2">模糊</option>\n' +
                '                                            </select>\n' +
                '                                        </div>');
            break;
    }
}

//查询字典值
function selectDictData(selectString, element) {
    ajaxRequest({
        method: 'get',
        url: '/search/list/type/' + selectString,
        data: {}
    }).then(success => {
        if (success.code === 200) {
            $(element).parent().next().remove();
            $(element).parent().after('<select class="form-control form-control-sm"></select>');
            success.data.forEach(item => {
                $(element).parent().next().append("<option value=\"" + item.dictValue + "\">" + item.dictLabel + "</option>");
            });
            $(element).parent().next().next().remove();
        }
    }).catch(error => {
        console.log(error);
        $("#toastString").text("字典值查詢失敗！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    });
}
//左侧点击查询
function queryBamboo(data) {
    resetSelectConditions();
    //$('#searchInput').val('');
    let selectedId = $(data).attr('id');
    let selectedName = $(data).attr('name');

    $('#searchParamsContainer').html('')
    // 使用 jQuery 创建元素
    const paramSpan = $('<span>', {
        class: 'badge badge-success ml-2 position-relative p-1 pr-4',
        id: selectedId,
        html: `
            <button type="button" class="close2 position-absolute" 
                    style="top: -5px; right: 0; padding: 0; margin: 0;" 
                    onclick="removeSearchParam(this)">&times;</button>
            ${selectedName}
        `
    });

    // 修正选择器，添加 # 以正确选择 ID 为 searchParamsContainer 的元素
    $('#searchParamsContainer').append(paramSpan);


    let list = $(data).parent().children('p');
    $.each(list, function (index, item) {
        if (item !== $(data)) {
            $(item).children('label').css("color", "#fff");
        }
    });
    $(data).children('label').css("color", "yellow");
    $(data).children('label').css("font-weight", "600");
    currentPage = 1;
    let selectConditions = {};
    selectConditions.pageNum = currentPage;
    selectConditions.pageSize = pageSize;
    selectConditions.generalCalledId = selectedId;
    if($('#searchInput').val()!=''){
        selectConditions.annotation = $('#searchInput').val();
        selectConditions.annotationType = 2;
    }
    selectInfo(JSON.stringify(selectConditions));

}
//清除标签
function removeSearchParam(button) {
    $(button).parent().remove();
    resetLeftMenu();
}
// 查詢信息
function searchInfo(element) {
    if (element) {
        selectInfo(element);
    } else {
        searchInfoPlus();
    }
}

//关键字查询
function searchInfoKeyWord() {
    //resetLeftMenu();
    resetSelectConditions();
    let searchInput = $("#searchInput").val();
    if (searchInput === "") {
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    } else {
        let selectConditions = {};
        currentPage = 1;
        selectConditions.pageNum = currentPage;
        selectConditions.pageSize = pageSize;
        selectConditions.annotation = searchInput;
        selectConditions.annotationType = 2;
        if($('#searchParamsContainer').html()!==''){
            selectConditions.generalCalledId = $('#searchParamsContainer').children('span') .attr('id')
        }
        selectInfo(JSON.stringify(selectConditions));
    }
}

//高级查询
function searchInfoPlus() {
    //resetLeftMenu();
    $('#searchInput').val('');
    let selectConditions = {};
    currentPage = 1;
    selectConditions.pageNum = currentPage;
    selectConditions.pageSize = pageSize;
    $("select[id^='searchMenu']").each(function () {
        let selectValue = $(this).val();
        let text = $(this).find('option:selected').text();
        let selectInputVal = $(this).parent().next().val();
        let selectInputType = null;
        if (selectInputVal) {
            selectConditions[selectValue] = selectInputVal;
            if ($(this).parent().parent().children().length > 2) {
                selectInputType = $(this).parent().next().next().find('select').val();
                selectConditions[selectValue + 'Type'] = selectInputType;
            }
        }
    });

    let startDate = $("#startDate").val();
    let endDate = $("#endDate").val();
    if (startDate) {
        selectConditions.releaseStartTime = startDate;
    }
    if (endDate) {
        selectConditions.releaseEndTime = endDate;
    }
    if($('#searchParamsContainer').html()!==''){
        selectConditions.generalCalledId = $('#searchParamsContainer').children('span') .attr('id')
    }
    selectInfo(JSON.stringify(selectConditions));
}

//重置查询
function resetSelectConditions() {
    $("#searchConditions").empty();
    $("#searchConditions").append('<div class="d-inline-flex justify-content-between w-100 align-items-center mt-3">\n' +
        '                                    <div class="text-center ml-3 mr-2 h-100" style="width: 100px;height: 100%">\n' +
        '                                        <!--nbsp-->\n' +
        '                                    </div>\n' +
        '                                    <div class="input-group">\n' +
        '                                        <div class="input-group-prepend">\n' +
        '                                            <select id="searchMenu1" class="form-control form-control-sm" onchange="selectConditionChange(this)">\n' +
        '                                                <option value="code">簡號</option>\n' +
        '                                                <option value="name">品名</option>\n' +
        '                                                <option value="annotation">釋文-A</option>\n' +
        '                                                <option value="annotationBack">釋文-B</option>\n' +
        '                                                <option value="generalCalledId">通稱</option>\n' +
        '                                                <option value="relicsId">遺址</option>\n' +
        '                                                <option value="easternEraId">時代中歷</option>\n' +
        '                                                <option value="westernEra">時代西歷</option>\n' +
        '                                                <option value="typeId">類型</option>\n' +
        '                                                <option value="formId">形制</option>\n' +
        '                                                <option value="figureId">紋飾</option>\n' +
        '                                                <option value="materialId">材質</option>\n' +
        '                                                <option value="fontId">字體</option>\n' +
        '                                                <option value="annotationProofreading">釋文/校記</option>\n' +
        '                                                <option value="length">長</option>\n' +
        '                                                <option value="width">寬</option>\n' +
        '                                                <option value="thickness">厚</option>\n' +
        '                                                <option value="path">徑</option>\n' +
        '                                                <option value="weight">重量</option>\n' +
        '                                                <option value="longitude">徑度</option>\n' +
        '                                                <option value="latitude">緯度</option>\n' +
        '                                                <option value="record">著錄</option>\n' +
        '                                                <option value="packageId">單件/合編</option>\n' +
        '                                                <option value="associationCode">關聯簡號</option>\n' +
        '                                                <option value="collectionLocation">館藏地點</option>\n' +
        '                                            </select>\n' +
        '                                        </div>\n' +
        '                                        <input type="text" class="form-control form-control-sm" aria-label="查詢" placeholder="請輸入需要查詢的内容">\n' +
        '                                        <div class="input-group-append">\n' +
        '                                            <select class="form-control form-control-sm">\n' +
        '                                                <option value="1">精確</option>\n' +
        '                                                <option value="2">模糊</option>\n' +
        '                                            </select>\n' +
        '                                        </div>\n' +
        '                                    </div>\n' +
        '                                    <div class="ml-3 mr-3" style="width: 62px" onclick="addSearchConditions(this)">\n' +
        '                                        <img src="../images/common/addItem.png" alt="">\n' +
        '                                    </div>\n' +
        '                                </div>\n' +
        '                                <div class="d-flex justify-content-between w-100 align-items-center mt-4">\n' +
        '                                    <div class="font-weight-bold ml-3 mr-2 d-inline-flex justify-content-center align-items-center" style="width: 100px;height: 31px">\n' +
        '                                        <div>時間範圍</div>\n' +
        '                                    </div>\n' +
        '                                    <div class="input-group .input-group-sm">\n' +
        '                                        <div class="input-group-prepend">\n' +
        '                                            <div class="input-group-text" style="background: none;border-radius: 0;font-size: 14px;padding: 0 10px;">發佈時間</div>\n' +
        '                                        </div>\n' +
        '                                        <input type="date" id="startDate" class="form-control form-control-sm" aria-label="查詢" placeholder="請輸入需要查詢的内容">\n' +
        '                                        <div class="d-flex align-items-center ml-1 mr-1">\n' +
        '                                            <img src="../images/common/removeItem.png" alt="">\n' +
        '                                        </div>\n' +
        '                                        <input type="date" id="endDate" class="form-control form-control-sm" aria-label="查詢" placeholder="請輸入需要查詢的内容">\n' +
        '                                    </div>\n' +
        '                                    <div style="width: 100px;height: 31px">\n' +
        '                                    </div>\n' +
        '                                </div>');
}

// 高級查詢添加條件
function addSearchConditions(element) {
    var length = $(element).parent().parent().children().length;
    $(element).parent().after('<div class="d-flex justify-content-between w-100 align-items-center mt-3">\n' +
        '                                    <div class="border font-weight-bold ml-3 mr-2 d-inline-flex justify-content-center align-items-center" style="width: 100px;height: 31px">\n' +
        '                                        <div>AND</div>\n' +
        '                                    </div>\n' +
        '                                    <div class="input-group">\n' +
        '                                        <div class="input-group-prepend">\n' +
        '                                            <select id="searchMenu' + (length + 1) + '" class="form-control form-control-sm" onchange="selectConditionChange(this)">\n' +
        '                                                <option value="code">簡號</option>\n' +
        '                                                <option value="name">品名</option>\n' +
        '                                                <option value="annotation">釋文-A</option>\n' +
        '                                                <option value="annotationBack">釋文-B</option>\n' +
        '                                                <option value="generalCalledId">通稱</option>\n' +
        '                                                <option value="relicsId">遺址</option>\n' +
        '                                                <option value="easternEraId">時代中歷</option>\n' +
        '                                                <option value="westernEra">時代西歷</option>\n' +
        '                                                <option value="typeId">類型</option>\n' +
        '                                                <option value="formId">形制</option>\n' +
        '                                                <option value="figureId">紋飾</option>\n' +
        '                                                <option value="materialId">材質</option>\n' +
        '                                                <option value="fontId">字體</option>\n' +
        '                                                <option value="annotationProofreading">釋文/校記</option>\n' +
        '                                                <option value="length">長</option>\n' +
        '                                                <option value="width">寬</option>\n' +
        '                                                <option value="thickness">厚</option>\n' +
        '                                                <option value="path">徑</option>\n' +
        '                                                <option value="weight">重量</option>\n' +
        '                                                <option value="longitude">徑度</option>\n' +
        '                                                <option value="latitude">緯度</option>\n' +
        '                                                <option value="record">著錄</option>\n' +
        '                                                <option value="packageId">單件/合編</option>\n' +
        '                                                <option value="associationCode">關聯簡號</option>\n' +
        '                                                <option value="collectionLocation">館藏地點</option>\n' +
        '                                            </select>\n' +
        '                                        </div>\n' +
        '                                        <input type="text" class="form-control form-control-sm" aria-label="查詢" placeholder="請輸入需要查詢的内容">\n' +
        '                                        <div class="input-group-append">\n' +
        '                                            <select class="form-control form-control-sm">\n' +
        '                                                <option value="1">精確</option>\n' +
        '                                                <option value="2">模糊</option>\n' +
        '                                            </select>\n' +
        '                                        </div>\n' +
        '                                    </div>\n' +
        '                                    <div class="ml-3" onclick="removeSearchConditions(this)">\n' +
        '                                        <img src="../images/common/removeItem.png" alt="">\n' +
        '                                    </div>\n' +
        '                                    <div class="ml-3 mr-3" onclick="addSearchConditions(this)">\n' +
        '                                        <img src="../images/common/addItem.png" alt="">\n' +
        '                                    </div>\n' +
        '                                </div>');
}

// 高級查詢刪除條件
function removeSearchConditions(element) {
    $(element).parent().remove();
}

//查看详情
function bambooDetails(element) {
    let selectedId = $(element).attr('id');
    window.open('bambooDetails.html?infoId=' + selectedId);
}

//查询左侧信息栏数据
function selectLeftMenu() {
    ajaxRequest({
        method: 'get',
        url: '/search/list/bambooSlipsGeneralCalledInfo',
        data: {}
    }).then(success => {
        if (success.code === 200) {
            leftMenu+='<h6>數字簡牘</h6>';
            success.data.forEach(item => {
                leftMenu+='<p class="\"detailsEvent\" onclick=\"queryBamboo(this)\" id="' + item.generalCalledId + '" name="' + item.generalCalledName + '">\n' +
                    '       <label  for="' + item.generalCalledId + '" data-toggle="tooltip" data-placement="right" title="收錄：' + item.bambooSlipsCount + '個">' + item.generalCalledName + '</label>' +
                    '      </p>';
            });
            resetLeftMenu();
        }

    }).catch(error => {
        console.log(error);
        $("#toastString").text("查詢失敗！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    });
}
function resetLeftMenu(){
    $("#leftMenu").empty();
    $("#leftMenu").append(leftMenu);
}
//查询所有数据（分页）
function selectInfo(data) {
    $(".returnItems").empty();
    $(".pagination").empty();
    dataList = data;
    ajaxRequest({
        method: 'post',
        url: '/search/list/bambooSlips',
        data: data ? data : {},
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {

            success.rows.forEach(item => {
                $(".returnItems").append("<div class=\"item\" id=\"" + item.id + "\" onclick=\"bambooDetails(this)\" onerror=\"this.src='../images/searchReturn/errorImg.png'\">\n" +
                    "     <div class=\"img-Box\">\n" +
                    "          <img src=\" " + item.url + " \" alt=\"\">\n" +
                    "     </div>\n" +
                    "     <span>来源：" + item.generalCalledDesc + " </span>\n" +
                    "     <span>簡號：" + item.code + " </span>\n" +
                    "</div>");
            });

            $(".pagination").append('<li class="page-item" id="prev"><a class="page-link" onclick="goPrevious()"><</a></li>')
            totalPages = Math.ceil(success.total / pageSize);
            let startNum = (parseInt(currentPage) - 3 <= 0) ? 1 : parseInt(currentPage) - 3;
            let endNum = (parseInt(currentPage) + 3 > totalPages) ? parseInt(totalPages) : parseInt(currentPage) + 3;
            for (let i = startNum; i <= endNum; i++) {
                if (i === parseInt(currentPage)) {
                    $(".pagination").append('<li class="page-item"><a class="page-link" onclick="goToPageNum(' + (i) + ')" style="background-color: #e2d3b2;">' + (i) + '</a></li>');
                } else {
                    $(".pagination").append('<li class="page-item"><a class="page-link" onclick="goToPageNum(' + (i) + ')">' + (i) + '</a></li>');
                }
            }
            if (success.total === 0) {
                $(".pagination").append('<li class="page-item"><a class="page-link" onclick="goToPageNum(' + 1 + ')" style="background-color: #e2d3b2;">' + 1 + '</a></li>');
            }
            $(".pagination").append('<li class="page-item" id="next"><a class="page-link" onclick="goNext()">></a></li>');
            let searchInput = $("#searchInput").val();
            $("#selectReturnString").text('實物庫檢索 / 查詢詞：' + (searchInput ? searchInput : '無') + ' / ' + success.total + '個符合的項目');
        }
    }).catch(error => {
        console.log(error);
        $("#toastString").text("查詢失敗！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    });
}
//跳转页码
function goToPageNum(pageNum) {
    if (!pageNum) {
        $("#toastString").text("請輸入需要跳轉的頁碼");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    } else if (currentPage === '1' && pageNum === '1') {
        $("#toastString").text("已经是第一页了");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    } else if (pageNum > totalPages) {
        $("#toastString").text("一共就" + totalPages + "页哦");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    } else {
        currentPage = pageNum;
        let list = JSON.parse(dataList)
        list['pageNum'] = pageNum;
        searchInfo(JSON.stringify(list));
    }
}
//上一页
function goPrevious() {
    if (currentPage === 1) {
        $("#toastString").text("已經是第一頁了");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    } else {
        currentPage -= 1;
        let list = JSON.parse(dataList)
        list['pageNum'] -= 1;
        console.log(JSON.stringify(list));
        searchInfo(JSON.stringify(list));
    }
}

//下一页
function goNext() {
    if (currentPage === totalPages) {
        $("#toastString").text("已經是最後一頁了");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    } else {
        currentPage += 1;
        let list = JSON.parse(dataList)
        list['pageNum'] += 1;
        console.log(JSON.stringify(list));
        searchInfo(JSON.stringify(list));
    }
}
