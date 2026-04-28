/* ================================================
   表单验证与注册工具库
   ================================================
   功能：
   - 手机号、邮箱、URL 格式验证
   - 密码强度检测
   - 验证码倒计时
   - 个人/企业注册表单配置
   
   @author whk
   ================================================ */

// ========== 全局变量 ==========
var timeout = 120;    // 验证码倒计时（秒）

/**
 * 验证码倒计时函数
 * @param {string} id - 按钮元素 ID
 */
var ctDown = function (id) {
	--timeout;
	if(timeout > 0) {
		$("#"+id).attr("value",timeout+"秒后重新获取")
			.removeClass("gvCode").addClass("gvCodeNo")
			.attr("disabled", true);
		setTimeout("ctDown('"+id+"');", 1000);
	} else{
		$("#"+id).attr("value","点击获取验证码")
			.attr("disabled", false)
			.removeClass("gvCodeNo").addClass("gvCode")
			.next().html('');
		timeout = 120;
	}
}

var timeoutajax = 120;

/**
 * AJAX 验证码倒计时函数
 * @param {string} id - 按钮元素 ID
 */
var ctAjaxDown = function (id) {
	--timeoutajax;
	if(timeoutajax > 0) {
		$("#"+id).attr("value",timeoutajax+"秒后重新获取")
			.removeClass("reg_gvCode").addClass("reg_gvCodeNo")
			.attr("disabled", true);
		setTimeout("ctAjaxDown('"+id+"');", 1000);
	} else{
		$("#"+id).attr("value","点击获取验证码")
			.attr("disabled", false)
			.removeClass("reg_gvCodeNo").addClass("reg_gvCode")
			.next().html('');
		timeoutajax = 120;
	}
}

// ========== 表单验证函数 ==========

/**
 * 验证固定电话号码格式
 * @param {string} tel - 电话号码
 * @returns {number|boolean} 1=有效，false=无效
 */
var tel_preg = function(tel){
	var preg = /^0[1-9][0-9]{1,2}-[0-9]{7,8}$/;    // 区号-号码格式
	var string = $.trim(tel);
	if(preg.test(string)){
		return 1;
	}
	return false;
}

/**
 * 验证手机号码格式
 * @param {string} mobile - 手机号
 * @returns {number|boolean} 1=有效，false=无效
 */
var mobile_preg = function(mobile){
	var mob_preg = /^1[3|4|5|7|8][0-9]{9}$/;    // 11位手机号
	var string = $.trim(mobile);
	if(mob_preg.test(string)){
		return 1;
	}
	return false;
}

/**
 * 验证电子邮箱格式
 * @param {string} mail - 邮箱地址
 * @returns {number|boolean} 1=有效，false=无效
 */
