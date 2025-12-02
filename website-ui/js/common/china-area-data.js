const countries = [
    "中國大陸（China）",
    "阿富汗（Afghanistan）",
    "阿爾巴尼亞（Albania）",
    "阿爾及利亞（Algeria）",
    "安道爾（Andorra）",
    "安哥拉（Angola）",
    "安提瓜和巴布達（Antigua and Barbuda）",
    "阿根廷（Argentina）",
    "亞美尼亞（Armenia）",
    "澳大利亞（Australia）",
    "奧地利（Austria）",
    "阿塞拜疆（Azerbaijan）",
    "巴林（Bahrain）",
    "孟加拉國（Bangladesh）",
    "巴巴多斯（Barbados）",
    "白俄羅斯（Belarus）",
    "比利時（Belgium）",
    "伯利茲（Belize）",
    "貝寧（Benin）",
    "不丹（Bhutan）",
    "玻利維亞（Bolivia）",
    "波斯尼亞和黑塞哥維那（Bosnia and Herzegovina）",
    "博茨瓦納（Botswana）",
    "巴西（Brazil）",
    "文萊（Brunei）",
    "保加利亞（Bulgaria）",
    "布基納法索（Burkina Faso）",
    "布隆迪（Burundi）",
    "柬埔寨（Cambodia）",
    "喀麥隆（Cameroon）",
    "加拿大（Canada）",
    "佛得角（Cabo Verde）",
    "中非共和國（Central African Republic）",
    "乍得（Chad）",
    "智利（Chile）",
    "哥倫比亞（Colombia）",
    "科摩羅（Comoros）",
    "剛果民主共和國（Democratic Republic of the Congo）",
    "剛果共和國（Republic of the Congo）",
    "哥斯達黎加（Costa Rica）",
    "科特迪瓦（Côte d'Ivoire）",
    "克羅地亞（Croatia）",
    "古巴（Cuba）",
    "塞浦路斯（Cyprus）",
    "捷克共和國（Czech Republic）",
    "丹麥（Denmark）",
    "吉布提（Djibouti）",
    "多米尼加（Dominica）",
    "多米尼加共和國（Dominican Republic）",
    "厄瓜多爾（Ecuador）",
    "埃及（Egypt）",
    "薩爾瓦多（El Salvador）",
    "赤道幾內亞（Equatorial Guinea）",
    "厄立特里亞（Eritrea）",
    "愛沙尼亞（Estonia）",
    "埃塞俄比亞（Ethiopia）",
    "斐濟（Fiji）",
    "芬蘭（Finland）",
    "法國（France）",
    "加蓬（Gabon）",
    "岡比亞（Gambia）",
    "格魯吉亞（Georgia）",
    "德國（Germany）",
    "加納（Ghana）",
    "希臘（Greece）",
    "格林納達（Grenada）",
    "危地馬拉（Guatemala）",
    "幾內亞（Guinea）",
    "幾內亞比紹（Guinea-Bissau）",
    "圭亞那（Guyana）",
    "海地（Haiti）",
    "洪都拉斯（Honduras）",
    "匈牙利（Hungary）",
    "冰島（Iceland）",
    "印度（India）",
    "印度尼西亞（Indonesia）",
    "伊朗（Iran）",
    "伊拉克（Iraq）",
    "愛爾蘭（Ireland）",
    "以色列（Israel）",
    "意大利（Italy）",
    "牙買加（Jamaica）",
    "日本（Japan）",
    "約旦（Jordan）",
    "哈薩克斯坦（Kazakhstan）",
    "肯尼亞（Kenya）",
    "基里巴斯（Kiribati）",
    "韓國（South Korea）",
    "科威特（Kuwait）",
    "吉爾吉斯斯坦（Kyrgyzstan）",
    "老撾（Laos）",
    "拉脫維亞（Latvia）",
    "黎巴嫩（Lebanon）",
    "萊索托（Lesotho）",
    "利比里亞（Liberia）",
    "利比亞（Libya）",
    "列支敦士登（Liechtenstein）",
    "立陶宛（Lithuania）",
    "盧森堡（Luxembourg）",
    "馬其頓北共和國（North Macedonia）",
    "馬達加斯加（Madagascar）",
    "馬拉維（Malawi）",
    "馬來西亞（Malaysia）",
    "馬爾代夫（Maldives）",
    "馬里（Mali）",
    "馬耳他（Malta）",
    "馬紹爾群島（Marshall Islands）",
    "毛里塔尼亞（Mauritania）",
    "毛里求斯（Mauritius）",
    "墨西哥（Mexico）",
    "密克羅尼西亞聯邦（Federated States of Micronesia）",
    "摩爾多瓦（Moldova）",
    "摩納哥（Monaco）",
    "蒙古（Mongolia）",
    "黑山（Montenegro）",
    "蒙特塞拉特（Montserrat）",
    "摩洛哥（Morocco）",
    "莫桑比克（Mozambique）",
    "緬甸（Myanmar (Burma)）",
    "納米比亞（Namibia）",
    "瑙魯（Nauru）",
    "尼泊爾（Nepal）",
    "荷蘭（Netherlands）",
    "新西蘭（New Zealand）",
    "尼加拉瓜（Nicaragua）",
    "尼日爾（Niger）",
    "尼日利亞（Nigeria）",
    "挪威（Norway）",
    "阿曼（Oman）",
    "巴基斯坦（Pakistan）",
    "帕勞（Palau）",
    "巴勒斯坦（Palestine）",
    "巴拿馬（Panama）",
    "巴布亞新幾內亞（Papua New Guinea）",
    "巴拉圭（Paraguay）",
    "秘魯（Peru）",
    "菲律賓（Philippines）",
    "波蘭（Poland）",
    "葡萄牙（Portugal）",
    "卡塔爾（Qatar）",
    "羅馬尼亞（Romania）",
    "俄羅斯（Russia）",
    "盧旺達（Rwanda）",
    "聖基茨和尼維斯（Saint Kitts and Nevis）",
    "聖盧西亞（Saint Lucia）",
    "聖文森特和格林納丁斯（Saint Vincent and the Grenadines）",
    "聖馬力諾（San Marino）",
    "聖多美和普林西比（Sao Tome and Principe）",
    "沙特阿拉伯（Saudi Arabia）",
    "塞內加爾（Senegal）",
    "塞爾維亞（Serbia）",
    "塞舌爾（Seychelles）",
    "利比里亞（Sierra Leone）",
    "新加坡（Singapore）",
    "斯洛伐克（Slovakia）",
    "斯洛文尼亞（Slovenia）",
    "所羅門群島（Solomon Islands）",
    "索馬里（Somalia）",
    "南非（South Africa）",
    "南蘇丹（South Sudan）",
    "西班牙（Spain）",
    "斯里蘭卡（Sri Lanka）",
    "蘇丹（Sudan）",
    "蘇里南（Suriname）",
    "斯威士蘭（Eswatini）",
    "瑞典（Sweden）",
    "瑞士（Switzerland）",
    "敘利亞（Syria）",
    "塔吉克斯坦（Tajikistan）",
    "坦桑尼亞（Tanzania）",
    "泰國（Thailand）",
    "東帝汶（Timor-Leste）",
    "多哥（Togo）",
    "湯加（Tonga）",
    "特立尼達和多巴哥（Trinidad and Tobago）",
    "突尼斯（Tunisia）",
    "土耳其（Turkey）",
    "土庫曼斯坦（Turkmenistan）",
    "圖瓦盧（Tuvalu）",
    "烏干達（Uganda）",
    "烏克蘭（Ukraine）",
    "阿聯酋（United Arab Emirates）",
    "英國（United Kingdom）",
    "美國（USA）",
    "烏拉圭（Uruguay）",
    "烏茲別克斯坦（Uzbekistan）",
    "瓦努阿圖（Vanuatu）",
    "梵蒂岡（Vatican City）",
    "委內瑞拉（Venezuela）",
    "越南（Vietnam）",
    "也門（Yemen）",
    "贊比亞（Zambia）",
    "津巴布韋（Zimbabwe）"
]
const provinceCityMap = {
    "北京市": ["东城区", "西城区", "朝阳区", "丰台区", "石景山区", "海淀区", "门头沟区", "房山区", "通州区", "顺义区", "昌平区", "大兴区", "怀柔区", "平谷区", "密云区", "延庆区"],
    "天津市": ["和平区", "河东区", "河西区", "南开区", "河北区", "红桥区", "东丽区", "西青区", "津南区", "北辰区", "武清区", "宝坻区", "滨海新区", "宁河区", "静海区", "蓟州区"],
    "河北省": ["石家庄市", "唐山市", "秦皇岛市", "邯郸市", "邢台市", "保定市", "张家口市", "承德市", "沧州市", "廊坊市", "衡水市"],
    "山西省": ["太原市", "大同市", "阳泉市", "长治市", "晋城市", "朔州市", "晋中市", "运城市", "忻州市", "临汾市", "吕梁市"],
    "内蒙古自治区": ["呼和浩特市", "包头市", "乌海市", "赤峰市", "通辽市", "鄂尔多斯市", "呼伦贝尔市", "巴彦淖尔市", "乌兰察布市", "兴安盟", "锡林郭勒盟", "阿拉善盟"],
    "辽宁省": ["沈阳市", "大连市", "鞍山市", "抚顺市", "本溪市", "丹东市", "锦州市", "营口市", "阜新市", "辽阳市", "盘锦市", "铁岭市", "朝阳市", "葫芦岛市"],
    "吉林省": ["长春市", "吉林市", "四平市", "辽源市", "通化市", "白山市", "松原市", "白城市", "延边朝鲜族自治州"],
    "黑龙江省": ["哈尔滨市", "齐齐哈尔市", "鸡西市", "鹤岗市", "双鸭山市", "大庆市", "伊春市", "佳木斯市", "七台河市", "牡丹江市", "黑河市", "绥化市", "大兴安岭地区"],
    "上海市": ["黄浦区", "徐汇区", "长宁区", "静安区", "普陀区", "虹口区", "杨浦区", "闵行区", "宝山区", "嘉定区", "浦东新区", "金山区", "松江区", "青浦区", "奉贤区", "崇明区"],
    "江苏省": ["南京市", "无锡市", "徐州市", "常州市", "苏州市", "南通市", "连云港市", "淮安市", "盐城市", "扬州市", "镇江市", "泰州市", "宿迁市"],
    "浙江省": ["杭州市", "宁波市", "温州市", "嘉兴市", "湖州市", "绍兴市", "金华市", "衢州市", "舟山市", "台州市", "丽水市"],
    "安徽省": ["合肥市", "芜湖市", "蚌埠市", "淮南市", "马鞍山市", "淮北市", "铜陵市", "安庆市", "黄山市", "滁州市", "阜阳市", "宿州市", "六安市", "亳州市", "池州市", "宣城市"],
    "福建省": ["福州市", "厦门市", "莆田市", "三明市", "泉州市", "漳州市", "南平市", "龙岩市", "宁德市"],
    "江西省": ["南昌市", "景德镇市", "萍乡市", "九江市", "新余市", "鹰潭市", "赣州市", "吉安市", "宜春市", "抚州市", "上饶市"],
    "山东省": ["济南市", "青岛市", "淄博市", "枣庄市", "东营市", "烟台市", "潍坊市", "济宁市", "泰安市", "威海市", "日照市", "临沂市", "德州市", "聊城市", "滨州市", "菏泽市"],
    "河南省": ["郑州市", "开封市", "洛阳市", "平顶山市", "安阳市", "鹤壁市", "新乡市", "焦作市", "濮阳市", "许昌市", "漯河市", "三门峡市", "南阳市", "商丘市", "信阳市", "周口市", "驻马店市", "济源市"],
    "湖北省": ["武汉市", "黄石市", "十堰市", "宜昌市", "襄阳市", "鄂州市", "荆门市", "孝感市", "荆州市", "黄冈市", "咸宁市", "随州市", "恩施土家族苗族自治州", "仙桃市", "潜江市", "天门市", "神农架林区"],
    "湖南省": ["长沙市", "株洲市", "湘潭市", "衡阳市", "邵阳市", "岳阳市", "常德市", "张家界市", "益阳市", "郴州市", "永州市", "怀化市", "娄底市", "湘西土家族苗族自治州"],
    "广东省": ["广州市", "韶关市", "深圳市", "珠海市", "汕头市", "佛山市", "江门市", "湛江市", "茂名市", "肇庆市", "惠州市", "梅州市", "汕尾市", "河源市", "阳江市", "清远市", "东莞市", "中山市", "潮州市", "揭阳市", "云浮市"],
    "广西壮族自治区": ["南宁市", "柳州市", "桂林市", "梧州市", "北海市", "防城港市", "钦州市", "贵港市", "玉林市", "百色市", "贺州市", "河池市", "来宾市", "崇左市"],
    "海南省": ["海口市", "三亚市", "三沙市", "儋州市", "五指山市", "琼海市", "文昌市", "万宁市", "东方市", "定安县", "屯昌县", "澄迈县", "临高县", "白沙黎族自治县", "昌江黎族自治县", "乐东黎族自治县", "陵水黎族自治县", "保亭黎族苗族自治县", "琼中黎族苗族自治县"],
    "重庆市": ["万州区", "涪陵区", "渝中区", "大渡口区", "江北区", "沙坪坝区", "九龙坡区", "南岸区", "北碚区", "綦江区", "大足区", "渝北区", "巴南区", "黔江区", "长寿区", "江津区", "合川区", "永川区", "南川区", "璧山区", "铜梁区", "潼南区", "荣昌区", "开州区", "梁平区", "武隆区", "城口县", "丰都县", "垫江县", "忠县", "云阳县", "奉节县", "巫山县", "巫溪县", "石柱土家族自治县", "秀山土家族苗族自治县", "酉阳土家族苗族自治县", "彭水苗族土家族自治县"],
    "四川省": ["成都市", "自贡市", "攀枝花市", "泸州市", "德阳市", "绵阳市", "广元市", "遂宁市", "内江市", "乐山市", "南充市", "眉山市", "宜宾市", "广安市", "达州市", "雅安市", "巴中市", "资阳市", "阿坝藏族羌族自治州", "甘孜藏族自治州", "凉山彝族自治州"],
    "贵州省": ["贵阳市", "六盘水市", "遵义市", "安顺市", "毕节市", "铜仁市", "黔西南布依族苗族自治州", "黔东南苗族侗族自治州", "黔南布依族苗族自治州"],
    "云南省": ["昆明市", "曲靖市", "玉溪市", "保山市", "昭通市", "丽江市", "普洱市", "临沧市", "楚雄彝族自治州", "红河哈尼族彝族自治州", "文山壮族苗族自治州", "西双版纳傣族自治州", "大理白族自治州", "德宏傣族景颇族自治州", "怒江傈僳族自治州", "迪庆藏族自治州"],
    "西藏自治区": ["拉萨市", "日喀则市", "昌都市", "林芝市", "山南市", "那曲市", "阿里地区"],
    "陕西省": ["西安市", "铜川市", "宝鸡市", "咸阳市", "渭南市", "延安市", "汉中市", "榆林市", "安康市", "商洛市"],
    "甘肃省": ["兰州市", "嘉峪关市", "金昌市", "白银市", "天水市", "武威市", "张掖市", "平凉市", "酒泉市", "庆阳市", "定西市", "陇南市", "临夏回族自治州", "甘南藏族自治州"],
    "青海省": ["西宁市", "海东市", "海北藏族自治州", "黄南藏族自治州", "海南藏族自治州", "果洛藏族自治州", "玉树藏族自治州", "海西蒙古族藏族自治州"],
    "宁夏回族自治区": ["银川市", "石嘴山市", "吴忠市", "固原市", "中卫市"],
    "新疆维吾尔自治区": ["乌鲁木齐市", "克拉玛依市", "吐鲁番市", "哈密市", "昌吉回族自治州", "博尔塔拉蒙古自治州", "巴音郭楞蒙古自治州", "阿克苏地区", "克孜勒苏柯尔克孜自治州", "喀什地区", "和田地区", "伊犁哈萨克自治州", "塔城地区", "阿勒泰地区", "石河子市", "阿拉尔市", "图木舒克市", "五家渠市", "北屯市", "铁门关市", "双河市", "可克达拉市", "昆玉市", "胡杨河市", "新星市"]
}

