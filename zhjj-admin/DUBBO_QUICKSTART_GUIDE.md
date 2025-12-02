# Admin模块 Dubbo 新手入门指南

> 📚 本指南面向初学者，通过admin模块的实际代码，帮助你快速理解和掌握Dubbo的使用

## 目录

- [一、什么是Dubbo？](#一什么是dubbo)
- [二、为什么要用Dubbo？](#二为什么要用dubbo)
- [三、Admin模块的Dubbo架构](#三admin模块的dubbo架构)
- [四、从0到1：创建一个Dubbo服务](#四从0到1创建一个dubbo服务)
- [五、实战演练：调用用户服务](#五实战演练调用用户服务)
- [六、常见问题解答](#六常见问题解答)
- [七、最佳实践](#七最佳实践)

---

## 一、什么是Dubbo？

### 1.1 生动比喻：快递服务系统

想象一下，你在经营一家电商平台：

```
传统方式（单体应用）：
你的仓库、客服、财务、物流全在一个大房间里
→ 房间越来越挤，谁也转不开身
→ 装修一个区域，整个房间都要停工

微服务方式（使用Dubbo）：
- 仓库独立：专门管理商品（对应 admin模块）
- 客服独立：专门处理咨询（对应 oa模块）
- 物流独立：专门配送包裹（对应 minio模块）

Dubbo就是这些独立房间之间的"对讲机系统"！
```

当客服需要查询用户信息时：
1. 客服拿起对讲机：**"仓库，请告诉我用户123的信息"** ← 这是**调用Dubbo服务**
2. 仓库收到请求，查询数据库：**"收到，查询中..."** ← 这是**服务提供方处理**
3. 仓库回复：**"用户123，张三，电话xxx"** ← 这是**返回响应**

### 1.2 Dubbo的核心角色

```
┌─────────────────────────────────────────────────────────────┐
│                         Dubbo架构图                          │
├─────────────────────────────────────────────────────────────┤
│                                                              │
│  ┌──────────────┐          ┌──────────────┐                │
│  │   消费者      │          │   提供者      │                │
│  │  (Consumer)  │          │  (Provider)  │                │
│  │              │          │              │                │
│  │ zhjj-oa模块  │          │ zhjj-admin   │                │
│  │ 需要用户数据  │          │ 提供用户服务  │                │
│  └──────┬───────┘          └──────┬───────┘                │
│         │                         │                        │
│         │ 1.调用服务               │ 2.注册服务              │
│         │                         │                        │
│         ▼                         ▼                        │
│  ┌──────────────────────────────────────┐                 │
│  │          Nacos注册中心                │                 │
│  │  记录所有服务的"电话簿"               │                 │
│  │  知道谁提供什么服务，在哪个地址       │                 │
│  └──────────────────────────────────────┘                 │
│                                                              │
└─────────────────────────────────────────────────────────────┘
```

**关键角色：**
- **Provider（服务提供者）**：就像餐厅的厨师，提供做菜服务
- **Consumer（服务消费者）**：就像顾客，点菜吃饭
- **Registry（注册中心）**：就像美团App，记录所有餐厅的地址和菜单
- **Monitor（监控中心）**：就像餐饮管理局，统计每家店的订单量

---

## 二、为什么要用Dubbo？

### 2.1 不用Dubbo的痛苦

假设你要从OA模块查询用户信息：

```java
// ❌ 没有Dubbo的黑暗时代
public class OaService {
    public void doSomething() {
        // 方式1：直接连admin模块的数据库？
        // → 破坏了数据隔离！admin改个表结构，你就炸了！

        // 方式2：HTTP接口调用？
        String url = "http://admin-server:9401/user/getUserById?id=123";
        String json = httpClient.get(url);
        // → 每个接口都要写一遍这些代码
        // → IP地址写死了，admin服务器换地址你要到处改
        // → 没有负载均衡，一台服务器扛不住
    }
}
```

### 2.2 使用Dubbo的幸福生活

```java
// ✅ 使用Dubbo后
public class OaService {

    @DubboReference(version = "1.0.0")  // 就这么简单！
    private SysUserFacadeService userService;

    public void doSomething() {
        // 像调用本地方法一样简单！
        SingleResponse<UserInfo> response = userService.getUserInfoByUserId("123");
        UserInfo user = response.getData();
        System.out.println("用户名：" + user.getRealname());

        // Dubbo自动帮你做了：
        // ✓ 去Nacos找admin服务在哪里
        // ✓ 序列化请求数据
        // ✓ 网络传输
        // ✓ 负载均衡（如果admin有多台服务器）
        // ✓ 反序列化响应数据
        // ✓ 超时处理、重试机制
    }
}
```

**Dubbo的核心优势：**
1. **透明化**：调用远程服务就像调用本地方法
2. **解耦**：服务之间只依赖接口，不依赖具体实现
3. **动态**：服务地址变化无感知，Nacos自动更新
4. **高可用**：负载均衡、服务降级、熔断保护

---

## 三、Admin模块的Dubbo架构

### 3.1 整体架构

```
┌─────────────────────────────────────────────────────────────────┐
│                         ZHJJ项目架构                             │
├─────────────────────────────────────────────────────────────────┤
│                                                                  │
│  ┌─────────────┐     ┌─────────────┐     ┌─────────────┐      │
│  │   zhjj-oa   │     │zhjj-minio   │     │ zhjj-smart  │      │
│  │   消费者1   │     │  消费者2    │     │   消费者3   │      │
│  └──────┬──────┘     └──────┬──────┘     └──────┬──────┘      │
│         │                   │                   │              │
│         └───────────────────┼───────────────────┘              │
│                             │                                  │
│                             ▼ 调用Dubbo接口                    │
│         ┌───────────────────────────────────────┐              │
│         │     zhjj-api (公共接口模块)           │              │
│         │  定义所有Dubbo服务接口和DTO           │              │
│         │                                        │              │
│         │  - SysUserFacadeService               │              │
│         │  - SysDeptFacadeService               │              │
│         │  - SysMenuFacadeService               │              │
│         │  - ...                                 │              │
│         └───────────────┬───────────────────────┘              │
│                         │ 接口定义                             │
│                         ▼ 实现                                 │
│         ┌───────────────────────────────────────┐              │
│         │     zhjj-admin (提供者模块)           │              │
│         │                                        │              │
│         │  ┌──────────────────────────────┐    │              │
│         │  │  Facade层（RPC入口）          │    │              │
│         │  │  SysUserFacadeServiceImpl     │    │              │
│         │  │  @DubboService 注册到Nacos    │    │              │
│         │  └───────────┬──────────────────┘    │              │
│         │              │调用                    │              │
│         │  ┌───────────▼──────────────────┐    │              │
│         │  │  Domain层（业务逻辑）         │    │              │
│         │  │  SysUserService              │    │              │
│         │  └───────────┬──────────────────┘    │              │
│         │              │调用                    │              │
│         │  ┌───────────▼──────────────────┐    │              │
│         │  │  Infrastructure层（数据访问）  │    │              │
│         │  │  SysUserMapper → MySQL       │    │              │
│         │  └──────────────────────────────┘    │              │
│         └───────────────────────────────────────┘              │
│                                                                  │
└─────────────────────────────────────────────────────────────────┘
```

### 3.2 目录结构详解

```
zhjj-admin/
├── src/main/java/cn/szhg/admin/
│   ├── facade/                          # ⭐ Dubbo服务实现层
│   │   ├── SysUserFacadeServiceImpl.java     # 用户服务实现
│   │   ├── SysDeptFacadeServiceImpl.java     # 部门服务实现
│   │   └── ...                               # 其他服务实现
│   │
│   ├── domain/                          # 领域层
│   │   ├── entity/                      # 实体类
│   │   │   ├── SysUser.java            # 用户实体
│   │   │   └── convertor/              # 实体转VO转换器
│   │   │       └── SysUserConvertor.java
│   │   └── service/                     # 业务服务
│   │       ├── SysUserService.java     # 用户业务接口
│   │       └── impl/
│   │           └── SysUserServiceImpl.java
│   │
│   └── infrastructure/                  # 基础设施层
│       └── mysql/
│           └── mapper/
│               └── SysUserMapper.java   # MyBatis数据访问
│
└── src/main/resources/
    └── application.yml                  # Dubbo配置

zhjj-common/zhjj-api/                    # ⭐ 公共接口模块
├── src/main/java/cn/szhg/api/admin/
│   ├── service/                         # Dubbo接口定义
│   │   ├── SysUserFacadeService.java   # 用户服务接口
│   │   └── ...
│   ├── request/                         # 请求DTO
│   │   ├── UserPageQueryRequest.java
│   │   └── ...
│   └── response/                        # 响应DTO
│       └── data/
│           ├── UserInfo.java
│           └── ...
```

**重要约定：**
1. **接口定义在 `zhjj-api`**：所有消费者都依赖这个模块
2. **实现在 `zhjj-admin`**：只有admin模块知道具体怎么实现
3. **DTO必须可序列化**：因为要在网络上传输

---

## 四、从0到1：创建一个Dubbo服务

让我们以 **SysUserFacadeService（用户服务）** 为例，看看完整的开发流程。

### 步骤1：定义接口（在 zhjj-api 模块）

```java
package cn.szhg.api.admin.service;

import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.base.response.SingleResponse;

/**
 * 用户信息管理服务接口
 *
 * 📝 注意事项：
 * 1. 接口定义在zhjj-api模块，所有服务都可以引用
 * 2. 参数和返回值必须可序列化
 * 3. 不要在接口中写业务逻辑
 */
public interface SysUserFacadeService {

    /**
     * 根据用户ID获取用户详细信息
     *
     * @param userId 用户唯一标识ID
     * @return 包含用户详细信息的响应对象
     */
    SingleResponse<UserInfo> getUserInfoByUserId(String userId);
}
```

### 步骤2：定义DTO（在 zhjj-api 模块）

```java
package cn.szhg.api.admin.response.data;

import lombok.Data;
import java.io.Serializable;

/**
 * 用户信息DTO
 *
 * ⚠️ 重要：必须实现Serializable接口！
 * 因为数据要在网络上传输，需要序列化成字节流
 */
@Data
public class UserInfo implements Serializable {

    private static final long serialVersionUID = 1L;  // 版本号

    private String userId;        // 用户ID
    private String realname;      // 真实姓名
    private String username;      // 用户名（关号）
    private String phone;         // 联系电话
    // ... 其他字段
}
```

**为什么要Serializable？**
```
调用方(OA)     →   网络传输   →   提供方(Admin)

UserInfo对象  →  序列化成字节流  →  反序列化成对象
[内存中的对象]  →  [01010101...]   →  [内存中的对象]
```

### 步骤3：实现服务（在 zhjj-admin 模块）

```java
package cn.szhg.admin.facade;

import cn.szhg.admin.domain.entity.SysUser;
import cn.szhg.admin.domain.service.SysUserService;
import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.base.response.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * 用户服务实现类
 *
 * 🎯 这是Dubbo服务的核心实现
 */
@DubboService(version = "1.0.0")  // ⭐ 关键注解：向Nacos注册服务
@RequiredArgsConstructor           // Lombok自动生成构造器注入
public class SysUserFacadeServiceImpl implements SysUserFacadeService {

    // 注入业务服务
    private final SysUserService sysUserService;

    @Override
    public SingleResponse<UserInfo> getUserInfoByUserId(String userId) {
        // ====== 第1步：查询数据库 ======
        SysUser sysUser = sysUserService.getById(userId);

        // ====== 第2步：判断用户是否存在 ======
        if (sysUser == null) {
            // 返回失败响应
            return SingleResponse.fail(AdminErrorCode.USER_NOT_EXIST);
        }

        // ====== 第3步：实体转VO ======
        UserInfo userInfo = convertToUserInfo(sysUser);

        // ====== 第4步：返回成功响应 ======
        return SingleResponse.of(userInfo);
    }

    /**
     * 实体转VO
     * Entity（数据库对象）→ VO（传输对象）
     */
    private UserInfo convertToUserInfo(SysUser entity) {
        UserInfo vo = new UserInfo();
        vo.setUserId(entity.getId());
        vo.setRealname(entity.getRealname());
        vo.setUsername(entity.getUsername());
        vo.setPhone(entity.getPhone());
        return vo;
    }
}
```

**关键点解析：**

1. **@DubboService 注解**
```java
@DubboService(
    version = "1.0.0",        // 服务版本号（重要！消费者要匹配）
    timeout = 3000,           // 超时时间（毫秒）
    retries = 2,              // 失败重试次数
    loadbalance = "random"    // 负载均衡策略
)
```

2. **为什么要分层？**
```
Facade层（SysUserFacadeServiceImpl）
  职责：RPC入口，参数校验，VO转换
  ↓ 调用
Domain层（SysUserService）
  职责：业务逻辑，事务控制
  ↓ 调用
Infrastructure层（SysUserMapper）
  职责：数据库操作
```

3. **响应格式统一**
```java
// 成功响应
SingleResponse.of(data);

// 失败响应
SingleResponse.fail(errorCode, errorMessage);

// 响应结构
{
  "success": true,
  "data": { ... },
  "responseCode": "200",
  "responseMessage": "操作成功"
}
```

---

## 五、实战演练：调用用户服务

现在我们从另一个模块（如 zhjj-smart-brain）调用admin的用户服务。

### 方式1：通过配置类注入（推荐）

```java
package cn.szhg.smartbrain.infrastructure.config;

import cn.szhg.api.admin.service.SysUserFacadeService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Dubbo服务消费配置
 */
@Configuration
public class DubboConfig {

    /**
     * 引用admin模块的用户服务
     */
    @DubboReference(
        version = "1.0.0",      // ⚠️ 必须与提供方的version一致
        timeout = 10000,        // 超时10秒
        check = false           // 启动时不检查服务是否可用（开发环境建议false）
    )
    private SysUserFacadeService sysUserFacadeService;

    @Bean
    public SysUserFacadeService sysUserFacadeService() {
        return sysUserFacadeService;
    }
}
```

**在业务代码中使用：**

```java
package cn.szhg.smartbrain.service;

import cn.szhg.api.admin.response.data.UserInfo;
import cn.szhg.api.admin.service.SysUserFacadeService;
import cn.szhg.base.response.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BrainService {

    // 注入Dubbo服务（就像注入普通Spring Bean）
    private final SysUserFacadeService userFacadeService;

    public void analyzeUserBehavior(String userId) {
        // ====== 调用远程服务 ======
        SingleResponse<UserInfo> response = userFacadeService.getUserInfoByUserId(userId);

        // ====== 判断调用是否成功 ======
        if (!response.isSuccess()) {
            System.err.println("查询用户失败：" + response.getResponseMessage());
            return;
        }

        // ====== 获取数据 ======
        UserInfo user = response.getData();
        System.out.println("用户姓名：" + user.getRealname());
        System.out.println("用户关号：" + user.getUsername());

        // ====== 继续你的业务逻辑 ======
        // ...
    }
}
```

### 方式2：直接注入（简单场景）

```java
@Service
public class SimpleService {

    @DubboReference(version = "1.0.0")
    private SysUserFacadeService userFacadeService;  // 直接注入

    public void doSomething() {
        SingleResponse<UserInfo> response = userFacadeService.getUserInfoByUserId("123");
        // ...
    }
}
```

### 完整调用流程图

```
┌────────────────────────────────────────────────────────────────┐
│                     Dubbo调用完整流程                           │
├────────────────────────────────────────────────────────────────┤
│                                                                 │
│  1️⃣ 调用方(zhjj-smart-brain)                                   │
│     ┌─────────────────────────────────────┐                   │
│     │ userFacadeService.getUserInfo("123")│                   │
│     └──────────────┬──────────────────────┘                   │
│                    │                                           │
│                    ▼                                           │
│  2️⃣ Dubbo框架                                                  │
│     ┌─────────────────────────────────────┐                   │
│     │ • 查询Nacos：admin服务在哪里？      │                   │
│     │   → 找到：192.168.1.100:20880      │                   │
│     │ • 序列化参数："123"                 │                   │
│     │ • 选择负载均衡策略                  │                   │
│     └──────────────┬──────────────────────┘                   │
│                    │                                           │
│                    ▼ 网络传输                                  │
│  3️⃣ 提供方(zhjj-admin)                                         │
│     ┌─────────────────────────────────────┐                   │
│     │ SysUserFacadeServiceImpl            │                   │
│     │  ├─ 调用 SysUserService             │                   │
│     │  ├─ 查询数据库                       │                   │
│     │  ├─ 封装响应对象                     │                   │
│     │  └─ 返回 SingleResponse<UserInfo>  │                   │
│     └──────────────┬──────────────────────┘                   │
│                    │                                           │
│                    ▼ 网络传输                                  │
│  4️⃣ Dubbo框架                                                  │
│     ┌─────────────────────────────────────┐                   │
│     │ • 反序列化响应数据                   │                   │
│     │ • 返回给调用方                       │                   │
│     └──────────────┬──────────────────────┘                   │
│                    │                                           │
│                    ▼                                           │
│  5️⃣ 调用方收到结果                                             │
│     ┌─────────────────────────────────────┐                   │
│     │ UserInfo user = response.getData()  │                   │
│     └─────────────────────────────────────┘                   │
│                                                                 │
└────────────────────────────────────────────────────────────────┘
```

---

## 六、常见问题解答

### Q1: 报错 "No provider available"

```
错误信息：
No provider available from registry localhost:8848 for service
cn.szhg.api.admin.service.SysUserFacadeService on consumer ...
```

**原因分析：**
```
消费者：你好Nacos，请给我SysUserFacadeService的地址
Nacos：   我这里没有这个服务啊！
```

**解决方案：**

1. **检查提供方是否启动**
```bash
# 确保 zhjj-admin 服务已启动
ps aux | grep zhjj-admin
```

2. **检查版本号是否一致**
```java
// 提供方
@DubboService(version = "1.0.0")  // ← 这里是 1.0.0

// 消费方
@DubboReference(version = "1.0.0")  // ← 这里也必须是 1.0.0
```

3. **检查Nacos配置**
```yaml
# application.yml
spring:
  cloud:
    nacos:
      discovery:
        server-addr: localhost:8848  # Nacos地址要正确
```

4. **登录Nacos控制台查看**
```
浏览器打开：http://localhost:8848/nacos
进入"服务管理" → "服务列表"
查看是否有 providers:cn.szhg.api.admin.service.SysUserFacadeService
```

---

### Q2: 调用超时怎么办？

```
错误信息：
Invoke remote method timeout. method: getUserInfoByUserId,
provider: ..., cause: Waiting server-side response timeout...
```

**原因：** 服务处理时间超过了设置的超时时间（默认3秒）

**解决方案：**

```java
// 方案1：增加超时时间（适合复杂查询）
@DubboReference(
    version = "1.0.0",
    timeout = 30000  // 改为30秒
)
private SysUserFacadeService userFacadeService;

// 方案2：提供方设置超时（优先级更高）
@DubboService(
    version = "1.0.0",
    timeout = 30000  // 提供方知道自己需要多久
)
public class SysUserFacadeServiceImpl implements SysUserFacadeService {
    // ...
}

// 方案3：异步调用（适合不需要立即结果的场景）
CompletableFuture<SingleResponse<UserInfo>> future =
    RpcContext.getContext().asyncCall(() ->
        userFacadeService.getUserInfoByUserId("123")
    );
```

---

### Q3: 数据传输失败 "Failed to encode"

```
错误信息：
Failed to encode request data.
Cause: java.io.NotSerializableException: cn.szhg.api.admin.response.data.UserInfo
```

**原因：** DTO类没有实现 `Serializable` 接口

**解决方案：**

```java
// ❌ 错误写法
@Data
public class UserInfo {  // 没有实现Serializable
    private String userId;
    // ...
}

// ✅ 正确写法
@Data
public class UserInfo implements Serializable {  // 实现Serializable
    private static final long serialVersionUID = 1L;  // 添加版本号
    private String userId;
    // ...
}
```

---

### Q4: 如何调试Dubbo调用？

**方法1：查看Dubbo日志**

```yaml
# application.yml
logging:
  level:
    org.apache.dubbo: DEBUG  # 开启Dubbo详细日志
```

**方法2：使用Dubbo Admin控制台**

```bash
# 启动Dubbo Admin（可视化管理工具）
docker run -d \
  --name dubbo-admin \
  -p 8080:8080 \
  -e admin.registry.address=nacos://localhost:8848 \
  apache/dubbo-admin

# 访问：http://localhost:8080
```

**方法3：断点调试**

```java
// 在Facade实现类打断点
@DubboService(version = "1.0.0")
public class SysUserFacadeServiceImpl implements SysUserFacadeService {

    @Override
    public SingleResponse<UserInfo> getUserInfoByUserId(String userId) {
        // 👈 在这里打断点，可以看到参数和调用栈
        SysUser user = sysUserService.getById(userId);
        // ...
    }
}
```

---

### Q5: 批量调用如何优化？

**❌ 错误示例：N次RPC调用**

```java
// 查询100个用户，会调用100次RPC！
List<String> userIds = Arrays.asList("1", "2", "3", ..., "100");
List<UserInfo> users = new ArrayList<>();

for (String userId : userIds) {
    SingleResponse<UserInfo> response = userFacadeService.getUserInfoByUserId(userId);
    users.add(response.getData());
}
// 网络开销巨大，性能极差！
```

**✅ 正确示例：1次RPC调用**

```java
// 使用批量查询接口，只调用1次RPC
List<String> userIds = Arrays.asList("1", "2", "3", ..., "100");
MultiResponse<UserInfo> response = userFacadeService.getUserInfoByUserIds(userIds);
List<UserInfo> users = response.getData();
// 性能提升100倍！
```

**最佳实践：**
- 提供批量查询接口（如 `getUserInfoByUserIds`）
- 避免在循环中调用RPC
- 使用缓存减少远程调用

---

## 七、最佳实践

### 7.1 接口设计原则

```java
// ✅ 好的接口设计
public interface SysUserFacadeService {

    // 1. 单一职责：一个方法只做一件事
    SingleResponse<UserInfo> getUserInfoByUserId(String userId);

    // 2. 提供批量接口：减少RPC调用次数
    MultiResponse<UserInfo> getUserInfoByUserIds(List<String> userIds);

    // 3. 支持分页：避免一次返回太多数据
    PageResponse<UserInfo> pageQuery(UserPageQueryRequest request);

    // 4. 参数对象化：方便扩展
    SingleResponse<UserInfo> queryUser(UserQueryRequest request);
}

// ❌ 不好的设计
public interface BadService {

    // ❌ 返回数据库实体：暴露了内部实现
    SysUser getUserById(String id);

    // ❌ 参数过多：难以维护
    List<User> query(String name, String phone, String dept, Integer age, ...);

    // ❌ 返回太多数据：没有分页
    List<UserInfo> getAllUsers();  // 如果有100万用户呢？
}
```

### 7.2 响应格式统一

```java
// 统一的响应格式
public class BaseResponse<T> {
    private boolean success;         // 是否成功
    private T data;                  // 数据
    private String responseCode;     // 响应码
    private String responseMessage;  // 响应消息
}

// 使用示例
SingleResponse<UserInfo> response = userFacadeService.getUserInfoByUserId("123");

if (response.isSuccess()) {
    UserInfo user = response.getData();
    // 处理数据
} else {
    // 处理错误
    log.error("查询失败：{}", response.getResponseMessage());
}
```

### 7.3 异常处理

```java
// Facade层统一异常处理（由 FacadeAspect 自动完成）
@DubboService(version = "1.0.0")
public class SysUserFacadeServiceImpl implements SysUserFacadeService {

    @Override
    public SingleResponse<UserInfo> getUserInfoByUserId(String userId) {
        try {
            // 业务逻辑
            SysUser user = sysUserService.getById(userId);
            if (user == null) {
                return SingleResponse.fail(AdminErrorCode.USER_NOT_EXIST);
            }
            return SingleResponse.of(convertToUserInfo(user));

        } catch (BizException e) {
            // 业务异常：返回业务错误码
            return SingleResponse.fail(e.getErrorCode(), e.getMessage());

        } catch (Exception e) {
            // 系统异常：记录日志，返回系统错误
            log.error("查询用户失败", e);
            return SingleResponse.fail("SYSTEM_ERROR", "系统错误，请稍后重试");
        }
    }
}
```

### 7.4 性能优化技巧

```java
// 技巧1：使用缓存
@Service
public class UserServiceWithCache {

    @DubboReference(version = "1.0.0")
    private SysUserFacadeService userFacadeService;

    @Cacheable(value = "user", key = "#userId")
    public UserInfo getUserInfo(String userId) {
        return userFacadeService.getUserInfoByUserId(userId).getData();
    }
}

// 技巧2：并行调用
public List<UserInfo> batchGetUsers(List<String> userIds) {
    return userIds.parallelStream()
        .map(id -> userFacadeService.getUserInfoByUserId(id))
        .filter(SingleResponse::isSuccess)
        .map(SingleResponse::getData)
        .collect(Collectors.toList());
}

// 技巧3：设置合理的超时和重试
@DubboReference(
    version = "1.0.0",
    timeout = 5000,    // 5秒超时
    retries = 1,       // 失败重试1次（查询接口可以重试）
    cluster = "failfast"  // 快速失败（不重试）
)
```

---

## 八、实战任务：自己实现一个Dubbo服务

现在轮到你了！尝试在admin模块中添加一个新的Dubbo服务。

### 任务：实现部门人数统计服务

**需求：** 查询指定部门下有多少用户

**步骤：**

1. **在 zhjj-api 定义接口**

```java
package cn.szhg.api.admin.service;

import cn.szhg.base.response.SingleResponse;

public interface SysDeptStatFacadeService {

    /**
     * 统计部门人数
     * @param deptId 部门ID
     * @return 人数
     */
    SingleResponse<Long> countUsersByDeptId(String deptId);
}
```

2. **在 zhjj-admin 实现服务**

```java
package cn.szhg.admin.facade;

import cn.szhg.admin.domain.service.SysUserDeptService;
import cn.szhg.api.admin.service.SysDeptStatFacadeService;
import cn.szhg.base.response.SingleResponse;
import lombok.RequiredArgsConstructor;
import org.apache.dubbo.config.annotation.DubboService;

@DubboService(version = "1.0.0")
@RequiredArgsConstructor
public class SysDeptStatFacadeServiceImpl implements SysDeptStatFacadeService {

    private final SysUserDeptService userDeptService;

    @Override
    public SingleResponse<Long> countUsersByDeptId(String deptId) {
        Long count = userDeptService.countByDeptId(deptId);
        return SingleResponse.of(count);
    }
}
```

3. **在其他模块调用**

```java
@Service
public class TestService {

    @DubboReference(version = "1.0.0")
    private SysDeptStatFacadeService deptStatService;

    public void test() {
        SingleResponse<Long> response = deptStatService.countUsersByDeptId("dept-001");
        System.out.println("部门人数：" + response.getData());
    }
}
```

---

## 九、总结

### 核心要点回顾

1. **Dubbo是什么？**
   - 微服务之间的"对讲机"，让远程调用像本地调用一样简单

2. **三个关键角色**
   - Provider（提供者）：@DubboService 注解
   - Consumer（消费者）：@DubboReference 注解
   - Registry（注册中心）：Nacos

3. **开发流程**
   - 在 zhjj-api 定义接口和DTO
   - 在 zhjj-admin 实现接口（@DubboService）
   - 在其他模块注入使用（@DubboReference）

4. **注意事项**
   - DTO必须实现Serializable
   - 版本号要一致
   - 使用统一的响应格式
   - 提供批量查询接口

### 学习路线建议

```
初级（你现在的位置）：
✓ 理解Dubbo基本概念
✓ 能调用现有服务
✓ 能实现简单的Dubbo服务

中级（下一步）：
→ 理解负载均衡策略
→ 掌握服务降级和熔断
→ 性能优化和监控

高级（进阶）：
→ Dubbo源码阅读
→ 自定义Filter和Router
→ 分布式事务处理
```

---

## 十、参考资料

- 📖 **Dubbo官方文档**: https://dubbo.apache.org/zh/
- 📖 **Nacos官方文档**: https://nacos.io/zh-cn/docs/
- 📁 **项目CLAUDE.md**: 查看项目架构详细说明
- 💬 **遇到问题？** 在团队群里提问，我们一起进步！

---

**🎉 恭喜你完成了Dubbo入门学习！**

现在你已经掌握了Dubbo的基本使用，可以开始实际开发了。记住：
- 先看现有代码模仿
- 遇到问题先Google/问AI
- 多写多练，熟能生巧

祝你编码愉快！💪
