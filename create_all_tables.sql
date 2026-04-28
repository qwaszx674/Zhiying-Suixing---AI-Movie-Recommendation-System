-- 创建所有必需的数据库表

-- 创建als推荐表
CREATE TABLE IF NOT EXISTS alstab (
    userId INT NOT NULL,
    movieId INT NOT NULL,
    rating DOUBLE NOT NULL,
    PRIMARY KEY (userId, movieId),
    INDEX idx_userId (userId),
    INDEX idx_movieId (movieId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 创建rectab表（用于存储用户的推荐记录）
CREATE TABLE IF NOT EXISTS rectab (
    userId INT NOT NULL PRIMARY KEY,
    movieIds VARCHAR(500) NOT NULL,
    updateTime TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_userId (userId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 创建browse表（用于存储用户浏览记录）
CREATE TABLE IF NOT EXISTS browse (
    userId INT NOT NULL PRIMARY KEY,
    movieids VARCHAR(500) NOT NULL,
    updateTime TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_userId (userId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 创建review表（用于存储用户评分记录）
CREATE TABLE IF NOT EXISTS review (
    userId INT NOT NULL,
    movieId INT NOT NULL,
    star DOUBLE NOT NULL,
    reviewTime TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (userId, movieId),
    INDEX idx_userId (userId),
    INDEX idx_movieId (movieId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 创建similartab表（用于存储电影相似度数据）
CREATE TABLE IF NOT EXISTS similartab (
    movieId INT NOT NULL,
    similarMovieId INT NOT NULL,
    similarity DOUBLE NOT NULL,
    PRIMARY KEY (movieId, similarMovieId),
    INDEX idx_movieId (movieId),
    INDEX idx_similarMovieId (similarMovieId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 创建top5result表（用于存储Top5推荐结果）
CREATE TABLE IF NOT EXISTS top5result (
    userId INT NOT NULL PRIMARY KEY,
    movieIds VARCHAR(500) NOT NULL,
    updateTime TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_userId (userId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 创建topdefaultmovies表（用于存储默认推荐电影）
CREATE TABLE IF NOT EXISTS topdefaultmovies (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    movieId INT NOT NULL,
    priority INT NOT NULL,
    INDEX idx_movieId (movieId),
    INDEX idx_priority (priority)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 插入一些示例数据
INSERT INTO alstab (userId, movieId, rating) VALUES
(1, 1, 5.0),
(1, 2, 4.5),
(1, 3, 4.0),
(2, 1, 4.5),
(2, 4, 5.0),
(3, 2, 4.0),
(3, 5, 4.5),
(4, 3, 4.0),
(4, 6, 5.0),
(5, 1, 4.5),
(5, 5, 4.0);

-- 插入默认推荐电影
INSERT INTO topdefaultmovies (movieId, priority) VALUES
(1, 1),
(2, 2),
(3, 3),
(4, 4),
(5, 5);