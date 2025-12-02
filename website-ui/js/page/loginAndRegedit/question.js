$(function () {
    $("#header").load("common/header.html")
    $("#footer").load("common/footer.html")
    getQuestionList()
});
let editor = new Quill('#editor', {
    modules: {
        toolbar: '#toolbar',
        imageDrop: true, //图片拖拽
        imageResize: {
            displayStyles: {// 放大缩小
                backgroundColor: "black",
                border: "none",
                color: "white",
            },
            modules: ["Resize", "DisplaySize", "Toolbar"],
        },
        imageUpload: {
            url: getHostConfig() + '/common/upload',
            method: 'POST',
            name: 'file',
            withCredentials: false,
            headers: { Authorization: "Bearer " + window.localStorage.getItem('token') },
            callbackOK: (serverResponse, next) => {
                var range = editor.getSelection(true);
                editor.insertEmbed(range.index, 'image', serverResponse.url);
            },
            callbackKO: serverError => {
                console.log('图片上传失败！');
            }
        }},
    theme: 'snow'
});
//激活
function doSubmit() {
    var validity = document.getElementById("form").checkValidity();
    if(validity === false)
        return false;

    if(editor.getLength()===1 || editor.getLength()<10) {
        alert('請輸入至少10个漢字！');
        return false;
    }
    let questionData = {}
    questionData.type = $('#type').val().trim();
    questionData.description = editor.root.innerHTML;
    console.log(editor.root.innerHTML)
    saveData(questionData);
}

function saveData(data) {
    ajaxRequest({
        method: 'post',
        url: '/search/question/submit',
        data: JSON.stringify(data),
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            alert('感謝您的反饋，我們會盡快給您回複處理結果！');
            $('#type').val('');
            $('#description').val('');
            window.location.reload();
        } else{
            alert(success.msg)
        }
    }).catch(error => {
        console.log(error);
    });
}
function getQuestionList() {
    $(".QuestionList").empty();
    ajaxRequest({
        method: 'get',
        url: '/search/question/list',
        contentType: 'application/json'
    }).then(success => {
        if (success.code === 200) {
            if(success.rows.length>0){
                success.rows.forEach(item => {
                    $(".QuestionList").append("<tr>"+
                        "<td>" + item.typeDesc + "</td>"+
                        "<td>" + item.description + "</td>"+
                        "<td>" + (item.result?item.result:'') + "</td>"+
                        "</tr>");
                });
            }else{
                $(".QuestionList").append("<tr>"+
                    "<td colspan=\"3\" align='center'>未找到數據</td>"+
                    "</tr>");
            }

        }
    }).catch(error => {
        console.log(error);
    });
}