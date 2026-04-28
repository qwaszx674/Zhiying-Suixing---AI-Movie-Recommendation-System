# 智影随行 - AI电影推荐系统
# Zhiying Suixing - AI Movie Recommendation System

> ⚠️ **项目声明 | Project Statement**  
> 本项目为学习成长记录项目，曾参加校内比赛但未通过校赛。  
> This is a learning and growth record project that participated in campus competition but did not pass.  

> 📌 **使用建议 | Usage Notes**:  
> - ❌ 不建议直接作为比赛作品提交 / Not recommended for direct submission to competitions  
> - ✅ 欢迎二次开发、学习和参考 / Welcome to secondary development, learning and reference  
> - 💡 仅供技术交流与个人成长记录 / For technical exchange and personal growth documentation only

一款基于多种AI算法的智能电影推荐服务系统，支持传统协同过滤与大模型推荐结合
An intelligent movie recommendation service system based on various AI algorithms, combining traditional collaborative filtering and large model recommendations

## 作者信息 | Author Info
- **开发者**:  (309  Team shihezi university)
- **开发时间**: 2026
- **项目性质**: 学习成长记录 / 二次开发项目
- **Project Type**: Learning record / Secondary development project
- **GitHub**: [https://github.com/qwaszx674]
- **邮箱**: [okxs92@163.com]

## 系统功能 | System Features
- 基于余弦相似度的电影推荐算法
- Movie recommendation algorithm based on cosine similarity
- 集成豆包和DeepSeek大模型智能推荐
- Integrated intelligent recommendations from Doubao and DeepSeek large models
- 从MySQL数据库实时加载用户评分数据
- Real-time loading of user rating data from MySQL database
- 提供标准化RESTful API接口
- Provides standardized RESTful API interfaces
- 支持CORS跨域请求，适配前后端分离架构
- Supports CORS cross-domain requests, adapted to front-end and back-end separation architecture

## 技术栈 | Technology Stack
- **FastAPI**: 高性能Web框架 / High-performance web framework
- **NumPy**: 数值计算与矩阵处理 / Numerical calculation and matrix processing
- **Scikit-learn**: 余弦相似度算法实现 / Cosine similarity algorithm implementation
- **PyMySQL**: MySQL数据库连接驱动 / MySQL database connection driver
- **豆包大模型API**: 智能推荐大模型 / Doubao large model API
- **DeepSeek大模型API**: 深度推理推荐模型 / DeepSeek large model API

## 部署步骤 | Deployment Steps

### 1. 安装依赖 | Install Dependencies
```bash
pip install -r requirements.txt
```

### 2. 数据库配置 | Database Configuration
- 确保MySQL服务正常启动
- Ensure MySQL service is running properly
- 数据库名称: movie
- Database Name: movie
- 数据库用户: root
- Database User: root
- 数据库密码: 请在配置文件中设置
- Database Password: Please set in configuration file
- 数据表结构: alstab (userId, movieId, rating)
- Table Structure: alstab (userId, movieId, rating)

mysql> USE movie;
Database changed
mysql> SHOW TABLES;
+-------------------------------+
| Tables_in_movie               |
+-------------------------------+
| admin                         |
| alstab                        |
| browse                        |
| category                      |
| movie                         |
| movie_category                |
| movie_comment                 |
| moviecategory                 |
| moviecategory_backup_20260416 |
| rating                        |
| rectab                        |
| review                        |
| similartab                    |
| top5result                    |
| topdefaultmovies              |
| user                          |
+-------------------------------+




### 3. API密钥配置 | API Key Configuration
⚠️ **重要**: 首次使用前需配置API密钥
⚠️ **Important**: Configure API keys before first use
python DOUBAO_API_KEY = "your-doubao-api-key" DOUBAO_ENDPOINT_ID = "your-endpoint-id" DEEPSEEK_API_KEY = "your-deepseek-api-key"
获取API密钥：
   Get API keys:
   - 豆包API: https://console.volcengine.com/ark/
   - DeepSeek API: https://platform.deepseek.com/

### 4. 启动服务 | Start Service
bash python ai_recommend_service.py
服务运行地址：http://0.0.0.0:8000
Service running address: http://0.0.0.0:8000

## API接口 | API Endpoints

### 1. 获取电影推荐 | Get Movie Recommendations
GET /recommend/{user_id}
**请求参数 | Parameters**:
- user_id: 必填，用户ID / Required, user ID
- model: 可选，推荐模型（默认：cosine）/ Optional, recommendation model (default: cosine)
    - cosine: 余弦相似度推荐 / Cosine similarity recommendation
    - doubao: 豆包大模型推荐 / Doubao large model recommendation
    - deepseek: DeepSeek大模型推荐 / DeepSeek large model recommendation

**响应格式 | Response**:


json { "recommended_movies": [1, 2, 3, 4, 5], "model_used": "cosine" }
### 2. 请求示例 | Request Examples
- 余弦相似度推荐：`GET http://localhost:8000/recommend/1`
- Cosine similarity: `GET http://localhost:8000/recommend/1`
- 豆包大模型推荐：`GET http://localhost:8000/recommend/1?model=doubao`
- Doubao model: `GET http://localhost:8000/recommend/1?model=doubao`
- DeepSeek大模型推荐：`GET http://localhost:8000/recommend/1?model=deepseek`
- DeepSeek model: `GET http://localhost:8000/recommend/1?model=deepseek`

## 错误处理 | Error Handling
- 数据库连接失败：自动使用默认推荐数据
- Database connection failure: Automatically use default recommendation data
- 大模型API调用失败：自动降级为余弦相似度推荐
- Large model API failure: Automatically downgrade to cosine similarity recommendation
- 服务启动异常：输出详细错误日志便于排查
- Service startup exception: Output detailed error logs for troubleshooting

## 注意事项 | Notes
- **安全提示**: 请勿将API密钥和数据库密码提交到版本控制系统
- **Security**: Do not commit API keys and database passwords to version control
- 模型配置：豆包模型使用 `doubao-pro`，可根据实际情况调整
- Model Configuration: Doubao uses `doubao-pro`, adjustable based on actual conditions
- 网络要求：确保服务器可正常访问大模型API服务
- Network Requirements: Ensure server can access large model API services normally
- 生产优化：建议添加缓存机制，降低数据库与API调用频率
- Production Optimization: Cache mechanism is recommended to reduce DB & API calls

## 系统架构 | System Architecture
1. **后端服务**：Python FastAPI 推荐服务，端口 8000
   Backend Service: Python FastAPI recommendation service, port 8000
2. **数据存储**：MySQL 存储用户电影评分数据
   Data Storage: MySQL stores user-movie rating data
3. **推荐引擎**：余弦相似度、豆包、DeepSeek 三重推荐模型
   Recommendation Engine: Triple models: cosine similarity, Doubao, DeepSeek
4. **接口服务**：RESTful API + 跨域支持，兼容各类前端调用
   Interface Service: RESTful API + CORS support, compatible with all frontends

## 维护指南 | Maintenance
- 定期校验大模型API密钥有效性
- Regularly verify the validity of large model API keys
- 实时监控服务状态与错误日志
- Monitor service status and error logs in real time
- 根据业务需求调整推荐算法参数
- Adjust recommendation algorithm parameters according to business needs
- 定期更新项目依赖包至稳定版本
- Regularly update project dependencies to stable versions


## 致谢 | Acknowledgments
- 感谢豆包和DeepSeek提供的AI能力支持
- Thanks to Doubao and DeepSeek for AI capabilities
- 感谢所有为本项目做出贡献的开发者
- Thanks to all developers who contributed to this project

---
