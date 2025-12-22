# AI知识卡片系统

AI知识卡片系统是一个基于Spring Boot的Web应用程序，用于展示AI相关知识内容。

## 技术栈

- **后端**: Spring Boot 2.7.18, Java 1.8
- **数据库**: H2内存数据库
- **前端**: HTML5, CSS3, JavaScript
- **构建工具**: Maven

## 项目结构

```
├── src/
│   ├── main/
│   │   ├── java/com/aiknowledge/cards/
│   │   │   ├── AiKnowledgeCardsApplication.java    # 主应用程序类
│   │   │   ├── model/                              # 数据模型
│   │   │   │   ├── KnowledgeCard.java             # 知识卡片实体
│   │   │   │   ├── Link.java                      # 链接嵌入式类
│   │   │   │   └── Favorite.java                  # 收藏记录实体
│   │   │   ├── repository/                        # 数据访问层
│   │   │   │   ├── KnowledgeCardRepository.java   # 卡片数据访问接口
│   │   │   │   └── FavoriteRepository.java        # 收藏数据访问接口
│   │   │   ├── service/                           # 业务服务层
│   │   │   │   ├── KnowledgeCardService.java      # 卡片服务接口
│   │   │   │   └── FavoriteService.java           # 收藏服务接口
│   │   │   └── controller/                        # 控制器层
│   │   │       ├── KnowledgeCardController.java   # 卡片控制器接口
│   │   │       └── FavoriteController.java        # 收藏控制器接口
│   │   └── resources/
│   │       ├── application.yml                    # 应用配置文件
│   │       └── static/
│   │           └── index.html                     # 前端页面
│   └── test/
│       └── java/com/aiknowledge/cards/
│           └── AiKnowledgeCardsApplicationTests.java
├── pom.xml                                        # Maven配置文件
└── README.md                                      # 项目说明文档
```

## 运行项目

### 前提条件
- Java 1.8 或更高版本
- Maven 3.6 或更高版本

### 启动应用
```bash
# 编译项目
mvn clean compile

# 运行测试
mvn test

# 启动应用
mvn spring-boot:run
```

### 访问应用
- 主页: http://localhost:8080
- H2数据库控制台: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:aiknowledge`
  - 用户名: `sa`
  - 密码: (空)

## API接口

### 知识卡片相关
- `GET /api/cards/random` - 获取随机卡片
- `GET /api/cards/{id}` - 根据ID获取卡片
- `GET /api/cards` - 获取所有卡片

### 收藏功能相关
- `POST /api/favorites?cardId={cardId}` - 添加收藏
- `GET /api/favorites` - 获取所有收藏
- `GET /api/favorites/cards` - 获取收藏的卡片列表
- `DELETE /api/favorites/{id}` - 删除收藏
- `DELETE /api/favorites/card/{cardId}` - 根据卡片ID删除收藏

## 开发状态

✅ 项目结构搭建完成
✅ 核心数据模型定义完成
✅ 数据访问层接口定义完成
✅ 业务服务层接口定义完成
✅ 控制器接口定义完成
✅ 应用配置完成
✅ 基础测试通过

## 下一步开发

根据任务列表，接下来需要实现：
1. 数据模型和实体类的具体实现
2. 数据访问层的具体实现
3. 业务服务层的具体实现
4. REST API控制器的具体实现
5. 前端界面开发
6. 数据初始化
7. 测试和集成