function loadCountries() {
    console.log("loadCountries")
    const countrySelect = document.getElementById("country");
    // 動態加載國家選項
    for (let i in countries) {
        const country = countries[i]
        let option = new Option(country, country);
        countrySelect.add(option);
    }
}

function loadProvinces() {
    const provinceSelect = document.getElementById('province');
    // 動態加載省份選項
    for (let province in provinceCityMap) {
        let option = new Option(province, province);
        provinceSelect.add(option);
    }
}

function loadCities() {
    const province = document.getElementById('province').value;
    const citySelect = document.getElementById('city');
    citySelect.innerHTML = '<option value="">請選擇城市</option>'; // 重置城市選項
    if (province) {
        // 根據選擇的省份加載城市選項
        provinceCityMap[province].forEach(city => {
            let option = new Option(city, city);
            citySelect.add(option);
        });
    }
}

function changeCountry() {
    const country = document.getElementById('country').value;
    console.log("country", country)
    if (country === '中國大陸（China）') {
        document.getElementById("addressGroup").innerHTML = '<div class="form-row">\n' +
            '                            <label for="address"></label>\n' +
            '                            <select class="form-control col" id="province" onchange="loadCities()" required>\n' +
            '                                <option value="">請選擇省份</option>\n' +
            '                            </select>\n' +
            '                            <select class="form-control col ml-1" id="city" required>\n' +
            '                                <option value="">請選擇城市</option>\n' +
            '                            </select>\n' +
            '                            <div class="invalid-feedback">請選擇單位地址</div>\n' +
            '                        </div>';
        loadProvinces()
    } else if (country !== '' && country !== '中國大陸（China）'){
        document.getElementById("addressGroup").innerHTML = '<div class="form-row">\n' +
            '                            <label for="address"></label>\n' +
            '                            <input class="form-control" id="address" placeholder="請輸入您的工作單位"\n' +
            '                                   required\n' +
            '                                   title="請輸入單位地址" type="text">\n' +
            '                            <div class="invalid-feedback">請選擇單位地址</div>\n' +
            '                        </div>';
    }
}

// 頁面加載完成后，自動加載國家省份數據
document.addEventListener('DOMContentLoaded', loadCountries);