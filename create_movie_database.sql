-- 创建movie数据库
CREATE DATABASE IF NOT EXISTS movie CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用movie数据库
USE movie;

-- 创建用户评分表 alstab
CREATE TABLE IF NOT EXISTS alstab (
    userId INT NOT NULL,
    movieId INT NOT NULL,
    rating FLOAT NOT NULL,
    PRIMARY KEY (userId, movieId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 插入示例数据
INSERT INTO alstab (userId, movieId, rating) VALUES
(1, 1, 5.0),
(1, 2, 4.0),
(1, 3, 3.0),
(2, 1, 4.0),
(2, 2, 5.0),
(2, 4, 3.0),
(3, 1, 3.0),
(3, 3, 5.0),
(3, 5, 4.0),
(4, 2, 4.0),
(4, 4, 5.0),
(4, 6, 3.0),
(5, 3, 4.0),
(5, 5, 5.0),
(5, 7, 4.0),
(6, 4, 3.0),
(6, 6, 4.0),
(6, 8, 5.0),
(7, 5, 4.0),
(7, 7, 3.0),
(7, 9, 4.0),
(8, 6, 5.0),
(8, 8, 4.0),
(8, 10, 3.0),
(9, 7, 4.0),
(9, 9, 5.0),
(10, 8, 3.0),
(10, 10, 4.0);

-- 查看数据
SELECT * FROM alstab LIMIT 10;

-- 查看表结构
DESCRIBE alstab;
