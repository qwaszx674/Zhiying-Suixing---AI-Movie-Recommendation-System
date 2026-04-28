-- ================================================
-- 为电影添加/更新抖音视频ID
-- ================================================
-- 使用说明：
-- 1. 在MySQL客户端执行此脚本
-- 2. 将示例数据替换为实际的抖音视频ID
-- ================================================

USE movie;

-- ================================================
-- 方法1: 批量更新（推荐）
-- ================================================
-- 请根据实际情况修改以下SQL语句

-- 示例：为前10部电影添加抖音视频ID
UPDATE movie SET douyin_vid = '7234567890123456789' WHERE movieid = 1;  -- 肖申克的救赎
UPDATE movie SET douyin_vid = '7234567890123456790' WHERE movieid = 2;  -- 霸王别姬
UPDATE movie SET douyin_vid = '7234567890123456791' WHERE movieid = 3;  -- 阿甘正传
UPDATE movie SET douyin_vid = '7234567890123456792' WHERE movieid = 4;  -- 泰坦尼克号
UPDATE movie SET douyin_vid = '7234567890123456793' WHERE movieid = 5;  -- 这个杀手不太冷

-- ================================================
-- 方法2: 查询当前所有电影的抖音视频ID
-- ================================================
SELECT 
    movieid AS '电影ID',
    moviename AS '电影名称',
    douyin_vid AS '抖音视频ID',
    CASE 
        WHEN douyin_vid IS NULL OR douyin_vid = '' THEN '❌ 未设置'
        ELSE '✅ 已设置'
    END AS '状态'
FROM movie
ORDER BY movieid;

-- ================================================
-- 方法3: 查看哪些电影还没有设置抖音视频ID
-- ================================================
SELECT 
    movieid AS '电影ID',
    moviename AS '电影名称',
    director AS '导演'
FROM movie
WHERE douyin_vid IS NULL OR douyin_vid = ''
ORDER BY movieid;

-- ================================================
-- 如何获取抖音视频ID？
-- ================================================
-- 步骤1: 打开抖音网页版 (https://www.douyin.com/)
-- 步骤2: 搜索电影相关视频
-- 步骤3: 点击视频，复制浏览器地址栏的URL
--   例如: https://www.douyin.com/video/7234567890123456789
-- 步骤4: 提取最后的数字部分作为视频ID
--   视频ID: 7234567890123456789

-- 或者从分享链接中提取:
--   分享链接: https://v.douyin.com/iXXXXXXX/
--   需要先访问该链接，跳转到完整URL后再提取ID

-- ================================================
-- 验证更新结果
-- ================================================
SELECT 
    COUNT(*) AS '总电影数',
    SUM(CASE WHEN douyin_vid IS NOT NULL AND douyin_vid != '' THEN 1 ELSE 0 END) AS '已设置视频数',
    SUM(CASE WHEN douyin_vid IS NULL OR douyin_vid = '' THEN 1 ELSE 0 END) AS '未设置视频数'
FROM movie;

SELECT '✅ 操作完成！' AS message;
