-- ================================================
-- 添加抖音视频ID字段到movie表
-- ================================================
-- 使用说明：
-- 1. 在MySQL中执行此脚本
-- 2. 为电影添加抖音视频ID后，前端会自动播放
-- ================================================

USE movie;

-- 步骤1: 检查并添加 douyin_vid 字段
-- 如果字段已存在会报错，可以忽略
ALTER TABLE movie ADD COLUMN douyin_vid VARCHAR(100) COMMENT '抖音视频ID' AFTER url;

-- 步骤2: 验证字段是否添加成功
DESC movie;

-- 步骤3: 为现有电影添加抖音视频ID（示例）
-- 注意：请替换为实际的抖音视频ID
UPDATE movie SET douyin_vid = '7123456789012345678' WHERE movieid = 1;
UPDATE movie SET douyin_vid = '7123456789012345679' WHERE movieid = 2;
UPDATE movie SET douyin_vid = '7123456789012345680' WHERE movieid = 3;

-- 步骤4: 查看更新结果
SELECT movieid, moviename, douyin_vid FROM movie WHERE douyin_vid IS NOT NULL LIMIT 10;

-- ================================================
-- 如何获取抖音视频ID？
-- ================================================
-- 方法1: 从抖音分享链接中提取
--   分享链接: https://v.douyin.com/AbCdEfG/
--   或: https://www.douyin.com/video/7123456789012345678
--   视频ID就是最后的数字: 7123456789012345678
--
-- 方法2: 从嵌入代码中提取
--   <iframe src="https://open.douyin.com/player/video?vid=7123456789012345678">
--   视频ID就是 vid 参数的值
--
-- 方法3: 使用抖音开放平台API获取
-- ================================================

SELECT '✅ 数据库修改完成！现在可以为电影添加抖音视频ID了' AS message;
