# 短信客户端后端

本仓库提供短信客户端所需的登录鉴权、客户身份关联、短信账号与协议配置、签名和模板报备、发送任务、路由、黑白名单、回执及发送统计功能。唯一启动端为 `digital-web/digital-web-unit`，默认端口为 7091。

仓库不再包含财务模块、销售与采购订单、账单、合同、发票、应收应付、收付款和核销，以及账号/通道余额、充值、单价、扣费和结算实现。账号和通道创建参数不再接收计费类型、扣费类型及运营商单价，账号响应不再返回余额；短信长度、分段及发送数量统计仍用于短信处理。

客户企业信息接口使用 `/customer/partner`，原 `/finance/partner` 仅作为相同客户信息接口的兼容地址，不包含财务功能。原订单、账单接口已移除，前端需删除对应入口。

## 安装与运行

1. 安装 Java 8、Maven，准备 MySQL、Redis 和所需数据库表。
2. 参考 `.env.example` 在本地配置环境变量；`.env.local` 等本地配置不会提交到 Git。
3. 必填连接配置为 `DB_URL`、`DB_USERNAME`、`DB_PASSWORD`、`REDIS_HOST`、`DRUID_USERNAME`、`DRUID_PASSWORD`。
4. 加密功能使用 `SM2_PUBLIC_KEY`、`SM2_PRIVATE_KEY`、`SM2_SIGN_PUBLIC_KEY`、`SM2_SIGN_PRIVATE_KEY`、`SM4_KEY`，不提供源码默认值。连接历史数据库时必须沿用原密钥，不能直接更换。
5. 既有本地密钥保存在被 Git 忽略的 `.env.crypto.local` 中，可通过 `set -a; source .env.crypto.local; set +a` 导入当前终端；该文件不会自动加载，也不会上传。
6. 构建：`mvn -DskipTests clean package`。启动 `digital-web/digital-web-unit`。
7. 文件存储、系统验证码短信等服务还依赖数据库系统配置，需在实际部署环境中单独配置。

本仓库以清理后的短信客户端代码作为新的历史起点。源码调整不会删除现有数据库中的财务表或历史数据。

## 验证

- 编译全部模块及本地已有测试：`mvn -DskipTests clean test-compile`。
- `digital-web/digital-web-unit/src/test/` 仅在本地保留，已加入 Git 忽略规则，不随仓库分发。
- 本地已有测试文件时，可运行不连接数据库的账号与通道回归测试：`mvn -pl digital-web/digital-web-unit -am -Dtest=SmsClientAccountTest,SmsGatewayConfigurationTest -Dsurefire.failIfNoSpecifiedTests=false test`。
- 本地 `SmsSendTest` 依赖真实数据库，运行前请准备独立测试环境。
