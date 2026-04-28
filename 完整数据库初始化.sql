-- ================================================
-- 电影推荐系统 - 完整数据库初始化脚本
-- ================================================
-- 创建日期: 2026-04-17
-- 数据库: movie
-- 字符集: utf8mb4
-- ================================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS movie CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE movie;

-- ================================================
-- 1. 用户表 (user)
-- ================================================
CREATE TABLE IF NOT EXISTS user (
    userid INT NOT NULL AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    email VARCHAR(100) COMMENT '邮箱',
    registertime DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
    lastlogintime DATETIME COMMENT '最后登录时间',
    role VARCHAR(20) DEFAULT 'user' COMMENT '用户角色',
    status INT DEFAULT 1 COMMENT '账号状态: 1-正常, 0-禁用',
    INDEX idx_username (username),
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ================================================
-- 2. 管理员表 (admin)
-- ================================================
CREATE TABLE IF NOT EXISTS admin (
    adminid INT NOT NULL AUTO_INCREMENT PRIMARY KEY COMMENT '管理员ID',
    adminname VARCHAR(50) NOT NULL UNIQUE COMMENT '管理员用户名',
    adminpassword VARCHAR(255) NOT NULL COMMENT '管理员密码',
    INDEX idx_adminname (adminname)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- ================================================
-- 3. 电影表 (movie)
-- ================================================
CREATE TABLE IF NOT EXISTS movie (
    movieid INT NOT NULL AUTO_INCREMENT PRIMARY KEY COMMENT '电影ID',
    moviename VARCHAR(200) NOT NULL COMMENT '电影名称',
    showyear DATE COMMENT '上映日期',
    nation VARCHAR(100) COMMENT '制片国家',
    director VARCHAR(200) COMMENT '导演',
    leadactors TEXT COMMENT '主演',
    screenwriter VARCHAR(200) COMMENT '编剧',
    picture VARCHAR(500) COMMENT '海报图片路径',
    averating DECIMAL(3,1) DEFAULT 0.0 COMMENT '平均评分',
    numrating INT DEFAULT 0 COMMENT '评分人数',
    description TEXT COMMENT '剧情描述',
    typelist VARCHAR(200) COMMENT '类型列表',
    backpost VARCHAR(500) COMMENT '背景海报路径',
    imdbnumber VARCHAR(50) COMMENT 'IMDB编号',
    url VARCHAR(500) COMMENT '外部链接',
    chinesedesc TEXT COMMENT '中文剧情简介',
    plotsummary TEXT COMMENT '剧情概述',
    INDEX idx_moviename (moviename),
    INDEX idx_showyear (showyear),
    INDEX idx_averating (averating)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电影表';

-- ================================================
-- 4. 分类表 (category)
-- ================================================
CREATE TABLE IF NOT EXISTS category (
    categoryid INT NOT NULL AUTO_INCREMENT PRIMARY KEY COMMENT '分类ID',
    categoryname VARCHAR(50) NOT NULL COMMENT '分类名称',
    description VARCHAR(200) COMMENT '分类描述',
    INDEX idx_categoryname (categoryname)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='分类表';

-- ================================================
-- 5. 电影分类关联表 (moviecategory)
-- ================================================
CREATE TABLE IF NOT EXISTS moviecategory (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    movieid INT NOT NULL COMMENT '电影ID',
    categoryid INT NOT NULL COMMENT '分类ID',
    UNIQUE KEY uk_movie_category (movieid, categoryid),
    INDEX idx_movieid (movieid),
    INDEX idx_categoryid (categoryid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电影分类关联表';

-- ================================================
-- 6. ALS推荐表 (alstab)
-- ================================================
CREATE TABLE IF NOT EXISTS alstab (
    userId INT NOT NULL COMMENT '用户ID',
    movieId INT NOT NULL COMMENT '电影ID',
    rating DOUBLE NOT NULL COMMENT '评分',
    PRIMARY KEY (userId, movieId),
    INDEX idx_userId (userId),
    INDEX idx_movieId (movieId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='ALS推荐表';

-- ================================================
-- 7. 推荐记录表 (rectab)
-- ================================================
CREATE TABLE IF NOT EXISTS rectab (
    userId INT NOT NULL PRIMARY KEY COMMENT '用户ID',
    movieIds VARCHAR(500) NOT NULL COMMENT '推荐电影ID列表',
    updateTime TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_userId (userId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='推荐记录表';

-- ================================================
-- 8. 用户浏览记录表 (browse)
-- ================================================
CREATE TABLE IF NOT EXISTS browse (
    userId INT NOT NULL PRIMARY KEY COMMENT '用户ID',
    movieids VARCHAR(500) NOT NULL COMMENT '浏览电影ID列表',
    updateTime TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_userId (userId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户浏览记录表';

-- ================================================
-- 9. 用户评分记录表 (review)
-- ================================================
CREATE TABLE IF NOT EXISTS review (
    userId INT NOT NULL COMMENT '用户ID',
    movieId INT NOT NULL COMMENT '电影ID',
    star DOUBLE NOT NULL COMMENT '评分',
    reviewTime TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '评分时间',
    PRIMARY KEY (userId, movieId),
    INDEX idx_userId (userId),
    INDEX idx_movieId (movieId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户评分记录表';

-- ================================================
-- 10. 电影相似度表 (similartab)
-- ================================================
CREATE TABLE IF NOT EXISTS similartab (
    movieId INT NOT NULL COMMENT '电影ID',
    similarMovieId INT NOT NULL COMMENT '相似电影ID',
    similarity DOUBLE NOT NULL COMMENT '相似度',
    PRIMARY KEY (movieId, similarMovieId),
    INDEX idx_movieId (movieId),
    INDEX idx_similarMovieId (similarMovieId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电影相似度表';

-- ================================================
-- 11. Top5推荐结果表 (top5result)
-- ================================================
CREATE TABLE IF NOT EXISTS top5result (
    userId INT NOT NULL PRIMARY KEY COMMENT '用户ID',
    movieIds VARCHAR(500) NOT NULL COMMENT 'Top5电影ID列表',
    updateTime TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    INDEX idx_userId (userId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='Top5推荐结果表';

-- ================================================
-- 12. 默认推荐电影表 (topdefaultmovies)
-- ================================================
CREATE TABLE IF NOT EXISTS topdefaultmovies (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    movieId INT NOT NULL COMMENT '电影ID',
    priority INT NOT NULL COMMENT '优先级',
    INDEX idx_movieId (movieId),
    INDEX idx_priority (priority)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='默认推荐电影表';

-- ================================================
-- 初始化示例数据
-- ================================================

-- 插入管理员账号 (用户名: admin, 密码: admin123)
INSERT INTO admin (adminname, adminpassword) VALUES 
('admin', 'admin123');

-- 插入测试用户 (密码都是 123456)
INSERT INTO user (username, password, email, role, status) VALUES 
('testuser1', '123456', 'test1@example.com', 'user', 1),
('testuser2', '123456', 'test2@example.com', 'user', 1),
('testuser3', '123456', 'test3@example.com', 'user', 1);

-- 插入分类数据
INSERT INTO category (categoryname, description) VALUES 
('动作', '动作片'),
('喜剧', '喜剧片'),
('剧情', '剧情片'),
('爱情', '爱情片'),
('科幻', '科幻片'),
('恐怖', '恐怖片'),
('悬疑', '悬疑片'),
('动画', '动画片'),
('纪录片', '纪录片');

-- 插入示例电影数据
INSERT INTO movie (moviename, showyear, nation, director, leadactors, averating, numrating, typelist, picture) VALUES 
('肖申克的救赎', '1994-09-10', '美国', '弗兰克·德拉邦特', '蒂姆·罗宾斯,摩根·弗里曼', 9.7, 2345678, '剧情,犯罪', '/assets/img/movies/1.png'),
('霸王别姬', '1993-01-01', '中国', '陈凯歌', '张国荣,张丰毅,巩俐', 9.6, 1456789, '剧情,爱情', '/assets/img/movies/2.png'),
('阿甘正传', '1994-06-23', '美国', '罗伯特·泽米吉斯', '汤姆·汉克斯,罗宾·怀特', 9.5, 1876543, '剧情,爱情', '/assets/img/movies/3.png'),
('泰坦尼克号', '1997-12-19', '美国', '詹姆斯·卡梅隆', '莱昂纳多·迪卡普里奥,凯特·温斯莱特', 9.4, 2123456, '剧情,爱情,灾难', '/assets/img/movies/4.png'),
('这个杀手不太冷', '1994-09-14', '法国', '吕克·贝松', '让·雷诺,娜塔莉·波特曼', 9.4, 1678901, '剧情,动作,犯罪', '/assets/img/movies/5.png'),
('千与千寻', '2001-07-20', '日本', '宫崎骏', '柊瑠美,入野自由,夏木真理', 9.3, 1987654, '动画,奇幻,冒险', '/assets/img/movies/6.png'),
('盗梦空间', '2010-07-16', '美国', '克里斯托弗·诺兰', '莱昂纳多·迪卡普里奥,约瑟夫·高登-莱维特', 9.3, 1765432, '科幻,悬疑,惊悚', '/assets/img/movies/7.png'),
('楚门的世界', '1998-06-05', '美国', '彼得·威尔', '金·凯瑞,劳拉·琳妮', 9.3, 1234567, '剧情,科幻', '/assets/img/movies/8.png'),
('星际穿越', '2014-11-07', '美国', '克里斯托弗·诺兰', '马修·麦康纳,安妮·海瑟薇', 9.2, 1567890, '科幻,冒险,剧情', '/assets/img/movies/9.png'),
('大话西游之大圣娶亲', '1995-02-04', '中国', '刘镇伟', '周星驰,朱茵,莫文蔚', 9.2, 1456789, '喜剧,爱情,奇幻', '/assets/img/movies/10.png');

-- 插入默认推荐电影
INSERT INTO topdefaultmovies (movieId, priority) VALUES 
(1, 1), (2, 2), (3, 3), (4, 4), (5, 5),
(6, 6), (7, 7), (8, 8), (9, 9), (10, 10);

-- 插入示例评分数据
INSERT INTO alstab (userId, movieId, rating) VALUES
(1, 1, 5.0), (1, 2, 4.5), (1, 3, 4.0),
(2, 1, 4.5), (2, 4, 5.0), (2, 6, 4.0),
(3, 2, 4.0), (3, 5, 4.5), (3, 7, 5.0);

-- 插入示例评分记录
INSERT INTO review (userId, movieId, star) VALUES
(1, 1, 5.0), (1, 2, 4.5),
(2, 4, 5.0), (2, 6, 4.0),
(3, 5, 4.5), (3, 7, 5.0);

-- ================================================
-- 完成提示
-- ================================================
SELECT '数据库初始化完成！' AS message;
SELECT '管理员账号: admin / admin123' AS admin_account;
SELECT '测试用户: testuser1 / 123456' AS test_account1;
SELECT '测试用户: testuser2 / 123456' AS test_account2;
