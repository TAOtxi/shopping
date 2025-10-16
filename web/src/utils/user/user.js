import result from '@/utils/common/result.js';
import cookie from '@/utils/common/cookie.js';
import method from '@/components/common/tips.js';

const BASE_URL = `http://localhost:9027/api-service-user/api/app/user`;

export default {
    async register(username, password) {
        try {
            if (!username || !password) {
                throw result.error('Username and password are required', 400);
            }

            const response = await fetch(`${BASE_URL}/register`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify({
                    username: username,
                    password: password
                })
            });

            const data = await response.json();

            if (!data.success) {
                throw result.error(data.msg, data.status);
            }

            console.log("register success", data);
            data.code = 200;
            method.pushMessage({ type: 'success', message: result.msg || '注册成功' });
            return result.success(data);

        } catch (error) {
            console.error('Registration failed:', error);
            method.pushMessage({ type: 'error', message: error.msg || '注册失败' });
            return result.error(error.msg, error.status || 500);
        }
    },

    async login(username, password) {
        try {
            if (!username || !password) {
                throw result.error('Username and password are required', 400);
            }

            const response = await fetch(`${BASE_URL}/login`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify({
                    username: username,
                    password: password
                })
            });

            const data = await response.json();

            if (!data.success) {
                throw result.error(data.msg, data.status);
            }

            console.log("login success", data);

            // 登录凭证有效3天
            cookie.set('login-token', data.data.token, {
                path: '/',
                'max-age': 60 * 60 * 24 * 3 - 20
            });
            cookie.set('username', username, {
                path: '/',
                'max-age': 60 * 60 * 24 * 3 - 20
            });
            method.pushMessage({ type: 'success', message: result.msg || '登录成功' });
            return result.success('Login successful', 200);

        } catch (error) {
            console.error("login error", error);
            method.pushMessage({ type: 'error', message: error.msg || '登录失败' });
            return result.error(error.msg, error.status || 500);
        }
    },

    async logout() {
        try {
            const response = await fetch(`${BASE_URL}/logout`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'token': `Bearer ${cookie.get('login-token')}` || ''
                }
            });
            // 清除登录凭证
            cookie.remove('login-token');
            cookie.remove('username');

            const data = await response.json();
            if (!data.success) {
                throw result.error(data.msg, data.status);
            }
            console.log("logout success", data);
            data.code = 200;
            method.pushMessage({ type: 'success', message: result.msg || '注销成功' });
            return result.success('Logout successful', 200);

        } catch (error) {
            console.error('Logout failed:', error);
            method.pushMessage({ type: 'error', message: error.msg || '注销失败' });
            return result.error('Logout failed: ' + error.msg, error.status || 500);
        }
    }
}