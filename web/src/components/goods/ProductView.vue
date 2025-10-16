<script setup>
import { ref, onMounted, watch } from 'vue';

import cookie from '@/utils/common/cookie';
import product from '@/utils/product/product.js';
const products = ref({
    1: [
        {
            "id": "628044",
            "productName": "飘柔日常护理家庭装去屑清爽洗发水男女士洗发露膏1KG去油",
            "productImg": "https://img12.360buyimg.com/jdcms/s480x480_jfs/t1/307204/10/9286/158777/684c32d6F31b75c73/0289d3413235f1f9.jpg.avif",
            "productCat": "日用品",
            "price": 27.55,
            "productDesc": "飘柔日常护理家庭装去屑清爽洗发水男女士洗发露膏1KG去油 - 日用品",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "843607",
            "productName": "闲趣自然清咸原味 900g 薄脆饼干 办公室休闲零食 早餐下午茶",
            "productImg": "https://img11.360buyimg.com/jdcms/s480x480_jfs/t1/274124/17/20890/111656/67fdc8c6F4bd213f4/f8c28b91c6956b50.jpg.avif",
            "productCat": "零食",
            "price": 23.56,
            "productDesc": "闲趣自然清咸原味 900g 薄脆饼干 办公室休闲零食 早餐下午茶 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "2372624",
            "productName": "榄菊电蚊香片75片（不含器）蚊香片电蚊香驱蚊灭蚊片家用防蚊",
            "productImg": "https://img12.360buyimg.com/jdcms/s480x480_jfs/t1/317559/9/8554/146734/684a41edFa7de02fe/aed29559948e761d.jpg.avif",
            "productCat": "其他",
            "price": 17.96,
            "productDesc": "榄菊电蚊香片75片（不含器）蚊香片电蚊香驱蚊灭蚊片家用防蚊 - 其他",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "5181910",
            "productName": "喜之郎cici果汁果冻爽150g*5支1.5斤多口味 吸的可吸果冻 儿童休闲零食",
            "productImg": "https://img13.360buyimg.com/jdcms/s480x480_jfs/t1/310638/7/6732/280974/684021d7Fb4485c7a/17f754632d71c829.jpg.avif",
            "productCat": "零食",
            "price": 10.26,
            "productDesc": "喜之郎cici果汁果冻爽150g*5支1.5斤多口味 吸的可吸果冻 儿童休闲零食 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "8444259",
            "productName": "美素佳儿（Friso）皇家幼儿配方奶粉 3段（1-3岁幼儿适用）800g 乳铁蛋白 (新国标)",
            "productImg": "https://img14.360buyimg.com/jdcms/s480x480_jfs/t1/312930/2/9766/123104/684e7550Fa2e97e45/033b712fe938d8f7.png.avif",
            "productCat": "其他",
            "price": 318.99,
            "productDesc": "美素佳儿（Friso）皇家幼儿配方奶粉 3段（1-3岁幼儿适用）800g 乳铁蛋白 (新国标) - 其他",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "14299287",
            "productName": "怪物大师系列（新礼盒装共22册）",
            "productImg": "https://img11.360buyimg.com/jdcms/s480x480_jfs/t1/319272/23/8971/91101/684bfc45F5596146f/b3bf8b338a269d86.jpg.avif",
            "productCat": "其他",
            "price": 196.7,
            "productDesc": "怪物大师系列（新礼盒装共22册） - 其他",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "51377913658",
            "productName": "卡乐比（Calbee）进口零食 卡乐比薯条三兄弟卡乐比小薯条网红小吃零食 番茄*2+鲜虾海盐*2【韩国产】",
            "productImg": "https://img11.360buyimg.com/jdcms/s480x480_jfs/t1/4129/18/20820/179957/668df4e8Fb6cec1c7/4152e16ef9f8c810.jpg.avif",
            "productCat": "零食",
            "price": 59.6,
            "productDesc": "卡乐比（Calbee）进口零食 卡乐比薯条三兄弟卡乐比小薯条网红小吃零食 番茄*2+鲜虾海盐*2【韩国产】 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "61676803760",
            "productName": "其妙夹心糙米卷整箱粗粮米果卷早餐能量棒解馋成人小零食零食 混合米果卷560g【约100根】",
            "productImg": "https://img10.360buyimg.com/jdcms/s480x480_jfs/t1/156512/4/11697/159319/603b33c6E111a8659/8b96291c60172ce2.jpg.avif",
            "productCat": "零食",
            "price": 12.7,
            "productDesc": "其妙夹心糙米卷整箱粗粮米果卷早餐能量棒解馋成人小零食零食 混合米果卷560g【约100根】 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "65674836181",
            "productName": "一根葱 8090后怀旧葱13g袋香味休闲食品膨化薯条零食小吃 【一根葱13gX40包】",
            "productImg": "https://img12.360buyimg.com/jdcms/s480x480_jfs/t1/129714/4/20699/120891/61c821c8E4d6aac1d/c01558264a79a930.jpg.avif",
            "productCat": "零食",
            "price": 14.9,
            "productDesc": "一根葱 8090后怀旧葱13g袋香味休闲食品膨化薯条零食小吃 【一根葱13gX40包】 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "67676980464",
            "productName": "拉面丸子方便面干吃面小零食口水面小包装干脆面散装整箱 混合味约 15g*30包",
            "productImg": "https://img12.360buyimg.com/jdcms/s480x480_jfs/t1/199028/16/13038/262611/61679f75E8695e627/9801c7d899f7185a.jpg.avif",
            "productCat": "零食",
            "price": 11.95,
            "productDesc": "拉面丸子方便面干吃面小零食口水面小包装干脆面散装整箱 混合味约 15g*30包 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "70281133279",
            "productName": "诺芊尚数据线收纳包旅行数码包整理包隔层U盘耳机充电器配件收纳保护盒 亚麻灰24.5*18.5*10cm",
            "productImg": "https://img10.360buyimg.com/jdcms/s480x480_jfs/t1/239607/19/4883/165338/65eacfddF8d790dd7/4f88f1cdef8ea398.jpg.avif",
            "productCat": "其他",
            "price": 14.8,
            "productDesc": "诺芊尚数据线收纳包旅行数码包整理包隔层U盘耳机充电器配件收纳保护盒 亚麻灰24.5*18.5*10cm - 其他",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "72210491187",
            "productName": "联想（Lenovo）ThinkServer TS90X 小型4U塔式服务器主机 至强E-2324G 四核3.1-4.6GHz 16G内存丨512G固态+2T硬盘",
            "productImg": "https://img10.360buyimg.com/jdcms/s480x480_jfs/t1/298952/25/236/65858/680c6988F690ee58b/6cc9c13e10962671.jpg.avif",
            "productCat": "电子产品",
            "price": 6765.0,
            "productDesc": "联想（Lenovo）ThinkServer TS90X 小型4U塔式服务器主机 至强E-2324G 四核3.1-4.6GHz 16G内存丨512G固态+2T硬盘 - 电子产品",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "100003340015",
            "productName": "琥珀小米锅巴618g休闲小零食膨化食品怀旧童年办公室零食小包装送礼包",
            "productImg": "https://img14.360buyimg.com/jdcms/s480x480_jfs/t1/249987/33/21159/234186/6745260dF1562da9f/260e1a7a1088ccc6.jpg.avif",
            "productCat": "零食",
            "price": 17.96,
            "productDesc": "琥珀小米锅巴618g休闲小零食膨化食品怀旧童年办公室零食小包装送礼包 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "100009147145",
            "productName": "比比赞（BIBIZAN）咸蛋黄蛋卷760g/约30包120根夹心饼干糕点心整箱办公室休闲零食品",
            "productImg": "https://img10.360buyimg.com/jdcms/s480x480_jfs/t1/258295/2/17310/217715/67a464bfF09d092fb/40a9121a93e13daf.jpg.avif",
            "productCat": "零食",
            "price": 13.11,
            "productDesc": "比比赞（BIBIZAN）咸蛋黄蛋卷760g/约30包120根夹心饼干糕点心整箱办公室休闲零食品 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "100009147535",
            "productName": "比比赞（BIBIZAN）原味纯蛋糕600g/箱 营养早餐手撕面包鸡蛋糕点心零食饼干休闲食品",
            "productImg": "https://img30.360buyimg.com/jdcms/s480x480_jfs/t1/316264/9/7750/118639/6843e3d3Fe1803a73/1d3e67a7c6c789db.jpg.avif",
            "productCat": "零食",
            "price": 15.91,
            "productDesc": "比比赞（BIBIZAN）原味纯蛋糕600g/箱 营养早餐手撕面包鸡蛋糕点心零食饼干休闲食品 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "100009342659",
            "productName": "比比赞（BIBIZAN）网红蔬菜薄脆小饼800g整箱办公室休闲零食品早餐代餐饱腹糕点饼干",
            "productImg": "https://img12.360buyimg.com/jdcms/s480x480_jfs/t1/1482/3/23575/226624/66d18aa7F48e3befa/779143ec796f8888.jpg.avif",
            "productCat": "零食",
            "price": 12.96,
            "productDesc": "比比赞（BIBIZAN）网红蔬菜薄脆小饼800g整箱办公室休闲零食品早餐代餐饱腹糕点饼干 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "100011104142",
            "productName": "奥康（Aokang）凉鞋沙滩鞋男鞋舒适休闲露趾透气两穿简约 棕色42码父亲节礼物",
            "productImg": "https://img12.360buyimg.com/jdcms/s480x480_jfs/t1/312979/2/7909/61698/68469ffdF68cdeaa3/abfa99d898b439f4.jpg.avif",
            "productCat": "其他",
            "price": 84.15,
            "productDesc": "奥康（Aokang）凉鞋沙滩鞋男鞋舒适休闲露趾透气两穿简约 棕色42码父亲节礼物 - 其他",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "100011289959",
            "productName": "步步升 南京板鸭味零食420g（约18小包）膨化食品经典儿时怀旧休闲零食",
            "productImg": "https://img14.360buyimg.com/jdcms/s480x480_jfs/t1/6529/2/16226/177387/60e3f457E27b36208/9df0a6013279f61a.jpg.avif",
            "productCat": "零食",
            "price": 18.91,
            "productDesc": "步步升 南京板鸭味零食420g（约18小包）膨化食品经典儿时怀旧休闲零食 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "100011754309",
            "productName": "科颜氏（Kiehl's）白泥清洁面膜125ml祛痘控油去角质护肤品礼盒生日礼物送女友",
            "productImg": "https://img12.360buyimg.com/jdcms/s480x480_jfs/t1/290393/21/11912/128815/68413dc3Fbdce604e/530df76f2a29b20e.jpg.avif",
            "productCat": "化妆品",
            "price": 300.15,
            "productDesc": "科颜氏（Kiehl's）白泥清洁面膜125ml祛痘控油去角质护肤品礼盒生日礼物送女友 - 化妆品",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "100014338030",
            "productName": "家缘锅巴多口味组合装102g*4包 糯米锅巴经典怀旧休闲膨化零食小吃",
            "productImg": "https://img13.360buyimg.com/jdcms/s480x480_jfs/t1/227591/23/13996/183572/65b77541F0cf72836/e32fc1881aec8b88.jpg.avif",
            "productCat": "零食",
            "price": 12.38,
            "productDesc": "家缘锅巴多口味组合装102g*4包 糯米锅巴经典怀旧休闲膨化零食小吃 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "100014910924",
            "productName": "阿婆家的薯片28包休闲零食大礼包整箱膨化食品办公室小吃约560g",
            "productImg": "https://img12.360buyimg.com/jdcms/s480x480_jfs/t1/230484/13/29230/216638/67a2cf9eFad15f53f/518244c6aac7f5b7.jpg.avif",
            "productCat": "零食",
            "price": 26.92,
            "productDesc": "阿婆家的薯片28包休闲零食大礼包整箱膨化食品办公室小吃约560g - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "100017903471",
            "productName": "阿波罗之梦观山故宫风文创伴手礼生日礼物男生父亲节送男友水杯子茶杯可定制",
            "productImg": "https://img20.360buyimg.com/jdcms/s480x480_jfs/t1/319129/4/8812/92464/684bf11fFce650daa/1fa9f2144b9d7007.jpg.avif",
            "productCat": "其他",
            "price": 118.36,
            "productDesc": "阿波罗之梦观山故宫风文创伴手礼生日礼物男生父亲节送男友水杯子茶杯可定制 - 其他",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "100019518400",
            "productName": "麻辣王子正宗辣条微麻微辣550g 休闲小零食辣条大礼包独立小包装儿时怀旧",
            "productImg": "https://img11.360buyimg.com/jdcms/s480x480_jfs/t1/321146/32/3232/371762/683173e2F579bd041/ace5b3c66cf8cc6c.jpg.avif",
            "productCat": "零食",
            "price": 20.92,
            "productDesc": "麻辣王子正宗辣条微麻微辣550g 休闲小零食辣条大礼包独立小包装儿时怀旧 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "100020171681",
            "productName": "嘉友饼干炼奶起士468g约24小包早餐代餐休闲零食下午茶点心独立小包装",
            "productImg": "https://img20.360buyimg.com/jdcms/s480x480_jfs/t1/222242/29/36806/186945/65693428F921fbc3d/23587443f556157e.jpg.avif",
            "productCat": "零食",
            "price": 13.11,
            "productDesc": "嘉友饼干炼奶起士468g约24小包早餐代餐休闲零食下午茶点心独立小包装 - 零食",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        },
        {
            "id": "100021275782",
            "productName": "六神【经典玻璃瓶】舒缓止痒花露水195ml*3(清香 祛味 经典原香)",
            "productImg": "https://img10.360buyimg.com/jdcms/s480x480_jfs/t1/317653/29/8672/198557/684b923cF0122dc2b/bd4ae1480f9d9e81.jpg.avif",
            "productCat": "日用品",
            "price": 48.17,
            "productDesc": "六神【经典玻璃瓶】舒缓止痒花露水195ml*3(清香 祛味 经典原香) - 日用品",
            "sortIndex": 0,
            "enableFlag": true,
            "createTime": "2025-06-16 00:22:31",
            "updateTime": "2025-06-16 00:22:31"
        }
    ]
})

