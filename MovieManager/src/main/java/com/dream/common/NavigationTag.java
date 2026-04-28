package com.dream.common;

import java.io.IOException;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.TagSupport;

import org.apache.taglibs.standard.tag.common.core.UrlSupport;

/**
 * ================================================
 * JSP 自定义分页导航标签（后台管理系统）
 * ================================================
 *
 * 功能：
 * - 在 JSP 页面生成分页导航 HTML
 * - 支持 Bootstrap Pagination 样式
 * - 显示格式：上一页 1 2 3 4 5 下一页
 * 
 * 使用示例：
 * <div class="pagination">
 *   <dream:page bean="pageResult" url="/movie/list" number="5"/>
 * </div>
 * 
 * 属性说明：
 * - bean: Request 域中 Page 对象的键名（默认 "page"）
 * - url: 分页跳转的基础 URL（必需）
 * - number: 显示的页码数量（默认 5）
 * 
 * @author 309
 *
 * ================================================
 */
/*
 * 自定义标签类继承 TagSupport
 * 用于在 JSP 中生成分页导航 HTML
 */
public class NavigationTag extends TagSupport {

    static final long serialVersionUID = 2372405317744358833L;

    /**
     * Request 域中用于保存 Page<T> 对象的变量名
     * 默认为 "page"，可通过 JSP 标签的 bean 属性修改
     */
    private String pageBeanKey = "page";

    /**
     * 分页跳转的目标 URL 地址（必需属性）
     * 例如：/movie/list、/admin/users
     */
    private String baseUrl = null;

    /**
     * 连续显示的页码数量（默认 5 个）
     * 例如：... 3 4 5 6 7 ...
     */
    private int showPageCount = 5;


