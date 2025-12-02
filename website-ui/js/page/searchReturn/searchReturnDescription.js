//基本数据
let currentPage = 1;
let pageSize = 5;
let totalPages = 10;
let dataList;

// 页面加载完成后
$(function () {

    $("#header").load("common/header.html");
    $("#footer").load("common/footer.html");

    //获取数据
    var urlParams = new URLSearchParams(window.location.search);
    var searchInput = urlParams.get('searchInput');
    var advancedQuery = urlParams.get('advancedQuery');

    //觸發高级查询
    if (advancedQuery) {
        $('#collapseBox').collapse();
    } else if (searchInput) {
        let selectConditions = {};
        selectConditions.pageNum = currentPage;
        selectConditions.pageSize = pageSize;
        selectConditions.bookName = searchInput;
        selectConditions.bookNameType = 2;
        selectInfo(JSON.stringify(selectConditions));
        selectLeftMenu()
        $('#searchInput').val(searchInput);
    } else {
        let selectConditions = {};
        selectConditions.pageNum = currentPage;
        selectConditions.pageSize = pageSize;
        selectInfo(JSON.stringify(selectConditions));
        selectLeftMenu()
    }

    //查看詳情
    $(".mediaBox").click(function () {
        let selectedId = $(this).attr('id');
        window.location.href = 'searchReturnDescriptionBookDetails.html?infoId=' + selectedId;
    });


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
});
//查看详情
function bambooDetails(element) {
    let selectedId = $(element).attr('id');
    window.open('searchReturnDescriptionBookDetails.html?infoId=' + selectedId)
}
//跳转页码
function goToPageNum(pageNum) {
    if (!pageNum) {
        $("#toastString").text("請輸入需要跳轉的頁碼");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    } else if (pageNum === '1') {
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
        console.log(JSON.stringify(list));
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

//查詢條件下拉框切換
function selectConditionChange(element) {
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
            $(element).parent().after('<select class="form-control"></select>');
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
    let selectedId = $(data).attr('id');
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
    selectInfo(JSON.stringify(selectConditions));
}

//查询所有数据（分页）
function selectInfo(data) {
    $(".pagination").empty();
    $(".returnItems").empty();
    dataList = data;
    console.log(data);
    ajaxRequest({
        method: 'post',
        url: '/search/list/electronicRecordInfo',
        data: data ? data : {},
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {

            success.rows.forEach(item => {
                $(".returnItems").append("<div class=\"media mediaBox justify-content-center\" id=\"" + item.id + "\" onclick=\"bambooDetails(this)\">\n" +
                    "                                <div class=\"row\" style=\" width: 100vw;\">\n" +
                    "                                    <div class=\"col-12 col-sm-4 col-md-4 col-lg-2 col-xl-2\">\n" +
                    "                                        <div class=\"h-100 mediaImgBox d-flex align-items-center justify-content-center\">\n" +
                    "                                            <img src=\" " + (item.coverImage ? item.coverImage : '/images/searchReturn/errorImg.png') + " \"\n" +
                    "                                                 class=\"justify-content-center align-self-center h-100\"\n" +
                    "                                                 style=\"width: 7rem\" alt=\"\" onerror=\"this.src= '/images/searchReturn/wu.png'; this.onerror = null;\">\n" +
                    "                                        </div>\n" +
                    "                                    </div>\n" +
                    "                                    <div class=\"col-12 col-sm-8 col-md-8 col-lg-10 col-xl-10\">\n" +
                    "                                        <div class=\"media-body align-self-center\">\n" +
                    "                                            <div class=\"d-flex align-items-center toolBox\">\n" +
                    "                                                <h6>" + item.bookName + "</h6>\n" +
                    "                                            </div>\n" +
                    "                                            <div><label>作者</label>：</label>" + item.author + "</div>\n" +
                    "                                            <div><label>出版社：</label>" + (item.publishingHouse ? item.publishingHouse : '暫無') + "</div>\n" +
                    "                                            <div><label>出版日期：</label>" + (item.publishingDate ? item.publishingDate : '暫無') + "</div>\n" +
                    "                                            <div><label>ISBN：</label>" + (item.isbn ? item.isbn : '暫無') + "</div>\n" +
                    "                                            <div><label>從書名</label></label></label></label>：</label>" + (item.seriesBookName ? item.seriesBookName : '暫無') + "</div>\n" +
                    "                                            <div ><label class=\"abstract\">摘要：" + (item.excerpt ? item.excerpt : '暫無') + "</label></div>\n" +
                    "                                        </div>\n" +
                    "                                    </div>\n" +
                    "                                </div>\n" +
                    "                            </div>");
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
        }
        if (success.total != '') {
            $("#selectReturnString").text('共找到 ' + (success.total ? success.total : 0) + '條結果');
        } else {
            $("#selectReturnString").text('共找到0條結果');
        }
    }).catch(error => {
        console.log(error);
        $("#toastString").text("查詢失敗！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    });
}

//查询左侧信息栏数据
function selectLeftMenu() {
    $("#leftMenu").empty();
    ajaxRequest({
        method: 'get',
        url: '/search/list/bambooSlipsGeneralCalledInfo',
        data: {}
    }).then(success => {
        if (success.code === 200) {

            $("#leftMenu").append('<h6>數字簡牘</h6>');
            success.data.forEach(item => {
                $("#leftMenu").append('<p onclick=\"queryBamboo(this)\" id="' + item.generalCalledId + '">\n' +
                    '    <label  for="' + item.generalCalledId + '" data-toggle="tooltip" data-placement="right" title="收錄：' + item.bambooSlipsCount + '個">' + item.generalCalledName + '</label>' +
                    '</p>');
            });
        }
    }).catch(error => {
        console.log(error);
        $("#toastString").text("查詢失敗！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    });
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
    let searchInput = $("#searchInput").val();
    if (searchInput === "") {
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    } else {
        let selectConditions = {};
        currentPage = 1;
        selectConditions.pageNum = currentPage;
        selectConditions.pageSize = pageSize;
        selectConditions.bookName = searchInput;
        selectConditions.bookNameType = 2;
        selectInfo(JSON.stringify(selectConditions));
    }
}

//高级查询
function searchInfoPlus() {
    let selectConditions = {};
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
    selectInfo(JSON.stringify(selectConditions));
}

//重置查询
function resetSelectConditions(element) {
    $("#searchConditions").empty();
    $("#searchConditions").append('<div class="d-inline-flex justify-content-between w-100 align-items-center mt-3">\n' +
        '                                    <div class="text-center ml-3 mr-2 h-100" style="width: 100px;height: 100%">\n' +
        '                                        <!--nbsp-->\n' +
        '                                    </div>\n' +
        '                                    <div class="input-group">\n' +
        '                                        <div class="input-group-prepend">\n' +
        '                                            <select id="searchMenu1" class="form-control form-control-sm" onchange="selectConditionChange(this)">\n' +
        '                                                 <option value="bookName">書名</option>\n' +
        '                                                 <option value="seriesBookName">從書名</option>\n' +
        '                                                 <option value="isbn">ISBN</option>\n' +
        '                                                 <option value="author">作者</option>\n' +
        '                                                 <option value="publishingHouse">出版社</option>\n' +
        '                                                 <option value="publishingDateStart">出版日期開始時間</option>\n' +
        '                                                 <option value="publishingDateEnd">出版日期結束時間</option>\n' +
        '                                                 <option value="pagination">頁碼</option>\n' +
        '                                                 <option value="paginationScope">頁碼範圍</option>\n' +
        '                                                 <option value="generalCalledId">簡牘通稱</option>\n' +
        '                                                 <option value="categoryId">分類</option>\n' +
        '                                                 <option value="themeWord">關鍵字</option>\n' +
        '                                                 <option value="classifyNumber">中圖分類號</option>\n' +
        '                                                 <option value="subjectCode">學科編號</option>\n' +
        '                                                 <option value="excerpt">摘要</option>\n' +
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
        '                                                 <option value="bookName">書名</option>\n' +
        '                                                 <option value="seriesBookName">從書名</option>\n' +
        '                                                 <option value="isbn">ISBN</option>\n' +
        '                                                 <option value="author">作者</option>\n' +
        '                                                 <option value="publishingHouse">出版社</option>\n' +
        '                                                 <option value="publishingDateStart">出版日期開始時間</option>\n' +
        '                                                 <option value="publishingDateEnd">出版日期結束時間</option>\n' +
        '                                                 <option value="pagination">頁碼</option>\n' +
        '                                                 <option value="paginationScope">頁碼範圍</option>\n' +
        '                                                 <option value="generalCalledId">簡牘通稱</option>\n' +
        '                                                 <option value="categoryId">分類</option>\n' +
        '                                                 <option value="themeWord">關鍵字</option>\n' +
        '                                                 <option value="classifyNumber">中圖分類號</option>\n' +
        '                                                 <option value="subjectCode">學科編號</option>\n' +
        '                                                 <option value="excerpt">摘要</option>\n' +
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
