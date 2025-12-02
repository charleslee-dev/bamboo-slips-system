// 字典值
let arrays = [];

$(function () {
    // 页面加载完成后
    $("#header").load("common/header.html");
    $("#footer").load("common/footer.html");

    //获取数据
    var urlParams = new URLSearchParams(window.location.search);
    var searchInput = urlParams.get('infoId');

    selectDictData('literature_resource_type');
    if (searchInput) {
        selectInfoById(searchInput);
    } 
    
});

//字形库点击跳转查询
function fontCheck (data) {
    let selectConditions = {};
    selectConditions.pageNum = currentPage;
    selectConditions.pageSize = pageSize;
    selectConditions.code = data;
    selectInfo(JSON.stringify(selectConditions));
}

//查询字典值
async function selectDictData(selectString) {
    await ajaxRequest({
        method: 'get',
        url: '/search/list/type/' + selectString,
        data: {}
    }).then(success => {
        if (success.code === 200) {
            arrays = success.data;
        }
    }).catch(error => {
        console.log(error);
        $("#toastString").text("字典值查詢失敗！");
        $('.toast').toast({animation: true, delay: 3000});
        $('.toast').toast('show');
    });
}
//简牍下载
function download (element) {
    let selectedId = $(element).attr('id');
    window.open(selectedId, '-self')
    // let selectedId = $(element).attr('id');
    // let filename = '文件'
    //   return fetch(selectedId).then((res) =>
    //     res.blob().then((blob) => {
    //       let a = document.createElement('a')//创建一个a标签
    //       let selectedId = window.URL.createObjectURL(blob)//转译比特流放入内存
    //       a.href = selectedId
    //       a.download = filename
    //       a.click()//点击
    //       window.URL.revokeObjectURL(selectedId)//卸载缓存
    //     })
    //   )
    // console.log(selectedId);
    // const iframe = document.createElement('iframe');
    // iframe.src = selectedId;
    // iframe.style.display = 'none';
    // document.body.appendChild(iframe);
}
//阅读
function readFile (element) {
    let selectedId = $(element).attr('id');
   window.open(selectedId,'-self')
}
//简牍详情
function bambooDetail (element) {
    var attrSrc = $(element).children('img').attr('src');
    $("#bambooImg").children('img').attr('src', attrSrc);
    $(".modal").modal('show');
}

//根據id查詢信息
function selectInfoById (data) {;
    ajaxRequest({
        method: 'get',
        url: '/search/info/literatureResource/' + data,
        data: {}
    }).then(success => {
        if (success.code === 200) {
            $(".carousel").empty();
            let item = success.data;
            
            let arr = arrays.filter((item, index) => {
                return item.dictLabel == success.data.typeDesc;
            })[0].remark.split(';');
            // success.data.forEach((item, index) => {
                    $(".carousel").append("<div class=\"card\">\n" +
                        "            <div class=\"card-header\">\n" +
                        "                <h4 class=\"card-title\">" + item.name+ "</h4>\n" +
                        "                <h5 class=\"card-title\">" + item.author+ "</h5>\n" +
                        "                <h6 class=\"card-title\">" + item.authorUnit+ "</h6>\n" +
                        "            </div>\n" +
                        "            <div class=\"card-body\">\n" +
                        "                <p id=\"digest\">\n" +
                        "                    <label for=\"digest\">摘要： </label>\n" +
                        "                    " + (item.excerpt ? item.excerpt : '暫無')+ "\n" +
                        "                </p>\n" +
                        "                <p id=\"keyWordString\">\n" +
                        "                    <label for=\"keyWordString\">关键字： </label>\n" +
                        "                    " + (item.keyWord ? item.keyWord : '暫無')+ "\n" +
                        "                </p>\n" +
                        "                <p id=\"DOI\">\n" +
                        "                    <label for=\"DOI\">发表时间 </label>\n" +
                        "                    " + (item.publishDate ? item.publishDate : '暫無')+ "\n" +
                        "                </p>\n" +
                        "                <p id=\"album\">\n" +
                        "                    <label for=\"album\">专辑： </label>\n" +
                        "                    " + (item.album ? item.album : '暫無')+ "\n" +
                        "                </p>\n" +
                        "                <p id=\"subject\">\n" +
                        "                    <label for=\"subject\">专题： </label>\n" +
                        "                    " + (item.topic ? item.topic : '暫無')+ "\n" +
                        "                </p>\n" +
                        "                <p id=\"classify\">\n" +
                        "                    <label for=\"classify\">分类号： </label>\n" +
                        "                    " + (item.categoryNumber ? item.categoryNumber : '暫無')+ "\n" +
                        "                </p>\n" +
                        "                <p id=\"classify\">\n" +
                        "                    <label for=\"classify\">" + arr[0] + "： </label>\n" +
                        "                    " + (item.additionalFields1 ? item.additionalFields1 : '暫無')+ "\n" +
                        "                </p>\n" +
                        "                <p id=\"classify\">\n" +
                        "                    <label for=\"classify\">" + arr[1] + "： </label>\n" +
                        "                    " + (item.additionalFields2 ? item.additionalFields2 : '暫無')+ "\n" +
                        "                </p>\n" +
                        "                <p id=\"classify\">\n" +
                        "                    <label for=\"classify\">" + arr[2] + "： </label>\n" +
                        "                    " + (item.additionalFields3 ? item.additionalFields3 : '暫無')+ "\n" +
                        "                </p>\n" +
                        "                <div class=\"row\">\n" +
                        "                    <div class=\"col-12\">\n" +
                        "                        <div class=\"downloadInfo\">\n" +
                        "                            <button type=\"button\" class=\"btn btn-primary\" onclick=\"download(this)\" id=\"" + item.annex + "\">\n" +
                        "                                <img src=\"../images/articleDetails/download.png\" alt=\"\">PDF下载\n" +
                        "                            </button>\n" +
                        "                            <button type=\"button\" class=\"btn btn-primary\" onclick=\"readFile(this)\" id=\"" + item.annex + "\">\n" +
                        "                                <img src=\"../images/articleDetails/read.png\" alt=\"\">在线阅读\n" +
                        "                            </button>\n" +
                        "                            <div style=\"margin-top:20px \">\n" +
                        // "                                <p id=\"downloadCount\">\n" +
                        // "                                    <label for=\"downloadCount\">下载： </label>\n" +
                        // "                                    89\n" +
                        // "                                </p>\n" +
                        "                                <p id=\"pagination\">\n" +
                        "                                    <label for=\"pagination\">页码： </label>\n" +
                        "                                    " +( item.pagination ? item.pagination: '暫無') + "\n" +
                        "                                </p>\n" +
                        "                                <p id=\"pageNum\">\n" +
                        "                                    <label for=\"pageNum\">页数： </label>\n" +
                        "                                    " +( item.pageNumber ? item.pageNumber: '暫無')+ "\n" +
                        "                                </p>\n" +
                        "                            </div>\n" +
                        "                            <div>\n" +
                        "                                <p id=\"fileSize\">\n" +
                        "                                    <label for=\"fileSize\">大小： </label>\n" +
                        "                                    " +( item.size ? item.size: '暫無')+ "\n" +
                        "                                </p>\n" +
                        "                            </div>\n" +
                        "                        </div>\n" +
                        "                    </div>\n" +
                        "                </div>\n" +
                        "            </div>\n" +
                        "        </div>");
        }
    }).catch(error => {
        console.log(error);
    });
}
