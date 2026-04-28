package com.dream.controller;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.dream.common.JsonUtils;

/**
 * ================================================
 * 图片上传控制器（后台管理系统）
 * ================================================
 * 功能：
 * - 电影海报/封面图片上传
 * - 生成本地存储路径
 * - 返回图片访问 URL
 * 
 * 技术栈：
 * - Spring MVC MultipartFile
 * - UUID 文件名生成（避免重名）
 * - 本地文件系统存储
 * 
 * 配置项：
 * - PICTURE_UPLOAD_ROOT: 图片上传根目录
 * - IMAGE_SERVER_URL: 图片服务器访问地址
 * 
 * @author 309
 * ================================================
 */
@Controller
public class PictureController {

	/** 图片上传根目录（从配置文件注入） */
	@Value("${PICTURE_UPLOAD_ROOT}")
	private String uploadRootDirectory;
	
	/** 图片服务器访问 URL（从配置文件注入） */
	@Value("${IMAGE_SERVER_URL}")
	private String imageServerBaseUrl;

	/**
	 * 上传电影图片文件
	 * <p>支持 JPG、PNG、GIF 等常见格式</p>
	 * 
	 * @param uploadedFile 上传的文件对象
	 * @param servletRequest HTTP 请求对象
	 * @return JSON 字符串（包含 error 和 url 字段）
	 */
	@RequestMapping(value="/movie/file/upload", produces= MediaType.TEXT_PLAIN_VALUE + ";charset=utf-8")
	@ResponseBody
    public String uploadMovieImage(@RequestParam(value = "file") MultipartFile uploadedFile, HttpServletRequest servletRequest){
		try {
			// 1. 获取上传路径（Web 应用根目录 + 配置的子目录）
			String uploadBasePath = servletRequest.getSession().getServletContext().getRealPath("/") + uploadRootDirectory;
			
			// 2. 创建目录（如果不存在）
			File uploadDir = new File(uploadBasePath);
			if (!uploadDir.exists()) {
				uploadDir.mkdirs();
			}
			
			// 3. 获取文件扩展名
			String originalFileName = uploadedFile.getOriginalFilename();
			String fileExtension = originalFileName.substring(originalFileName.lastIndexOf(".") + 1);
			
			// 4. 生成唯一文件名（使用 UUID 避免重名冲突）
			String uniqueFileName = UUID.randomUUID().toString() + "." + fileExtension;
			
			// 5. 保存文件到目标位置
			File targetFile = new File(uploadBasePath + "/" + uniqueFileName);
			uploadedFile.transferTo(targetFile);
			
			// 6. 构建图片访问 URL
			String imageUrl = imageServerBaseUrl + "/" + uniqueFileName;
			
			System.out.println("图片上传成功：" + imageUrl);
			
			// 7. 返回成功响应（KindEditor 格式）
			Map responseMap = new HashMap<>();
			responseMap.put("error", 0);
			responseMap.put("url", imageUrl);
			return JsonUtils.objectToJson(responseMap);
			
		} catch (Exception ex) {
			ex.printStackTrace();
			
			// 8. 返回失败响应
			Map responseMap = new HashMap<>();
			responseMap.put("error", 1);
			responseMap.put("message", "图片上传失败：" + ex.getMessage());
			return JsonUtils.objectToJson(responseMap);
		}
	}
}