var mail_preg = function(mail){
	if(mail.length > 80){
		return false;
	}
	
	var ma_preg = /^\w+([-+.']\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$/;
	var string = $.trim(mail);
	if(ma_preg.test(string)){
		return 1;
	}
	return false;
}

/**
 * 去除字符串中所有空格
 * @param {string} str - 输入字符串
 * @returns {string} 去除空格后的字符串
 */
function clsTrim(str){
	return str.replace(/\s/g,"");
}

/**
 * 验证 URL 地址格式
 * @param {string} url - URL 地址
 * @returns {number|boolean} 1=有效，false=无效
 */
var url_preg = function(url){
	if(url.length > 70){
		return false;
	}
	var u_preg = /^[a-zA-z]+:\/\/[^\s]*$/;
	var string = $.trim(url); 
	if(u_preg.test(string)){
		return 1;
	}
	return false;
}

/**
 * 计算字符串长度（中文算2个字符，英文算1个）
 * @param {string} str - 输入字符串
 * @returns {number} 实际长度
 */
var GetLen = function(str) {
    var realLength = 0, len = str.length, charCode = -1;
    for (var i = 0; i < len; i++) {
        charCode = str.charCodeAt(i);
        if (charCode >= 0 && charCode <= 128) realLength += 1;
        else realLength += 2;
    }
    return realLength;
};

/**
 * 根据密码长度计算得分
 * @param {string} pwd - 密码字符串
 * @returns {number} 长度得分（0/10/25）
 */
var lenpoints = function(pwd) {
	if (pwd.length < 6 || pwd.length > 20) {
		return 0;
	};
	if (pwd.length >= 6 && pwd.length <= 7) {
		return 10;
	};
	if (pwd.length >= 8) {
		return 25;
	};
	return 0;
};

/**
 * 计算密码强度总分
 * @param {string} pwd - 密码字符串
 * @returns {number} 总分（-1=包含非法字符，0=太短，其他=分数）
 */
var pwdTotal = function(pwd) {
	if (!pwd || pwd == 'undefined') {
		return - 1;
	};
	if(lenpoints(pwd) == 0){
		return 0;
	}
	var digit01 = /^[0-9]+$/;          // 纯数字
	var digit10 = /[0-9]+/;            // 包含数字
	var digit02 = /^[a-z]+$/;          // 纯小写
	var digit20 = /[a-z]+/;            // 包含小写
	var digit03 = /^[A-Z]+$/;          // 纯大写
	var digit30 = /[A-Z]+/;            // 包含大写
	var digitStr = /[a-zA-Z]/;         // 包含字母
	var digitOther = /[_]+/;           // 包含下划线
	var safeStr = /^[0-9a-zA-z_]+$/;   // 合法字符（字母数字下划线）
	var totalPoints = 0;
	
	if(!safeStr.test(pwd)){
		return -1;    // 包含非法字符
	}

	// 同时包含大小写字母 +20分
	if (digit20.test(pwd) && digit30.test(pwd)) {
		totalPoints += 20;
	};
	
	var pwd_num = 0;      // 数字个数
	var t_num = 0;        // 下划线个数
	var pwd_mi = 0;       // 小写字母个数
	var pwd_max = 0;      // 大写字母个数
	
	for (var i = 0; i <= pwd.length; i++) {
		if (digit01.test(pwd.substr(i, 1))) {
			pwd_num++;
		}
		if (digitOther.test(pwd.substr(i, 1))) {
			t_num++;
		}
		if (digit02.test(pwd.substr(i, 1))) {
			pwd_mi ++;
		}
		if (digit03.test(pwd.substr(i, 1))) {
			pwd_max ++;
		}
	};
	
	// 只包含小写或只包含大写 +10分
	if(pwd_mi && !pwd_max){
		totalPoints += 10;
	}
	if(!pwd_mi && pwd_max){
		totalPoints += 10;
	}
	
	// 数字得分
	if (pwd_num >= 1 && pwd_num < 3) {
		totalPoints += 10;
	};
	if (pwd_num >= 3) {
		totalPoints += 20;
	};
	
	// 下划线得分
	if (t_num == 1) {
		totalPoints += 10;
	};
	if (t_num > 1) {
		totalPoints += 25;
	};
	
	// 组合复杂度加分
	if (digit20.test(pwd) && digit30.test(pwd) && digit10.test(pwd) && digitOther.test(pwd)) {
		totalPoints += lenpoints(pwd);
		return totalPoints += 20;
	}
	if (digitStr.test(pwd) && digit10.test(pwd) && digitOther.test(pwd)) {
		totalPoints += lenpoints(pwd);
		return totalPoints += 3;
	};
	if (digitStr.test(pwd) && digit10.test(pwd)) {
		totalPoints += lenpoints(pwd);
		return totalPoints += 2;
	};
	
	if(totalPoints == 0){
		return -1;
	}
	totalPoints += lenpoints(pwd);
	return totalPoints;
}

/* ==================== 个人注册表单字段配置 ==================== */
var MailMId 		= "userMam";              // 用户名/手机号字段ID
var MailMErrId		= "userMamErr";           // 用户名字段错误提示ID
var PwdId 			= "password";             // 密码字段ID
var PwdErrId		= "passwordErr";          // 密码错误提示ID
var pwdStrong		= "pwdStrong";            // 密码强度显示ID
var PwdId2			= "password2";            // 确认密码字段ID
var PwdErrId2		= "password2Err";         // 确认密码错误提示ID
var pageCodeId 		= "auth_code";            // 验证码字段ID
var pageCodeErrId	= "auth_codeErr";         // 验证码错误提示ID
var codeimgid		= "code_img1";            // 验证码图片ID
var MobileCodeId	= "sms_code";             // 短信验证码字段ID
var MobileCodeErrId	= "sms_codeErr";          // 短信验证码错误提示ID
var sfCodeId 		= "dm_number";            // 邀请码字段ID
var sfCodeErrId 	= "dm_numberErr";         // 邀请码错误提示ID
var AgreementId 	= "AgreeId";              // 协议复选框ID
var AgreementErrId	= "AgreeIdErr";           // 协议错误提示ID

// 默认提示信息数组
var defaultArr = [], OkArr = [], memArr = [], pwdArr = [], pwd2Arr = [], mcodeArr = [], codeArr = [], dmArr = [], agreeArr = [];

OkArr[0] = '通过信息验证！';
memArr[0]	= '请输入您的手机号码';
memArr[1]	= '请输入正确的手机号码';
memArr[2]	= '请输入正确的邮箱地址';
pwdArr[0]	= '请输入登录密码';
pwdArr[1]	= '密码只能为6-20位字母数字下划线组合';
pwdArr[2]	= '密码太简单，建议使用数字、字母、下划线组合';
pwdArr[3]	= '密码只能为6-20位字母数字下划线组合';
pwd2Arr[0]	= '请再次输入密码';
pwd2Arr[1]	= '两次输入不一致，请重新输入';
mcodeArr[0]	= '请输入短信验证码';
mcodeArr[1]	= '短信验证码不正确';
codeArr[0]	= '请输入验证码';
codeArr[1]	= '网站验证码不正确';
dmArr[0]	= '邀请码错误';
agreeArr[0]	= '请阅读并同意注册协议';
defaultArr[1]	= '请输入您的手机号码';
defaultArr[2]	= '6-20位字符,可使用字母、数字、下划线。不建议使用纯数字或字母组合。';
defaultArr[3]	= '请再次输入密码';
defaultArr[4]	= '请输入短信验证码';
defaultArr[5]	= '请输入验证码';
defaultArr[6]	= '请输入您的优选单邀请码';
defaultArr[7]	= '';
defaultArr[8]	= '请输入您的用户名。可使用字母、数字、下划线。';
defaultArr[9]	= '此手机号已经被注册！';
defaultArr[10]	= '此手用户名已经被注册！请重新输入。';

/* ==================== 企业注册表单字段配置 ==================== */
var cpyUserNameId 	= "cpyusername";
var cpyUserNameErrId= "cpyusernameErr";
var cpyPwdId 		= "cpypwd";
var cpyPwdIdErrId 	= "cpypwdErr";
var cpyPwd2Id 		= "cpypwd2";
var cpyPwd2ErrId	= "cpypwd2Err";
var cpyCodeId 		= "cpyauth_code";
var cpyCodeErrId	= "cpyauth_codeErr";
var cpyCodeImgId	= "cpycode_img";
var cpyRealNameId	= "cpyrealname";
var cpyRealNameErrId= "cpyrealnameErr";
var cpyTelphoneId 	= "cpytelphone";
var cpyTelphoneErrId= "cpytelphoneErr";
var cpyMobileId 	= "cpymobile";
var cpyMobileErrId 	= "cpymobileErr";
var cpyEmailId 		= "cpyemail";
var cpyEmailErrId 	= "cpyemailErr";
var cpySectionId 	= "cpysection";
var cpySectionErrId = "cpysectionErr"; 
var cpyNameId 		= "cpyname";
var cpyNameErrId 	= "cpynameErr";
var cpyProvinceId 	= "cpyprovince";
var cpyCitiesId 	= "cpycities";
var cpyAddressId 	= "cpyaddress";
var cpyAddressErrId = "cpyaddressErr";
var cpyBuyuseId 	= "cpybuyuse";
var cpyBuyuseErrId 	= "cpybuyuseErr";
var cpyWebsiteId 	= "cpywebsite";
var cpyWebsiteErrId = "cpywebsiteErr";
var cpyScaleId		= "cpyscale";
var cpyScaleErrId	= "cpyscaleErr";
var cpyTradeId 		= "cpytrade";
var cpyTradeErrId 	= "cpytradeErr";
var cpyNatureId 	= "cpynature";
var cpyNatureErrId 	= "cpynatureErr";
var cpyAgreeId 		= "cpyagree";
var cpyAgreeErrId 	= "cpyagreeErr"; 

// 企业注册提示信息数组
var comArr = [], cpyDefaultArr = [], cpyUserNameArr = [], cpyPwdArr = [], cpyPwd2Arr = [], cpyCodeArr = [], cpyRealNameArr = [], cpyTelArr = [], cpyMobArr = [], cpyMaArr = [], cpyNameArr = [], cpyAddressArr = [], cpyBuyuseArr = [], cpyWebsiteArr = [], cpyAgreeArr = [];

cpyUserNameArr[0]	= '请输入用户名';
cpyUserNameArr[1]	= '用户名不能以SF开头';
cpyUserNameArr[2]	= '用户名不能全部为数字';
cpyUserNameArr[3]	= '用户名长度不得小于4大于20个字符';
cpyUserNameArr[4]	= '用户名不能以tmall开头';
cpyUserNameArr[5]	= '用户名不能以jd开头';
cpyPwdArr[0]		= '请输入登录密码';
cpyPwdArr[1]		= '密码长度需在6-20位之间';
cpyPwdArr[2]		= '密码只能为6-20位字母数字下划线组合';
cpyPwd2Arr[0]		= '请再次输入密码';
cpyPwd2Arr[1]		= '两次输入密码不一致';
cpyCodeArr[0]		= '请输入验证码';
cpyCodeArr[1]		= '验证码不正确';
cpyRealNameArr[0]	= '请输入联系人姓名';
cpyRealNameArr[1]	= '联系人姓名长度应在4-20位之间';
cpyRealNameArr[2]	= '联系人姓名只能由英文和中文组成';
cpyTelArr[0]		= '公司电话不能为空';
cpyTelArr[1]		= '公司电话错误';
cpyMobArr[0]		= '公司手机号码错误';
cpyMaArr[0]			= '公司邮箱地址错误';
cpyNameArr[0]		= '请输入公司名称';
cpyNameArr[1]		= '公司名称长度应在4-40位之间';
cpyAddressArr[0]	= '请选择公司所在地';
cpyAddressArr[1]	= '请选择公司所在地';
cpyAddressArr[2]	= '请输入公司地址';
cpyAddressArr[3]	= '公司地址长度应在4-50位之间';
cpyBuyuseArr[0]		= '请选择购买用途';
cpyWebsiteArr[0]	= '公司网址格式不正确，应如: http://www.e3mall.cn/';
cpyAgreeArr[0]		= '请勾选注册协议';
cpyDefaultArr[0]	= '请输入4-20位中、英文、数字、中划线和下划线';
cpyDefaultArr[1]	= '6-20位字符,可使用字母、数字、下划线。不建议使用纯数字或字母组合。';
cpyDefaultArr[2]	= '请再次输入密码';
cpyDefaultArr[3]	= '请输入网站验证码';
cpyDefaultArr[4]	= '4-20位字符，可由中文和英文组成';
cpyDefaultArr[5]	= '请填写联系人常用固话，如010-87654312';
cpyDefaultArr[6]	= '请输入联系人手机号码';
cpyDefaultArr[7]	= '请输入联系人常用邮箱';
cpyDefaultArr[8]	= '请填写工商局注册全称，4-40位字符';
cpyDefaultArr[9]	= '请详细填写公司经营地址';
cpyDefaultArr[10]	= '如http://www.e3mall.cn/';
comArr[0]			= '系统繁忙，请稍候重试';
