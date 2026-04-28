<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="basePath" value="${pageContext.request.contextPath}/"/>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>智影随行 · 登录</title>
    <link rel="icon" href="${basePath}assets/img/title.jpg" type="image/jpeg">
    <link href="${basePath}assets/css/bootstrap.css" rel="stylesheet">
    <link href="${basePath}assets/css/modern-core.css" rel="stylesheet">
    <script src="${basePath}assets/js/jquery.js"></script>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }

        :root {
            --gold-primary: #ffd700;
            --gold-soft: #ffed4a;
            --bg-deep: #0a0a12;
            --panel-dark: #1a1a3a;
            --panel-mid: #252550;
            --glass-bg: rgba(255, 255, 255, 0.04);
            --glass-border: rgba(255, 255, 255, 0.12);
        }

        body {
            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, "Helvetica Neue", Arial, sans-serif;
            background: radial-gradient(ellipse at top, #0f0f2a 0%, var(--bg-deep) 100%);
            min-height: 100vh;
            overflow-x: hidden;
        }

        /* 优化：更有层次的星空背景 */
        body::before {
            content: '';
            position: fixed;
            top: 0; left: 0; width: 100%; height: 100%;
            background-image:
                    radial-gradient(1px 1px at 20px 30px, rgba(255,255,255,0.9), transparent),
                    radial-gradient(2px 2px at 60px 70px, rgba(255,255,255,0.6), transparent),
                    radial-gradient(1px 1px at 50px 50px, rgba(255,255,255,0.8), transparent),
                    radial-gradient(1px 1px at 130px 80px, rgba(255,255,255,0.5), transparent),
                    radial-gradient(2px 2px at 90px 10px, rgba(255,215,0,0.5), transparent);
            background-size: 220px 220px;
            animation: twinkle 8s ease-in-out infinite alternate;
            opacity: 0.7;
            z-index: -1;
            pointer-events: none;
        }

        @keyframes twinkle {
            0% { opacity: 0.3; transform: scale(1); }
            50% { opacity: 0.8; }
            100% { opacity: 0.6; transform: scale(1.1); }
        }

        .login-container {
            min-height: 100vh;
            display: grid;
            grid-template-columns: 520px 1fr;
            position: relative;
        }

        /* 优化：左侧面板质感与光晕 */
        .login-left {
            background: linear-gradient(145deg, var(--panel-dark) 0%, var(--panel-mid) 50%, var(--panel-dark) 100%);
            padding: 56px 48px;
            display: flex;
            flex-direction: column;
            position: relative;
            overflow: hidden;
            box-shadow: 20px 0 60px rgba(0,0,0,0.5);
        }

        .login-left::before {
            content: '';
            position: absolute;
            top: -50%;
            left: -50%;
            width: 200%;
            height: 200%;
            background: radial-gradient(circle, rgba(255,215,0,0.06) 0%, transparent 60%);
            animation: glow 10s ease-in-out infinite;
            pointer-events: none;
        }

        @keyframes glow {
            0%, 100% { transform: translate(0, 0); }
            50% { transform: translate(15%, 10%); }
        }

        .login-logo {
            display: flex;
            align-items: center;
            gap: 14px;
            font-size: 22px;
            font-weight: 700;
            color: #ffffff;
            margin-bottom: 56px;
            position: relative;
            z-index: 1;
        }

        .logo-icon {
            width: 44px;
            height: 44px;
            background: linear-gradient(135deg, rgba(255,215,0,0.25), rgba(255,215,0,0.05));
            border-radius: 14px;
            display: flex;
            align-items: center;
            justify-content: center;
            color: var(--gold-primary);
            font-size: 26px;
            box-shadow: 0 0 24px rgba(255,215,0,0.25);
        }

        .login-header h1 {
            font-size: 34px;
            font-weight: 700;
            color: #ffffff;
            margin-bottom: 10px;
            letter-spacing: -0.5px;
            position: relative;
            z-index: 1;
        }

        .login-header p {
            color: rgba(255,255,255,0.65);
            font-size: 15px;
            margin-bottom: 40px;
            position: relative;
            z-index: 1;
        }

        .form-group {
            margin-bottom: 28px;
            position: relative;
            z-index: 1;
        }

        .form-label {
            display: block;
            color: rgba(255,255,255,0.85);
            font-size: 14px;
            font-weight: 600;
            margin-bottom: 10px;
            letter-spacing: 0.3px;
        }

        /* 优化：输入框的精致质感 */
        .form-input {
            width: 100%;
            padding: 16px 20px;
            background: var(--glass-bg);
            border: 1px solid var(--glass-border);
            border-radius: 14px;
            color: #ffffff;
            font-size: 15px;
            transition: all 0.4s cubic-bezier(0.175, 0.885, 0.32, 1.275);
            box-shadow: inset 0 2px 8px rgba(0,0,0,0.25);
            backdrop-filter: blur(10px);
        }

        .form-input:focus {
            outline: none;
            border-color: var(--gold-primary);
            background: rgba(255,215,0,0.06);
            box-shadow: 0 0 0 5px rgba(255,215,0,0.12), inset 0 2px 8px rgba(0,0,0,0.25);
            transform: translateY(-3px);
        }

        .form-input::placeholder {
            color: rgba(255,255,255,0.35);
        }

        .password-wrapper {
            position: relative;
        }

        .password-toggle {
            position: absolute;
            right: 16px;
            top: 50%;
            transform: translateY(-50%);
            background: none;
            border: none;
            color: rgba(255,255,255,0.55);
            cursor: pointer;
            padding: 6px;
            font-size: 18px;
            transition: all 0.3s;
        }

        .password-toggle:hover {
            color: rgba(255,255,255,0.9);
            transform: translateY(-50%) scale(1.1);
        }

        .form-options {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 32px;
            position: relative;
            z-index: 1;
        }

        .checkbox-wrapper {
            display: flex;
            align-items: center;
            gap: 10px;
        }

        .checkbox-wrapper input[type="checkbox"] {
            width: 18px;
            height: 18px;
            cursor: pointer;
            accent-color: var(--gold-primary);
        }

        .checkbox-wrapper label {
            color: rgba(255,255,255,0.75);
            font-size: 14px;
            cursor: pointer;
            font-weight: 500;
        }

        /* 优化：按钮的流光与层次感 */
        .btn-login {
            width: 100%;
            padding: 17px;
            background: linear-gradient(135deg, var(--gold-primary) 0%, #ffb347 100%);
            color: var(--panel-dark);
            border: none;
            border-radius: 14px;
            font-size: 17px;
            font-weight: 700;
            cursor: pointer;
            transition: all 0.3s ease;
            box-shadow: 0 10px 24px rgba(255,215,0,0.35), inset 0 2px 6px rgba(255,255,255,0.25);
            position: relative;
            overflow: hidden;
            z-index: 1;
        }

        .btn-login::before {
            content: '';
            position: absolute;
            top: 0; left: -100%;
            width: 100%; height: 100%;
            background: linear-gradient(90deg, transparent, rgba(255,255,255,0.4), transparent);
            transition: left 0.6s ease;
        }

        .btn-login:hover::before {
            left: 100%;
        }

        .btn-login:hover {
            transform: translateY(-4px);
            box-shadow: 0 16px 36px rgba(255,215,0,0.45), inset 0 2px 6px rgba(255,255,255,0.25);
            filter: brightness(1.05);
        }

        .btn-login:active {
            transform: translateY(-1px);
        }

        .btn-login:disabled {
            opacity: 0.5;
            cursor: not-allowed;
            transform: none;
            box-shadow: none;
        }

        .signup-link {
            text-align: center;
            color: rgba(255,255,255,0.65);
            font-size: 15px;
            margin-top: 32px;
            position: relative;
            z-index: 1;
        }

        .signup-link button {
            background: none;
            border: none;
            color: var(--gold-primary);
            font-weight: 700;
            cursor: pointer;
            font-size: 15px;
            transition: all 0.3s;
            padding: 0;
        }

        .signup-link button:hover {
            text-decoration: underline;
            color: var(--gold-soft);
        }

        .login-right {
            position: relative;
            overflow: hidden;
        }

        .monster-scene {
            position: absolute;
            bottom: 0;
            left: 50%;
            transform: translateX(-50%);
            width: 480px;
            height: 480px;
        }

        /* 优化：怪物身体的浮动与渐变 */
        .monster-body {
            position: absolute;
            bottom: 0;
            transition: all 0.7s ease-in-out;
            animation: float 7s ease-in-out infinite;
        }

        .monster-purple {
            left: 120px;
            width: 170px;
            height: 420px;
            background: linear-gradient(180deg, #6C3FF5 0%, #522bc7 100%);
            border-radius: 12px 12px 0 0;
            z-index: 1;
            animation-delay: 0s;
        }

        .monster-black {
            left: 250px;
            width: 130px;
            height: 330px;
            background: linear-gradient(180deg, #2D2D2D 0%, #161616 100%);
            border-radius: 10px 10px 0 0;
            z-index: 2;
            animation-delay: 0.6s;
        }

        .monster-orange {
            left: 0px;
            width: 250px;
            height: 210px;
            background: linear-gradient(180deg, #FF9B6B 0%, #e07a50 100%);
            border-radius: 125px 125px 0 0;
            z-index: 3;
            animation-delay: 1.2s;
        }

        .monster-yellow {
            left: 320px;
            width: 150px;
            height: 240px;
            background: linear-gradient(180deg, #E8D754 0%, #cfbe40 100%);
            border-radius: 75px 75px 0 0;
            z-index: 4;
            animation-delay: 1.8s;
        }

        @keyframes float {
            0%, 100% { transform: translateY(0); }
            50% { transform: translateY(-15px); }
        }

        .monster-eyes {
            position: absolute;
            display: flex;
            gap: 22px;
            transition: all 0.7s ease-in-out;
        }

        /* 优化：眼睛增加高光，更有神 */
        .eye-ball {
            width: 52px;
            height: 52px;
            background-color: white;
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            overflow: hidden;
            transition: all 0.15s;
            position: relative;
            box-shadow: 0 4px 10px rgba(0,0,0,0.2);
        }

        .eye-ball::before {
            content: '';
            position: absolute;
            top: 10px;
            left: 14px;
            width: 14px;
            height: 14px;
            background: rgba(255,255,255,0.8);
            border-radius: 50%;
            z-index: 1;
        }

        .eye-ball.blinking {
            height: 3px;
        }

        .pupil {
            width: 18px;
            height: 18px;
            background-color: #2D2D2D;
            border-radius: 50%;
            transition: transform 0.1s ease-out;
            position: relative;
            z-index: 0;
        }

        /* 眼睛位置微调 */
        #purpleEyes { top: 60px; left: 35px; }
        #blackEyes { top: 50px; left: 23px; }
        #orangeEyes { top: 55px; left: 55px; }
        #yellowEyes { top: 55px; left: 30px; }

        .bg-effects {
            position: absolute;
            inset: 0;
            pointer-events: none;
        }

        .bg-grid {
            position: absolute;
            inset: 0;
            background-image:
                    linear-gradient(rgba(255,255,255,0.03) 1px, transparent 1px),
                    linear-gradient(90deg, rgba(255,255,255,0.03) 1px, transparent 1px);
            background-size: 30px 30px;
        }

        .bg-blur {
            position: absolute;
            border-radius: 50%;
            filter: blur(120px);
        }

        .blur-1 {
            top: 20%;
            right: 20%;
            width: 300px;
            height: 300px;
            background: rgba(108, 63, 245, 0.15);
        }

        .blur-2 {
            bottom: 20%;
            left: 20%;
            width: 400px;
            height: 400px;
            background: rgba(255,155,107,0.1);
        }

        /* 优化：错误提示更友好 */
        .error-message {
            background: rgba(255,107,107,0.08);
            border: 1px solid rgba(255,107,107,0.25);
            color: #ff8787;
            padding: 16px 18px;
            border-radius: 14px;
            margin-bottom: 24px;
            font-size: 14px;
            display: flex;
            align-items: center;
            gap: 12px;
            backdrop-filter: blur(10px);
            position: relative;
            z-index: 1;
        }

        .error-message::before {
            content: '⚠️';
            font-size: 18px;
        }

        @media (max-width: 1024px) {
            .login-container {
                grid-template-columns: 1fr;
            }

            .login-right {
                display: none;
            }

            .login-left {
                padding: 40px 32px;
                box-shadow: none;
            }
        }
    </style>
</head>
<body>
<div class="login-container">
    <div class="login-left">
        <div class="login-logo">
            <div class="logo-icon">★</div>
            <span>智影随行</span>
        </div>

        <div class="login-header">
            <h1>欢迎回来！</h1>
            <p>请输入您的账号信息</p>
        </div>

        <div id="error-message" class="error-message" style="display: none;"></div>

        <form id="loginForm">
            <div class="form-group">
                <label class="form-label">邮箱 / 用户名</label>
                <input type="text" id="username" name="username" class="form-input" placeholder="请输入邮箱或用户名" required>
            </div>

            <div class="form-group">
                <label class="form-label">密码</label>
                <div class="password-wrapper">
                    <input type="password" id="password" name="password" class="form-input" placeholder="请输入密码" required>
                    <button type="button" class="password-toggle" onclick="togglePassword()">
                        <span id="eye-icon">👁</span>
                    </button>
                </div>
            </div>

            <div class="form-options">
                <div class="checkbox-wrapper">
                    <input type="checkbox" id="remember">
                    <label for="remember">记住我</label>
                </div>
            </div>

            <button type="button" id="login" class="btn btn-login" onclick="LOGIN.login()">登录</button>
            <div class="signup-link">
                还没有账号？  <button type="button" id="register" class="btn btn-register">注册</button>
            </div>
        </form>

    </div>

    <div class="login-right">
        <div class="monster-scene" id="monsterScene">
            <div class="monster-body monster-purple" id="monsterPurple">
                <div class="monster-eyes" id="purpleEyes">
                    <div class="eye-ball" id="purpleEye1">
                        <div class="pupil"></div>
                    </div>
                    <div class="eye-ball" id="purpleEye2">
                        <div class="pupil"></div>
                    </div>
                </div>
            </div>

            <div class="monster-body monster-black" id="monsterBlack">
                <div class="monster-eyes" id="blackEyes">
                    <div class="eye-ball" id="blackEye1">
                        <div class="pupil"></div>
                    </div>
                    <div class="eye-ball" id="blackEye2">
                        <div class="pupil"></div>
                    </div>
                </div>
            </div>

            <div class="monster-body monster-orange" id="monsterOrange">
                <div class="monster-eyes" id="orangeEyes">
                    <div class="eye-ball" id="orangeEye1">
                        <div class="pupil"></div>
                    </div>
                    <div class="eye-ball" id="orangeEye2">
                        <div class="pupil"></div>
                    </div>
                </div>
            </div>

            <div class="monster-body monster-yellow" id="monsterYellow">
                <div class="monster-eyes" id="yellowEyes">
                    <div class="eye-ball" id="yellowEye1">
                        <div class="pupil"></div>
                    </div>
                    <div class="eye-ball" id="yellowEye2">
                        <div class="pupil"></div>
                    </div>
                </div>
            </div>
        </div>

        <div class="bg-effects">
            <div class="bg-grid"></div>
            <div class="bg-blur blur-1"></div>
            <div class="bg-blur blur-2"></div>
        </div>
    </div>
</div>

<script type="text/javascript">
    // 全局动效变量
    let mouseX = 0, mouseY = 0;
    let isTyping = false;
    let showPassword = false;
    let rafId;

    // ======================
    // 登录核心（完全保留原样）
    // ======================
    var LOGIN = {
        // 表单验证
        checkInput: function () {
            const username = $("#username").val().trim();
            const password = $("#password").val().trim();
            const errorMessage = document.getElementById('error-message');

            if (!username) {
                errorMessage.textContent = "请输入登录名！";
                errorMessage.style.display = 'flex';
                return false;
            }
            if (!password) {
                errorMessage.textContent = "请输入密码！";
                errorMessage.style.display = 'flex';
                return false;
            }
            errorMessage.style.display = 'none';
            return true;
        },

        // 执行登录请求
        doLogin: function () {
            console.log('🔐 开始登录...');
            $.post("${basePath}customer/login", $("#loginForm").serialize(), function (data) {
                console.log('📥 登录响应:', data);
                if (data.status == 200) {
                    console.log('✅ 登录成功，准备跳转到首页');
                    alert("登录成功！");
                    // 延迟一下再跳转，让用户看到提示
                    setTimeout(function() {
                        window.location.href = "${basePath}";
                    }, 500);
                } else {
                    console.error('❌ 登录失败:', data.msg);
                    document.getElementById('error-message').textContent = data.msg || "登录失败，请检查账号密码";
                    document.getElementById('error-message').style.display = 'flex';
                }
            }).fail(function(xhr, status, error) {
                console.error('❌ 登录请求失败:', { status: status, error: error });
                document.getElementById('error-message').textContent = "网络错误，请稍后重试";
                document.getElementById('error-message').style.display = 'flex';
            });
        },

        // 登录入口
        login: function () {
            if (this.checkInput()) {
                this.doLogin();
            }
        }
    };

    // ======================
    // 注册跳转（完全保留原样）
    // ======================
    $('#register').click(function () {
        location.href = "${basePath}page/register";
    });

    // ======================
    // 眼睛跟随鼠标动效（仅优化性能，逻辑不变）
    // ======================
    document.addEventListener('mousemove', function (e) {
        mouseX = e.clientX;
        mouseY = e.clientY;
        if (!rafId) {
            rafId = requestAnimationFrame(() => {
                updateEyePositions();
                rafId = null;
            });
        }
    });

    // 切换密码显示/隐藏（完全保留原样）
    function togglePassword() {
        const passwordInput = document.getElementById('password');
        const eyeIcon = document.getElementById('eye-icon');
        showPassword = !showPassword;
        passwordInput.type = showPassword ? 'text' : 'password';
        eyeIcon.textContent = showPassword ? '🙈' : '👁';
        updateEyePositions();
    }

    // 眼睛跟随逻辑（完全保留原样）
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

    // 输入状态监听（完全保留原样）
    document.getElementById('password').addEventListener('focus', function () {
        isTyping = true;
    });
    document.getElementById('password').addEventListener('blur', function () {
        isTyping = false;
    });

    // 自动眨眼动画（完全保留原样）
    setInterval(function () {
        const allEyes = document.querySelectorAll('.eye-ball');
        if (allEyes.length) {
            const randomEye = allEyes[Math.floor(Math.random() * allEyes.length)];
            randomEye.classList.add('blinking');
            setTimeout(() => randomEye.classList.remove('blinking'), 150);
        }
    }, 4000 + Math.random() * 3000);
</script>
</body>
</html>