$(function () {
    // 页面加载完成后
    $("#header").load("common/header.html");
    $("#footer").load("common/footer.html");

    //获取数据
    var urlParams = new URLSearchParams(window.location.search);
    var searchInput = urlParams.get('infoId');

    selectInfoById(searchInput);
});

//简牍下載
function download (element) {
    let selectedId = $(element).attr('id');
    window.open(selectedId, '-self')
}

//根據id查詢信息
function selectInfoById (data) {
    $(".returnItems").empty();
    ajaxRequest({
        method: 'get',
        url: '/search/info/electronicRecordInfo/' + data
    }).then(success => {
        if (success.code === 200) {
            let item = success.data;
            $(".returnItems").append("<div class=\"media mediaBox\">\n" +
                "                                <div class=\"row rowRuing\">\n" +
                "                                    <div class=\"col-sm-12 col-md-12 col-lg-3 col-xl-3 rowRuing\">\n" +
                "                                        <div class=\"h-100 mediaImgBox d-flex align-items-center justify-content-center\">\n" +
                "                                            <img src=\" " + item.coverImage + " \"\n" +
                "                                                 class=\"justify-content-center align-self-center h-100\"\n" +
                "                                                 style=\"width: 100%\" alt=\"\" onerror=\"this.src= '/images/searchReturn/wu.png'; this.onerror = null;\">\n" +
                "                                        </div>\n" +
                "                                    </div>\n" +
                "                                    <div class=\"col-sm-12 col-md-12 col-lg-9 col-xl-9 mt-3\">\n" +
                "                                        <div class=\"media-body align-self-center media-text\">\n" +
                "                                            <h6>[著作] "+ item.bookName +"</h6>\n" +
                "                                            <div><label>作者</label>："+ item.author +"</div>\n" +
                "                                            <div><label>丛书名</label>："+ (item.seriesBookName ? item.seriesBookName : '暫無') +"</div>\n" +
                "                                            <div><label>出版日期</label>："+ item.publishingDate +"</div>\n" +
                "                                            <div><label>出版社</label>："+ item.publishingHouse +"</div>\n" +
                "                                            <div><label>页码</label>："+ item.pagination +"</div>\n" +
                "                                            <div><label>簡牘通稱</label>："+ item.generalCalledDesc +"</div>\n" +
                "                                            <div><label>主題詞</label>："+ (item.themeWord ? item.themeWord : '暫無') +"</div>\n" +
                "                                            <div><label>ISBN</label>："+ (item.isbn ? item.isbn :'暫無') +"</div>\n" +
                "                                            <div class=\"abstract\"><label style=\"margin-bottom: 0;\">摘要: </label>"+ (item.excerpt ? item.excerpt : '暫無') +"</div>\n" +
                "                                        </div>\n" +
                "                                    </div>\n" +
                "                                </div>");
            if(item.electronicVersion){
                $(".returnItems").append("<div style=\"text-align: center;\">\n" +
                    "                                <div class=\"mt-3\">\n" +
                    "                                    <button type=\"button\" class=\"btn btn-primary btn-sm\" style=\"background-color: #9E744E;\" onclick=\"download(this)\" id=\"" + item.electronicVersion + "\">\n" +
                    "                                        <img src=\"../images/searchReturn/pdf.png\" alt=\"\">PDF下載\n" +
                    "                                    </button>\n" +
                    "                                    <button type=\"button\" class=\"btn btn-sm btn-primary\" onclick=\"download(this)\" id=\"" + item.electronicVersion + "\">\n" +
                    "                                        <img src=\"../images/searchReturn/readBook.png\" alt=\"\">在線閱讀\n" +
                    "                                    </button>\n" +
                    "                                </div>\n" +
                    "                            </div>");
            }else{
                $(".returnItems").append("<div style=\"text-align: center;\">\n" +
                    "                                <div class=\"mt-3\">\n" +
                    "                                    <span style='color: red; font-size: 14px; font-weight: bold;'>該著錄因版權原因，暫不提供下載!</span>" +
                    "                                </div>\n" +
                    "                            </div>");
            }
        }
    }).catch(error => {
        console.log(error);
    });
}
