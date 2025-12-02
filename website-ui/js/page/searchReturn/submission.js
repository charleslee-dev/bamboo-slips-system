//基本数据
let currentPage = 1;
let pageSize = 10;
let totalPages = 10;
let dataList;

$(function () {
    // 页面加载完成后
    $("#header").load("common/header.html")
    $("#footer").load("common/footer.html")

    //获取数据
    var urlParams = new URLSearchParams(window.location.search);
    var searchInput = urlParams.get('searchInput');
    var advancedQuery = urlParams.get('advancedQuery');

    //觸發高级查询
    if (advancedQuery) {
        $('#collapseBox').collapse();
    } else if (searchInput) {
        searchInfo(searchInput);
    } else {
        let selectConditions = {};
        selectConditions.pageNum = currentPage;
        selectConditions.pageSize = pageSize;
        selectInfo(selectConditions);
        selectDictDataing();
        $('#searchInput').val(searchInput);
    }

    //效果切换
    $(".sortButton").click(function () {
        let attr = $(this).attr("src");
        if (attr.indexOf("up.png") !== -1) {
            $(this).attr("src", attr.replace("up.png", "down.png"));
        } else {
            $(this).attr("src", attr.replace("down.png", "up.png"));
        }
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


// 文献库点击跳转详情
$(".carding").click(function () {
    window.open('articleDetails.html?infoId=' + selectedId)
});

//阅读
function readFile(element) {
    let selectedId = $(element).attr('id');
    window.open(selectedId, '-self')
}
//下载
function download(element) {
    let selectedId = $(element).attr('id');
    let filename = '文件'
    return fetch(selectedId).then((res) =>
        res.blob().then((blob) => {
            let a = document.createElement('a')//创建一个a标签
            let selectedId = window.URL.createObjectURL(blob)//转译比特流放入内存
            a.href = selectedId
            a.download = filename
            a.click()//点击
            window.URL.revokeObjectURL(selectedId)//卸载缓存
        })
    )
}
//查看详情
function bambooDetails(element) {
    let selectedId = $(element).attr('id');
    window.open('articleDetails.html?infoId=' + selectedId)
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

//切换页面显示数量
function changePageSize(element) {
    var pageSize = $(this).val();
    switch (pageSize) {
        case '1':
            pageSize = 10;
            break;
        case '2':
            pageSize = 30;
            break;
        case '3':
            pageSize = 50;
            break;
    }
    searchInfo(null);
}

//查詢條件下拉框切換
function selectConditionChange(element) {
    var selectVal = $(element).val();
    console.log(selectVal, '------------');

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
            selectDictData('literature_resource_type', element);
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

//查询所有数据（分页）
function selectInfo(data) {
    $(".tbodying").empty();
    $(".pagination").empty();
    dataList = data;
    ajaxRequest({
        method: 'get',
        url: '/literatureResource/literatureResource/myContribute',
        data: data ? data : {},
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {

            success.rows.forEach(item => {
                $(".tbodying").append("<tr class=\" \" style=\"height: 30px;\">\n" +
                    "                                    <td style=\"width: 25%\" id=\"" + item.id + "\" onclick=\"bambooDetails(this)\">" + (item.name ? item.name : '暫無') + "</td>\n" +
                    "                                    <td style=\"width: 10%\">" + (item.statusDesc ? item.statusDesc : '暫無') + "</td>\n" +
                    "                                    <td style=\"width: 10%\">" + (item.topic ? item.topic : '暫無') + "</td>\n" +
                    "                                    <td style=\"width: 10%\">" + (item.publishDate ? item.publishDate : '暫無') + "</td>\n" +
                    "                                    <td style=\"width: 10%\">" + (item.createTime ? item.createTime : '暫無') + "</td>\n" +
                    "                                    <td style=\"width: 10%\">" + (item.createTime ? item.createTime : '暫無') + "</td>\n" +
                    "                                    <td style=\"width: 10%\">" + (item.typeDesc ? item.typeDesc : '暫無') + "</td>\n" +
                    "                                    <td style=\"width: 15%\"><div class=\"tableTool\">\n" +
                    "                                            <img class=\"btn1\" src=\"../images/searchReturn/xiazai.png\" alt=\"\" onclick=\"download(this)\" id=\"" + item.annex + "\">\n" +
                    "                                            <img class=\"btn2\" src=\"../images/searchReturn/read.png\" alt=\"\" onclick=\"readFile(this)\" id=\"" + item.annex + "\">\n" +
                    "                                    </div></td>\n" +
                    "                                  </tr>")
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
                // $(".pagination").append('<li class="page-item"><a class="page-link" onclick="goToPageNum(' + (i) + ')">' + (i) + '</a></li>');
            }
            if (success.total === 0) {
                $(".pagination").append('<li class="page-item"><a class="page-link" onclick="goToPageNum(' + 1 + ')" style="background-color: #e2d3b2;">' + 1 + '</a></li>');
            }
            $(".pagination").append('<li class="page-item" id="next"><a class="page-link" onclick="goNext()">></a></li>');
        }
    }).catch(error => {
        console.log(error);
        $("#toastString").text("查詢失敗！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    });
}

//查询字典值
async function selectDictDataing() {
    $(".filtrateMenu").empty();
    await ajaxRequest({
        method: 'get',
        url: '/search/list/type/literature_resource_type',
        data: {}
    }).then(success => {
        if (success.code === 200) {

            $(".filtrateMenu").append('<h6>分类</h6>');
            success.data.forEach(function (item) {
                $(".filtrateMenu").append('<p onclick=\"queryBamboo(this)\" id="' + item.dictSort + '">\n' +
                    '    <label for="science">' + item.dictLabel + '</label>\n' +
                    '</p>');
            });
        }
    }).catch(error => {
        console.log(error);
        $("#toastString").text("字典值查詢失敗！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    });
}

function queryBamboo(data) {
    let selectedId = $(data).attr('id');
    let list = $(data).parent().children('p');
    $.each(list, function (index, item) {
        if (item !== $(data)) {
            $(item).children('label').css("color", "#fff");
            $(item).children('label').css("font-size", "12px");
        }
    });
    $(data).children('label').css("color", "#000");
    $(data).children('label').css("font-size", "14px");
    $(data).children('label').css("font-weight", "600");
    currentPage = 1;
    let selectConditions = {};
    selectConditions.pageNum = currentPage;
    selectConditions.pageSize = pageSize;
    selectConditions.typeId = selectedId;
    selectInfo(JSON.stringify(selectConditions));

    // let selectedId = $(data).attr('id');
    // let selectConditions = {};
    // selectConditions.pageNum = currentPage;
    // selectConditions.pageSize = pageSize;
    // selectConditions.typeId = selectedId;
    // selectInfo(JSON.stringify(selectConditions));
}
//查询左侧信息栏数据
function selectLeftMenu() {
    $(".filtrateMenu").empty();
    ajaxRequest({
        method: 'get',
        url: '/search/list/bambooSlipsGeneralCalledInfo',
        data: {}
    }).then(success => {
        if (success.code === 200) {

            $(".filtrateMenu").append('<h6>分类</h6>');
            success.data.forEach(function (item) {
                $(".filtrateMenu").append('<p  id="' + item.generalCalledId + '">\n' +
                    '    <label for="science">' + item.generalCalledName + '</label>\n' +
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

//关键字查询
function searchInfoKeyWord() {
    let username = window.localStorage.getItem('username');
    let token = window.localStorage.getItem('token');
    if (token) {
        
        let searchInput = $("#searchInput").val();
        if (searchInput === "") {
            $('.toast').toast({ animation: true, delay: 3000 });
            $('.toast').toast('show');
        } else {
            let selectConditions = {};
            selectConditions.pageNum = currentPage;
            selectConditions.pageSize = pageSize;
            selectConditions.name = searchInput;
            selectConditions.nameType = 2;
            selectInfo(JSON.stringify(selectConditions));
        }
    } else {
        
        $("#toastString").text("您未登錄此系統，請登錄后使用!");
        $('.toast').toast({ animation: true, delay: 2000 });
        $('.toast').toast('show');
    }
}

// 查詢信息
function searchInfo(element) {
    if (element) {
        selectInfo(element);
    } else {
        searchInfoPlus();
    }
}

//高级查询
function searchInfoPlus() {
    let username = window.localStorage.getItem('username');
    let token = window.localStorage.getItem('token');
    if (token) {
        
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
        // let updateTime = $("#updateTime").val();
        if (startDate) {
            selectConditions.set('releaseStartTime', startDate);
        }
        if (endDate) {
            selectConditions.set('releaseEndTime', endDate);
        }
        // if (updateTime === '2') {
        //     selectConditions.set('startUpdateDate', $("#startUpdateDate").val());
        //     selectConditions.set('endUpdateDate', $("#endUpdateDate").val());
        // }

        selectInfo(JSON.stringify(selectConditions));
    } else {
        
        $("#toastString").text("您未登錄此系統，請登錄后使用!");
        $('.toast').toast({ animation: true, delay: 2000 });
        $('.toast').toast('show');
    }
}

//是否查詢更新時間
function isSelectUpdateTime(element) {
    if ($(element).val() === '2') {
        $(element).parent().parent().parent().parent().append('\n' +
            '                                <div class="d-inline-flex justify-content-between w-100 align-items-center mt-3" id="updateTimeBox">\n' +
            '                                    <div class="text-center ml-3 mr-2 h-100" style="width: 100px;height: 100%">\n' +
            '                                        <!--nbsp-->\n' +
            '                                    </div>\n' +
            '                                    <div class="input-group">\n' +
            '                                        <div class="input-group-prepend">\n' +
            '                                            <div class="input-group-text" style="background: none;border-radius: 0;">更新時間</div>\n' +
            '                                        </div>\n' +
            '                                        <input type="date" id="startUpdateDate" class="form-control" aria-label="查詢" placeholder="請輸入需要查詢的内容">\n' +
            '                                        <div class="d-flex align-items-center ml-1 mr-1">\n' +
            '                                            <img src="../images/common/removeItem.png" alt="">\n' +
            '                                        </div>\n' +
            '                                        <input type="date" id="endUpdateDate" class="form-control" aria-label="查詢" placeholder="請輸入需要查詢的内容">\n' +
            '                                    </div>\n' +
            '                                    <div style="width: 100px;height: 38px">\n' +
            '                                    </div>\n' +
            '                                </div>')
    } else {
        $("#updateTimeBox").remove();
    }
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
        '                                                <option value="name">题名</option>\n' +
        '                                                <option value="author">作者</option>\n' +
        '                                                <option value="authorUnit">作者單位</option>\n' +
        '                                                <option value="source">來源</option>\n' +
        '                                                <option value="publishDateStart">發表時間開始</option>\n' +
        '                                                <option value="publishDateEnd">發表時間結束</option>\n' +
        '                                                <option value="excerpt">摘要</option>\n' +
        '                                                <option value="keyWord">關鍵字</option>\n' +
        '                                                <option value="funded">基金資助</option>\n' +
        '                                                <option value="topic">主題</option>\n' +
        '                                                <option value="album">專輯</option>\n' +
        '                                                <option value="specialTopic">專題</option>\n' +
        '                                                <option value="pagination">頁碼</option>\n' +
        '                                                <option value="pageNumber">頁數</option>\n' +
        '                                                <option value="categoryNumber">分頁號</option>\n' +
        '                                                <option value="typeId">类型</option>\n' +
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
        '                                                <option value="name">题名</option>\n' +
        '                                                <option value="author">作者</option>\n' +
        '                                                <option value="authorUnit">作者單位</option>\n' +
        '                                                <option value="source">來源</option>\n' +
        '                                                <option value="publishDateStart">發表時間開始</option>\n' +
        '                                                <option value="publishDateEnd">發表時間結束</option>\n' +
        '                                                <option value="excerpt">摘要</option>\n' +
        '                                                <option value="keyWord">關鍵字</option>\n' +
        '                                                <option value="funded">基金資助</option>\n' +
        '                                                <option value="topic">主題</option>\n' +
        '                                                <option value="album">專輯</option>\n' +
        '                                                <option value="specialTopic">專題</option>\n' +
        '                                                <option value="pagination">頁碼</option>\n' +
        '                                                <option value="pageNumber">頁數</option>\n' +
        '                                                <option value="typeId">类型</option>\n' +
        '                                                <option value="categoryNumber">分頁號</option>\n' +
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

//表格全選
function selectAllRow() {
    $("table tr td input[type=checkbox]").each(function () {
        $(this).attr('checked', !$(this).is(':checked'));
    });
}

//查询字典值
function selectDictDataNew(selectString) {
    ajaxRequest({
        method: 'get',
        url: '/search/list/type/' + selectString,
        data: {}
    }).then(success => {
        if (success.code === 200) {
            // $("#typeId").remove();
            $('#typeId').parent().after('<select class="form-control"></select>');
            success.data.forEach(item => {
                $('#typeId').parent().next().append("<option value=\"" + item.dictValue + "\">" + item.dictLabel + "</option>");
            });
            $('#typeId').remove();
        }
    }).catch(error => {
        console.log(error);
        $("#toastString").text("字典值查詢失敗！");
        $('.toast').toast({ animation: true, delay: 3000 });
        $('.toast').toast('show');
    });
}
function doLogin() {   
    const file = document.querySelector('input[type=file]').files[0];
    const chunkSize = 1024 * 1024; // 每个切片的大小为1MB
    const chunkCount = Math.ceil(file.size / chunkSize);
    console.log(file);
    console.log(chunkCount);
    for (let i = 0; i < chunkCount; i++) {
        const chunk = file.slice(chunkSize * i, i === chunkCount - 1 ? file.size : chunkSize * (i + 1));
        console.log(i);
        const formData = new FormData();
        formData.append('file', chunk);
        formData.append('filename', file.name);
        formData.append('chunkIndex', i);
        formData.append('chunkCount', chunkCount);
        // console.log(formData);
        // ajaxRequest({
        //     method: 'post',
        //     url: '/search/upload',
        //     data: formData
        // }).then(response => {
        //     $("#toastString").text("文件上传成功");
        //     $('.toast').toast({ animation: true, delay: 2000 });
        //     $('.toast').toast('show');
        // }).catch(error => {
        //     console.error(error);
        // });
    }
}
function addSubmission(){
    window.location.href = 'addSubmission.html';
}
