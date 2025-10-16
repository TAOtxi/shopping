<script setup>
import { ref, onMounted, computed } from 'vue';

import method from '@/components/common/tips.js';
import order from '@/utils/order/order.js';

const orders = ref({});

const emit = defineEmits(['closeOrderLists']);

async function updateOrders(page=1, pageSize=100) {
    const result = await order.getOrders(page, pageSize);
    if (result.code === 200) {
        orders.value = result.data.data.records;
        method.pushMessage({ type: 'success', message: '刷新成功' });
    }
}

async function pay(orderId) {
    const result = await order.payOrder(orderId);
    if (result.code === 200) {
        updateOrders();
    }
}

async function cancel(orderId) {
    const result = await order.cancelOrder(orderId);
    if (result.code === 200) {
        updateOrders();
    }
}

const checkStatus = computed(() => {
    return (status) => {
        switch (status) {
            case 0:
                return '待支付';
            case 1:
                return '已支付';
            case 2:
                return '已取消';
            case 3:
                return '已超时';
            default:
                return '未知';
        }
    }
})


onMounted(async () => {
    updateOrders();
})
</script>


<template>
    <div class="order-list-container">
        <p class="title">订单列表</p>
        <img class="reflesh" @click="updateOrders" alt="刷新按钮" src="../../assets/reflesh.svg" />
        <img class="closeBtn" src="../../assets/close.svg" @click="$emit('closeOrderLists')" />
        <div class="item-list">
            <div class="item-container" v-for="item in orders" :key="item.id">
                <div class="item">
                    <span class="order-id">订单号: {{ item.id }}</span>
                    <img class="order-img" src="../../assets/order.svg" />
                </div>
                <span class="order-status">订单状态: {{ checkStatus(item.status) }}</span>
                <span class="order-price">订单总价:￥ {{ item.price }}</span>
                <div class="btn pay" v-if="item.status === 0" @click="pay(item.id)">支付</div>
                <div class="btn cancel" v-if="item.status === 0" @click="cancel(item.id)">取消</div>
            </div>
        </div>
    </div>
</template>


<style scoped>
.order-list-container {
    position: fixed;
    top: 50%;
    left: 50%;
    height: 70%;
    width: 900px;
    transform: translate(-50%, -50%);
    outline: 2px solid rgba(0, 0, 0, 0.4);
    box-shadow: 0 0 10px 0 rgba(0, 0, 0, 0.2);
    border-radius: 15px;
    background-color: white;
    z-index: 20;
    padding: 20px;
}

.reflesh {
    width: 28px;
    position: absolute;
    left: 160px;
    cursor: pointer;
    transition: all 0.6s;
}

.reflesh:hover {
    transform: rotate(360deg) scale(1.2);
}

.item-list {
    display: flex;
    margin-top: 50px;
    flex-direction: column;
    gap: 10px;
    overflow-y: auto;
    height: 90%;
}

.item-container {
    display: flex;
    position: relative;
    justify-content: left;
    align-items: center;
    flex-direction: row;
    padding: 10px 0;
    border: 2px solid #eee;
    border-radius: 10px;
    gap: 50px;
    padding: 10px;
}

.item {
    display: flex;
    flex-direction: column;
    align-items: flex-start;
    justify-content: center;
    height: 50px;
    width: 210px;
}

.item img {
    height: 100%;
}

.item span {
    white-space: nowrap;
}

.btn {
    position: absolute;
    width: 60px;
    height: 27px;
    outline: 1px solid rgba(0, 0, 0, 0.5);
    border-radius: 10px;
    text-align: center;
    line-height: 27px;
    cursor: pointer;
}

.btn.pay {
    right: 140px
}

.btn.cancel {
    right: 60px;
}

.btn:hover {
    transform: scale(1.2);
}

.title {
    font-size: 25px;
    font-weight: bold;
    margin: 20px 0;
    position: absolute;
    top: -7px;
    left: 32px;
}

.closeBtn {
    position: absolute;
    top: 20px;
    right: 25px;
    width: 26px;
}

.closeBtn:hover {
    transform: scale(1.2);
}
</style>