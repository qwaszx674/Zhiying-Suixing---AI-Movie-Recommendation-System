-- 修复 movie 表缺少 typelist 字段的问题
-- 作者: whk

USE movie;

-- 步骤1: 检查当前表结构
DESC movie;

-- 步骤2: 如果 typelist 字段不存在，添加它
-- 先检查字段是否存在
SELECT COUNT(*) as field_exists 
FROM information_schema.COLUMNS 
WHERE TABLE_SCHEMA = 'movie' 
  AND TABLE_NAME = 'movie' 
  AND COLUMN_NAME = 'typelist';

-- 步骤3: 添加 typelist 字段（如果不存在）
ALTER TABLE movie 
ADD COLUMN typelist VARCHAR(200) COMMENT '类型列表' AFTER description;

-- 步骤4: 验证字段已添加
DESC movie;

-- 步骤5: 查看泰坦尼克号的数据
SELECT movieid, moviename, typelist 
FROM movie 
WHERE moviename LIKE '%泰坦尼克%' OR moviename LIKE '%Titanic%';

-- 步骤6: 更新泰坦尼克号的类型（假设 movieid=1）
UPDATE movie 
SET typelist = '爱情,剧情,灾难' 
WHERE moviename LIKE '%泰坦尼克%' OR moviename LIKE '%Titanic%';

-- 步骤7: 查看其他电影的类型，准备相似电影
SELECT movieid, moviename, typelist 
FROM movie 
WHERE typelist LIKE '%爱情%' OR typelist LIKE '%剧情%' OR typelist LIKE '%灾难%'
ORDER BY movieid
LIMIT 10;

-- 步骤8: 删除旧的相似电影数据（如果存在）
DELETE FROM similartab WHERE itemid1 = 1;

-- 步骤9: 插入新的相似电影数据（基于类型匹配）
-- 注意：将下面的 1 替换为泰坦尼克号的实际 movieid
INSERT INTO similartab (itemid1, itemid2, similar, similarity_type, calculate_time)
SELECT 
    1 as itemid1,  -- 泰坦尼克号
    m.movieid as itemid2,
    CASE 
        WHEN m.typelist LIKE '%爱情%' AND m.typelist LIKE '%剧情%' AND m.typelist LIKE '%灾难%' THEN 0.95
        WHEN m.typelist LIKE '%爱情%' AND m.typelist LIKE '%剧情%' THEN 0.90
        WHEN m.typelist LIKE '%爱情%' AND m.typelist LIKE '%灾难%' THEN 0.88
        WHEN m.typelist LIKE '%剧情%' AND m.typelist LIKE '%灾难%' THEN 0.85
        WHEN m.typelist LIKE '%爱情%' THEN 0.80
        WHEN m.typelist LIKE '%剧情%' THEN 0.75
        ELSE 0.70
    END as similar,
    'content_based' as similarity_type,
    NOW() as calculate_time
FROM movie m
WHERE m.movieid != 1  -- 排除自己
  AND (m.typelist LIKE '%爱情%' OR m.typelist LIKE '%剧情%' OR m.typelist LIKE '%灾难%')
ORDER BY similar DESC
LIMIT 5;

-- 步骤10: 验证相似电影数据
SELECT 
    s.itemid1,
    m1.moviename as '当前电影',
    s.itemid2,
    m2.moviename as '相似电影',
    m2.typelist as '相似电影类型',
    s.similar as '相似度'
FROM similartab s
LEFT JOIN movie m1 ON s.itemid1 = m1.movieid
LEFT JOIN movie m2 ON s.itemid2 = m2.movieid
WHERE s.itemid1 = 1
ORDER BY s.similar DESC;
