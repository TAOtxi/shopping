import result from '@/utils/common/result.js';
import cookie from '@/utils/common/cookie.js';
import method from '@/components/common/tips.js';

const BASE_URL = `http://localhost:9027/api-service-order/api/app/order`;

export default {
    async createOrder(order) {
        const order_ = JSON.parse(JSON.stringify({ productIDs: order }));
        for (const id in order_.productIDs) {
            order_.productIDs[id] = parseInt(order_.productIDs[id].count)
        }
        console.log(order_)
        try {
            const response = await fetch(`${BASE_URL}/createOrder`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'token': cookie.get('login-token')
                },
                body: JSON.stringify(order_)
            });
            const data = await response.json();
            if (!data.success) {
                throw result.error(data.msg, data.status);
            }
            console.log("create order:", data);
            method.pushMessage({ type: 'success', message: '创建订单成功' });
            return result.success(data.msg, 200);
        } catch (error) {
            console.error('Create order failed:', error);
            method.pushMessage({ type: 'error', message: error.msg || '创建订单失败' });
            return result.error(error.msg, error.status || 500);
        }
    },

    async payOrder(id) {
        try {
            const response = await fetch(`${BASE_URL}/payOrder/${id}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'token': cookie.get('login-token')
                },
                body: "{}"
            });
            const data = await response.json();
            if (!data.success) {
                throw result.error(data.msg, data.status);
            }
            console.log("Pay order:", data);
            method.pushMessage({ type: 'success', message: '支付订单成功' });
            return result.success(data.msg, 200);
        } catch (error) {
            console.error('Pay order failed:', error);
            method.pushMessage({ type: 'error', message: error.msg || '支付订单失败' });
            return result.error(error.msg, error.status || 500);
        }
    },

    async cancelOrder(id) {
        try {
            const response = await fetch(`${BASE_URL}/cancelOrder/${id}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'token': cookie.get('login-token')
                },
                body: "{}"
            });
            const data = await response.json();
            if (!data.success) {
                throw result.error(data.msg, data.status);
            }
            console.log("Cancel order:", data);
            method.pushMessage({ type: 'success', message: '取消订单成功' });
            return result.success(data.msg, 200);
        } catch (error) {
            console.error('Cancel order failed:', error);
            method.pushMessage({ type: 'error', message: error.msg || '取消订单失败' });
            return result.error(error.msg, error.status || 500);
        }
    },

    async getOrders(page, pageSize) {
        try {
            const response = await fetch(`${BASE_URL}/list/${page}/${pageSize}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'token': cookie.get('login-token')
                },
                body: "{}"
            });
            const data = await response.json();
            if (!data.success) {
                throw result.error(data.msg, data.status);
            }
            console.log("Get orders success:", data);
            return result.success(data.msg, 200, data);
        } catch (error) {
            console.error('Get orders failed:', error);
            method.pushMessage({ type: 'error', message: error.msg || '请求订单列表失败' });
            return result.error(error.msg, error.status || 500);
        }
    }
}