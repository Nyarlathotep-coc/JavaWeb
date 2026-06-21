# JavaWeb

基于 Java Servlet + JSP 的 Web 应用开发练习集，包含 6 个完整的 Java Web 项目，覆盖招聘门户、在线音乐、停车场管理、餐厅管理、体育赛事和体育售票等业务场景。

## 项目一览

### 1. RestaurantWeb — 餐厅管理系统

最完整的全栈练习项目，涵盖菜单管理、购物车、订单处理、管理员后台等核心电商模块。

- **技术栈**：Java Servlet + JSP + MySQL + JDBC
- **源文件**：26 Java（Model/DAO/Servlet）+ 11 JSP
- **功能**：用户注册登录、菜单浏览、购物车（Session 管理）、下单结算、管理员菜单 CRUD、订单管理（列表/详情/结账）

### 2. SportsTicketWeb — 体育售票系统

体育赛事门票在线购买系统。

- **技术栈**：Java Servlet + JSP + MySQL + JDBC
- **源文件**：23 Java（Model/DAO/Servlet）
- **功能**：赛事列表与浏览、在线购票、用户订单管理、管理员赛事管理

### 3. SportsEventWeb — 体育赛事管理系统

体育赛事与运动员报名管理系统。

- **技术栈**：Java Servlet + JSP + MySQL + JDBC
- **源文件**：22 Java（Model/DAO/Servlet）
- **功能**：赛事信息管理、运动员报名、报名审核、用户/管理员双角色

### 4. JobWeb — 招聘门户

在线招聘信息发布与简历投递平台。

- **技术栈**：Java Servlet + JSP + MySQL + JDBC
- **源文件**：17 Java（Model/DAO/Servlet）
- **功能**：职位信息发布与管理、简历投递、用户注册登录

### 5. OnlineMusic — 在线音乐平台

音乐文件上传、在线播放与收藏管理平台。

- **技术栈**：Java Servlet + JSP + MySQL + JDBC
- **源文件**：17 Java（Model/DAO/Servlet）
- **功能**：音乐上传与播放、搜索、收藏管理

### 6. ParkingWeb — 停车场管理系统

停车场车位记录与出入管理统计系统。

- **技术栈**：Java Servlet + JSP + MySQL + JDBC
- **源文件**：17 Java（Model/DAO/Servlet）
- **功能**：车位出入登记、停车记录查询、管理员统计面板

## 技术共性

所有项目均采用经典 Java Web 三层架构：

```
View Layer:  JSP（HTML + CSS + JavaScript）
Control Layer:  Servlet（请求分发与业务调度）
DAO Layer:  JDBC（MySQL 数据库交互）
Model Layer:  JavaBean（数据实体）
```

### 开发环境

- **IDE**：MyEclipse 2014
- **服务器**：Tomcat 7+ / MyEclipse Generic Runtime 6.0
- **数据库**：MySQL（JDBC 直连）
- **Java 版本**：Java 6 / 7
- **Servlet 规范**：Java EE 6（Servlet 3.0）

## 项目结构

```
JavaWeb/
├── RestaurantWeb/          # 餐厅管理系统（推荐）
├── SportsTicketWeb/        # 体育售票系统
├── SportsEventWeb/         # 体育赛事管理系统
├── JobWeb/                 # 招聘门户
├── OnlineMusic/            # 在线音乐平台
└── ParkingWeb/             # 停车场管理系统
```

每个子项目均为独立的 MyEclipse Web 项目，可直接导入 IDE 部署运行。

## 快速开始

以 RestaurantWeb 为例：

1. 创建 MySQL 数据库并导入对应 SQL 脚本
2. MyEclipse → Import → Existing Projects into Workspace → 选择对应子项目
3. 配置 Tomcat 服务器
4. 右键项目 → Run As → Run on Server
