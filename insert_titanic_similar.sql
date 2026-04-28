-- 为泰坦尼克号添加相似电影数据
-- 作者: whk
-- 使用方法: 在MySQL命令行或Navicat中执行此脚本

USE movie;

-- 步骤1: 查找泰坦尼克号的movieid
SELECT '=== 查找泰坦尼克号 ===' as step;
SELECT movieid, moviename, typelist, director 
FROM movie 
WHERE moviename LIKE '%泰坦尼克%' OR moviename LIKE '%Titanic%';

-- 步骤2: 查找所有爱情/剧情类型的电影
SELECT '=== 候选相似电影 ===' as step;
SELECT movieid, moviename, typelist, director, averating
FROM movie 
WHERE typelist LIKE '%爱情%' OR typelist LIKE '%剧情%' OR typelist LIKE '%灾难%'
ORDER BY averating DESC
LIMIT 10;

-- 步骤3: 假设泰坦尼克号的movieid是1（请根据步骤1的结果修改）
-- 删除旧数据（如果有）
DELETE FROM similartab WHERE itemid1 = 1;

-- 插入相似电影（基于类型匹配）
-- 注意：下面的movieid需要根据步骤2的结果手动调整
INSERT INTO similartab (itemid1, itemid2, similar, similarity_type, calculate_time) 
SELECT 
    1 as itemid1,  -- 泰坦尼克号（替换为实际movieid）
    movieid as itemid2,
    CASE 
        WHEN typelist LIKE '%爱情%' AND typelist LIKE '%剧情%' AND typelist LIKE '%灾难%' THEN 0.95
        WHEN typelist LIKE '%爱情%' AND typelist LIKE '%剧情%' THEN 0.90
        WHEN typelist LIKE '%爱情%' THEN 0.85
        WHEN typelist LIKE '%剧情%' THEN 0.80
        ELSE 0.70
    END as similar,
    'content_based' as similarity_type,
    NOW() as calculate_time
FROM movie 
WHERE movieid != 1  -- 排除自己
  AND (typelist LIKE '%爱情%' OR typelist LIKE '%剧情%' OR typelist LIKE '%灾难%')
ORDER BY similar DESC
LIMIT 5;

-- 步骤4: 验证插入结果
SELECT '=== 验证相似电影数据 ===' as step;
SELECT 
    s.itemid1,
    m1.moviename as '当前电影',
    s.itemid2,
    m2.moviename as '相似电影',
    s.similar as '相似度',
    m2.typelist as '类型'
FROM similartab s
LEFT JOIN movie m1 ON s.itemid1 = m1.movieid
LEFT JOIN movie m2 ON s.itemid2 = m2.movieid
WHERE s.itemid1 = 1  -- 替换为实际movieid
ORDER BY s.similar DESC;

-- 提示：如果泰坦尼克号不是movieid=1，请将上面所有的 1 替换为实际ID
