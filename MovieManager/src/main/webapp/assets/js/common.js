/**
 * ================================================
 * 通用工具函数库
 * ================================================
 * 功能：
 * - 日期格式化
 * - 商品/电影管理工具函数
 * - 图片上传组件初始化
 * - 类目选择组件初始化
 * 
 * @author whk
 * ================================================ */

/**
 * 日期格式化方法
 * @param {string} format - 格式化模板（如：yyyy-MM-dd hh:mm:ss）
 * @returns {string} 格式化后的日期字符串
 */
Date.prototype.format = function(format){ 
    var o =  { 
        "M+" : this.getMonth()+1,           // 月份
        "d+" : this.getDate(),              // 日
        "h+" : this.getHours(),             // 小时
        "m+" : this.getMinutes(),           // 分钟
        "s+" : this.getSeconds(),           // 秒
        "q+" : Math.floor((this.getMonth()+3)/3),  // 季度
        "S" : this.getMilliseconds()        // 毫秒
    };
    if(/(y+)/.test(format)){ 
        format = format.replace(RegExp.$1, (this.getFullYear()+"").substr(4 - RegExp.$1.length)); 
    }
    for(var k in o)  { 
        if(new RegExp("("+ k +")").test(format)){ 
            format = format.replace(RegExp.$1, RegExp.$1.length==1 ? o[k] : ("00"+ o[k]).substr((""+ o[k]).length)); 
        } 
    } 
    return format; 
};

