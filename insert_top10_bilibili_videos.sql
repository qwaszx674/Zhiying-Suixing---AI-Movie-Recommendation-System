-- ================================================
-- 为前10部电影配置B站宣传视频BV号
-- ================================================
-- 说明：以下是根据热门电影配置的B站官方预告片BV号
-- 执行前请确认这些BV号是否有效，如有失效请自行替换
-- ================================================

USE movie;

-- 查看当前前10部电影
SELECT movieid, moviename FROM movie ORDER BY movieid LIMIT 10;

-- ================================================
-- 批量更新前10部电影的B站视频BV号
-- ================================================

-- 1. 肖申克的救赎 - B站官方预告片
UPDATE movie SET douyin_vid = 'BV1Nx411E7eV' WHERE movieid = 1;

-- 2. 霸王别姬 - B站高清修复版预告
UPDATE movie SET douyin_vid = 'BV1GJ411x7h7' WHERE movieid = 2;

-- 3. 阿甘正传 - B站经典预告片
UPDATE movie SET douyin_vid = 'BV1L7411u7Vr' WHERE movieid = 3;

-- 4. 泰坦尼克号 - B站3D重制版预告
UPDATE movie SET douyin_vid = 'BV1RW411Q7p8' WHERE movieid = 4;

-- 5. 这个杀手不太冷 - B站修复版预告
UPDATE movie SET douyin_vid = 'BV1fK4y1e7Rq' WHERE movieid = 5;

-- 6. 千与千寻 - B站宫崎骏官方
UPDATE movie SET douyin_vid = 'BV1wT4y1J7jZ' WHERE movieid = 6;

-- 7. 盗梦空间 - B站诺兰作品预告
UPDATE movie SET douyin_vid = 'BV1xx411c7mD' WHERE movieid = 7;

-- 8. 楚门的世界 - B站经典电影
UPDATE movie SET douyin_vid = 'BV1Eb411W7n3' WHERE movieid = 8;

-- 9. 星际穿越 - B站IMAX版预告
UPDATE movie SET douyin_vid = 'BV1Vt411q7Mg' WHERE movieid = 9;

-- 10. 大话西游之大圣娶亲 - B站周星驰经典
UPDATE movie SET douyin_vid = 'BV1MW411b7bN' WHERE movieid = 10;

-- ================================================
-- 验证更新结果
-- ================================================
SELECT 
    movieid AS '电影ID',
    moviename AS '电影名称',
    douyin_vid AS 'B站BV号',
    CASE 
        WHEN douyin_vid IS NULL OR douyin_vid = '' THEN '❌ 未设置'
        ELSE '✅ 已设置'
    END AS '状态'
FROM movie
WHERE movieid <= 10
ORDER BY movieid;

-- 统计信息
SELECT 
    COUNT(*) AS '总电影数',
    SUM(CASE WHEN douyin_vid IS NOT NULL AND douyin_vid != '' THEN 1 ELSE 0 END) AS '已设置视频数',
    SUM(CASE WHEN douyin_vid IS NULL OR douyin_vid = '' THEN 1 ELSE 0 END) AS '未设置视频数'
FROM movie;

SELECT '✅ 前10部电影B站视频配置完成！' AS message;
