## 本项目完整源码是收费的  接毕业设计和论文

### 作者微信：grapro666 QQ：3642795578 (支持部署调试、支持代做毕设)

### 接javaweb、python、小程序、H5、APP、各种管理系统、单片机、嵌入式等开发

### 选题+开题报告+任务书+中期报告+程序定制+安装调试+论文+答辩ppt

**博客地址：
[https://blog.csdn.net/2303_76227485/article/details/171710168](https://blog.csdn.net/2303_76227485/article/details/171710168)**

**视频演示：
[https://www.bilibili.com/video/BV1Kn19ztEtK/](https://www.bilibili.com/video/BV1Kn19ztEtK/)**

**毕业设计所有选题地址：
[https://github.com/ynwynw/allProject](https://github.com/ynwynw/allProject)**

## 基于SpringBoot+Vue3会议室预定系统(源代码+数据库)
**项目编号：286**
## 一、系统介绍
本项目前后端分离，分为用户、企业管理员、管理员3种角色。
### 1、用户：
- 注册登录、会议室推荐、新闻资讯、会议室预约（取消预约）、我的预约、我的收藏、个人信息、密码修改
### 2、企业管理员：
- 注册登录、会议室信息管理、会议室预约管理
### 3、管理员：
- 首页数据可视化：会议室类型总数、会议室信息总数、会议室类型饼状图、预约状态饼状图
- 轮播图管理、会议室资讯管理、管理员管理、用户管理、企业员工管理、会议室信息管理、会议室类型管理、会议室预约管理、取消预约管理
### 4、亮点：
- 后台首页大屏使用echarts图表统计，更直观的看出系统的运行数据。

## 二、所用技术
后端技术栈：
- Springboot
- MybatisPlus
- Mysql
- Maven

前端技术栈：
- Vue3
- Vue-router
- axios
- Element-Plus
- echarts

## 三、环境介绍
基础环境 :IDEA/eclipse, JDK17或以上, Mysql5.7及以上, Maven3.6, node16, navicat

所有项目以及源代码本人均调试运行无问题 可支持远程调试运行

## 四、页面截图
### 1、用户：
![contents](./picture/picture1.png)
![contents](./picture/picture2.png)
![contents](./picture/picture3.png)
![contents](./picture/picture4.png)
![contents](./picture/picture5.png)
![contents](./picture/picture6.png)
![contents](./picture/picture7.png)
![contents](./picture/picture8.png)
![contents](./picture/picture9.png)
![contents](./picture/picture10.png)
![contents](./picture/picture11.png)
![contents](./picture/picture12.png)
![contents](./picture/picture13.png)
### 2、企业管理员：
![contents](./picture/picture25.png)
![contents](./picture/picture26.png)
### 3、管理员：
![contents](./picture/picture14.png)
![contents](./picture/picture15.png)
![contents](./picture/picture16.png)
![contents](./picture/picture17.png)
![contents](./picture/picture18.png)
![contents](./picture/picture19.png)
![contents](./picture/picture20.png)
![contents](./picture/picture21.png)
![contents](./picture/picture22.png)
![contents](./picture/picture23.png)
![contents](./picture/picture24.png)
## 五、浏览地址
前台地址：http://localhost:8082

- 用户账号密码：zhoujie/123456

后台地址：http://localhost:8081

- 企业管理员账号密码：zhouqiang/123456

- 管理员账号密码：admin/admin

## 六、部署教程
1. 使用Navicat或者其它工具，在mysql中创建对应名称的数据库，并执行项目的sql文件

2. 使用IDEA/Eclipse导入server_code项目，若为maven项目请选择maven，等待依赖下载完成

3. 修改application.yml里面的数据库配置，src/main/java/com/SpringbootSchemaApplication.java启动后端项目

4. vscode或idea打开client_code前台项目

5. 在编译器中打开terminal，执行npm install 依赖下载完成后执行 npm run serve,执行成功后会显示访问前台管理地址

6. vscode或idea打开manage_code后台项目

7. 在编译器中打开terminal，执行npm install 依赖下载完成后执行 npm run serve,执行成功后会显示访问后台管理地址
