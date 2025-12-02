$(function () {
    // 页面加载完成后
    $("#header").load("common/header.html");
    $("#footer").load("common/footer.html");

    //获取数据
    var urlParams = new URLSearchParams(window.location.search);
    var searchInput = urlParams.get('infoId');

    selectInfoById(searchInput);
});

//简牍閱讀
function downloading (element) {
    let selectedId = $(element).attr('id');
    window.open(selectedId);
}
//简牍下載
function download (element) {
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
//简牍详情
function bambooDetail (element) {
    var attrSrc = $(element).children('img').attr('src');
    $("#bambooImg").children('img').attr('src', attrSrc);
    $(".modal").modal('show');
}

//根據id查詢信息
function selectInfoById (data) {
    ajaxRequest({
        method: 'get',
        url: '/search/info/expertInfo/' + data,
        data: {}
    }).then(success => {
        if (success.code === 200) {
            let item = success.data;
            $(".returnItems").empty();
            $(".returnItems").append("<div class=\"media mediaBox\">\n" +
                "                                <div class=\"row rowRuing\">\n" +
                "                                    <div class=\"col-sm-12 col-md-12 col-lg-3 col-xl-3 rowRuing pr-0\">\n" +
                "                                        <div class=\"h-100 mediaImgBox d-flex align-items-center justify-content-center\" style=\"max-height: 300px;\">\n" +
                "                                            <img src=\" "  + ( item.photo ? item.photo : '/images/searchReturn/errorImg.png') + " \"\n" +
                "                                                 class=\"justify-content-center align-self-center h-100\"\n" +
                "                                                 style=\"width: 100%;object-fit: contain;padding-top:20px\" alt=\"\">\n" +
                "                                        </div>\n" +
                "                                    </div>\n" +
                "                                    <div class=\"col-sm-12 col-md-12 col-lg-9 col-xl-9 mt-4 pl-0\">\n" +
                "                                        <div class=\"media-body align-self-center media-text\">\n" +
                "                                            <h6>" + item.name + "</h6>\n" +
                "                                            <div><label>性别</label>：" + item.sex + "</div>\n" +
                "                                            <div><label>所属机构</label>：" + item.organization + "</div>\n" +
                "                                            <div><label>研究方向</label>：" + item.researchDirection + "</div>\n" +
                "                                            <div><label>获奖荣誉</label>：" + item.awardsAndHonor + "</div>\n" +
                "                                            <div><label>专利</label>：" + (item.patent ? item.patent :'无')  + "</div>\n" +
                "                                            <div><label>专著</label>：" + item.monograph + "</div>\n" +
                "                                            <div><label>代表论文</label>：" + item.representativeThesis + "</div>\n" +
                "                                            <div><label>主要成果</label>：" + item.mainResults + "</div>\n" +
                "                                            <div><label>个人简介</label>：" + item.personalProfile + "</div>\n" +
                "                                            \n" +
                "                                        </div>\n" +
                "                                    </div>\n" +
                "                                </div>\n" +
                "                            </div>");
            // $("#code").text(success.data.code ? success.data.code : '暫無');
            
            // success.data.expert.each(person => {
            //     $(".expertBox").append('<a href="#" class="btn btn-sm btn-light border-dark">' + person + '</a>');
            // });
            // success.data.docBox.each(docBox => {
            //     $("#docBox").append('<a href="#" class="list-group-item list-group-item-action border rounded mb-2 bg-light">' + docBox + '</a>');
            // });
        }
    }).catch(error => {
        console.log(error);
    });
}
