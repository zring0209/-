# 校园二手交易平台

基于 **Java 1.8 + SpringBoot 2.7 + MyBatis-Plus + MySQL 8.0 + Vue 3 + Vite** 构建的校园二手交易平台。

## 技术栈

| 层级 | 技术 | 版本 |
|------|------|------|
| 后端框架 | Spring Boot | 2.7.18 |
| ORM | MyBatis-Plus | 3.5.3.1 |
| 数据库 | MySQL | 8.0 |
| Java | JDK | 1.8 |
| 前端框架 | Vue 3 | 3.3 |
| 构建工具 | Vite | 4.4 |
| HTTP 客户端 | Axios | 1.5 |

## 功能模块

- 用户注册/登录
- 商品分类浏览
- 商品搜索
- 商品发布/下架
- 商品详情查看
- 商品购买（创建订单）
- 我的发布管理
- 我的订单管理（买到的/卖出的）

## 快速开始

### 1. 数据库初始化

在 MySQL 8.0 中执行 `db/init.sql` 脚本：

```bash
mysql -u root -p < db/init.sql
```

这会自动创建 `campus_trading` 数据库、4张表和测试数据。

### 2. 启动后端

```bash
cd backend

# 使用 Maven 编译并启动
mvn spring-boot:run

# 或者先打包再运行
mvn clean package -DskipTests
java -jar target/trading-platform-1.0.0.jar
```

后端默认运行在 `http://localhost:8080`

### 3. 启动前端

```bash
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

前端默认运行在 `http://localhost:3000`

### 4. 访问

浏览器打开 `http://localhost:3000` 即可使用。

## 测试账号

| 用户名 | 密码 | 角色 |
|--------|------|------|
| admin | 123456 | 管理员 |
| zhangsan | 123456 | 普通用户 |
| lisi | 123456 | 普通用户 |
| wangwu | 123456 | 普通用户 |
| xiaoming | 123456 | 普通用户 |

## 数据库配置

修改 `backend/src/main/resources/application.yml` 中的数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/campus_trading?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf-8
    username: root
    password: root
```

## 项目结构

```
campus-trading-platform/
├── backend/                          # SpringBoot 后端
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/campus/trading/
│       │   ├── TradingApplication.java
│       │   ├── common/Result.java    # 统一响应
│       │   ├── config/CorsConfig.java
│       │   ├── entity/               # 实体类
│       │   ├── mapper/               # MyBatis Mapper
│       │   ├── service/              # 服务层
│       │   └── controller/           # 控制器
│       └── resources/
│           └── application.yml
├── frontend/                         # Vue3 前端
│   ├── package.json
│   ├── vite.config.js
│   └── src/
│       ├── App.vue
│       ├── main.js
│       ├── router/index.js
│       ├── api/                      # API 接口
│       └── views/                    # 页面组件
├── db/
│   └── init.sql                      # 数据库初始化脚本
└── README.md
```

## API 接口一览

### 用户模块
- `POST /api/user/login` - 登录
- `POST /api/user/register` - 注册
- `GET /api/user/info/{id}` - 获取用户信息

### 分类模块
- `GET /api/category/list` - 分类列表

### 商品模块
- `GET /api/goods/list` - 商品分页列表（支持分类、关键词筛选）
- `GET /api/goods/detail/{id}` - 商品详情
- `POST /api/goods/publish` - 发布商品
- `PUT /api/goods/update` - 更新商品
- `PUT /api/goods/offline/{id}` - 下架商品
- `GET /api/goods/my` - 我发布的商品

### 订单模块
- `POST /api/order/create` - 创建订单
- `GET /api/order/bought` - 我买到的
- `GET /api/order/sold` - 我卖出的
