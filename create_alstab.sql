-- 创建als推荐表
CREATE TABLE IF NOT EXISTS alstab (
    userId INT NOT NULL,
    movieId INT NOT NULL,
    rating DOUBLE NOT NULL,
    PRIMARY KEY (userId, movieId),
    INDEX idx_userId (userId),
    INDEX idx_movieId (movieId)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 插入一些示例数据（可选）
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