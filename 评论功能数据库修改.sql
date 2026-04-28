-- ================================================
-- 电影推荐系统 - 评论功能数据库修改
-- ================================================
-- 执行日期: 2026-04-17
-- ================================================

USE movie;

-- 1. 为movie表添加抖音视频ID字段
ALTER TABLE movie ADD COLUMN douyin_vid VARCHAR(50) COMMENT '抖音视频ID' AFTER url;

-- 2. 创建评论表
CREATE TABLE IF NOT EXISTS movie_comment (
    id INT(11) NOT NULL AUTO_INCREMENT COMMENT '评论ID',
    movie_id INT(11) NOT NULL COMMENT '电影ID',
    user_id INT(11) NOT NULL COMMENT '用户ID',
    content TEXT NOT NULL COMMENT '评论内容',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    INDEX idx_movie_id (movie_id),
    INDEX idx_user_id (user_id),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电影评论表';

-- 3. 插入示例评论数据
INSERT INTO movie_comment (movie_id, user_id, content, create_time) VALUES
(1, 1, '经典中的经典，看了无数遍还是会被感动', '2026-04-15 10:30:00'),
(1, 2, '希望就在眼前，坚持就是胜利', '2026-04-16 14:20:00'),
(2, 1, '张国荣的表演太绝了', '2026-04-14 09:15:00'),
(3, 3, '阿甘的精神值得我们学习', '2026-04-17 08:45:00');

-- 4. 更新示例电影的抖音视频ID（示例数据）
UPDATE movie SET douyin_vid = '7123456789012345678' WHERE movieid = 1;
UPDATE movie SET douyin_vid = '7123456789012345679' WHERE movieid = 2;
UPDATE movie SET douyin_vid = '7123456789012345680' WHERE movieid = 3;

SELECT '数据库修改完成！' AS message;
