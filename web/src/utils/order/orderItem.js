import result from '@/utils/common/result.js';
import cookie from '@/utils/common/cookie.js';
import method from '@/components/common/tips.js';

const BASE_URL = `http://localhost:9027/api-service-order/api/app/order-item`;

export default {
    async fetchOrderItemDetails(page, pageSize) {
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

            console.log("fetchOrderItemDetails:", data.msg);
            return result.success(data.msg, 200, data);

        } catch (error) {
            console.error('fetchOrderItemDetails failed:', error);
            method.pushMessage({ type: 'error', message: error.msg || '获取订单项失败' });
            return result.error(error.msg, error.status || 500);
        }
    },

    async fetchOrderItemDetails(page, pageSize, id) {
        try {
            const response = await fetch(`${BASE_URL}/list/${page}/${pageSize}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'token': cookie.get('login-token')
                },
                body: JSON.stringify({
                    orderId: id
                })
            });

            const data = await response.json();
            if (!data.success) {
                throw result.error(data.msg, data.status);
            }

            console.log("fetchOrderItemDetails:", data.msg);
            return result.success(data.msg, 200, data);

        } catch (error) {
            console.error('fetchOrderItemDetails failed:', error);
            method.pushMessage({ type: 'error', message: error.msg || '获取订单项失败' });
            return result.error(error.msg, error.status || 500);
        }
    }
}