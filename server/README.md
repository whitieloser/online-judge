# 在线判题系统 - 后端

## 🚀 开发环境配置

### 环境依赖
* Jdk 21

### 安装依赖的中间件

* MySQL

### 工具依赖
* [Hutool](https://doc.hutool.cn/pages/index/)
* [Flyway](https://flywaydb.org/)
* [Knife4j](https://doc.xiaominfo.com/docs/quick-start)

### 在 IDE 中打开项目

推荐使用 `IntelliJ IDEA` IDE，并安装插件 `Flyway Migration Creation`，此插件用于数据库 Migration 脚本。

### 创建环境变量配置文件

从 `.env.example` 复制，创建 `.env`，并根据实际情况修改。


### 创建数据库

```sql
CREATE DATABASE `online_judge` DEFAULT CHARSET=utf8mb4 COLLATE utf8mb4_unicode_ci;
```

注意，请根据`.env`中的配置，修改数据库名。

### 启动服务

如使用 IntelliJ IDEA ，打开 `src/main/java/com/codeages/cloud/safety/SafetyApplication.java`，点边上的运行按钮。

### 导入初始数据

开发测试环境，可导入初始数据，参见 `src/main/resources/db/init-data.sql`。