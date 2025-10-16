import result from '@/utils/common/result.js';
import method from '@/components/common/tips.js';
import cookie from '@/utils/common/cookie.js';
import order from '@/utils/order/order.js';
import orderItem from '@/utils/order/orderItem.js';

const BASE_URL = `http://localhost:9027/api-service-product/api/app/product`;


export default {
    async fetchProducts(page = 1, pageSize = 10) {
        try {
            const response = await fetch(`${BASE_URL}/list/${page}/${pageSize}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: "{}"
            });

            const data = await response.json();

            if (!data.success) {
                throw result.error(data.msg, data.status);
            }

            console.log("fetchProducts success", data);
            return result.success(data.msg, 200, data);

        } catch (error) {
            console.error('Fetch products failed:', error.msg);
            method.pushMessage({ type: 'error', message: error.msg || '获取产品列表失败' });
            return result.error(error.msg, error.status || 500);
        }
    },

    async fetchProductDetails(productId) {
        try {
            if (!productId) {
                throw result.error('Product ID is required', 400);
            }

            const response = await fetch(`${BASE_URL}/queryOne`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify({
                    id: productId
                })
            });

            const data = await response.json();
            if (!data.success) {
                throw result.error(data.msg, data.status);
            }

            console.log("fetchProductDetails:", data.msg);
            return result.success(data.msg, 200, data);

        } catch (error) {
            console.error('Fetch product details failed:', error);
            method.pushMessage({ type: 'error', message: error.msg || '获取产品详情失败' });
            return result.error(error.msg, error.status || 500);
        }
    },

    async recommand(page = 1, pageSize = 10) {
        try {
            let result_ = await order.getOrders(1, 20);
            result_ = result_.data;
            if (!result_.success) {
                throw result.error(result_.msg, result_.code);
            }
            const len = Object.keys(result_.data.records).length;
            if (len < 1) {
                result_ = await this.fetchProducts(6, pageSize);
                return result_;
            }
            const random = Math.floor(Math.random() * (len - 1));
            result_ = await orderItem.fetchOrderItemDetails(1, 5, result_.data.records[random].id);
            result_ = result_.data;
            if (!result_.success) {
                throw result.error(result_.msg, result_.code);
            }
            if (Object.keys(result_.data.records).length < 1) {
                result_ = await this.fetchProducts(6, pageSize);
                return result_;
            }
            result_ = await this.fetchProductDetails(result_.data.records[0].productId);
            result_ = result_.data;
            if (!result_.success) {
                throw result.error(result_.msg, result_.code);
            }
            const response = await fetch(`${BASE_URL}/list/${page}/${pageSize}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'token': cookie.get('login-token')
                },
                body: JSON.stringify({
                    productCat: result_.data.productCat
                })
            });

            const data = await response.json();
            if (!data.success) {
                throw result.error(data.msg, data.status);
            }
            console.log("recommand:", data);
            method.pushMessage({ type: 'success', message: '获取推荐产品成功' });
            return result.success(data.msg, 200, data);
        } catch (error) {
            console.error('Fetch recommand failed:', error);
            method.pushMessage({ type: 'error', message: error.msg || '获取推荐产品失败' });
            return result.error(error.msg, error.status || 500);
        }
    },

}