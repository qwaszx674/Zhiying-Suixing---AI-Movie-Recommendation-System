-- ================================================
-- 添加B站视频ID字段到movie表
-- ================================================
-- 说明：为movie表添加 douyin_vid 字段用于存储B站BV号
-- ================================================

USE movie;

-- 步骤1: 检查字段是否已存在
SELECT COLUMN_NAME 
FROM INFORMATION_SCHEMA.COLUMNS 
WHERE TABLE_SCHEMA = 'movie' 
  AND TABLE_NAME = 'movie' 
  AND COLUMN_NAME = 'douyin_vid';

-- 步骤2: 如果不存在则添加字段
-- 注意：如果字段已存在会报错，可以忽略该错误
ALTER TABLE movie ADD COLUMN douyin_vid VARCHAR(100) COMMENT 'B站视频BV号' AFTER url;

-- 步骤3: 验证字段是否添加成功
DESC movie;

-- 步骤4: 查看当前所有字段
SHOW COLUMNS FROM movie;

SELECT '✅ 字段添加完成！' AS message;
