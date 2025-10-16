<script setup>
import ProductView from '@/components/goods/ProductView.vue';
import Login from '@/components/Login.vue';
import Tips from '@/components/common/tips.vue';
import method from '@/components/common/tips.js';
import cookie from '@/utils/common/cookie.js';
import user from '@/utils/user/user.js';
import ShopCar from '@/components/Order/ShopCar.vue'
import OrderLists from '@/components/Order/OrderLists.vue'

import { ref, useTemplateRef, onMounted } from 'vue';
import product from './utils/product/product.js';

const userEl = useTemplateRef('userEl');

const LoginPage = ref(false);
const isLogin = ref(false);
const showOrderLists = ref(false);
const page = ref(0);
const pageSize = ref(30);
const productCounts = ref(250);

const orders = ref({})

function checkLogin() {
    const username = cookie.get('username');
    isLogin.value = !!username;
    console.log('isLogin:', isLogin.value);
    if (isLogin.value) {
        userEl.value.textContent = username;
        userEl.value.style.color = 'green';
        return true;
    } else {
        userEl.value.textContent = '未登录';
        userEl.value.style.color = 'red';
        return false;
    }
}

function toShowOrderLists() {
    if (!isLogin.value) {
        method.pushMessage({ type: 'error', message: '请先登录' });
        return;
    }
    showOrderLists.value = true;
}

async function toggleLoginPage() {
    checkLogin();
    if (isLogin.value) {
        if (confirm('确定要退出登录吗？')) {
            userEl.value.textContent = '未登录';
            userEl.value.style.color = 'red';
            isLogin.value = false;
            LoginPage.value = false;
            const result = await user.logout();
            if (result.code === 200) {
                method.pushMessage({ type: 'success', message: result.msg || '退出登录成功' });
            }
        }
        return;
    }
    LoginPage.value = !LoginPage.value;
}

function changePage(value) {
    if (value < 0) {
        value = 0;
    }
    const maxPage = parseInt(productCounts.value / pageSize.value)
    if (value > maxPage) {
        value = maxPage
    }
    page.value = value;
}

async function addToOrders(id) {
    if (!isLogin.value) {
        method.pushMessage({ type: 'error', message: '请先登录' });
        return;
    }
    if (id in orders.value) {
        orders.value[id].count += 1;
    } else {
        const result = await product.fetchProductDetails(id)
        if (result.code === 200) {
            orders.value[id] = {
                count: 1, price: result.data.data.price, img: result.data.data.productImg
            }
            method.pushMessage({ type: 'success', message: '添加成功' });
        }
        else {
            method.pushMessage({ type: 'error', message: '添加失败' });
        }
    }
}

onMounted(() => {
    checkLogin();
});
</script>

<template>
    <div id="app">
        <header>
            <p class="user" style="color: red" @click="toggleLoginPage" ref="userEl">未登录</p>
            <div class="logOut"></div>
            <p class="order" @click="toShowOrderLists">我的订单</p>
        </header>
        <ShopCar v-model:orders="orders" />
        <ProductView v-model:page="page" v-model:productCounts="productCounts" :pageSize @addToOrders="addToOrders" />
        <footer>
            <img class="left-btn" src="@/assets/arrow.svg" @click="changePage(page - 1)" />
            <div class="number">{{ page }}</div>
            <img class="right-btn" src="@/assets/arrow.svg" @click="changePage(page + 1)" />
        </footer>
        <Login v-if="LoginPage" @closeLogin="LoginPage = false" @success="checkLogin" />
        <OrderLists v-if="showOrderLists" @closeOrderLists="showOrderLists = false" />
        <Tips />
    </div>
</template>


<style scoped>
@media (max-width: 400px) {
    header {
        font-size: 14px;
    }
}

#app {
    height: 100vh;
    background: linear-gradient(rgb(255, 15, 35) 0%, rgb(255, 15, 35) 50%, transparent 100%);
}

header {
    position: fixed;
    top: 0;
    left: 50%;
    transform: translateX(-50%);
    width: 98%;
    height: 40px;
    border: 1px solid #ccc;
    border-radius: 0 0 20px 20px;
    display: flex;
    justify-content: right;
    align-items: center;
    flex-direction: row;
    gap: 80px;
    padding: 0 100px;
    z-index: 100;
    background-color: #fff;

}

footer {
    display: flex;
    user-select: none;
    justify-content: center;
    align-items: center;
    flex-direction: row;
    gap: 20px;
    position: fixed;
    bottom: 20px;
    left: 50%;
    transform: translateX(-50%);
    width: 200px;
    height: 40px;
    border: 3px solid #ccc;
    border-radius: 20px;
    background-color: #fff;
}

footer img {
    height: 80%;
    padding: 5px;
    border-radius: 50%;
    cursor: pointer;
}

footer img:hover {
    background-color: #eee;
}

footer .right-btn {
    transform: rotate(180deg);
}

p {
    cursor: pointer;
    user-select: none;
}

p:hover {
    text-decoration: underline;
}

.logOut {
    position: absolute;
    display: none;
    height: 30px;
    width: 30px;
    border-radius: 10px;
    background-color: #ccc;
}

.logOut:hover {
    background-color: #aaa;
}
</style>
