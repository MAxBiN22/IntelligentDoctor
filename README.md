# 智慧校医 IntelligentDoctor

智慧校医三端源码公开版本，包含小程序、业务后端和管理端。

| 目录 | 内容 |
| --- | --- |
| `IntelligentDoctor2/` | uni-app 小程序，包含预约、健康科普、论坛、消息与药房等页面 |
| `WeChatApplet/` | Spring Boot 业务后端 |
| `wx-management/` | 基于 RuoYi-Vue 的管理端后端及 `ruoyi-ui/` 管理界面 |
| `database/` | 仅表结构的 SQL，不含真实数据和初始化账号 |

## 配置与运行

公开版本已移除原部署地址、AppID、第三方 API 密钥、数据库密码和固定私钥，原 Git 历史不包含在本仓库中。

1. 安装 Java 8、Maven、Node.js、MySQL、Redis；小程序使用 HBuilderX 和微信开发者工具。
2. 在自己的数据库中导入 `database/` 的表结构。没有附带患者、用户或管理员账号数据；角色、菜单与初始管理员需自行准备并设置独立密码。
3. 参考 `.env.example`，在启动进程的环境变量中设置实际配置。该文件只用于说明，Spring Boot 不会自动读取它；不要把真实值写回仓库。
4. 在 `WeChatApplet/` 执行 `mvn -DskipTests package`，然后运行生成的业务后端 JAR。默认端口为 8081。
5. 在 `wx-management/` 执行 `mvn -DskipTests package`，然后运行 `ruoyi-admin/target/` 下的管理后端 JAR。默认端口为 8080。
6. 在 `wx-management/ruoyi-ui/` 安装依赖并执行 `npm run dev`。公开 `.env.*` 只含页面标题和相对接口路径。
7. 在 HBuilderX 导入 `IntelligentDoctor2/`，安装依赖，配置自己的小程序 AppID 和 `config.js` 中的公开服务地址，再运行至开发者工具。`localhost` 是占位配置，真机需换成自己可访问的地址。

环境变量分组：`APP_*` 用于业务后端；`ADMIN_*` 用于管理后端；`WECHAT_APP_ID` / `WECHAT_APP_SECRET` 用于微信登录；`REDIS_*` 用于管理后端 Redis。JWT 密钥必须自行生成并妥善保管，不要在两套后端间复用。

## 第三方语音与 AI

原小程序直接签名访问第三方服务的流程在此公开副本中已禁用。页面会提示未配置服务，第三方语音和 AI 无法直接使用。若要恢复，请先实现带登录鉴权、限流和配额的后端代理，在服务端保存密钥；不要把私有密钥放入前端 `.env`、页面或打包产物。

管理端的默认登录账号和密码已清空，“记住密码”及对应固定 RSA 私钥已移除。

## 发布验证

业务后端和管理后端通过 Maven 编译打包（跳过依赖外部服务的运行测试），管理界面通过生产构建，修改过的小程序脚本通过语法检查。管理界面的旧版 Webpack 在本次 Node.js 24 环境下通过进程变量 `NODE_OPTIONS=--openssl-legacy-provider` 完成构建。未使用真实微信账号、数据库或第三方服务执行端到端测试。

发布源码与首个 Git 提交使用 Gitleaks 扫描；另核查了原密钥引用、个人信息字段与 SQL 数据语句。扫描不替代后续代码审查；后续提交前仍需检查新增配置和数据。

## 数据与许可证

本仓库不含真实患者资料、问诊记录、数据库导出数据、上传文件、日志、证书、收款二维码、开发者本机设置或构建产物。示例联系方式已替换。

管理后台基于 RuoYi-Vue，其 MIT 许可证保留于 `wx-management/LICENSE`。`uni_modules/` 中第三方组件的原始许可证声明应继续保留。仓库未替自有业务代码指定额外许可证。
