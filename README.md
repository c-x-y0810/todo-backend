# Todo 管理系统 · 后端

基于 Spring Boot 的前后端分离 Todo 管理系统后端，实现用户认证与 Todo 增删改查功能。

## 技术栈

- Spring Boot 3.5 / MyBatis / MySQL
- Redis（token 黑名单）
- JWT（无状态认证）
- BCrypt（密码加密）

## 主要功能

- 用户注册 / 登录，密码 BCrypt 加密存储
- 基于 JWT 的无状态认证，自定义 JwtFilter 拦截校验
- Redis token 黑名单实现安全退出
- Todo 增删改查，服务层所有权校验（只能操作自己的数据）
- 统一响应格式 Result<T> 与全局异常处理

## 项目结构

src/main/java/com/example/hello_demo/
├── controller/   # 接口层
├── service/      # 业务逻辑层
├── mapper/       # 数据访问层
├── entity/       # 实体类
├── filter/       # JWT 过滤器
├── util/         # JWT / Redis 工具类
├── common/       # 统一响应 / 全局异常
└── config/       # CORS 配置


## 前端仓库

[todo-frontend](https://github.com/c-x-y0810/todo-frontend)