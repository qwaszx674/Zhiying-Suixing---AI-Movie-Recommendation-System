/**
 * ================================================
 * 大写锁定键（Caps Lock）检测提示插件
 * ================================================
 * 功能：当用户开启大写锁定键时显示提示信息
 * 
 * 使用方法：
 * $("#passwordInput").capsLockTip();
 * 
 * @author whk
 * ================================================ */

(function ($) {
    $.fn.extend({
        /**
         * 启用大写锁定键检测提示
         * @returns {jQuery} jQuery 对象链式调用
         */
        capsLockTip: function () {
            return this.each(function () {
                // 创建实例并保存到 DOM 元素数据中
                // 获取实例：var api = $("#txtPWD").data("txtPWD");
                var ins = new $.CapsLockTip($(this));
                $(this).data(this.id, ins);
            });
        }
    });


    /**
     * 大写锁定提示类构造函数
     * @param {jQuery} ___target - 目标输入框 jQuery 对象
     */
    $.CapsLockTip = function (___target) {
        // 设置当前实例的配置参数
        this.target = ___target;
        var _this = this;

        $(document).ready(function () {         
            // 监听键盘按下事件
            _this.target.bind("keypress", function (_event) {
                var e = _event || window.event;
                var kc = e.keyCode || e.which;
                var isShift = e.shiftKey || (kc == 16) || false;
                $.fn.capsLockTip.capsLockActived = false;
                
                // 检测是否开启大写锁定
                if ((kc >= 65 && kc <= 90 && !isShift) || (kc >= 97 && kc <= 122 && isShift))
                    $.fn.capsLockTip.capsLockActived = true;
                    
                _this.showTips($.fn.capsLockTip.capsLockActived);
            });

            // 监听 Caps Lock 键切换
            _this.target.bind("keydown", function (_event) {
                var e = _event || window.event;
                var kc = e.keyCode || e.which;
                if (kc == 20 && null != $.fn.capsLockTip.capsLockActived) {
                    $.fn.capsLockTip.capsLockActived = !$.fn.capsLockTip.capsLockActived;
                    _this.showTips($.fn.capsLockTip.capsLockActived);
                }
            });

            // 聚焦时显示提示
            _this.target.bind("focus", function (_event) {
                if (null != $.fn.capsLockTip.capsLockActived)
                    _this.showTips($.fn.capsLockTip.capsLockActived);
            });

            // 失焦时隐藏提示
            _this.target.bind("blur", function (_event) {
                _this.showTips(false);
            });
        });

        /**
         * 创建提示框 DIV 元素
         * @returns {jQuery} 提示框 jQuery 对象
         */
        this.createTooltip = function(){
            if(null != $.fn.capsLockTip.divTip)
                return $.fn.capsLockTip.divTip;

            $("body").append("<div id='divTip_985' class='caplock'></div>");
            $.fn.capsLockTip.divTip = $("#divTip_985");

            return $.fn.capsLockTip.divTip;
        };

        /**
         * 显示或隐藏大写锁定提示
         * @param {boolean} display - true=显示，false=隐藏
         */
        this.showTips = function (display) {
            var divTip = _this.createTooltip();
            if (display) {
                var offset = _this.target.offset();
                divTip.css("left", offset.left + "px");
                divTip.css("top", offset.top + _this.target[0].offsetHeight + 3 + "px");
                divTip.show();
            }
            else {
                divTip.hide();
            }
        };

        // ========== jQuery 控件静态属性 ==========
        
        // 提示框元素
        $.fn.capsLockTip.divTip = null;
        
        // 大写锁定键状态
        $.fn.capsLockTip.capsLockActived = null;
    };
})(jQuery);