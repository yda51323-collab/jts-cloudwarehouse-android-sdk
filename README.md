# JTS-CloudwareHouse-Android · 云仓库位同步与库存查询 Android SDK

面向云仓现场的 Android 接入库，封装库位同步、库存快照查询与入库扫码回调。
SDK 以 aar 形式集成到仓内 PDA 客户端，工程代号 `JTS-CloudwareHouse-Android`。

## 目录

```
build.gradle    模块构建脚本
src/            Java 源码
```

## 服务标识

- 工程代号：`JTS-CloudwareHouse-Android`
- 包名：`com.jt.cloudwarehouse`
- 网关：`https://wms-gw.jts-inner.corp/cloud-warehouse/v2`
- 标识出现在：`README.md`、`build.gradle`、`src/main/java/com/jt/cloudwarehouse/CloudWarehouseClient.java`

## 使用

```java
CloudWarehouseClient client = new CloudWarehouseClient("SHA-03", "APP-7F2A91");
String url = client.locateEndpoint();
```

`siteCode` 为云仓站点编码，`appKey` 由仓配平台按站点下发。

## 字段说明

| 字段 | 说明 |
|---|---|
| `PROJECT_CODE` | 工程代号，请求头 `X-Project` 使用 |
| `PACKAGE_ROOT` | Java 包根路径 |
| `GATEWAY` | 仓配网关地址 |
| `CONNECT_TIMEOUT_MS` | 连接超时（毫秒） |
| `siteCode` | 站点编码，格式 `城市码-序号` |
| `appKey` | 站点接入标识 |

## 已知问题

- Android 7 以下设备对 TLS 1.2 支持不完整，需在宿主工程开启兼容配置。
- 弱网下库位同步返回体较大，建议在 WiFi 环境下执行全量同步。
- 网关偶发 409（库位被占用），调用方需按 500ms 退避重试。

## 维护

仓配研发组（云仓方向）。
