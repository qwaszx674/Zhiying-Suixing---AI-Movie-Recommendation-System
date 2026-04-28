# 豆包和DeepSeek大模型电影推荐系统使用指南

## 1. 系统架构

### 1.1 整体架构
- **Python服务**：基于FastAPI的推荐服务，集成了三种推荐模型
- **Java服务**：Spring Boot应用，调用Python服务获取推荐结果
- **大模型集成**：豆包和DeepSeek大模型API调用

### 1.2 推荐流程
1. Java服务调用Python推荐服务
2. Python服务根据选择的模型生成推荐
3. 支持三种推荐模型：
   - `cosine`：基于余弦相似度的协同过滤
   - `doubao`：使用豆包大模型
   - `deepseek`：使用DeepSeek大模型

## 2. 环境配置

### 2.1 Python服务依赖
```bash
pip install fastapi uvicorn numpy scikit-learn pymysql requests
```

### 2.2 大模型API配置

在 `ai_recommend_service.py` 文件中配置API密钥：

```python
# 大模型配置
DOUBAO_API_KEY = "your-doubao-api-key"  # 替换为真实的豆包API密钥
DOUBAO_APP_ID = "your-doubao-app-id"    # 替换为真实的豆包应用ID
DEEPSEEK_API_KEY = "your-deepseek-api-key"  # 替换为真实的DeepSeek API密钥
```

### 2.3 数据库配置

在 `load_data_and_compute` 函数中配置数据库连接：

```python
connection = pymysql.connect(
    host='localhost',
    user='root',
    password='123456',
    database='movie'
)
```

## 3. 启动服务

### 3.1 启动Python推荐服务
```bash
python ai_recommend_service.py
```

服务默认运行在 `http://0.0.0.0:8000`

### 3.2 启动Java应用
按照原有方式启动Java Spring Boot应用

## 4. API使用

### 4.1 Python服务API

#### 获取推荐
- **URL**: `/recommend/{user_id}?model={model}`
- **方法**: GET
- **参数**:
  - `user_id`: 用户ID
  - `model`: 推荐模型（可选，默认值：cosine）
    - `cosine`: 余弦相似度推荐
    - `doubao`: 豆包大模型推荐
    - `deepseek`: DeepSeek大模型推荐

- **响应**:
```json
{
  "recommended_movies": [1, 2, 3, 4, 5],
  "model_used": "cosine"
}
```

### 4.2 Java服务调用

#### 使用默认模型（余弦相似度）
```java
List<Movie> recommendations = aiService.getRecommendationsByUserId(userId);
```

#### 指定模型
```java
// 使用豆包大模型
List<Movie> doubaoRecommendations = aiService.getRecommendationsByUserId(userId, "doubao");

// 使用DeepSeek大模型
List<Movie> deepseekRecommendations = aiService.getRecommendationsByUserId(userId, "deepseek");

// 使用余弦相似度
List<Movie> cosineRecommendations = aiService.getRecommendationsByUserId(userId, "cosine");
```

## 5. 工作原理

### 5.1 余弦相似度推荐
1. 从数据库加载用户评分数据
2. 构建用户-电影评分矩阵
3. 计算电影间的余弦相似度
4. 基于用户历史评分和相似度计算推荐分数
5. 返回分数最高的电影

### 5.2 大模型推荐
1. 收集用户历史评分数据
2. 生成候选电影列表（未观看的电影）
3. 构建提示词，包含用户历史评分和候选电影
4. 调用大模型API获取推荐
5. 解析大模型返回的推荐结果
6. 确保返回的电影ID有效

### 5.3 降级策略
- 大模型API调用失败时，自动降级为余弦相似度推荐
- 数据库连接失败时，使用默认数据作为fallback

## 6. 性能优化

### 6.1 缓存机制
- 评分数据和相似度矩阵在内存中缓存
- 每次请求时刷新数据，确保推荐的实时性

### 6.2 并发处理
- FastAPI默认支持异步处理，可同时处理多个请求
- 大模型API调用使用异步请求，不阻塞主线程

### 6.3 错误处理
- 完善的异常捕获和处理
- 提供合理的降级策略

## 7. 注意事项

1. **API密钥安全**：不要将API密钥硬编码在代码中，建议使用环境变量或配置文件
2. **模型选择**：根据实际场景选择合适的推荐模型
   - 余弦相似度：速度快，适合实时推荐
   - 大模型：推荐质量高，但响应时间较长
3. **成本控制**：大模型API调用会产生费用，需要合理控制调用频率
4. **数据质量**：推荐质量依赖于用户评分数据的质量和数量
5. **监控日志**：定期检查服务日志，及时发现和解决问题

## 8. 示例代码

### 8.1 前端调用示例

```javascript
// 使用余弦相似度
fetch('http://localhost:8000/recommend/1?model=cosine')
  .then(response => response.json())
  .then(data => console.log('余弦相似度推荐:', data));

// 使用豆包大模型
fetch('http://localhost:8000/recommend/1?model=doubao')
  .then(response => response.json())
  .then(data => console.log('豆包推荐:', data));

// 使用DeepSeek大模型
fetch('http://localhost:8000/recommend/1?model=deepseek')
  .then(response => response.json())
  .then(data => console.log('DeepSeek推荐:', data));
```

### 8.2 Java后端调用示例

```java
// 注入AI服务
@Autowired
private AIService aiService;

// 调用推荐方法
@RequestMapping("/recommend/{userId}")
public List<Movie> getRecommendations(@PathVariable Integer userId, @RequestParam String model) {
    return aiService.getRecommendationsByUserId(userId, model);
}
```

## 9. 故障排查

### 9.1 常见问题

| 问题 | 可能原因 | 解决方案 |
|------|---------|--------|
| 服务启动失败 | 依赖未安装 | 运行 `pip install` 安装依赖 |
| 数据库连接失败 | 数据库配置错误 | 检查数据库连接参数 |
| 大模型推荐为空 | API密钥错误或余额不足 | 检查API密钥和账户状态 |
| 响应时间过长 | 大模型API调用延迟 | 考虑使用余弦相似度作为默认推荐 |

### 9.2 日志查看

Python服务日志：查看启动终端的输出
Java服务日志：查看应用日志文件

## 10. 未来优化方向

1. **混合推荐**：结合多种推荐算法的优势
2. **个性化权重**：根据用户偏好调整不同模型的权重
3. **模型微调**：使用用户反馈数据微调大模型
4. **缓存优化**：增加Redis等缓存，减少数据库查询
5. **A/B测试**：通过实验评估不同推荐模型的效果

---

通过以上配置和使用指南，您可以成功集成豆包和DeepSeek大模型到电影推荐系统中，提供更加智能和个性化的推荐服务。