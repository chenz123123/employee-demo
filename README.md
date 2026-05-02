# Employee Demo

基于 Spring Boot 的员工管理系统，支持幂等性控制和事务传播。

## 技术栈

- Java 11
- Spring Boot
- MyBatis-Plus
- H2 Database
- Lombok
- Swagger/OpenAPI

## 功能特性

- ✅ 员工信息管理（CRUD）
- ✅ 幂等性控制（防止重复提交）
- ✅ 事务传播机制
- ✅ 操作日志记录
- ✅ RESTful API 设计
- ✅ 全局异常处理

## 快速开始

### 前置要求

- JDK 11+
- Maven 3.6+

### 运行项目
## 主要依赖

- **Spring Boot** - Web 框架
- **MyBatis-Plus** - ORM 框架
- **H2** - 内存数据库
- **Lombok** - 简化 Java 代码

## 配置说明

编辑 `src/main/resources/application.yml` 修改配置：

### 访问接口

- 应用地址：`http://localhost:8080`
- Swagger 文档：`http://localhost:8080/swagger-ui.html`
- H2 控制台：`http://localhost:8080/h2-console`

## 项目结构