const emit = defineEmits(["addToOrders"])
const page = defineModel('page')
const productCounts = defineModel('productCounts')

const { pageSize } = defineProps(['pageSize'])

async function updateProducts(page_ = 0, pageSize = 25) {
    if (page_ in products.value) return;
    if (page_ === 0) {
        if (!cookie.get('username')) {
            page.value = 1;
            return;
        }
        const result = await product.recommand(page_, pageSize);
        if (result.code !== 200) return;
        if (result.data.data.records.length === 0) {
            page.value = 1;
            return;
        }
        products.value[0] = result.data.data.records;
        return;
    }
    const result = await product.fetchProducts(page_, pageSize);

    if (result.code === 200) {
        products.value[page_] = result.data.data.records;
        productCounts.value = parseInt(result.data.data.total);
    }
}


onMounted(async () => {
    updateProducts(0, pageSize);
})

watch(page, () => {
    updateProducts(page.value, pageSize);
})
</script>

<template>
    <div class="product-container">
        <div class="product-item" v-for="pro in products[page]" :key="pro.id">
            <img :src="pro.productImg" alt="商品图片" style="width: 100%;">
            <div style="padding: 0 10px;">
                <p class="description">{{ pro.productDesc }}</p>
                <p class="price">￥{{ pro.price }}</p>
                <img class="car" src="../../assets/shopCar.svg" alt="购物车图标" @click="$emit('addToOrders', pro.id)">
            </div>
        </div>
        <div class="empty-bottom"></div>
    </div>