// 命名空间定义
var TT = TAOTAO = {
	// ========== 编辑器配置参数 ==========
	kingEditorParams : {
		filePostName  : "uploadFile",    // 上传文件参数名
		uploadJson : '/pic/upload',      // 上传请求 URL
		dir : "image"                    // 上传类型（image/flash/media/file）
	},
	
	/**
	 * 格式化日期时间
	 * @param {number} val - 时间戳
	 * @returns {string} 格式化后的日期字符串
	 */
	formatDateTime : function(val,row){
		var now = new Date(val);
    	return now.format("yyyy-MM-dd hh:mm:ss");
	},
	
	/**
	 * 格式化链接地址
	 * @param {string} val - URL 地址
	 * @returns {string} HTML 链接标签
	 */
	formatUrl : function(val,row){
		if(val){
			return "<a href='"+val+"' target='_blank'>查看</a>";			
		}
		return "";
	},
	
	/**
	 * 格式化价格（除以1000并保留两位小数）
	 * @param {number} val - 价格值
	 * @returns {string} 格式化后的价格
	 */
	formatPrice : function(val,row){
		return (val/1000).toFixed(2);
	},
	
	/**
	 * 格式化项目状态
	 * @param {number} val - 状态码（1=正常，2=下架）
	 * @returns {string} 状态文本
	 */
	formatItemStatus : function formatStatus(val,row){
        if (val == 1){
            return '正常';
        } else if(val == 2){
        	return '<span style="color:red;">下架</span>';
        } else {
        	return '未知';
        }
    },
    
    /**
     * 初始化工具函数
     * @param {object} data - 初始化数据
     */
    init : function(data){
        // 初始化图片上传组件
        this.initPicUpload(data);
        // 初始化选择类目组件
        this.initItemCat(data);
    },
    
    /**
     * 初始化图片上传组件
     * @param {object} data - 包含 pics 属性的数据对象
     */
    initPicUpload : function(data){
        $(".picFileUpload").each(function(i,e){
            var _ele = $(e);
            _ele.siblings("div.pics").remove();
            _ele.after('\
                <div class="pics">\
                    <ul></ul>\
                </div>');
            
            // 回显已有图片
            if(data && data.pics){
                var imgs = data.pics.split(",");
                for(var i in imgs){
                    if($.trim(imgs[i]).length > 0){
                        _ele.siblings(".pics").find("ul").append("<li><a href='"+imgs[i]+"' target='_blank'><img src='"+imgs[i]+"' width='80' height='50' /></a></li>");
                    }
                }
            }
            
            // 绑定上传图片按钮点击事件
            $(e).click(function(){
                var form = $(this).parentsUntil("form").parent("form");
                // 打开图片上传窗口
                KindEditor.editor(TT.kingEditorParams).loadPlugin('multiimage',function(){
                    var editor = this;
                    editor.plugin.multiImageDialog({
                        clickFn : function(urlList) {
                            var imgArray = [];
                            KindEditor.each(urlList, function(i, data) {
                                imgArray.push(data.url);
                                form.find(".pics ul").append("<li><a href='"+data.url+"' target='_blank'><img src='"+data.url+"' width='80' height='50' /></a></li>");
                            });
                            form.find("[name=image]").val(imgArray.join(","));
                            editor.hideDialog();
                        }
                    });
                });
            });
        });
    },
    
    /**
     * 初始化类目选择组件
     * @param {object} data - 包含 cid 属性的数据对象
     */
    initItemCat : function(data){
        $(".selectItemCat").each(function(i,e){
            var _ele = $(e);
            if(data && data.cid){
                _ele.after("<span style='margin-left:10px;'>"+data.cid+"</span>");
            }else{
                _ele.after("<span style='margin-left:10px;'></span>");
            }
            
            _ele.unbind('click').click(function(){
                $("<div>").css({padding:"5px"}).html("<ul>")
                .window({
                    width:'500',
                    height:"450",
                    modal:true,
                    closed:true,
                    iconCls:'icon-save',
                    title:'选择类目',
                    onOpen : function(){
                        var _win = this;
                        $("ul",_win).tree({
                            url:'/item/cat/list',
                            animate:true,
                            onClick : function(node){
                                if($(this).tree("isLeaf",node.target)){
                                    // 填写到cid中
                                    _ele.parent().find("[name=cid]").val(node.id);
                                    _ele.next().text(node.text).attr("cid",node.id);
                                    $(_win).window('close');
                                    if(data && data.fun){
                                        data.fun.call(this,node);
                                    }
                                }
                            }
                        });
                    },
                    onClose : function(){
                        $(this).window("destroy");
                    }
                }).window('open');
            });
        });
    },
    
    /**
     * 创建 KindEditor 编辑器实例
     * @param {string} select - CSS 选择器
     * @returns {KindEditor} 编辑器实例
     */
    createEditor : function(select){
        return KindEditor.create(select, TT.kingEditorParams);
    },
    
    /**
     * 创建弹出窗口（关闭后自动销毁）
     * @param {object} params - 窗口配置参数
     * @param {string} params.url - 窗口内容 URL（必填）
     * @param {string} params.width - 窗口宽度（默认 80%）
     * @param {string} params.height - 窗口高度（默认 80%）
     * @param {string} params.title - 窗口标题
     * @param {function} params.onLoad - 加载完成回调
     */
    createWindow : function(params){
        $("<div>").css({padding:"5px"}).window({
            width : params.width ? params.width : "80%",
            height : params.height ? params.height : "80%",
            modal:true,
            title : params.title ? params.title : " ",
            href : params.url,
            onClose : function(){
                $(this).window("destroy");
            },
            onLoad : function(){
                if(params.onLoad){
                    params.onLoad.call(this);
                }
            }
        }).window("open");
    },
    
    /**
     * 关闭当前活动窗口
     */
    closeCurrentWindow : function(){
        $(".panel-tool-close").click();
    },
    
    /**
     * 根据节点 ID 动态加载商品参数
     * @param {object} node - 树节点对象
     * @param {string} formId - 表单 ID
     */
    changeItemParam : function(node,formId){
        $.getJSON("/item/param/query/itemcatid/" + node.id,function(data){
            if(data.status == 200 && data.data){
                $("#"+formId+" .params").show();
                var paramData = JSON.parse(data.data.paramData);
                var html = "<ul>";
                for(var i in paramData){
                    var pd = paramData[i];
                    html += "<li><table>";
                    html += "<tr><td colspan=\"2\" class=\"group\">"+pd.group+"</td></tr>";
                    
                    for(var j in pd.params){
                        var ps = pd.params[j];
                        html += "<tr><td class=\"param\"><span>"+ps+"</span>: </td><td><input autocomplete=\"off\" type=\"text\"/></td></tr>";
                    }
                    
                    html += "</li></table>";
                }
                html += "</ul>";
                $("#"+formId+" .params td").eq(1).html(html);
            }else{
                $("#"+formId+" .params").hide();
                $("#"+formId+" .params td").eq(1).empty();
            }
        });
    },
    
    /**
     * 获取 DataGrid 选中行的 ID 列表
     * @param {jQuery} select - DataGrid 选择器
     * @returns {string} 逗号分隔的 ID 字符串
     */
    getSelectionsIds : function (select){
        var list = $(select);
        var sels = list.datagrid("getSelections");
        var ids = [];
        for(var i in sels){
            ids.push(sels[i].id);
        }
        ids = ids.join(",");
        return ids;
    },
    
    /**
     * 初始化单张图片上传组件
     * 选择器：.onePicUpload
     */
    initOnePicUpload : function(){
        $(".onePicUpload").click(function(){
            var _self = $(this);
            KindEditor.editor(TT.kingEditorParams).loadPlugin('image', function() {
                this.plugin.imageDialog({
                    showRemote : false,
                    clickFn : function(url, title, width, height, border, align) {
                        var input = _self.siblings("input");
                        input.parent().find("img").remove();
                        input.val(url);
                        input.after("<a href='"+url+"' target='_blank'><img src='"+url+"' width='80' height='50'/></a>");
                        this.hideDialog();
                    }
                });
            });
        });
    }
};
