-- ================================================
-- 为电影添加/更新B站宣传视频ID
-- ================================================
-- 使用说明：
-- 1. 在MySQL客户端执行此脚本
-- 2. 将示例数据替换为实际的B站视频BV号
-- ================================================

USE movie;

-- ================================================
-- 方法1: 批量更新（推荐）
-- ================================================
-- 请根据实际情况修改以下SQL语句

-- 示例：为前5部电影添加B站视频BV号
UPDATE movie SET douyin_vid = 'BV1xx411c7mD' WHERE movieid = 1;  -- 肖申克的救赎
UPDATE movie SET douyin_vid = 'BV1GJ411x7h7' WHERE movieid = 2;  -- 霸王别姬
UPDATE movie SET douyin_vid = 'BV1L7411u7Vr' WHERE movieid = 3;  -- 阿甘正传
UPDATE movie SET douyin_vid = 'BV1RW411Q7p8' WHERE movieid = 4;  -- 泰坦尼克号
UPDATE movie SET douyin_vid = 'BV1fK4y1e7Rq' WHERE movieid = 5;  -- 这个杀手不太冷

-- ================================================
-- 方法2: 查询当前所有电影的B站视频ID
-- ================================================
SELECT 
    movieid AS '电影ID',
    moviename AS '电影名称',
    douyin_vid AS 'B站视频BV号',
    CASE 
        WHEN douyin_vid IS NULL OR douyin_vid = '' THEN '❌ 未设置'
        ELSE '✅ 已设置'
    END AS '状态'
FROM movie
ORDER BY movieid;

-- ================================================
-- 方法3: 查看哪些电影还没有设置B站视频ID
-- ================================================
SELECT 
    movieid AS '电影ID',
    moviename AS '电影名称',
    director AS '导演'
FROM movie
WHERE douyin_vid IS NULL OR douyin_vid = ''
ORDER BY movieid;

-- ================================================
-- 如何获取B站视频BV号？
-- ================================================
-- 步骤1: 打开B站网页版 (https://www.bilibili.com/)
-- 步骤2: 搜索电影名称 + "预告片" 或 "宣传片"
-- 步骤3: 点击视频，复制浏览器地址栏的URL
--   例如: https://www.bilibili.com/video/BV1xx411c7mD
-- 步骤4: 提取 BV 开头的部分作为视频ID
--   视频ID: BV1xx411c7mD

-- 注意：B站使用BV号（而非旧的AV号）
-- BV号格式: BV + 10位字母数字组合
-- 示例: BV1xx411c7mD, BV1GJ411x7h7

-- ================================================
-- 验证更新结果
-- ================================================
SELECT 
    COUNT(*) AS '总电影数',
    SUM(CASE WHEN douyin_vid IS NOT NULL AND douyin_vid != '' THEN 1 ELSE 0 END) AS '已设置视频数',
    SUM(CASE WHEN douyin_vid IS NULL OR douyin_vid = '' THEN 1 ELSE 0 END) AS '未设置视频数'
FROM movie;

SELECT '✅ 操作完成！' AS message;
