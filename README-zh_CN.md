# Shield Java SDK

Shield Java Client SDK提供简单的API来访问风控服务。

本快速入门指南将向你展示如何安装客户端SDK并执行示例java程序。

## 最低需求
Java 1.8或更高版本:

* [OracleJDK 8.0](https://www.oracle.com/technetwork/java/javase/downloads/jdk8-downloads-2133151.html)
* [OpenJDK8.0](https://openjdk.java.net/install/)

## 使用maven
```xml
<dependency>
    <groupId>com.gentel.shield</groupId>
    <artifactId>shield</artifactId>
    <version>0.2.0</version>
</dependency>
```

## 使用gradle
```groovy
dependencies {
    implementation 'com.gentel.shield:shield:0.2.0'
}
```

## 快速入门示例
本示例程序展示了如何使用Shield SDK发送风控请求并获取响应。

你需要有以下参数才能使用服务：

| 参数     | 说明 |
| :------- | :------------ |
| BaseURL | 服务的URL |
| API Key  | API key用于身份验证  |

#### ShieldExample.java

```java
import com.gentel.shield.ShieldClient;
import com.gentel.shield.core.ShieldRequest;
import com.gentel.shield.core.ShieldResponse;

public class ShieldExample {
    public static void main(String[] args) {
        try {
            // 创建Shield客户端实例
            ShieldClient client = ShieldClient.builder()
                .baseUrl("https://shield.gentel.com/api/shield/v1/")
                .apikey("your-api-key")
                .build();

            // 构建请求
            ShieldRequest request = ShieldRequest.builder()
                .Modal(Modal.TEXT)
                .format(Format.PLAIN)
                .content("Test Content")
                .role(Role.USER)

            // 发送请求并获取响应
            ShieldResponse response = client.Detect(request);
            
            // 处理响应
            System.out.println("Sanitized Content: " + response.getSanitized());
            System.out.println("Risk List: " + response.getRisks());
            
        } catch(Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
        }
    }
}
```

## API文档

以下是主要API类的说明：

### ShieldClient
主要的客户端类，用于发送风控请求：
* `Detect` -  风险检测
* `TextDetect` - 文本风险检测
* `ImageDectect` - 图像风险检测

### 核心类
* `ShieldRequest` - 请求对象
* `ShieldResponse` - 响应对象
* `HttpRiskEvent` - 风险事件对象
* `Risk` - 风险详情对象

### 数据模型
* `RiskLevel` - 风险等级枚举
* `Format` - 格式枚举
* `Role` - 角色枚举
* `Modal` - 验证方式枚举

## 完整示例

SDK提供了以下示例代码：

* [基础风控检查](examples/ShieldExample.java)

## 异常处理

SDK定义了以下异常类型：

* `ShieldException` - SDK异常基类
* `BadRequestException` - 请求参数错误
* `ServerException` - 服务端错误
* `ConnectionException` - 网络连接错误

## 了解更多
* [Shield API文档](https://api.shield.com/docs)
* [开发者指南](https://shield.com/docs/guide)
* [常见问题](https://shield.com/docs/faq)
