<script setup>
import { ref, useTemplateRef } from 'vue';
import method from '@/components/common/tips.js';
import user from '@/utils/user/user.js';

const emit = defineEmits(['closeLogin', "success"]);

const tips = useTemplateRef('tips');
const loginLabel = useTemplateRef('loginLabel');
const loginTitle = useTemplateRef('loginTitle');

const tologin = ref(true);

function ChangStatus() {
    tologin.value = !tologin.value;
    if (!tologin.value) {
        loginLabel.value.textContent = '注册';
        loginLabel.value.style.backgroundColor = 'green';
        loginTitle.value.style.color = 'green';
        tips.value.style.color = 'black';
        tips.value.textContent = '已经有了账号？点击这里登录';
    }
    else {
        loginLabel.value.textContent = '登录';
        loginLabel.value.style.backgroundColor = '#1DA1F2';
        loginTitle.value.style.color = '#1DA1F2';
        tips.value.style.color = '#1DA1F2';
        tips.value.textContent = "还没有账号？点击这里注册";
    }
}

const username = useTemplateRef('username');
const password = useTemplateRef('password');

function closeLogin() {
    username.value.value = '';
    password.value.value = '';
    emit('closeLogin');
}

async function login() {
    if (tologin.value) {
        const result = await user.login(username.value.value, password.value.value);
        if (result.code === 200) {
            closeLogin();
            emit('success');
        }
    }
    else {
        const result = await user.register(username.value.value, password.value.value);
        console.log(result);
        if (result.code === 200) {
            ChangStatus();
            username.value.value = '';
            password.value.value = '';
            method.pushMessage({
                type: 'success',
                message: '请您登录'
            })
            emit('success');
        }
    }
}

</script>


<template>
    <div class="login-container">
        <div class="container">
            <div class="close" @click="closeLogin"><span>x</span></div>
            <div class="brand-logo"></div>
            <div class="brand-title" ref="loginTitle">购物商城</div>
            <div class="inputs">
                <label>用户名</label>
                <input name="username" placeholder="输入你的名字" ref="username" />
                <label>密码</label>
                <input type="password" placeholder="输入你的密码" ref="password" />
                <button type="submit" ref="loginLabel" @click="login" class="btn">登录</button>
            </div>
            <span class="tips" @click="ChangStatus" ref="tips">还没有账号？点击这里注册</span>
        </div>
    </div>
</template>


<style scoped>
@import url('https://fonts.googleapis.com/css2?family=Poppins:wght@400;900&display=swap');

.login-container {
    width: 100%;
    height: 100%;
    position: fixed;
    top: 0;
    left: 0;
    z-index: 1000;
    background-color: rgba(0, 0, 0, 0.5);
    display: flex;
    align-items: center;
    justify-content: center;
    user-select: none;
}


input {
    caret-color: red;
}

.close {
    position: absolute;
    top: 5px;
    right: 30px;
    height: 30px;
    font-size: 30px;
    cursor: pointer;
    display: flex;
    align-items: center;
    justify-content: center;
    font-weight: bold;
}

.close:hover {
    color: gray;
}

.container {
    position: relative;
    top: -55px;
    width: 350px;
    height: 500px;
    border-radius: 20px;
    padding: 40px;
    box-sizing: border-box;
    background: #ecf0f3;
    box-shadow: 0 0 4px #cbced1;
}

.brand-logo {
    height: 100px;
    width: 100px;
    background: url("@/assets/shop.svg") no-repeat center center;
    margin: auto;
    border-radius: 50%;
    box-sizing: border-box;
    box-shadow: 7px 7px 10px #cbced1, -7px -7px 10px white;
}

.brand-title {
    margin-top: 10px;
    text-align: center;
    font-weight: 900;
    font-size: 1.8rem;
    color: #1DA1F2;
    letter-spacing: 1px;
}

.inputs {
    text-align: left;
    margin-top: 30px;
}

label,
input,
button {
    display: block;
    width: 100%;
    padding: 0;
    border: none;
    outline: none;
    box-sizing: border-box;
}

label {
    margin-bottom: 4px;
}

label:nth-of-type(2) {
    margin-top: 12px;
}

input::placeholder {
    color: gray;
}

input {
    background: #ecf0f3;
    padding: 10px;
    padding-left: 20px;
    height: 50px;
    font-size: 14px;
    border-radius: 50px;
    box-shadow: inset 6px 6px 6px #cbced1, inset -6px -6px 6px white;
}

button {
    color: white;
    margin-top: 20px;
    background: #1DA1F2;
    height: 40px;
    border-radius: 20px;
    cursor: pointer;
    font-weight: 900;
    box-shadow: 6px 6px 6px #cbced1, -6px -6px 6px white;
    transition: 0.5s;
}

button:hover {
    box-shadow: none;
}

a {
    position: absolute;
    font-size: 8px;
    bottom: 4px;
    right: 4px;
    text-decoration: none;
    color: black;
    background: yellow;
    border-radius: 10px;
    padding: 2px;
}

h1 {
    position: absolute;
    top: 0;
    left: 0;
}

.tips {
    position: relative;
    top: 13px;
    left: 5px;
    font-size: 14px;
    text-align: center;
    color: #1DA1F2;
    cursor: pointer;
    text-decoration: underline;
    user-select: none;
}

.btn {
    font-size: 18px;
}
</style>