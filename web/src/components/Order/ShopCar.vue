<script setup>
import { computed } from 'vue'

import method from '@/components/common/tips.js'
import cookie from '@/utils/common/cookie.js'
import orderMethod from '@/utils/order/order.js'

const orders = defineModel("orders")

const total = computed(() => {
    let total = 0;
    for (const id in orders.value) {
        total += orders.value[id].price * orders.value[id].count;
    }

    return total.toFixed(2);
})

const showCreateBtn = computed(() => {
    return Object.keys(orders.value).length > 0;
})

function deleteOrder(id) {
    delete orders.value[id];
}

async function createOrder() {

    const username = cookie.get('username');
    if (!username) {
        method.pushMessage({ type: 'error', message: '请先登录' });
        return;
    }

    if (Object.keys(orders.value).length === 0) {
        method.pushMessage({ type: 'error', message: '请先添加商品' });
        return;
    }
    const result = await orderMethod.createOrder(orders.value);
    if (result.code === 200) {
        orders.value = {}
    }
}
</script>


<template>
    <div class="order-container">
        <p class="title">购物车</p>
        <div class="item-container">
            <div class="item" v-for="(value, id) in orders" :key="id">
                <img :src="value.img" alt="">
                <p class="money">￥{{ value.price }}</p>
                <p class="count">x{{ value.count }}</p>
                <img class="delete" @click="deleteOrder(id)" src="../../assets/delete.svg" />
            </div>
        </div>
        <p class="total">总价：￥{{ total }}</p>
        <div class="create-btn" @click="createOrder" v-if="showCreateBtn">创建订单</div>
    </div>
</template>


<style scoped>
@media (max-width: 400px) {
    div.order-container {
        top: 80%;
        width: 120px;
        height: 225px;
        border-radius: 10px;
    }
}

.order-container {
    width: 240px;
    height: 450px;
    position: fixed;
    right: 20px;
    top: 40%;
    transform: translateY(-50%);
    border: 3px solid #ccc;
    border-radius: 20px;
    background-color: white;
    padding: 10px 5px;
    z-index: 10;
    user-select: none;
}

p.title {
    width: 100%;
    font-size: 18px;
    font-weight: bold;
    text-align: center;
}

.item-container {
    margin: 10px 0;
    display: flex;
    flex-direction: column;
    row-gap: 20px;
    align-items: center;
    max-height: 80%;
    overflow-y: auto;
    outline: 3px solid #eee;
}

.item {
    display: flex;
    align-items: center;
    height: 40px;
    width: 100%;
    justify-content: space-around;
    padding-right: 20px;
    column-gap: 20px;
}

.item:not(:last-child) {
    border-bottom: 3px solid #eee;
}

.item img {
    height: 100%;
}

.delete {
    width: 10%;
    cursor: pointer;
}

.delete:hover {
    transform: scale(1.2);
}

.total {
    position: absolute;
    bottom: 15px;
    left: 10px;
    font-size: 15px;
    font-weight: bold;
    text-wrap: nowrap;
}

.create-btn {
    position: absolute;
    bottom: 13px;
    left: 135px;
    width: 80px;
    height: 27px;
    outline: 1px solid rgba(0, 0, 0, 0.5);
    border-radius: 10px;
    text-align: center;
    line-height: 27px;
    cursor: pointer;
}

.create-btn:hover {
    transform: scale(1.2);
}
</style>