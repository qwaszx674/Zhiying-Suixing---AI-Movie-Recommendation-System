-- ================================================
-- 检查B站视频配置状态
-- ================================================

USE movie;

-- 1. 查看前10部电影的BV号配置
SELECT 
    movieid AS 'ID',
    moviename AS '电影名称',
    douyin_vid AS 'B站BV号',
    LENGTH(douyin_vid) AS '长度',
    CASE 
        WHEN douyin_vid IS NULL THEN '❌ NULL'
        WHEN douyin_vid = '' THEN '❌ 空字符串'
        WHEN douyin_vid NOT LIKE 'BV%' THEN '⚠️ 格式错误(应以BV开头)'
        ELSE '✅ 正常'
    END AS '状态'
FROM movie
WHERE movieid <= 10
ORDER BY movieid;

-- 2. 查看所有已配置BV号的电影
SELECT COUNT(*) AS '已配置BV号的电影数'
FROM movie
WHERE douyin_vid IS NOT NULL AND douyin_vid != '';

-- 3. 查看未配置的电影
SELECT movieid, moviename
FROM movie
WHERE douyin_vid IS NULL OR douyin_vid = ''
LIMIT 5;
