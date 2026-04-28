# 抖音视频ID配置指南

## 📋 概述

本系统支持在电影详情页 hover 时自动播放抖音宣传视频。需要为每部电影配置对应的抖音视频ID。

---

## 🔧 配置方法

### 方法1: 通过管理员后台（推荐）

1. **登录管理员后台**
   - 访问: `http://localhost:8080/MovieManager`
   - 用户名: `admin`
   - 密码: `admin123`

2. **进入电影管理**
   - 点击左侧菜单 "电影管理"

3. **编辑电影信息**
   - 找到要配置的电影
   - 点击 "修改" 按钮
   - 在 "抖音视频ID" 字段中输入视频ID
   - 点击 "保存修改"

4. **添加新电影时**
   - 点击 "添加电影" 按钮
   - 填写电影信息时包含 "抖音视频ID" 字段

---

### 方法2: 直接执行SQL脚本

1. **打开MySQL客户端**
   ```bash
   mysql -u root -p
   ```

2. **执行更新脚本**
   ```sql
   USE movie;
   
   -- 为指定电影设置抖音视频ID
   UPDATE movie SET douyin_vid = '7234567890123456789' WHERE movieid = 1;
   UPDATE movie SET douyin_vid = '7234567890123456790' WHERE movieid = 2;
   ```

3. **使用提供的脚本文件**
   - 文件位置: `update_douyin_videos.sql`
   - 在MySQL中执行: `source C:/Users/whk/Documents/trae_projects/Movie/update_douyin_videos.sql`

---

## 🔍 如何获取抖音视频ID

### 步骤1: 找到抖音视频

1. 打开抖音网页版: https://www.douyin.com/
2. 搜索电影名称 + "预告片" 或 "宣传片"
3. 选择合适的宣传视频

### 步骤2: 提取视频ID

**方式A: 从URL中提取**
```
完整URL: https://www.douyin.com/video/7234567890123456789
视频ID:  7234567890123456789  ← 最后的数字部分
```

**方式B: 从分享链接中提取**
```
分享链接: https://v.douyin.com/iXXXXXXX/
1. 在浏览器中打开该链接
2. 会自动跳转到完整URL
3. 从完整URL中提取视频ID
```

**方式C: 从嵌入代码中提取**
```html
<iframe src="https://open.douyin.com/player/video?vid=7234567890123456789">
                                                        ^^^^^^^^^^^^^^^^^^^^
                                                        这就是视频ID
```

---

## ✅ 验证配置

### 1. 检查数据库
```sql
USE movie;

-- 查看已配置的视频ID
SELECT 
    movieid,
    moviename,
    douyin_vid,
    CASE 
        WHEN douyin_vid IS NULL OR douyin_vid = '' THEN '❌ 未配置'
        ELSE '✅ 已配置'
    END AS status
FROM movie
ORDER BY movieid;
```

### 2. 前端测试
1. 访问电影详情页
2. 鼠标悬停在左侧海报上
3. 如果配置正确,会自动播放抖音视频
4. 如果未配置,会显示 "暂无预览视频" 提示

---

## 📝 注意事项

1. **视频ID格式**
   - 必须是纯数字字符串
   - 长度通常为19位
   - 示例: `7234567890123456789`

2. **视频权限**
   - 确保抖音视频是公开的
   - 私密视频无法嵌入播放

3. **网络要求**
   - 需要能访问抖音开放平台
   - 某些网络环境可能需要代理

4. **性能优化**
   - 只为重要电影配置视频
   - 视频会在 hover 时懒加载

---

## 🎯 示例配置

| 电影ID | 电影名称 | 抖音视频ID | 状态 |
|--------|----------|------------|------|
| 1 | 肖申克的救赎 | 7234567890123456789 | ✅ |
| 2 | 霸王别姬 | 7234567890123456790 | ✅ |
| 3 | 阿甘正传 | (空) | ❌ |
| 4 | 泰坦尼克号 | 7234567890123456792 | ✅ |

---

## 🛠️ 常见问题

### Q1: 视频不播放怎么办?
- 检查视频ID是否正确
- 确认视频是否为公开状态
- 查看浏览器控制台是否有错误信息

### Q2: 如何批量配置?
使用SQL批量更新:
```sql
UPDATE movie SET douyin_vid = '视频ID' WHERE movieid IN (1,2,3,4,5);
```

### Q3: 可以删除已配置的视频ID吗?
可以,设置为NULL或空字符串:
```sql
UPDATE movie SET douyin_vid = NULL WHERE movieid = 1;
```

---

## 📞 技术支持

如有问题,请检查:
1. 数据库字段是否存在: `DESC movie;`
2. 后端代码是否正确读取字段
3. 前端JavaScript是否正常执行

---

**最后更新**: 2026-04-17
**版本**: v1.0
