# 高校学生活动全流程管理系统

管理员登录后可以创建、筛选、发布和删除活动，并查看报名与签到。参与者不用注册，扫描海报二维码即可报名，扫描现场签到码并输入手机号即可签到。

## 技术

- Java 21
- Spring Boot
- MyBatis
- MySQL 8.0
- HTML、CSS、JavaScript

## 本地运行

1. 安装 JDK 21 和 MySQL 8.0。
2. 创建数据库 activity_db，并导入活动、管理员、报名、签到四张表。
3. 打开 src/main/resources/application.properties，把数据库密码改成自己电脑上的 MySQL 密码。不要把真实密码提交到 GitHub。
4. 用 IDEA 打开项目，运行 ActivityapiApplication。
5. 浏览器访问 http://localhost:8080 。

管理员测试账号：

- 用户名：admin
- 密码：123456

## 页面

- /：管理员登录。
- /admin.html：活动管理、筛选、发布、报名名单和签到码。
- /poster.html?id=活动编号：宣传海报和报名二维码。
- /signup.html?id=活动编号：填写姓名、手机号和学院报名。
- /checkin.html?id=活动编号：输入手机号签到。

活动附件 PDF 上传后保存在项目目录的 uploads/。这个文件夹已被 .gitignore 忽略。

## 让其他电脑和手机访问

程序运行在本机时，其他人不能直接打开 localhost。先保持 IDEA 中的程序运行，再选择下面一种方式生成临时公网地址。

### cpolar

在另一个 PowerShell 窗口执行：

    cpolar http 8080

状态变为 online 后，复制 Forwarding 里的 https://……cpolar.cn。

### Cloudflare

进入 cloudflared.exe 所在的文件夹，执行：

    .\cloudflared.exe tunnel --url http://localhost:8080

复制窗口里出现的 https://……trycloudflare.com。如果出现 status 429，说明免费隧道暂时被拒绝，等一段时间后再试，或者改用 cpolar。

生成地址后：

1. 不要关闭 IDEA，也不要关闭生成地址的窗口。
2. 在电脑浏览器中打开这个 https 地址，不要打开 localhost。
3. 进入活动海报，让二维码重新生成。二维码里必须包含该 https 地址。
4. 其他电脑和手机扫描新二维码。微信若提示在浏览器中打开，选择系统浏览器。

免费地址在命令重新执行或电脑重启后通常会变化。地址变化后，要重新打开海报并生成二维码。
