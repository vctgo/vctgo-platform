# 更新日志

## 未发布

- 代码生成同步数据库时补上 column_type 更新,Excel 导入数值 .0 判断改正则,统计行改成数值类型并支持 wrapText 换行,用户导入未选文件或格式不对时给出提示
- 修改密码改成请求体传参,修复密码包含特殊字符时修改失败的问题,注册接口在auth里先校验注册开关,MinIO和FastDFS上传补充文件后缀校验,和本地存储保持一致
- 前端路由白名单支持通配符匹配,数据库异常统一提示不再把sql错误返回前端,默认上传后缀去掉html和htm,nginx屏蔽actuator改用$uri判断
- 新增上游RuoYi-Cloud springboot2对照差异清单,整理模块映射、禁止覆盖路径和可拣选的上游修复候选,见doc/上游springboot2对照差异清单.md

## 1.2.3 (2026-12-12)

- 修复前端在node 17及以上版本启动和打包时报错 error:0308010C:digital envelope routines::unsupported,npm脚本会自动兼容,不用再手动设置NODE_OPTIONS
- 升级前端axios到0.30.3,core-js到3.37.1,对齐上游RuoYi-Cloud-Vue2,js-cookie升到3.0.8修复cookie属性注入问题,同步更新锁文件
- 升级Spring Cloud到2021.0.9,Spring Cloud Alibaba到2021.0.6.1,覆盖Tomcat到9.0.112、logback到1.2.13、Spring Framework到5.3.39,单体demo2同步对齐
- 升级fastjson2到2.0.66,commons-io到2.22.0,druid到1.2.28,transmittable-thread-local到2.14.5,对齐上游RuoYi-Cloud springboot2线的安全版本
- 新增GitHub Actions前端打包检查
- 补齐前端package-lock,与package.json中的compression-webpack-plugin和element-ui版本对齐
- 新增GitHub Actions,推送后自动编译后端
- 修复注册中心打包时字体等静态资源被过滤导致编译失败
- 更新README维护说明
- 新增更新日志

## 1.2.2 (2025-01-23)

- 修复官网访问问题
- 清理无用菜单和容易报错的项目
