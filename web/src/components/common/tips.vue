<template>
    <div id="tips_Container" ref="container">
    </div>
</template>

<style>
#tips_Container {
    position: fixed;
    left: 50%;
    transform: translateX(-50%);
    display: flex;
    align-items: center;
    justify-content: flex-end;
    flex-direction: column;
    row-gap: 15px;
    transition: all 1s;
    z-index: 1999;
    user-select: none;
}

.tips_ {
    padding: 7px 20px;
    border-radius: 10px;
    background-color: #fff;
    box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 16px;
    color: #333;
    transition: all 2s;
    opacity: 1;
    border: 1px solid #ccc;
}

.tips_.hide {
    opacity: 0;
    transform: translateY(-200%);
}

.tips_.success {
    background-color: #52c41a;
    color: #fff;
}

.tips_.error {
    background-color: #f5222d;
    color: #fff;
}

.tips_.warning {
    background-color: #faad14;
    color: #fff;
}

.tips_.info {
    background-color: #1890ff;
    color: #fff;
}
</style>