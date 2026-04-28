<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="basePath" value="${pageContext.request.contextPath}/"/>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0, user-scalable=no">
    <title>智影随行 · 注册</title>
    <link rel="icon" href="${basePath}assets/img/title.jpg" type="image/jpeg">
    <link href="${basePath}assets/css/bootstrap.css" rel="stylesheet">
    <script src="${basePath}assets/js/jquery.js"></script>
    <script src="${basePath}assets/js/bootstrap.min.js"></script>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', sans-serif;
            background: #0b0b1a;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 24px;
            position: relative;
            overflow-x: hidden;
        }

        /* 动态星空背景 */
        .star-bg {
            position: fixed;
            inset: 0;
            z-index: -2;
            background: radial-gradient(ellipse at 30% 40%, #0f0f2a, #03030c);
        }

        .star-bg::before {
            content: '';
            position: absolute;
            width: 200%;
            height: 200%;
            background-image: radial-gradient(2px 2px at 20px 30px, #fff, transparent),
            radial-gradient(3px 3px at 80px 120px, rgba(255,215,0,0.6), transparent),
            radial-gradient(1px 1px at 160px 80px, #fff, transparent),
            radial-gradient(2px 2px at 40px 200px, #fff, transparent);
            background-size: 180px 180px;
            animation: starDrift 45s linear infinite;
            opacity: 0.5;
        }

        @keyframes starDrift {
            0% { transform: translate(0,0); }
            100% { transform: translate(-10%, -10%); }
        }

        /* 主容器 - 两栏高端设计 */
        .register-master {
            max-width: 1300px;
            width: 100%;
            background: rgba(12, 12, 28, 0.65);
            backdrop-filter: blur(14px);
            border-radius: 48px;
            overflow: hidden;
            box-shadow: 0 30px 50px rgba(0,0,0,0.5), 0 0 0 1px rgba(255,255,255,0.08);
            display: flex;
            flex-wrap: wrap;
            transition: all 0.3s ease;
        }

        /* 左侧角色剧场 */
        .character-theater {
            flex: 1.2;
            min-width: 280px;
            background: linear-gradient(135deg, rgba(25, 20, 45, 0.7), rgba(10, 8, 25, 0.8));
            backdrop-filter: blur(8px);
            padding: 40px 20px;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            position: relative;
            border-right: 1px solid rgba(255,215,0,0.2);
        }

        .greeting-text {
            text-align: center;
            margin-bottom: 40px;
        }

        .greeting-text h2 {
            font-size: 32px;
            font-weight: 700;
            background: linear-gradient(135deg, #FFD966, #FFB347);
            -webkit-background-clip: text;
            background-clip: text;
            color: transparent;
            letter-spacing: -0.5px;
        }

        .greeting-text p {
            color: #b9b9e6;
            margin-top: 12px;
            font-size: 15px;
        }

        /* 角色军团 */
        .character-squad {
            display: flex;
            gap: 28px;
            justify-content: center;
            flex-wrap: wrap;
            margin: 20px 0;
        }

        .char-card {
            text-align: center;
            transition: transform 0.2s ease;
        }

        .character {
            width: 100px;
            height: 120px;
            background: rgba(30, 30, 65, 0.6);
            border-radius: 32px;
            backdrop-filter: blur(4px);
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            position: relative;
            transition: all 0.2s;
            cursor: default;
            border: 1px solid rgba(255,215,0,0.2);
            box-shadow: 0 8px 20px rgba(0,0,0,0.3);
        }

        .char-face {
            position: relative;
            width: 60px;
            height: 60px;
            margin-bottom: 8px;
        }

        .char-eyes {
            display: flex;
            gap: 20px;
            justify-content: center;
            position: absolute;
            top: 20px;
            left: 50%;
            transform: translateX(-50%);
            width: 50px;
        }

        .eye {
            position: relative;
            width: 14px;
            height: 14px;
            background: white;
            border-radius: 50%;
            overflow: hidden;
            transition: height 0.1s ease;
        }

        .pupil {
            width: 6px;
            height: 6px;
            background: #0b0b1a;
            border-radius: 50%;
            position: absolute;
            top: 50%;
            left: 50%;
            transform: translate(-50%, -50%);
            transition: transform 0.05s linear;
        }

        .pupil {
            width: 6px;
            height: 6px;
            background: #0b0b1a;
            border-radius: 50%;
            position: absolute;
            top: 50%;
            left: 50%;
            transform: translate(-50%, -50%);
            transition: transform 0.08s linear;
        }

        .char-mouth {
            width: 20px;
            height: 6px;
            background: #ffb347;
            border-radius: 0 0 12px 12px;
            position: absolute;
            bottom: 8px;
            left: 50%;
            transform: translateX(-50%);
            transition: all 0.2s;
        }

        .char-mouth.smile {
            background: #FFD966;
            border-radius: 12px 12px 0 0;
            height: 8px;
        }

        .char-mouth.sad {
            background: #ff8a7a;
            border-radius: 12px 12px 0 0;
            transform: translateX(-50%) rotate(180deg);
            height: 6px;
        }

        .char-name {
            font-size: 12px;
            color: #aaa;
            margin-top: 8px;
            font-weight: 500;
        }

        /* 不同角色主题色 */
        .char-card[data-color="gold"] .character { border-top: 3px solid #FFD966; }
        .char-card[data-color="coral"] .character { border-top: 3px solid #FF8C69; }
        .char-card[data-color="lavender"] .character { border-top: 3px solid #B39CD0; }
        .char-card[data-color="mint"] .character { border-top: 3px solid #6CD4C5; }

        /* 右侧表单 */
        .form-panel {
            flex: 1;
            padding: 48px 48px 56px;
            background: rgba(8, 8, 20, 0.5);
            backdrop-filter: blur(8px);
        }

        .form-header {
            margin-bottom: 32px;
        }

        .form-header .logo-badge {
            display: inline-flex;
            align-items: center;
            gap: 8px;
            font-size: 20px;
            font-weight: 700;
            color: #FFD966;
            margin-bottom: 20px;
        }

        .form-header h1 {
            font-size: 34px;
            font-weight: 700;
            color: white;
            letter-spacing: -1px;
        }

        .form-header p {
            color: #9b9bc7;
            margin-top: 8px;
        }

        #regForm_mod {
            display: flex;
            flex-direction: column;
            gap: 24px;
        }

        .input-group-custom {
            position: relative;
        }

        .input-group-custom .glyphicon {
            position: absolute;
            left: 18px;
            top: 50%;
            transform: translateY(-50%);
            color: #FFD966;
            z-index: 2;
            font-size: 16px;
        }

        .input-group-custom input {
            width: 100%;
            height: 56px;
            background: rgba(25, 25, 45, 0.8);
            border: 1px solid rgba(255, 215, 0, 0.25);
            border-radius: 20px;
            padding: 0 20px 0 48px;
            color: white;
            font-size: 15px;
            transition: all 0.2s;
            outline: none;
        }

        .input-group-custom input:focus {
            border-color: #FFD966;
            background: rgba(35, 35, 60, 0.9);
            box-shadow: 0 0 0 3px rgba(255, 215, 0, 0.2);
        }

        .input-group-custom input::placeholder {
            color: #6b6b9e;
        }

        .error-message {
            font-size: 11px;
            margin-top: 6px;
            margin-left: 16px;
            color: #FFA69E;
            display: block;
        }

        .btn-register {
            background: linear-gradient(95deg, #FFD966, #FFB347);
            border: none;
            height: 56px;
            border-radius: 28px;
            font-weight: 700;
            font-size: 16px;
            color: #0b0b1a;
            transition: all 0.2s;
            margin-top: 12px;
            box-shadow: 0 6px 14px rgba(255, 185, 70, 0.25);
        }

        .btn-register:hover {
            transform: translateY(-2px);
            box-shadow: 0 12px 22px rgba(255, 185, 70, 0.4);
            filter: brightness(1.02);
        }

        .login-link {
            text-align: center;
            margin-top: 28px;
            color: #a0a0cc;
        }

        .login-link a {
            color: #FFD966;
            font-weight: 600;
            cursor: pointer;
            text-decoration: none;
        }

        /* 邮箱下拉菜单 */
        .mail-suggest {
            position: absolute;
            top: 100%;
            left: 0;
            width: 100%;
            background: #1f1f3a;
            backdrop-filter: blur(12px);
            border-radius: 20px;
            list-style: none;
            padding: 8px 0;
            margin-top: 6px;
            z-index: 99;
            border: 1px solid rgba(255,215,0,0.3);
            display: none;
        }

        .mail-suggest li {
            padding: 10px 20px;
            color: #eee;
            cursor: pointer;
            transition: 0.1s;
        }

        .mail-suggest li:hover {
            background: #FFD96620;
            color: #FFD966;
        }

        /* 模态框电影选择优化 */
        .modal-modern .modal-content {
            background: #14142b;
            border-radius: 32px;
            border: 1px solid rgba(255,215,0,0.3);
            color: white;
        }

        .modal-modern .modal-header {
            border-bottom: 1px solid #2a2a4a;
            background: transparent;
        }

        .movie-grid {
            display: flex;
            gap: 15px;
            flex-wrap: wrap;
            justify-content: center;
            margin: 20px 0;
        }

        .img-movie {
            width: 100px;
            height: 140px;
            object-fit: cover;
            border-radius: 16px;
            cursor: pointer;
            border: 2px solid transparent;
            transition: 0.1s;
        }

        .imgSelected {
            border-color: #FFD966;
            transform: scale(1.02);
            box-shadow: 0 0 12px gold;
        }

        /* 响应式 */
        @media (max-width: 900px) {
            .register-master { flex-direction: column; border-radius: 32px; }
            .character-theater { border-right: none; border-bottom: 1px solid rgba(255,215,0,0.2); padding: 30px; }
            .form-panel { padding: 32px; }
        }
    </style>
</head>
<body>
<div class="star-bg"></div>
<div class="register-master">
    <!-- 左侧角色区域 -->
    <div class="character-theater">
        <div class="greeting-text">
            <h2>✨ 灵感伙伴 ✨</h2>
            <p>它们会陪你完成注册，还会害羞哦~</p>
        </div>
        <div class="character-squad" id="characterSquad">
            <div class="char-card" data-color="gold" data-char="0">
                <div class="character">
                    <div class="char-face">
                        <div class="char-eyes">
                            <div class="eye left-eye"><div class="pupil"></div></div>
                            <div class="eye right-eye"><div class="pupil"></div></div>
                        </div>
                        <div class="char-mouth"></div>
                    </div>
                </div>
                <div class="char-name">星尘</div>
            </div>
            <div class="char-card" data-color="coral" data-char="1">
                <div class="character">
                    <div class="char-face">
                        <div class="char-eyes">
                            <div class="eye left-eye"><div class="pupil"></div></div>
                            <div class="eye right-eye"><div class="pupil"></div></div>
                        </div>
                        <div class="char-mouth"></div>
                    </div>
                </div>
                <div class="char-name">琉光</div>
            </div>
            <div class="char-card" data-color="lavender" data-char="2">
                <div class="character">
                    <div class="char-face">
                        <div class="char-eyes">
                            <div class="eye left-eye"><div class="pupil"></div></div>
                            <div class="eye right-eye"><div class="pupil"></div></div>
                        </div>
                        <div class="char-mouth"></div>
                    </div>
                </div>
                <div class="char-name">梦羽</div>
            </div>
            <div class="char-card" data-color="mint" data-char="3">
                <div class="character">
                    <div class="char-face">
                        <div class="char-eyes">
                            <div class="eye left-eye"><div class="pupil"></div></div>
                            <div class="eye right-eye"><div class="pupil"></div></div>
                        </div>
                        <div class="char-mouth"></div>
                    </div>
                </div>
                <div class="char-name">云波</div>
            </div>
        </div>
    </div>

    <!-- 右侧表单区域 -->
    <div class="form-panel">
        <div class="form-header">
            <div class="logo-badge">✦ 智影随行 ✦</div>
            <h1>注册新账号</h1>
            <p>开始你的智能电影旅程</p>
        </div>
        <form id="regForm_mod">
            <div class="input-group-custom">
                <span class="glyphicon glyphicon-user"></span>
                <input type="text" name="username" id="regName" placeholder="用户名 4-10位" autocomplete="off">
                <span class="error-message usernameerror"></span>
            </div>
            <div class="input-group-custom" style="position: relative;">
                <span class="glyphicon glyphicon-envelope"></span>
                <input type="email" name="email" id="email" placeholder="电子邮箱" autocomplete="off">
                <span class="error-message emailerror"></span>
                <ul class="mail-suggest" id="mailSuggest">
                    <li data-mail="@qq.com">@qq.com</li>
                    <li data-mail="@163.com">@163.com</li>
                    <li data-mail="@gmail.com">@gmail.com</li>
                    <li data-mail="@outlook.com">@outlook.com</li>
                </ul>
            </div>
            <div class="input-group-custom">
                <span class="glyphicon glyphicon-asterisk"></span>
                <input type="password" name="password" id="pwd" placeholder="密码 8-16位">
                <span class="error-message pwderror"></span>
            </div>
            <div class="input-group-custom">
                <span class="glyphicon glyphicon-asterisk"></span>
                <input type="password" id="pwdRepeat" placeholder="确认密码">
                <span class="error-message pwdRerror"></span>
            </div>
            <button class="btn-register btn-lg" type="button" onclick="doRegister()">✨ 注册新星 ✨</button>
            <div class="login-link">已有星际护照？ <a onclick="location.href='${basePath}page/login'">立即登录</a></div>
        </form>
    </div>
</div>

<script>
    // ------------------- 角色动画引擎 -------------------
    const characters = document.querySelectorAll('.char-card');
    const mouths = document.querySelectorAll('.char-mouth');
    const leftEyes = document.querySelectorAll('.left-eye .pupil');
    const rightEyes = document.querySelectorAll('.right-eye .pupil');

    let mouseX = window.innerWidth/2, mouseY = window.innerHeight/2;
    let isPasswordFocus = false;
    let activeInput = null;

    // 获取所有眼睛瞳孔的父容器位置
    function updateEyesPosition() {
        if (isPasswordFocus) {
            // 害羞偷看效果：所有瞳孔向左上偏移 (害羞躲避)
            leftEyes.forEach(pupil => { pupil.style.transform = `translate(calc(-50% - 5px), calc(-50% - 4px))`; });
            rightEyes.forEach(pupil => { pupil.style.transform = `translate(calc(-50% - 5px), calc(-50% - 4px))`; });
            return;
        }
        // 正常跟随鼠标
        const targetX = mouseX, targetY = mouseY;
        characters.forEach((char, idx) => {
            const eyeLeftDiv = char.querySelector('.left-eye');
            const eyeRightDiv = char.querySelector('.right-eye');
            if (!eyeLeftDiv) return;
            const rectL = eyeLeftDiv.getBoundingClientRect();
            const rectR = eyeRightDiv.getBoundingClientRect();
            const leftPupil = char.querySelector('.left-eye .pupil');
            const rightPupil = char.querySelector('.right-eye .pupil');
            if (leftPupil && rightPupil) {
                const dxL = targetX - (rectL.left + rectL.width/2);
                const dyL = targetY - (rectL.top + rectL.height/2);
                const dxR = targetX - (rectR.left + rectR.width/2);
                const dyR = targetY - (rectR.top + rectR.height/2);
                const maxOffset = 4;
                const angleL = Math.atan2(dyL, dxL);
                const angleR = Math.atan2(dyR, dxR);
                const offXL = Math.cos(angleL) * maxOffset;
                const offYL = Math.sin(angleL) * maxOffset;
                const offXR = Math.cos(angleR) * maxOffset;
                const offYR = Math.sin(angleR) * maxOffset;
                leftPupil.style.transform = `translate(calc(-50% + ${offXL}px), calc(-50% + ${offYL}px))`;
                rightPupil.style.transform = `translate(calc(-50% + ${offXR}px), calc(-50% + ${offYR}px))`;
            }
        });
    }

    document.addEventListener('mousemove', (e) => {
        mouseX = e.clientX;
        mouseY = e.clientY;
        if (!isPasswordFocus) updateEyesPosition();
    });

    // 随机眨眼 + 表情重置
    setInterval(() => {
        characters.forEach(char => {
            const eyes = char.querySelectorAll('.eye');
            eyes.forEach(eye => { eye.style.height = '3px'; });
            setTimeout(() => {
                eyes.forEach(eye => { eye.style.height = '14px'; });
            }, 150);
        });
    }, 2800);

    // 角色点头/微笑动画
    function animateNod(charIndex) {
        const targetChar = characters[charIndex];
        if (!targetChar) return;
        const charDiv = targetChar.querySelector('.character');
        const mouthDiv = targetChar.querySelector('.char-mouth');
        charDiv.style.transform = 'translateY(-6px)';
        if (mouthDiv) mouthDiv.classList.add('smile');
        setTimeout(() => {
            charDiv.style.transform = '';
            setTimeout(() => {
                if (mouthDiv) mouthDiv.classList.remove('smile');
            }, 300);
        }, 200);
    }

    function randomNod() {
        const rand = Math.floor(Math.random() * characters.length);
        animateNod(rand);
    }

    function shakeAllCharacters() {
        characters.forEach(char => {
            const el = char.querySelector('.character');
            el.style.animation = 'shake 0.4s ease-in-out';
            const mouthDiv = char.querySelector('.char-mouth');
            if (mouthDiv) mouthDiv.classList.add('sad');
            setTimeout(() => {
                el.style.animation = '';
                if (mouthDiv) mouthDiv.classList.remove('sad');
            }, 400);
        });
    }

    // 密码聚焦时害羞
    const pwdField = document.getElementById('pwd');
    pwdField.addEventListener('focus', () => {
        isPasswordFocus = true;
        updateEyesPosition();
        characters.forEach(char => {
            const mouthDiv = char.querySelector('.char-mouth');
            if (mouthDiv) mouthDiv.classList.add('smile');
        });
    });
    pwdField.addEventListener('blur', () => {
        isPasswordFocus = false;
        updateEyesPosition();
        characters.forEach(char => {
            const mouthDiv = char.querySelector('.char-mouth');
            if (mouthDiv) mouthDiv.classList.remove('smile');
        });
    });

    // 输入框互动 点头微笑
    const allInputs = document.querySelectorAll('#regForm_mod input');
    allInputs.forEach(inp => {
        inp.addEventListener('input', () => {
            if (inp.value.length > 0) randomNod();
        });
        inp.addEventListener('focus', () => {
            activeInput = inp;
        });
    });

    // 邮箱下拉补全 (保留原有逻辑优化)
    const emailInput = document.getElementById('email');
    const mailSuggest = document.getElementById('mailSuggest');
    emailInput.addEventListener('click', (e) => {
        mailSuggest.style.display = 'block';
        e.stopPropagation();
    });
    document.addEventListener('click', () => {
        mailSuggest.style.display = 'none';
    });
    document.querySelectorAll('#mailSuggest li').forEach(li => {
        li.addEventListener('click', (e) => {
            let val = emailInput.value.split('@')[0];
            emailInput.value = val + li.getAttribute('data-mail');
            mailSuggest.style.display = 'none';
            emailInput.focus();
            e.stopPropagation();
        });
    });

    // ------ 保留原有完整验证逻辑 ------
    $("#regName").focus(function () { $("#regName").removeClass("errorC"); $(".usernameerror").text(""); });
    $("#email").focus(function () { $("#email").removeClass("errorC"); $(".emailerror").text(""); });
    $("#pwd").focus(function () { $("#pwd").removeClass("errorC"); $(".pwderror").text(""); });
    $("#pwdRepeat").focus(function () { $("#pwdRepeat").removeClass("errorC"); $(".pwdRerror").text(""); });

    $("#regName").blur(function () {
        let val = $("#regName").val();
        if (val == "") { showError("usernameerror", "▲用户名不能为空"); $("#regName").addClass("errorC"); }
        else if (val.length > 10 || val.length < 4) { showError("usernameerror", "▲请输入4-10位长度用户名"); $("#regName").addClass("errorC"); }
        else { $(".usernameerror").text(""); $("#regName").removeClass("errorC"); }
        $.ajax({ url: "${basePath}customer/check/" + encodeURI(encodeURI(val)) + "/1?r="+Math.random(), success: function(data) {
                if (!data.data) { showError("usernameerror", "▲用户已被注册"); $("#regName").addClass("errorC"); shakeAllCharacters(); }
            }
        });
    });
    $("#pwd").blur(function () {
        let pwd = $("#pwd").val();
        let reg1 = /[\d]+/, reg2 = /[A-Za-z]+/, reg3 = /[_@#%&^+-]/;
        if (pwd == "") { showError("pwderror", "▲密码不能为空"); $("#pwd").addClass("errorC"); }
        else if (pwd.length > 16 || pwd.length < 8) { showError("pwderror", "▲密码长度8-16字符"); $("#pwd").addClass("errorC"); }
        else if (!(reg1.test(pwd) || reg2.test(pwd) || reg3.test(pwd))) { showError("pwderror", "▲需包含字母/数字/符号"); $("#pwd").addClass("errorC"); }
        else { $(".pwderror").text(""); $("#pwd").removeClass("errorC"); }
    });
    $("#pwdRepeat").blur(function () {
        if ($("#pwd").val() != $("#pwdRepeat").val() || $("#pwdRepeat").val()=="") { showError("pwdRerror", "▲密码不一致"); $("#pwdRepeat").addClass("errorC"); }
        else { $(".pwdRerror").text(""); $("#pwdRepeat").removeClass("errorC"); }
    });
    $("#email").blur(function () {
        let reg = /^\w+[@]\w+((.com)|(.net)|(.cn)|(.org)|(.gmail))$/;
        let email = $("#email").val();
        if (email == "") { showError("emailerror", "▲邮箱不能为空"); $("#email").addClass("errorC"); }
        else if (!reg.test(email)) { showError("emailerror", "▲邮箱格式错误"); $("#email").addClass("errorC"); }
        else { $(".emailerror").text(""); $("#email").removeClass("errorC"); }
        $.ajax({ url: "${basePath}customer/check/" + escape(email) + "/3?r="+Math.random(), success: function(data) {
                if (!data.data) { showError("emailerror", "▲邮箱已被注册"); $("#email").addClass("errorC"); shakeAllCharacters(); }
            }
        });
    });
    function showError(cls, msg) { $("."+cls).html("<span style='color:#FFA69E'>"+msg+"</span>"); shakeAllCharacters(); }

    // 原有注册逻辑对象 REGISTER 完整保留并增强
    let REGISTER = {
        param: {surl: ""},
        inputcheck: function () {
            let flag = true;
            if ($("#regName").val() == "" || $("#regName").val().length>10 || $("#regName").val().length<4) flag=false;
            if ($("#email").val() == "" || !/^\w+[@]\w+((.com)|(.net)|(.cn)|(.org)|(.gmail))$/.test($("#email").val())) flag=false;
            if ($("#pwd").val() == "" || $("#pwd").val().length>16 || $("#pwd").val().length<8) flag=false;
            if ($("#pwd").val() != $("#pwdRepeat").val()) flag=false;
            if (!flag) shakeAllCharacters();
            return flag;
        },
        beforeSubmit: function () {
            let username = encodeURI(encodeURI($("#regName").val()));
            $.ajax({ url: "${basePath}customer/checkboth/" + username + "/" + escape($("#email").val()) + "/4?=" + Math.random(), success: function(data) {
                    if (data.data) REGISTER.doSubmit(); else { alert("用户名或邮箱已被注册"); shakeAllCharacters(); }
                }
            });
        },
        doSubmit: function () {
            $.post("${basePath}customer/register", $("#regForm_mod").serialize(), function (data) {
                if (data.status == 200) { alert('注册成功！请选择喜欢的电影～'); $('#myModal').modal('show'); }
                else { alert("注册失败，稍后重试"); shakeAllCharacters(); }
            });
        },
        reg: function () { if (this.inputcheck()) this.beforeSubmit(); }
    };
    function doRegister() { REGISTER.reg(); }

    // 电影选择模态框逻辑

    function updateEyePositions() {
        const pupils = document.querySelectorAll('.pupil');
        const passwordInput = document.getElementById('password');
        const passwordLength = passwordInput.value.length;

        pupils.forEach(function (pupil) {
            const eyeBall = pupil.parentElement;
            const rect = eyeBall.getBoundingClientRect();
            const eyeCenterX = rect.left + rect.width / 2;
            const eyeCenterY = rect.top + rect.height / 2;

            let targetX = 0, targetY = 0;

            if (passwordLength > 0 && showPassword) {
                const eyeId = eyeBall.id;
                if (eyeId.includes('purple')) {
                    targetX = -4; targetY = -4;
                } else if (eyeId.includes('black') || eyeId.includes('orange') || eyeId.includes('yellow')) {
                    targetX = -5; targetY = -4;
                }
            } else {
                const deltaX = mouseX - eyeCenterX;
                const deltaY = mouseY - eyeCenterY;
                const distance = Math.min(Math.sqrt(deltaX * deltaX + deltaY * deltaY), 10);
                const angle = Math.atan2(deltaY, deltaX);
                targetX = Math.cos(angle) * distance;
                targetY = Math.sin(angle) * distance;
            }
            pupil.style.transform = 'translate(' + targetX + 'px, ' + targetY + 'px)';
        });
    }

    // 输入状态监听
    document.getElementById('password').addEventListener('focus', function () {
        isTyping = true;
    });
    document.getElementById('password').addEventListener('blur', function () {
        isTyping = false;
    });

    // 自动眨眼动画
    setInterval(function () {
        const allEyes = document.querySelectorAll('.eye-ball');
        if (allEyes.length) {
            const randomEye = allEyes[Math.floor(Math.random() * allEyes.length)];
            randomEye.classList.add('blinking');
            setTimeout(() => randomEye.classList.remove('blinking'), 150);
        }
    }, 4000 + Math.random() * 3000);
    // 添加摇头关键帧 (动态)
    const styleShake = document.createElement('style');
    styleShake.innerHTML = `@keyframes shake { 0%,100%{transform:translateX(0)} 25%{transform:translateX(-4px)} 75%{transform:translateX(4px)} }`;
    document.head.appendChild(styleShake);
    // 启动眼睛追踪帧动画
    function animateFrame() { if (!isPasswordFocus) updateEyesPosition(); requestAnimationFrame(animateFrame); }
    animateFrame();
</script>
</body>
</html>