    /**
     * 标签开始处理方法
     * <p>生成完整的分页导航 HTML</p>
     * 
     * @return SKIP_BODY（不处理标签体内容）
     * @throws JspException JSP 异常
     */
    @Override
    public int doStartTag() throws JspException {
        JspWriter outputWriter = pageContext.getOut();
        HttpServletRequest servletRequest = (HttpServletRequest) pageContext.getRequest();
        
        // 从 Request 域中获取分页对象
        Page pageObject = (Page)servletRequest.getAttribute(pageBeanKey);
        if (pageObject == null)
            return SKIP_BODY;
        
        // 解析目标 URL
        baseUrl = resolveUrl(baseUrl, pageContext);
        
        try {
            // 计算总页数
            int totalPages = pageObject.getTotal() / pageObject.getSize();
            if (pageObject.getTotal() % pageObject.getSize() > 0) {
                totalPages++;
            }
            
            // 生成分页容器 HTML（Bootstrap Pagination）
            outputWriter.print("<nav><ul class=\"pagination\">");
            
            // ========== 生成"上一页"按钮 ==========
            if (pageObject.getPage() > 1) {
                String previousUrl = append(baseUrl, "page", pageObject.getPage() - 1);
                previousUrl = append(previousUrl, "rows", pageObject.getSize());
                outputWriter.print("<li><a href=\"" + previousUrl + "\">上一页</a></li>");
            } else {
                outputWriter.print("<li class=\"disabled\"><a href=\"#\">上一页</a></li>");
            }
            
            // ========== 生成页码列表（当前页前后各2页）==========
            // 智能显示逻辑：
            // 若当前页=1 → 显示 1 2 3 4 5
            // 若当前页=2 → 显示 1 2 3 4 5
            // 若当前页=3 → 显示 1 2 3 4 5
            // 若当前页=4 → 显示 2 3 4 5 6
            // 若当前页=10 → 显示 8 9 10 11 12
            int startPageNumber = (pageObject.getPage() - 2 > 0)? pageObject.getPage() - 2 : 1;
            for(int pageIndex = 1; pageIndex <= showPageCount && startPageNumber <= totalPages; startPageNumber++, pageIndex++) {
                if(startPageNumber == pageObject.getPage()) {
                    // 当前页高亮显示
                    outputWriter.print("<li class=\"active\"><a href=\"#\">"+startPageNumber+"<span class=\"sr-only\">(current)</span></a></li>");
                    continue;
                }
                String pageUrl = append(baseUrl, "page", startPageNumber);
                pageUrl = append(pageUrl, "rows", pageObject.getSize());
                outputWriter.print("<li><a href=\"" + pageUrl + "\">"+ startPageNumber +"</a></li>");
            }
            
            // ========== 生成"下一页"按钮 ==========
            if (pageObject.getPage() < totalPages) {
                String nextUrl = append(baseUrl, "page", pageObject.getPage() + 1);
                nextUrl = append(nextUrl, "rows", pageObject.getSize());
                outputWriter.print("<li><a href=\"" + nextUrl + "\">下一页</a></li>");
            } else {
                outputWriter.print("<li class=\"disabled\"><a href=\"#\">下一页</a></li>");
            }
            
            outputWriter.print("</nav>");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return SKIP_BODY;
    }

    /**
     * 为 URL 添加整数参数
     * @param targetUrl 目标 URL
     * @param parameterKey 参数名
     * @param parameterValue 参数值
     * @return 拼接后的 URL
     */
    private String append(String targetUrl, String parameterKey, int parameterValue) {
        return append(targetUrl, parameterKey, String.valueOf(parameterValue));
    }

    /**
     * 为 URL 添加字符串参数
     * <p>自动处理 ? 和 & 符号</p>
     * 
     * @param targetUrl 目标 URL
     * @param parameterKey 参数名
     * @param parameterValue 参数值
     * @return 拼接后的 URL
     */
    private String append(String targetUrl, String parameterKey, String parameterValue) {
        if (targetUrl == null || targetUrl.trim().length() == 0) {
            return "";
        }

        // 情况1：URL 中没有查询字符串 → 添加 ?key=value
        if (targetUrl.indexOf("?") == -1) {
            targetUrl = targetUrl + "?" + parameterKey + "=" + parameterValue;
        } else {
            // 情况2：URL 已有查询字符串
            if(targetUrl.endsWith("?")) {
                targetUrl = targetUrl + parameterKey + "=" + parameterValue;
            } else {
                targetUrl = targetUrl + "&amp;" + parameterKey + "=" + parameterValue;
            }
        }

        return targetUrl;
    }

    /**
     * 解析 URL 并保留原有请求参数
     * <p>排除 page 和 rows 参数（分页参数会动态添加）</p>
     * 
     * @param originalUrl 原始 URL
     * @param jspPageContext JSP 页面上下文
     * @return 拼接后的 URL（包含原有参数）
     * @throws JspException JSP 异常
     */
    private String resolveUrl(String originalUrl, javax.servlet.jsp.PageContext jspPageContext) throws JspException{
        // 获取所有请求参数
        Map requestParams = jspPageContext.getRequest().getParameterMap();
        
        // 遍历参数并拼接到 URL（排除分页参数）
        for (Object paramKey:requestParams.keySet()) {
            if ("page".equals(paramKey) || "rows".equals(paramKey)) continue;
            
            Object paramValue = requestParams.get(paramKey);
            if (paramValue == null) continue;
            
            // 处理数组类型参数（取第一个值）
            if (paramValue.getClass().isArray()) {
                originalUrl = append(originalUrl, paramKey.toString(), ((String[])paramValue)[0]);
            } else if (paramValue instanceof String) {
                originalUrl = append(originalUrl, paramKey.toString(), paramValue.toString());
            }
        }
        return originalUrl;
    }


    /**
     * 获取 Page 对象的 Request 域键名
     * @return 键名（默认 "page"）
     */
    public String getBean() {
        return pageBeanKey;
    }

    /**
     * 设置 Page 对象的 Request 域键名
     * @param pageBeanKey 新的键名
     */
    public void setBean(String pageBeanKey) {
        this.pageBeanKey = pageBeanKey;
    }

    /**
     * 获取分页跳转的基础 URL
     * @return 基础 URL
     */
    public String getUrl() {
        return baseUrl;
    }

    /**
     * 设置分页跳转的基础 URL
     * @param baseUrl 新的基础 URL
     */
    public void setUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    /**
     * 设置连续显示的页码数量
     * @param pageCount 页码数量（建议 5-10）
     */
    public void setNumber(int pageCount) {
        this.showPageCount = pageCount;
    }

}