</template>

<style scoped>
@media (max-width: 400px) {
    div.product-container {
        padding: 0 20px;
    }

    div.product-item {
        width: 100px;
        height: 150px;
        border-radius: 10px;
    }
}

.product-container {
    display: flex;
    flex-wrap: wrap;
    gap: 20px;
    padding: 20px;
    position: absolute;
    top: 50px;
    width: 100%;
    overflow: hidden;
    justify-content: center;
    padding: 0 200px;
}


.product-item {
    flex-shrink: 0;
    height: 330px;
    width: 230px;
    border-radius: 20px;
    border: 2px solid #ccc;
    background-color: white;
    overflow: hidden;
}

.product-item:hover {
    box-shadow: 0 0 5px rgba(0, 0, 0, 0.5);
    transition: box-shadow 0.1s ease-in-out;
    transform: scale(1.02);
}

.description {
    font-size: 14px;
    color: #333;
    overflow: hidden;
    text-overflow: ellipsis;
    line-clamp: 2;
    height: 40px;
}

.price {
    color: red;
    font-weight: bold;
    font-size: 20px;
    text-align: left;
    position: relative;
    bottom: -17px;
    left: 5px;
}

.car {
    position: relative;
    left: 165px;
    bottom: 12px;
    width: 25px;
    cursor: pointer;
}

.car:hover {
    transform: scale(1.1) rotate(7deg);
}

.empty-bottom {
    width: 100%;
    height: 70px;
}
</style>