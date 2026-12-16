# 上游 RuoYi-Cloud springboot2 对照差异清单

对照时间:2026-12-13,本仓版本 1.2.3。

## 对照来源

| 项目 | 分支 | 提交 | 提交时间 | 版本 |
| --- | --- | --- | --- | --- |
| [RuoYi-Cloud](https://gitee.com/y_project/RuoYi-Cloud) | springboot2 | `c31293c` | 2026-12-12 10:22 +0800 | 3.6.9 |
| [RuoYi-Cloud-Vue2](https://github.com/yangzongzhuan/RuoYi-Cloud-Vue2) | master | `4c4dc2c` | 2026-12-12 10:23 +0800 | 3.6.9 |
| 本仓 vctgo-platform | master | `8e8d51e` | 2026-12-12 19:23 +0800 | 1.2.3 |

说明几点:

- 上游 springboot2 分支在 2026-12-12 已经升到 3.6.9,之前记录的 3.6.8 是 2026-03-30 的版本。
- 上游 springboot2 分支现在只放后端,前端拆到了单独的 RuoYi-Cloud-Vue2 仓库,所以前端对照用的是 Vue2 仓库。
- 下面的结论都是拿两边当前代码逐个文件比出来的,对比时把 ruoyi/RuoYi 统一替换成 vctgo 再比,品牌名不同不算差异。
- 上游提交号可以直接在上面两个仓库里查到,前端表格里的提交号都是 Vue2 仓库的。

## 一、模块映射

| 上游模块 | 本仓模块 | 对比情况 |
| --- | --- | --- |
| ruoyi-gateway | vctgo-gateway | 基本一致。本仓多了 `CacheRequestFilter`,上游在 79c885de 改用 Gateway 自带的 CacheRequestBody 并删掉了它,本仓 sql 里网关路由还在用 `CacheRequestFilter`,不能跟着删。本仓网关还保留 springfox 的 `SwaggerProvider`、`SwaggerHandler`。 |
| ruoyi-auth | vctgo-auth | 登录逻辑加了租户,登录时把租户 id 放进线程,租户停用或者超过租赁日期直接拒绝登录。上游的锁屏解锁 `/unlockscreen` 本仓没有。 |
| ruoyi-api/ruoyi-api-system | vctgo-api/vctgo-api-system | `SysUser`、`SysRole`、`SysDept` 等实体继承了 `TenantEntity`,`LoginUser` 多了租户状态和到期时间,另外多了 `SmsResult`。上游 3.6.9 新增的 Excel 远程图片处理 `RemoteExcelImageHandler` 本仓没有。 |
| ruoyi-common/ruoyi-common-core | vctgo-common/vctgo-common-core | 大体一致,本仓多了 `TenantEntity` 等。分页相关的 `PageUtils`、`PageDomain`、`TableSupport`、`TableDataInfo` 上游在 core 里,本仓换成了 MyBatis-Plus 分页。 |
| ruoyi-common-datascope | vctgo-common-datascope | 本仓是较早的写法,上游后来加了角色禁用跳过、自定义字段名等。 |
| ruoyi-common-datasource | vctgo-common-datasource | 一致,只有注释空格差异。 |
| ruoyi-common-log | vctgo-common-log | 本仓保存操作日志时补租户 id,DELETE 请求参数没记。 |
| ruoyi-common-redis | vctgo-common-redis | 一致,只有方法顺序和空格差异。 |
| ruoyi-common-seata | vctgo-common-seata | 一致。 |
| ruoyi-common-security | vctgo-common-security | 本仓在 token、请求头里加了租户 id 和部门 id,feign 透传租户和部门,`EnableRyFeignClients` 改名为 `EnableVctgoFeignClients`。 |
| ruoyi-common-swagger | vctgo-common-swagger | 不同实现。本仓用 springfox swagger2,上游 3b499b13 之后换成了 springdoc。 |
| ruoyi-common-sensitive | 无 | 上游 3.6.4 新增的数据脱敏模块,本仓没有对应模块。上游自己的业务代码里目前也没有用到 `@Sensitive`。 |
| 无 | vctgo-common-mybatisplus | 本仓独有,MyBatis-Plus 和租户插件 `MyTenantHandler` 都在这里。 |
| 无 | vctgo-common-message | 本仓独有,邮件 `EmailUtil` 和阿里云短信 `SmsUtil`。 |
| ruoyi-modules/ruoyi-system | vctgo-modules/vctgo-system | 本仓多了租户 `SysTenant`、租户套餐 `SysTenantPackage` 相关的 controller、service、mapper。 |
| ruoyi-modules/ruoyi-gen | vctgo-modules/vctgo-gen | 本仓模板改成了 MyBatis-Plus 写法,没有主子表模板 `sub-domain.java.vm`,也没有 vue3、ts 模板和详情页模板 `view.vue.vm`。 |
| ruoyi-modules/ruoyi-job | vctgo-modules/vctgo-job | 完全不同。上游是 Quartz,本仓是 xxl-job 调度中心。 |
| ruoyi-modules/ruoyi-file | vctgo-modules/vctgo-file | 三种实现都在,本仓放在 `controller/service` 包下。上游多了防盗链 `RefererFilter` 和文件删除接口。 |
| ruoyi-visual/ruoyi-monitor | vctgo-visual/vctgo-monitor | 完全不同。上游是 Spring Boot Admin 服务端,本仓是自己写的监控,用 oshi、jsch 采集,没有 Boot Admin 依赖和 `WebSecurityConfigurer`。 |
| 无 | vctgo-register | 本仓独有,内置 nacos 注册配置中心。 |
| 无 | vctgo-demo、vctgo-demo2 | 本仓独有,单体二开示例,demo2 不在根 pom 的 modules 里。 |
| ruoyi-ui(RuoYi-Cloud-Vue2) | vctgo-ui | 本仓多了租户、租户套餐、xxl-job、监控页面,`utils/ruoyi.js` 改名为 `utils/vctgo.js`。上游新增的锁屏、顶部导航、通知公告阅读、Excel 导入弹窗、树分割组件等本仓没有。 |

## 二、依赖版本差异

后端,取两边根 pom 的 properties:

| 依赖 | 上游 springboot2 3.6.9 | 本仓 1.2.3 | 说明 |
| --- | --- | --- | --- |
| spring-boot | 2.7.18 | 2.7.18 | 一致 |
| spring-cloud | 2021.0.9 | 2021.0.9 | 一致 |
| spring-cloud-alibaba | 2021.0.6.1 | 2021.0.6.1 | 一致 |
| tomcat / logback / spring-framework 覆盖版本 | 9.0.112 / 1.2.13 / 5.3.39 | 9.0.112 / 1.2.13 / 5.3.39 | 一致 |
| fastjson2 | 2.0.66 | 2.0.66 | 一致 |
| commons-io | 2.22.0 | 2.22.0 | 一致 |
| druid | 1.2.28 | 1.2.28 | 一致 |
| transmittable-thread-local | 2.14.5 | 2.14.5 | 一致 |
| poi / velocity / kaptcha / minio / fastdfs-client | 4.1.2 / 2.3 / 2.3.3 / 8.2.2 / 1.27.2 | 同左 | 一致 |
| jjwt | 0.13.0 | 0.9.1 | 上游 b758fd2f 升级,同时改了 `JwtUtils`,见候选 B17 |
| spring-boot-admin | 2.7.16 | 2.7.15 | 本仓 monitor 不用 Boot Admin,根 pom 里只是声明了版本,暂时不用管 |
| dynamic-datasource | 4.3.1 | 3.5.2 | 大版本不同,升级要单独验证,不建议顺手升 |
| pagehelper | 2.1.0 | 1.4.7(已注释) | 本仓用 MyBatis-Plus 分页,不需要跟 |
| 接口文档 | springdoc 1.6.9 | springfox 3.0.0 | 实现不同,不跟 |
| 本仓独有 | 无 | mybatis-plus 3.5.0、hutool 5.6.1、nacos 2.1.1、seata 1.5.1、lombok 1.18.22、oshi 6.1.2、阿里云短信 sdk 等 | 个性化依赖 |

前端,取两边 package.json:

| 依赖 | 上游 Vue2 3.6.9 | 本仓 | 说明 |
| --- | --- | --- | --- |
| axios | 0.30.3 | 0.30.3 | 一致 |
| core-js | 3.37.1 | 3.37.1 | 一致 |
| element-ui | 2.15.14 | 2.15.14 | 一致 |
| js-cookie | 3.0.1 | 3.0.8 | 本仓更新 |
| quill | 2.0.2 | 1.3.7 | 大版本不同,quill 2 的 api 有变化,要连 `Editor` 组件一起改,风险偏高 |
| vue-meta、eslint 相关 | 已删除 | 保留 | 上游 Vue2 仓库 429b749、5447a50 删掉的,本仓保留不影响功能 |
| vue-cron、vue-animate-number | 无 | 有 | 本仓 xxl-job 页面等用到 |

## 三、禁止覆盖路径表

跟上游同步时,下面这些路径只能手工对照着改,不能整文件覆盖。上游同名文件里没有租户相关逻辑,直接覆盖会把租户功能冲掉。

| 能力 | 路径 | 说明 |
| --- | --- | --- |
| 多租户、租户套餐 | `vctgo-modules/vctgo-system/src/main/java/com/vctgo/system/controller/SysTenantController.java`、`SysTenantPackageController.java`,同模块下 `domain/SysTenant.java`、`domain/SysTenantPackage.java`、`service/**/SysTenant*`、`mapper/SysTenant*.java`、`resources/mapper/system/SysTenantMapper.xml`、`SysTenantPackageMapper.xml` | 上游没有这些文件 |
| 多租户、租户套餐前端 | `vctgo-ui/src/views/system/tenant/`、`vctgo-ui/src/views/system/tenantpackage/`、`vctgo-ui/src/api/system/tenant.js`、`vctgo-ui/src/api/system/tenantpackage.js` | 上游没有 |
| 租户停用、到期不能登录 | `vctgo-auth/src/main/java/com/vctgo/auth/service/SysLoginService.java` | 登录时校验租户状态和租赁日期,并往线程里放租户 id |
| 租户信息传递 | `vctgo-common/vctgo-common-security/src/main/java/com/vctgo/common/security/interceptor/HeaderInterceptor.java`、`feign/FeignRequestInterceptor.java`、`service/TokenService.java`、`utils/SecurityUtils.java`,`vctgo-gateway/src/main/java/com/vctgo/gateway/filter/AuthFilter.java`,`vctgo-ui/src/utils/request.js` | token 里带租户和部门,feign 透传,前端请求头带 `tenant-id` |
| 租户字段 | `vctgo-common/vctgo-common-core/src/main/java/com/vctgo/common/core/web/domain/TenantEntity.java`,`vctgo-api/vctgo-api-system/src/main/java/com/vctgo/system/api/` 下带 tenantId 的实体和 `model/LoginUser.java` | 上游实体没有租户字段 |
| 登录日志租户 | `vctgo-auth/src/main/java/com/vctgo/auth/service/SysRecordLogService.java`,`vctgo-common/vctgo-common-log/src/main/java/com/vctgo/common/log/service/AsyncLogService.java` | 记录日志时写入租户 id |
| MyBatis-Plus 租户插件 | `vctgo-common/vctgo-common-mybatisplus/` 整个模块,各模块 mapper xml | 上游用原生 MyBatis 加 pagehelper,mapper 写法不一样 |
| 邮件、阿里云短信 | `vctgo-common/vctgo-common-message/`,`vctgo-api/vctgo-api-system/src/main/java/com/vctgo/system/api/domain/SmsResult.java` | 上游没有 |
| 自定义监控 | `vctgo-visual/vctgo-monitor/`,`vctgo-ui/src/views/monitor/sys/`、`server/`、`cache/`,`vctgo-ui/src/api/monitor/sys.js`、`server.js`、`cache.js`、`cacheinfo.js` | 上游 monitor 是 Boot Admin,不能覆盖 |
| xxl-job 和管理页 | `vctgo-modules/vctgo-job/`,`vctgo-ui/src/views/job/`、`vctgo-ui/src/api/job/` | 上游 job 是 Quartz,前端是 `views/monitor/job`,不能覆盖 |
| 文件 Local、FastDFS、MinIO | `vctgo-modules/vctgo-file/src/main/java/com/vctgo/file/controller/service/`、`config/MinioConfig.java` | 包路径和上游不同,本地文件返回地址也不同 |
| 注册配置中心 | `vctgo-register/` | 上游没有 |
| 单体示例 | `vctgo-demo/`、`vctgo-demo2/`、`vctgo-ui/src/views/demo/`、`vctgo-ui/src/api/demo/` | 上游没有 |
| 代码生成模板 | `vctgo-modules/vctgo-gen/src/main/resources/vm/` | 本仓模板是 MyBatis-Plus 写法,还处理了 tenant_id,不能直接套上游模板 |
| 接口文档 | `vctgo-common/vctgo-common-swagger/`,网关的 `SwaggerProvider`、`SwaggerHandler` | 本仓是 springfox,上游是 springdoc |
| 品牌 | 所有 `com.vctgo` 包名、`vctgo-ui/src/utils/vctgo.js`、`vctgo-ui/src/components/Vctgo/`、README、首页 | 不要被上游的 ruoyi 名字覆盖回去 |

另外,`SysUserController.getInfo` 这类两边都有、但本仓加了租户处理的文件,合并上游修改时也要逐段看,不要整文件替换。

## 四、可以拣选的上游修复候选

风险说明:低是改动小、不影响现有接口;中是涉及多个文件或者会改变现有行为;高是要改依赖或者配置。

### 后端

| 编号 | 上游提交 | 内容 | 本仓现状 | 适用性 | 风险 | 涉及个性化 |
| --- | --- | --- | --- | --- | --- | --- |
| B1 | 9fd449a3 | 注册接口后端校验注册开关 `sys.account.registerUser` | auth 的 `SysLoginService.register` 没有校验,不过它调用的 system 内部注册接口 `SysUserController.register` 已经校验了这个开关,`sql/vctgo_platform.sql` 里默认 false | 可以同步,属于提前拦截,本仓目前不会因此绕过开关 | 低 | 否 |
| B2 | 75f3275e、3dca02b3 | 角色禁用后权限和数据权限失效 | `SysPermissionServiceImpl` 没有判断角色状态,`DataScopeAspect` 也没有跳过禁用角色,角色查询 sql 没过滤 status | 适用 | 中,`DataScopeAspect` 本仓写法不同,要手工改 | 角色带租户,逻辑本身不受影响 |
| B3 | 1899a832 | getInfo 时权限变了就刷新缓存 | `SysUserController.getInfo` 直接查库返回,没有同步缓存里的 LoginUser | 适用 | 中,这个方法本仓加了租户名称返回 | 是,要保留 tenantName |
| B4 | 94e707bc | 数据库异常统一提示,不把 sql 错误返回前端 | `GlobalExceptionHandler` 没有处理 `DataAccessException` | 适用 | 低 | 否 |
| B5 | 79fcc75e | 角色权限字符、菜单权限标识加格式校验 | `SysRole`、`SysMenu` 没有 `@Pattern` | 适用 | 低,但已有数据里如果有不符合格式的,编辑时会报错 | 租户管理员角色的 role_key 要先看一下 |
| B6 | 3b373965 | 修改菜单时上级不能选自己或自己的子菜单 | `SysMenuController` 只判断了不能选自己 | 适用 | 低 | sys_menu 在租户忽略表里,不受影响 |
| B7 | 90e13e4a | 字典数据在同一类型内不能重复 | 字典数据新增修改没有查重 | 适用 | 低,已有重复数据时编辑会提示 | sys_dict_data 在租户忽略表里 |
| B8 | 04ed7d69 | 新增、修改部门时校验上级部门的数据权限 | `SysDeptController` 新增修改没有校验 parentId | 适用 | 低 | 部门受租户插件过滤 |
| B9 | e1073aad | xss 注解改用 `EscapeUtil.clean` 判断 | `XssValidator` 还是旧的正则写法 | 适用 | 低 | 否 |
| B10 | 0953a9c0、8984ecba | 登录成功后记录用户最后登录 ip 和时间 | `SysUser` 有 loginIp、loginDate 字段,但登录流程里没有更新 | 适用 | 低 | 否 |
| B11 | eb4bb2a1 | 默认上传后缀去掉 html、htm | `MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION` 里还有 html、htm | 适用 | 低,如果有业务依赖上传 html 会受影响 | 文件模块三种实现共用这个列表 |
| B12 | 92c6d218 | FastDFS、MinIO 上传出错时也关闭输入流 | `controller/service` 下两个实现还是旧写法,出错时流不会关闭 | 适用 | 低 | 是,文件模块路径不同,要手工改 |
| B13 | 90e13e4a | 上传类型判断由 `==` 改成 `Arrays.equals` | `FileUploadUtils` 还是用 `==` 比较数组 | 适用,只影响报错类型 | 低 | 是,路径不同 |
| B14 | 1cb262da | nginx 屏蔽 actuator 改用 `$uri` 判断 | `docker/nginx/conf/nginx.conf` 还是 `$request_uri` | 适用 | 低 | 否 |
| B15 | b45dc2ec | sql 关键字过滤增加 sleep、union、like 等 | `SqlUtil.SQL_REGEX` 还是旧的 | 适用 | 低到中,过滤变严可能误伤排序字段 | 否 |
| B16 | 2e009841 | fastjson 自动识别类型白名单去掉 org.springframework | `Constants.JSON_WHITELIST_STR` 还包含 org.springframework | 适用 | 中,redis 里如果存了 spring 包下的对象会反序列化失败 | 否 |
| B17 | b758fd2f | jjwt 升到 0.13.0,`JwtUtils` 改用新 api,密钥先做 SHA-512 | jjwt 0.9.1,`JwtUtils` 多了 `getDeptId` | 适用,但升级后签名密钥变了,所有已登录 token 失效 | 高 | 是,`getDeptId` 要保留 |
| B18 | 67b17da0 | 修改密码改成请求体传参,解决特殊字符密码修改失败 | `SysProfileController.updatePwd` 还是用普通参数,前端 `updateUserPwd` 用 params | 适用 | 低,前后端要一起改 | 否 |
| B19 | b304a411 | 用户归属部门可以修改为空 | `SysUserMapper.xml` 更新时 `deptId != null and deptId != 0` | 适用 | 低 | 否 |
| B20 | e6796c09 | 操作日志记录 DELETE 请求参数 | `LogAspect` 只处理 PUT、POST | 适用 | 低 | 否 |
| B21 | 049ba453 | 空指针异常时也能拿到错误信息 | `LogAspect` 直接用 `e.getMessage()` | 适用 | 低 | 否 |
| B22 | 91185005 | 代码生成同步数据库时更新 column_type | `GenTableColumnMapper.xml` 的 update 没有 column_type | 适用 | 低 | 是,2026-12-16 |
| B23 | adaa3e1d | 代码生成覆盖本地文件加开关 allowOverwrite | `GenController.genCode` 直接写本地,没有开关 | 适用 | 低,但默认不允许会改变现有行为,要在 nacos 配置里补 | 否 |
| B24 | 57fe1c66 | Excel 数值 .0 结尾的判断改成正则 | `ExcelUtil` 还是 `endsWith(".0")` | 适用 | 低 | 是,2026-12-16 |
| B25 | ad988d54 | Excel 统计行改成数值类型 | `ExcelUtil` 统计行还是写成格式化后的字符串 | 适用 | 低 | 是,2026-12-16 |
| B26 | 6c3b01c3 | Excel 注解支持 wrapText 换行 | 没有 | 可用,属于增强 | 低 | 是,2026-12-16 |
| B27 | b2685bf8 | Excel 多 sheet 导出 | 没有 | 可用,属于增强 | 低 | 否 |
| B28 | 5ee178c9 | Excel 字典数据转换支持 | 没有 | 可用,属于增强,涉及 `DictUtils`,本仓字典工具和上游差别较大 | 中 | 字典是租户忽略表 |
| B29 | 924ec0eb、3293e2fb、d29e49e2、8c49d541 | 初始密码修改提醒、密码更新周期、密码字符规则 | 本仓没有 pwd_update_date 字段和相关配置 | 可用,要加字段和 sys_config 数据 | 中 | getInfo 有租户处理 |
| B30 | 1d2c8378 | 文件防盗链 | 文件模块没有 `RefererFilter` | 可用,属于增强 | 中,默认开启会拦截直接访问文件的请求,本仓本地文件地址格式也不同 | 是 |
| B31 | c86bfa92、60c171c5 | 更换头像后删除旧头像 | 没有文件删除接口 | 可用,属于增强,三种文件实现都要加删除 | 中 | 是 |
| B32 | 3b499b13 | swagger 换成 springdoc | 本仓用 springfox | 暂不跟,改动大 | 高 | 是 |
| B33 | 493dee03 | 代码生成主子表关联查询方式调整 | 本仓 mapper 模板里没有主子表内容 | 不能直接搬,可作为处理 Gitee 主子表生成问题的参考 | 中 | 是,模板是 MyBatis-Plus 写法 |

### 前端

| 编号 | 上游 Vue2 仓库提交 | 内容 | 本仓现状 | 适用性 | 风险 | 涉及个性化 |
| --- | --- | --- | --- | --- | --- | --- |
| F1 | 62d2fa3、585f171 | 前端路由白名单支持通配符,`validate.js` 增加 `isPathMatch` | `permission.js` 用 `whiteList.indexOf(to.path)` 精确匹配,`validate.js` 没有 `isPathMatch` | 适用,网关后端白名单本来就支持通配 | 低 | 否 |
| F2 | f693938 | 上传文件名不能包含英文逗号 | `FileUpload`、`ImageUpload` 没有这个校验 | 适用 | 低 | 否 |
| F3 | 99e53f0 | 分配角色时禁用的角色不能勾选 | `user/authRole.vue` 没有 `checkSelectable` | 适用 | 低 | 否 |
| F4 | 0544b76 | 用户管理选择部门时过滤掉停用的部门 | `user/index.vue` 没有 `filterDisabledDept` | 适用 | 低 | 否 |
| F5 | 88dc92e | 快速点击页签刷新出现 404 | `plugins/tab.js` 没有判断 `/redirect/` | 适用 | 低 | 否 |
| F6 | 103e6c8 | 登录日志、操作日志时间检索不允许手动输入 | 两个页面的日期控件没有 `:editable="false"` | 适用 | 低 | 否 |
| F7 | e3d327c | 用户导入没选文件或格式不对时给出提示 | `submitFileForm` 直接提交 | 适用 | 低 | 是,2026-12-16 |
| F8 | 4b64cc6 | 参数键值改成多行文本 | 参数设置页还是单行输入 | 适用 | 低 | 否 |
| F9 | 11e451e | 防重复提交间隔可以按请求自定义 | `request.js` 间隔写死 1000 | 可用,属于增强 | 低 | 是,`request.js` 里有租户请求头 |
| F10 | b8a4b03 | 密码规则按配置 `sys.account.chrtype` 校验 | 没有 `passwordRule.js` | 依赖后端 B29 | 中 | 否 |
| F11 | 6e50a22 | quill 升到 2.0.2 | 1.3.7 | 可以做,要改 `Editor` 组件 | 中到高 | 否 |

统计一下,后端候选 33 条,其中 B32、B33 不建议直接搬或者不能直接搬;前端候选 11 条。安全相关、改动小的优先,比如 B4、B11、B14、B2、F1、F2。

### 已经包含或者不用跟的

- 网关白名单通配:本仓 `AuthFilter` 用 `StringUtils.matches`,底层是 `AntPathMatcher`,已经支持 `*`、`**`。上游说的白名单通配是前端路由白名单,就是 F1。
- 验证码校验:上游 af8d62e5 改成 uuid 为空提示「uuid不能为空」、缓存里没有才提示「验证码已失效」,本仓已经是这个逻辑。
- 白名单页面放行:上游 2eeb642f,本仓 8eadd2d 已经同步。
- 密码非法字符校验:上游 3fa4901d,本仓前端已经有同样的正则。
- 本仓 `RedisService` 里 `deleteCacheMapValue` 和 `keys` 两个方法顺序和上游不同,只是位置换了,内容一样。

## 五、后面怎么用

1. 按模块挑候选,先做安全和网关鉴权相关的,每次只改一类。
2. 改之前先看第三节的禁止覆盖路径,碰到这些文件只做手工合并。
3. 改完用 JDK8 编译相关模块,涉及前端的跑一次前端打包。
4. 上游有新版本时,更新对照仓库,再把新的修复补进第四节。
