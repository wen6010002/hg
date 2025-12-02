# ZHJJ Admin 模块开发指南

## 目录
1. [模块概述](#模块概述)
2. [模块结构](#模块结构)
3. [数据模型详解](#数据模型详解)
4. [开发层次架构](#开发层次架构)
5. [新手开发实战](#新手开发实战)
6. [常见开发场景](#常见开发场景)
7. [最佳实践](#最佳实践)
8. [常见问题](#常见问题)

---

## 模块概述

### 什么是 Admin 模块？

`zhjj-admin` 是智慧纪检系统的**用户权限管理核心模块**，负责管理系统中的：
- 用户信息（User）
- 角色信息（Role）
- 权限信息（Permission）
- 菜单信息（Menu）
- 部门信息（Department）
- 以及它们之间的关联关系

### 模块定位

Admin 模块是一个**微服务**，通过 **Dubbo RPC** 对外提供服务。其他业务模块需要用户、角色、权限等信息时，都会通过 Dubbo 调用 Admin 模块的服务。

### 技术栈

- **Spring Boot 3.2.2**：应用框架
- **MyBatis Plus 3.5.5**：ORM 框架
- **Dubbo 3.2.10**：RPC 框架
- **Nacos**：服务注册与配置中心
- **MapStruct 1.6.0**：对象映射工具
- **Lombok**：简化代码
- **MySQL**：数据存储

---

## 模块结构

### 目录结构详解

```
zhjj-admin/
├── src/main/java/cn/szhg/admin/
│   ├── ZhjjAdminApplication.java          # Spring Boot 启动类
│   │
│   ├── domain/                             # 领域层（核心业务）
│   │   ├── entity/                         # 实体类
│   │   │   ├── SysUser.java                # 用户实体
│   │   │   ├── SysRole.java                # 角色实体
│   │   │   ├── SysPermission.java          # 权限实体
│   │   │   ├── SysMenu.java                # 菜单实体
│   │   │   ├── SysDept.java                # 部门实体
│   │   │   ├── SysUserRole.java            # 用户-角色关联表
│   │   │   ├── SysRolePermission.java      # 角色-权限关联表
│   │   │   ├── SysUserDept.java            # 用户-部门关联表
│   │   │   └── convertor/                  # MapStruct 转换器
│   │   │       ├── SysUserConvertor.java
│   │   │       ├── SysRoleConvertor.java
│   │   │       └── ...
│   │   │
│   │   ├── service/                        # Service 接口
│   │   │   ├── SysUserService.java
│   │   │   ├── SysRoleService.java
│   │   │   ├── SysPermissionService.java
│   │   │   ├── SysMenuService.java
│   │   │   ├── SysDeptService.java
│   │   │   ├── SysUserRoleService.java
│   │   │   ├── SysRolePermissionService.java
│   │   │   ├── SysUserDeptService.java
│   │   │   └── impl/                       # Service 实现类
│   │   │       ├── SysUserServiceImpl.java
│   │   │       └── ...
│   │   │
│   │   └── constant/                       # 常量定义
│   │       └── CacheNameConstant.java
│   │
│   ├── facade/                             # Facade 层（RPC 服务暴露）
│   │   ├── SysUserFacadeServiceImpl.java
│   │   ├── SysRoleFacadeServiceImpl.java
│   │   ├── SysPermissionFacadeServiceImpl.java
│   │   ├── SysMenuFacadeServiceImpl.java
│   │   ├── SysDeptFacadeServiceImpl.java
│   │   └── ...
│   │
│   ├── infrastructure/                     # 基础设施层
│   │   ├── mysql/
│   │   │   └── mapper/                     # MyBatis Mapper 接口
│   │   │       ├── SysUserMapper.java
│   │   │       ├── SysRoleMapper.java
│   │   │       └── ...
│   │   │
│   │   └── exception/                      # 异常定义
│   │       ├── AdminErrorCode.java         # 错误码枚举
│   │       └── AdminException.java         # 自定义异常
│   │
│   └── controller/                         # Controller 层（可选）
│       └── TestController.java
│
├── src/main/resources/
│   ├── application.yml                     # 应用配置
│   ├── bootstrap.yaml                      # Bootstrap 配置（Nacos）
│   └── mapper/mysql/                       # MyBatis XML 映射文件
│       ├── SysUserMapper.xml
│       ├── SysRoleMapper.xml
│       └── ...
│
└── pom.xml                                 # Maven 依赖配置
```

### 各层职责说明

| 层次 | 目录 | 职责 | 是否包含业务逻辑 |
|-----|------|------|----------------|
| **实体层** | `domain/entity` | 定义数据库表对应的实体类 | 否 |
| **Service 层** | `domain/service` | 编写核心业务逻辑 | 是 |
| **Facade 层** | `facade` | 对外暴露 RPC 服务，编排 Service | 轻业务逻辑 |
| **Mapper 层** | `infrastructure/mysql/mapper` | 数据库访问接口 | 否 |
| **Convertor 层** | `domain/entity/convertor` | 实体与 VO 对象转换 | 否 |

---

## 数据模型详解

### 核心实体关系图

```
┌─────────────┐         ┌─────────────┐         ┌─────────────┐
│   SysUser   │────────▶│SysUserRole  │◀────────│   SysRole   │
│   (用户)     │         │ (用户角色)   │         │   (角色)     │
└─────────────┘         └─────────────┘         └─────────────┘
       │                                                │
       │                                                │
       │                                                ▼
       │                                         ┌─────────────────┐
       │                                         │SysRolePermission│
       │                                         │  (角色权限)      │
       │                                         └─────────────────┘
       │                                                │
       │                                                ▼
       │                                         ┌─────────────┐
       │                                         │SysPermission│
       │                                         │   (权限)     │
       │                                         └─────────────┘
       │
       ▼
┌─────────────┐         ┌─────────────┐
│SysUserDept  │◀────────│   SysDept   │
│ (用户部门)   │         │   (部门)     │
└─────────────┘         └─────────────┘

                        ┌─────────────┐
                        │   SysMenu   │
                        │   (菜单)     │
                        └─────────────┘
```

### 1. SysUser - 用户实体

**文件位置**：`domain/entity/SysUser.java`

**数据库表**：`sys_user`

**主要字段**：

```java
@TableName(value ="sys_user")
@Data
public class SysUser extends BaseEntity {
    private String realname;           // 真实姓名
    private String username;           // 用户名（关号）
    private String password;           // 密码
    private String email;              // 邮箱
    private String phone;              // 联系电话
    private Integer sort;              // 排序值
    private String rankName;           // 行政级别（如：处级、科级）
    private String positionName;       // 职务（领导职务）
    private String userAllPath;        // 用户全路径（部门层级路径）
    private String userSantongyiId;    // 三统一系统ID
    private String pingyinName;        // 姓名拼音

    // 非数据库字段
    @TableField(exist = false)
    private String unit;               // 单位（从 userAllPath 解析）
    @TableField(exist = false)
    private String dept;               // 科室（从 userAllPath 解析）
}
```

**继承字段**（来自 BaseEntity）：
- `id`：主键（Long 类型）
- `createTime`：创建时间
- `createBy`：创建人
- `updateTime`：更新时间
- `updateBy`：更新人
- `delFlag`：删除标记（0=正常，1=删除）
- `version`：乐观锁版本号

**重要说明**：
- `username` 是关号，是唯一标识
- `userAllPath` 格式：`深圳海关\\关区\\单位\\科室\\...`（用反斜杠分隔）
- `unit` 和 `dept` 是从 `userAllPath` 解析出来的，不存储在数据库

### 2. SysRole - 角色实体

**文件位置**：`domain/entity/SysRole.java`

**数据库表**：`sys_role`

**主要字段**：

```java
@TableName(value ="sys_role")
@Data
public class SysRole extends BaseEntity {
    private String name;              // 角色名称（如：系统管理员、普通用户）
    private String code;              // 角色编码（如：ROLE_ADMIN）
    private Integer usable;           // 是否可用（0=禁用，1=启用）
    private String remarks;           // 备注
}
```

**示例数据**：
```
id=1, name="系统管理员", code="ROLE_ADMIN", usable=1
id=2, name="业务用户", code="ROLE_USER", usable=1
```

### 3. SysPermission - 权限实体

**文件位置**：`domain/entity/SysPermission.java`

**数据库表**：`sys_permission`

**主要字段**：

```java
@TableName(value ="sys_permission")
@Data
public class SysPermission extends BaseEntity {
    private String name;              // 权限名称（如：用户管理）
    private String permit;            // 权限标识（如：user:list）
    private String remark;            // 备注
}
```

**权限标识命名规范**：
- 格式：`资源:操作`
- 示例：
  - `user:list` - 用户列表查看权限
  - `user:create` - 用户创建权限
  - `user:update` - 用户更新权限
  - `user:delete` - 用户删除权限
  - `role:assign` - 角色分配权限

### 4. SysMenu - 菜单实体

**文件位置**：`domain/entity/SysMenu.java`

**数据库表**：`sys_menu`

**主要字段**：

```java
@TableName(value ="sys_menu")
@Data
public class SysMenu extends BaseEntity {
    private String type;              // 菜单类型（目录、菜单、按钮）
    private String name;              // 菜单名称
    private String url;               // 请求地址
    private String parentId;          // 父菜单ID
    private Integer sort;             // 排序
    private Integer isShow;           // 是否显示（0=隐藏，1=显示）
    private String infoId;            // 关联的模块ID
    private String component;         // 前端路由组件
}
```

**菜单类型**：
- `DIRECTORY`：目录（一级菜单）
- `MENU`：菜单（二级菜单）
- `BUTTON`：按钮（权限按钮）

**树形结构**：
通过 `parentId` 字段构建树形菜单结构。

### 5. SysDept - 部门实体

**文件位置**：`domain/entity/SysDept.java`

**数据库表**：`sys_dept`

**主要字段**：

```java
@TableName(value ="sys_dept")
@Data
public class SysDept extends BaseEntity {
    private String deptSantongyiId;   // 部门三统一ID
    private String name;              // 部门名称
    private String parentSantongyiId; // 父部门三统一ID
    private String parentId;          // 父部门ID
    private Integer sort;             // 排序
    private String deptType;          // 部门类别（0=隶属关，1=职能部门）
    private String deptAllPath;       // 部门全路径
}
```

**部门树形结构**：
通过 `parentId` 构建部门树，`deptAllPath` 存储完整层级路径。

### 6. 关联表

#### SysUserRole - 用户角色关联表

**用途**：多对多关系，一个用户可以有多个角色，一个角色可以分配给多个用户。

```java
@TableName(value ="sys_user_role")
@Data
public class SysUserRole extends BaseEntity {
    private String userId;            // 用户ID
    private String roleId;            // 角色ID
}
```

#### SysRolePermission - 角色权限关联表

**用途**：多对多关系，一个角色可以有多个权限，一个权限可以分配给多个角色。

```java
@TableName(value ="sys_role_permission")
@Data
public class SysRolePermission extends BaseEntity {
    private String roleId;            // 角色ID
    private String permissionId;      // 权限ID
}
```

#### SysUserDept - 用户部门关联表

**用途**：用户与部门的关联关系，支持一个用户属于多个部门。

```java
@TableName(value ="sys_user_dept")
@Data
public class SysUserDept extends BaseEntity {
    private String userId;            // 用户ID
    private String deptId;            // 部门ID
    private String userSantongyiId;   // 用户三统一ID
    private String deptSantongyiId;   // 部门三统一ID
    private Integer userSort;         // 用户在部门的排序值
    private String userFlag;          // 用户标记（0=隶属关，1=职能单位）
    private String userRankName;      // 用户职级
}
```

---

## 开发层次架构

Admin 模块采用经典的**分层架构**，从上到下分为：

```
┌──────────────────────────────────────────┐
│          其他微服务（通过 Dubbo 调用）        │
└──────────────────────────────────────────┘
                    ▼
┌──────────────────────────────────────────┐
│           Facade 层（RPC 服务层）          │  ← @DubboService
│  - SysUserFacadeServiceImpl              │
│  - SysRoleFacadeServiceImpl              │
│  - 编排多个 Service                       │
│  - 数据转换（Entity → VO）                 │
│  - 返回标准化响应                          │
└──────────────────────────────────────────┘
                    ▼
┌──────────────────────────────────────────┐
│       Service 层（业务逻辑层）              │  ← @Service
│  - SysUserService / SysUserServiceImpl   │
│  - SysRoleService / SysRoleServiceImpl   │
│  - 核心业务逻辑                            │
│  - 调用 Mapper 操作数据库                  │
└──────────────────────────────────────────┘
                    ▼
┌──────────────────────────────────────────┐
│         Mapper 层（数据访问层）             │  ← MyBatis Mapper
│  - SysUserMapper                         │
│  - SysRoleMapper                         │
│  - SQL 查询（MyBatis XML）                │
└──────────────────────────────────────────┘
                    ▼
┌──────────────────────────────────────────┐
│              MySQL 数据库                  │
└──────────────────────────────────────────┘
```

### 1. Mapper 层（数据访问层）

**位置**：`infrastructure/mysql/mapper/`

**作用**：定义数据库操作接口，使用 MyBatis Plus。

**示例**：`SysUserMapper.java`

```java
public interface SysUserMapper extends BaseMapper<SysUser> {
    // BaseMapper 提供了基础的 CRUD 方法：
    // - insert(entity)
    // - deleteById(id)
    // - updateById(entity)
    // - selectById(id)
    // - selectList(wrapper)
    // - selectPage(page, wrapper)

    // 自定义复杂查询方法
    List<Map<String, String>> getUserInfo(
        @Param("customCode") String customCode,
        @Param("modelCode") String modelCode
    );

    Long getCoveredPeopleNumber();

    Page<SysUserSynVO> selectMyPage(
        Page<SysUserSynVO> page,
        @Param("code") String code,
        @Param("name") String name,
        @Param("deptIds") Collection<String> deptIds
    );
}
```

**对应的 XML 文件**：`resources/mapper/mysql/SysUserMapper.xml`

```xml
<mapper namespace="cn.szhg.admin.infrastructure.mysql.mapper.SysUserMapper">
    <select id="getUserInfo" resultMap="mapResult2">
        SELECT DISTINCT t1.user_id as user_santongyi_id,
                        t2.code,
                        t1.customs_code,
                        t2.name
        FROM sys_user_model_customs t1
        LEFT JOIN sys_menu t2 ON t1.model_id = t2.id
        WHERE t2.del_flag = 0
          and t2.code = #{modelCode}
          and t1.customs_code = #{customCode}
    </select>
</mapper>
```

**新手提示**：
- 简单的 CRUD 不需要写 XML，直接用 `BaseMapper` 提供的方法
- 复杂查询（多表关联、聚合统计）才需要写 XML
- XML 文件路径必须与 Mapper 接口的 package 对应

### 2. Service 层（业务逻辑层）

**位置**：`domain/service/` 和 `domain/service/impl/`

**作用**：编写核心业务逻辑，调用 Mapper 操作数据库。

**接口定义**：`SysUserService.java`

```java
public interface SysUserService extends IService<SysUser> {
    // IService 提供了增强的 CRUD 方法：
    // - save(entity)：保存（新增）
    // - saveOrUpdate(entity)：保存或更新
    // - removeById(id)：删除
    // - updateById(entity)：更新
    // - getById(id)：根据ID查询
    // - list()：查询所有
    // - page(page, wrapper)：分页查询
    // - lambdaQuery()：Lambda 查询

    // 自定义业务方法
    PageResponse<SysUser> pageQuery(UserPageQueryRequest request);

    SysUser findByUsername(String username);

    List<SysUser> getUsersByUserSantongyiId(List<String> userSantongyiIds);

    SysUser getUserInfoByUsernameOrRealName(String keyWord);

    Long getCoveredPeopleNumber();
}
```

**实现类**：`SysUserServiceImpl.java`

```java
@Service
@RequiredArgsConstructor  // Lombok 注解，自动生成构造器注入
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
        implements SysUserService {

    private final SysDeptService sysDeptService;  // 注入其他 Service

    @Override
    public PageResponse<SysUser> pageQuery(UserPageQueryRequest request) {
        // 1. 校验参数
        if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
            return PageResponse.empty();
        }

        // 2. 构建分页对象
        Page<SysUser> page = new Page<>(request.getCurrentPage(), request.getPageSize());

        // 3. 构建查询条件（MyBatis Plus 的 LambdaQueryWrapper）
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StringUtils.isNotBlank(request.getUserId()),
                   SysUser::getId, request.getUserId());
        wrapper.like(StringUtils.isNotBlank(request.getRealname()),
                     SysUser::getRealname, request.getRealname());

        // 4. 执行分页查询
        Page<SysUser> userPage = this.page(page, wrapper);

        // 5. 返回结果
        return PageResponse.of(
            userPage.getRecords(),
            (int) userPage.getTotal(),
            request.getPageSize(),
            request.getCurrentPage()
        );
    }

    @Override
    public SysUser findByUsername(String username) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username);
        return this.getOne(wrapper);
    }
}
```

**Service 层开发要点**：
1. 继承 `ServiceImpl<Mapper, Entity>`，获得基础 CRUD 能力
2. 使用 `LambdaQueryWrapper` 构建类型安全的查询条件
3. 使用 `@RequiredArgsConstructor` 实现依赖注入
4. 业务逻辑写在 Service 层，不要写在 Facade 层

### 3. Facade 层（RPC 服务层）

**位置**：`facade/`

**作用**：
1. 通过 Dubbo 对外暴露服务
2. 编排多个 Service 完成复杂业务
3. 将 Entity 转换为 VO 对象
4. 返回标准化响应（SingleResponse、MultiResponse、PageResponse）

**示例**：`SysUserFacadeServiceImpl.java`

```java
@DubboService(version = "1.0.0")  // 通过 Dubbo 暴露服务
@RequiredArgsConstructor
public class SysUserFacadeServiceImpl implements SysUserFacadeService {

    // 注入多个 Service
    private final SysUserService sysUserService;
    private final SysRolePermissionService sysRolePermissionService;
    private final SysUserRoleService sysUserRoleService;

    @Override
    public SingleResponse<UserInfo> getUserInfoByUserId(String userId) {
        // 1. 调用 Service 查询用户
        SysUser sysUser = sysUserService.getById(userId);

        // 2. 判断用户是否存在
        if (sysUser == null) {
            return SingleResponse.fail(AdminErrorCode.USER_NOT_EXIST);
        }

        // 3. 转换为 VO 并返回
        return SingleResponse.of(convertor(sysUser));
    }

    @Override
    public PageResponse<UserInfo> pageQuery(UserPageQueryRequest request) {
        // 1. 调用 Service 层分页查询
        PageResponse<SysUser> pageResponse = sysUserService.pageQuery(request);

        // 2. 构建响应对象
        PageResponse<UserInfo> response = new PageResponse<>();
        if (!pageResponse.getSuccess()) {
            response.setSuccess(false);
            return response;
        }

        // 3. 转换 Entity 为 VO
        List<UserInfo> userInfos = pageResponse.getDatas().stream()
                .map(this::convertor)
                .toList();

        // 4. 设置分页信息
        response.setSuccess(true);
        response.setDatas(userInfos);
        response.setCurrentPage(pageResponse.getCurrentPage());
        response.setPageSize(pageResponse.getPageSize());
        response.setTotal(pageResponse.getTotal());
        response.setTotalPage(pageResponse.getTotalPage());

        return response;
    }

    // 私有方法：Entity 转 VO
    private UserInfo convertor(SysUser sysUser) {
        if (sysUser == null) {
            return null;
        }

        // 使用 MapStruct 转换基础字段
        UserInfo userInfo = SysUserConvertor.INSTANCE.mapToVo(sysUser);

        // 查询用户的权限列表
        List<PermissionInfo> permissions =
            sysRolePermissionService.getPermissionsByUserId(sysUser.getId());
        if (permissions != null && !permissions.isEmpty()) {
            userInfo.setPermissionList(
                permissions.stream()
                    .map(PermissionInfo::getName)
                    .filter(StringUtils::isNotBlank)
                    .collect(Collectors.joining(","))
            );
        }

        // 查询用户的角色列表
        List<RoleInfo> roles = sysUserRoleService.getRolesByUserId(sysUser.getId());
        if (roles != null && !roles.isEmpty()) {
            userInfo.setRoleList(
                roles.stream()
                    .map(RoleInfo::getName)
                    .filter(StringUtils::isNotBlank)
                    .collect(Collectors.joining(","))
            );
        }

        return userInfo;
    }
}
```

**Facade 层开发要点**：
1. 必须添加 `@DubboService(version = "1.0.0")` 注解
2. 实现 `zhjj-api` 模块中定义的接口
3. 返回值必须是 `SingleResponse`、`MultiResponse` 或 `PageResponse`
4. 编排多个 Service 完成复杂业务
5. 使用 Convertor 进行 Entity → VO 转换

### 4. Convertor 层（对象转换层）

**位置**：`domain/entity/convertor/`

**作用**：使用 MapStruct 自动生成 Entity 与 VO 之间的转换代码。

**示例**：`SysUserConvertor.java`

```java
@Mapper(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface SysUserConvertor {
    SysUserConvertor INSTANCE = Mappers.getMapper(SysUserConvertor.class);

    // Entity → VO（字段名不同需要用 @Mapping 映射）
    @Mapping(target = "userId", source = "sysUser.id")
    UserInfo mapToVo(SysUser sysUser);

    // List<Entity> → List<VO>
    @Mapping(target = "userId", source = "sysUser.id")
    List<UserInfo> mapToVo(List<SysUser> sysUser);

    // VO → Entity
    @Mapping(target = "id", source = "sysUserDTO.userId")
    SysUser mapToEntity(UserInfo sysUserDTO);
}
```

**使用方法**：

```java
// 单个对象转换
SysUser entity = ...;
UserInfo vo = SysUserConvertor.INSTANCE.mapToVo(entity);

// 列表转换
List<SysUser> entities = ...;
List<UserInfo> vos = SysUserConvertor.INSTANCE.mapToVo(entities);
```

**MapStruct 的优势**：
- 编译时生成代码，性能高
- 类型安全，编译期检查
- 代码简洁，不需要手写 getter/setter

---

## 新手开发实战

### 场景 1：查询用户信息

**需求**：根据用户ID查询用户信息。

**步骤**：

#### Step 1：定义 Service 接口方法

在 `SysUserService` 中：
```java
SysUser getById(String userId);  // IService 已提供，无需重复定义
```

#### Step 2：调用 Service（如果已有，跳过）

在 `SysUserServiceImpl` 中：
```java
// IService 的 getById 方法已经实现，直接使用即可
```

#### Step 3：在 Facade 中暴露服务

在 `SysUserFacadeServiceImpl` 中：
```java
@Override
public SingleResponse<UserInfo> getUserInfoByUserId(String userId) {
    SysUser sysUser = sysUserService.getById(userId);
    if (sysUser == null) {
        return SingleResponse.fail(AdminErrorCode.USER_NOT_EXIST);
    }
    return SingleResponse.of(convertor(sysUser));
}
```

#### Step 4：测试

```java
// 其他模块通过 Dubbo 调用
@DubboReference(version = "1.0.0")
private SysUserFacadeService sysUserFacadeService;

public void test() {
    SingleResponse<UserInfo> response =
        sysUserFacadeService.getUserInfoByUserId("123");
    if (response.isSuccess()) {
        UserInfo user = response.getData();
        System.out.println(user.getRealname());
    }
}
```

### 场景 2：新增用户

**需求**：新增一个用户。

**步骤**：

#### Step 1：在 Service 中编写业务逻辑

在 `SysUserServiceImpl` 中：
```java
@Override
public boolean createUser(SysUser sysUser) {
    // 1. 校验用户名是否重复
    SysUser existUser = this.findByUsername(sysUser.getUsername());
    if (existUser != null) {
        throw new AdminException(AdminErrorCode.USER_ALREADY_EXIST);
    }

    // 2. 保存用户
    return this.save(sysUser);
}
```

#### Step 2：在 Facade 中暴露服务

在 `SysUserFacadeServiceImpl` 中：
```java
@Override
public SingleResponse<Boolean> createUser(UserCreateRequest request) {
    // 1. 转换 Request → Entity
    SysUser sysUser = new SysUser();
    sysUser.setUsername(request.getUsername());
    sysUser.setRealname(request.getRealname());
    sysUser.setPassword(request.getPassword());
    // ... 设置其他字段

    // 2. 调用 Service
    boolean result = sysUserService.createUser(sysUser);

    // 3. 返回结果
    return SingleResponse.of(result);
}
```

### 场景 3：分页查询用户列表

**需求**：支持按用户名、真实姓名、职级等条件分页查询用户。

**步骤**：

#### Step 1：在 Service 中实现分页查询

```java
@Override
public PageResponse<SysUser> pageQuery(UserPageQueryRequest request) {
    // 1. 校验分页参数
    if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
        return PageResponse.empty();
    }

    // 2. 构建分页对象
    Page<SysUser> page = new Page<>(request.getCurrentPage(), request.getPageSize());

    // 3. 构建查询条件
    LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
    wrapper.eq(StringUtils.isNotBlank(request.getUsername()),
               SysUser::getUsername, request.getUsername());
    wrapper.like(StringUtils.isNotBlank(request.getRealname()),
                 SysUser::getRealname, request.getRealname());
    wrapper.like(StringUtils.isNotBlank(request.getRankName()),
                 SysUser::getRankName, request.getRankName());

    // 4. 执行查询
    Page<SysUser> userPage = this.page(page, wrapper);

    // 5. 返回结果
    return PageResponse.of(
        userPage.getRecords(),
        (int) userPage.getTotal(),
        request.getPageSize(),
        request.getCurrentPage()
    );
}
```

#### Step 2：在 Facade 中暴露服务

```java
@Override
public PageResponse<UserInfo> pageQuery(UserPageQueryRequest request) {
    // 1. 调用 Service 查询
    PageResponse<SysUser> pageResponse = sysUserService.pageQuery(request);

    // 2. 转换 Entity → VO
    PageResponse<UserInfo> response = new PageResponse<>();
    response.setSuccess(pageResponse.getSuccess());
    response.setDatas(
        pageResponse.getDatas().stream()
            .map(this::convertor)
            .toList()
    );
    response.setCurrentPage(pageResponse.getCurrentPage());
    response.setPageSize(pageResponse.getPageSize());
    response.setTotal(pageResponse.getTotal());
    response.setTotalPage(pageResponse.getTotalPage());

    return response;
}
```

### 场景 4：自定义复杂查询

**需求**：查询某个部门及其所有子部门的用户数量。

**步骤**：

#### Step 1：在 Mapper 中定义方法

`SysUserMapper.java`：
```java
UserNumInDeptVO getCountByDept(@Param("deptIds") Collection<String> deptIds);
```

#### Step 2：编写 XML SQL

`SysUserMapper.xml`：
```xml
<select id="getCountByDept" resultType="cn.szhg.api.admin.response.data.UserNumInDeptVO">
    SELECT
        IFNULL(SUM(deptlevel), 0) AS deptLevel,
        IFNULL(SUM(sectionlevel), 0) AS sectionLevel,
        IFNULL(SUM(elselevel), 0) AS elseLevel
    FROM (
        SELECT DISTINCT
            s.id,
            CASE WHEN s.rank_name LIKE '%处%' THEN 1 ELSE 0 END AS deptlevel,
            CASE WHEN s.rank_name LIKE '%科%' THEN 1 ELSE 0 END AS sectionlevel,
            CASE WHEN s.rank_name NOT LIKE '%科%' AND s.rank_name NOT LIKE '%处%' THEN 1 ELSE 0 END AS elselevel
        FROM sys_user_dept sud
        INNER JOIN sys_user s ON s.id = sud.user_id
        WHERE sud.del_flag = '0'
          AND s.del_flag = '0'
          AND sud.dept_id IN
        <foreach collection="deptIds" item="id" open="(" separator="," close=")">
            #{id}
        </foreach>
    ) AS tmp;
</select>
```

#### Step 3：在 Service 中实现业务逻辑

```java
@Override
public UserNumInDeptVO getCountByDept(String deptId) {
    if (deptId == null || deptId.isEmpty()) {
        return new UserNumInDeptVO(0, 0, 0);
    }

    // 1. 获取该部门及所有子部门的ID
    List<SysDept> allDeptList = sysDeptService.getDeptList();
    Set<String> deptIds = getAllSubDeptIds(deptId, allDeptList);

    if (deptIds.isEmpty()) {
        return new UserNumInDeptVO(0, 0, 0);
    }

    // 2. 查询统计
    return baseMapper.getCountByDept(deptIds);
}

// 递归获取所有子部门ID
private Set<String> getAllSubDeptIds(String rootDeptId, List<SysDept> allDepts) {
    Set<String> result = new HashSet<>();
    collectSubDeptIds(rootDeptId, allDepts, result);
    return result;
}

private void collectSubDeptIds(String parentId, List<SysDept> allDepts, Set<String> result) {
    result.add(parentId);
    for (SysDept dept : allDepts) {
        if (Objects.equals(dept.getParentId(), parentId)) {
            collectSubDeptIds(dept.getId(), allDepts, result);
        }
    }
}
```

#### Step 4：在 Facade 中暴露服务

```java
@Override
public SingleResponse<UserNumInDeptVO> getCountByDept(String deptId) {
    return SingleResponse.of(sysUserService.getCountByDept(deptId));
}
```

---

## 常见开发场景

### 1. 用户管理

#### 创建用户
```java
// Service 层
public boolean createUser(SysUser sysUser) {
    // 1. 校验用户名唯一性
    SysUser exist = findByUsername(sysUser.getUsername());
    if (exist != null) {
        throw new AdminException(AdminErrorCode.USER_ALREADY_EXIST);
    }

    // 2. 加密密码
    sysUser.setPassword(encryptPassword(sysUser.getPassword()));

    // 3. 保存用户
    return this.save(sysUser);
}
```

#### 更新用户信息
```java
// Service 层
public boolean updateUser(SysUser sysUser) {
    // 1. 检查用户是否存在
    SysUser exist = this.getById(sysUser.getId());
    if (exist == null) {
        throw new AdminException(AdminErrorCode.USER_NOT_EXIST);
    }

    // 2. 更新用户信息
    return this.updateById(sysUser);
}
```

#### 删除用户（逻辑删除）
```java
// Service 层
public boolean deleteUser(String userId) {
    // MyBatis Plus 的 removeById 会自动设置 del_flag=1
    return this.removeById(userId);
}
```

### 2. 角色管理

#### 为用户分配角色
```java
// Service 层
@Transactional
public boolean assignRoles(String userId, List<String> roleIds) {
    // 1. 删除用户原有角色
    LambdaQueryWrapper<SysUserRole> wrapper = new LambdaQueryWrapper<>();
    wrapper.eq(SysUserRole::getUserId, userId);
    sysUserRoleService.remove(wrapper);

    // 2. 批量插入新角色
    List<SysUserRole> userRoles = roleIds.stream()
        .map(roleId -> {
            SysUserRole ur = new SysUserRole();
            ur.setUserId(userId);
            ur.setRoleId(roleId);
            return ur;
        })
        .toList();

    return sysUserRoleService.saveBatch(userRoles);
}
```

#### 查询用户的角色列表
```java
// Service 层
public List<RoleInfo> getRolesByUserId(String userId) {
    // 1. 查询用户角色关联
    List<SysUserRole> userRoles = sysUserRoleService.lambdaQuery()
        .eq(SysUserRole::getUserId, userId)
        .list();

    if (userRoles.isEmpty()) {
        return Collections.emptyList();
    }

    // 2. 提取角色ID
    List<String> roleIds = userRoles.stream()
        .map(SysUserRole::getRoleId)
        .toList();

    // 3. 查询角色信息
    List<SysRole> roles = sysRoleService.listByIds(roleIds);

    // 4. 转换为 VO
    return roles.stream()
        .map(SysRoleConvertor.INSTANCE::mapToVo)
        .toList();
}
```

### 3. 权限管理

#### 为角色分配权限
```java
// Service 层
@Transactional
public boolean assignPermissions(String roleId, List<String> permissionIds) {
    // 1. 删除角色原有权限
    LambdaQueryWrapper<SysRolePermission> wrapper = new LambdaQueryWrapper<>();
    wrapper.eq(SysRolePermission::getRoleId, roleId);
    sysRolePermissionService.remove(wrapper);

    // 2. 批量插入新权限
    List<SysRolePermission> rolePermissions = permissionIds.stream()
        .map(permissionId -> {
            SysRolePermission rp = new SysRolePermission();
            rp.setRoleId(roleId);
            rp.setPermissionId(permissionId);
            return rp;
        })
        .toList();

    return sysRolePermissionService.saveBatch(rolePermissions);
}
```

#### 查询用户的所有权限
```java
// Service 层
public List<PermissionInfo> getPermissionsByUserId(String userId) {
    // 1. 查询用户的角色ID
    List<String> roleIds = sysUserRoleService.lambdaQuery()
        .eq(SysUserRole::getUserId, userId)
        .list()
        .stream()
        .map(SysUserRole::getRoleId)
        .toList();

    if (roleIds.isEmpty()) {
        return Collections.emptyList();
    }

    // 2. 查询角色的权限ID
    List<String> permissionIds = sysRolePermissionService.lambdaQuery()
        .in(SysRolePermission::getRoleId, roleIds)
        .list()
        .stream()
        .map(SysRolePermission::getPermissionId)
        .distinct()  // 去重
        .toList();

    if (permissionIds.isEmpty()) {
        return Collections.emptyList();
    }

    // 3. 查询权限信息
    List<SysPermission> permissions = sysPermissionService.listByIds(permissionIds);

    // 4. 转换为 VO
    return permissions.stream()
        .map(SysPermissionConvertor.INSTANCE::mapToVo)
        .toList();
}
```

### 4. 部门管理

#### 构建部门树
```java
// Service 层
public List<DeptTreeVO> getDeptTree(String rootDeptId) {
    // 1. 查询所有部门
    List<SysDept> allDepts = this.list();

    // 2. 构建树形结构
    return buildTree(allDepts, rootDeptId);
}

private List<DeptTreeVO> buildTree(List<SysDept> allDepts, String parentId) {
    return allDepts.stream()
        .filter(dept -> Objects.equals(dept.getParentId(), parentId))
        .map(dept -> {
            DeptTreeVO node = SysDeptConvertor.INSTANCE.mapToVo(dept);
            // 递归查找子部门
            node.setChildren(buildTree(allDepts, dept.getId()));
            return node;
        })
        .sorted(Comparator.comparing(DeptTreeVO::getSort))
        .toList();
}
```

---

## 最佳实践

### 1. 代码规范

#### 命名规范
- **Service 接口**：`SysUserService`
- **Service 实现**：`SysUserServiceImpl`
- **Facade 实现**：`SysUserFacadeServiceImpl`
- **Mapper 接口**：`SysUserMapper`
- **Entity 类**：`SysUser`
- **VO 类**：`UserInfo`、`UserVO`
- **Request 类**：`UserPageQueryRequest`、`UserCreateRequest`
- **Response 类**：使用标准响应 `SingleResponse`、`MultiResponse`、`PageResponse`

#### 包结构规范
```
cn.szhg.admin
├── domain
│   ├── entity           # 实体类
│   ├── service          # Service 接口
│   └── service.impl     # Service 实现
├── facade              # Facade 实现
└── infrastructure
    ├── mysql.mapper    # Mapper 接口
    └── exception       # 异常定义
```

### 2. 查询优化

#### 使用 Lambda 查询
```java
// 推荐：类型安全，重构友好
List<SysUser> users = sysUserService.lambdaQuery()
    .eq(SysUser::getUsername, "zhangsan")
    .like(SysUser::getRealname, "张")
    .ge(SysUser::getCreateTime, startTime)
    .orderByDesc(SysUser::getCreateTime)
    .list();

// 不推荐：字符串查询，容易出错
LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
wrapper.eq("username", "zhangsan");
```

#### 分页查询注意事项
```java
// 1. 必须校验分页参数
if (request.getCurrentPage() <= 0 || request.getPageSize() <= 0) {
    return PageResponse.empty();
}

// 2. 限制每页最大数量
if (request.getPageSize() > 100) {
    request.setPageSize(100);
}

// 3. 使用 Page 对象
Page<SysUser> page = new Page<>(request.getCurrentPage(), request.getPageSize());
Page<SysUser> result = sysUserService.page(page, wrapper);
```

### 3. 事务管理

#### 使用 @Transactional
```java
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
        implements SysUserService {

    @Transactional(rollbackFor = Exception.class)
    public boolean createUserWithRoles(SysUser user, List<String> roleIds) {
        // 1. 保存用户
        boolean saveUser = this.save(user);
        if (!saveUser) {
            throw new AdminException(AdminErrorCode.USER_CREATE_FAILED);
        }

        // 2. 分配角色
        List<SysUserRole> userRoles = roleIds.stream()
            .map(roleId -> {
                SysUserRole ur = new SysUserRole();
                ur.setUserId(user.getId());
                ur.setRoleId(roleId);
                return ur;
            })
            .toList();

        boolean saveRoles = sysUserRoleService.saveBatch(userRoles);
        if (!saveRoles) {
            throw new AdminException(AdminErrorCode.ROLE_ASSIGN_FAILED);
        }

        return true;
    }
}
```

### 4. 异常处理

#### 定义业务异常
```java
// AdminErrorCode.java
public enum AdminErrorCode implements ErrorCode {
    USER_NOT_EXIST("USER_NOT_EXIST", "用户不存在"),
    USER_ALREADY_EXIST("USER_ALREADY_EXIST", "用户已存在"),
    USER_PASSWORD_ERROR("USER_PASSWORD_ERROR", "密码错误"),
    ROLE_NOT_FOUND("ROLE_NOT_FOUND", "角色不存在"),
    PERMISSION_NOT_FOUND("PERMISSION_NOT_FOUND", "权限不存在");

    private String code;
    private String message;

    // ... getter/setter
}
```

#### 使用异常
```java
// Service 层抛出异常
if (user == null) {
    throw new AdminException(AdminErrorCode.USER_NOT_EXIST);
}

// Facade 层捕获并返回
try {
    boolean result = sysUserService.createUser(user);
    return SingleResponse.of(result);
} catch (AdminException e) {
    return SingleResponse.fail(e.getErrorCode());
}
```

### 5. 数据转换

#### 使用 MapStruct
```java
// 定义 Convertor
@Mapper
public interface SysUserConvertor {
    SysUserConvertor INSTANCE = Mappers.getMapper(SysUserConvertor.class);

    @Mapping(target = "userId", source = "id")
    UserInfo mapToVo(SysUser entity);
}

// 使用转换
UserInfo vo = SysUserConvertor.INSTANCE.mapToVo(entity);
```

### 6. 日志规范

#### 使用 Slf4j
```java
@Slf4j
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
        implements SysUserService {

    public SysUser findByUsername(String username) {
        log.info("查询用户，username={}", username);

        SysUser user = this.lambdaQuery()
            .eq(SysUser::getUsername, username)
            .one();

        if (user == null) {
            log.warn("用户不存在，username={}", username);
            return null;
        }

        log.info("查询成功，userId={}", user.getId());
        return user;
    }
}
```

---

## 常见问题

### Q1：如何在 Service 中调用其他 Service？

**答**：使用构造器注入（推荐）或字段注入。

```java
@Service
@RequiredArgsConstructor  // Lombok 自动生成构造器
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
        implements SysUserService {

    // 使用 final 字段 + @RequiredArgsConstructor
    private final SysDeptService sysDeptService;
    private final SysRoleService sysRoleService;

    // Lombok 会自动生成：
    // public SysUserServiceImpl(SysDeptService sysDeptService,
    //                           SysRoleService sysRoleService) {
    //     this.sysDeptService = sysDeptService;
    //     this.sysRoleService = sysRoleService;
    // }
}
```

### Q2：如何查询关联数据？

**答**：有两种方式：

**方式 1：多次查询（推荐）**
```java
// 1. 查询用户
SysUser user = sysUserService.getById(userId);

// 2. 查询用户的角色
List<RoleInfo> roles = sysUserRoleService.getRolesByUserId(userId);

// 3. 查询用户的权限
List<PermissionInfo> permissions = sysRolePermissionService.getPermissionsByUserId(userId);

// 4. 组装结果
UserInfo userInfo = SysUserConvertor.INSTANCE.mapToVo(user);
userInfo.setRoles(roles);
userInfo.setPermissions(permissions);
```

**方式 2：SQL 联表查询**
```java
// Mapper.xml
<select id="getUserWithRoles" resultMap="UserWithRolesMap">
    SELECT u.*, r.id as role_id, r.name as role_name
    FROM sys_user u
    LEFT JOIN sys_user_role ur ON u.id = ur.user_id
    LEFT JOIN sys_role r ON ur.role_id = r.id
    WHERE u.id = #{userId}
</select>
```

### Q3：MyBatis Plus 的 LambdaQueryWrapper 如何使用？

**答**：常用方法示例：

```java
LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();

// 等于
wrapper.eq(SysUser::getUsername, "zhangsan");

// 不等于
wrapper.ne(SysUser::getDelFlag, 1);

// 模糊查询
wrapper.like(SysUser::getRealname, "张");

// 左模糊
wrapper.likeLeft(SysUser::getPhone, "1234");

// 右模糊
wrapper.likeRight(SysUser::getEmail, "example");

// 大于
wrapper.gt(SysUser::getCreateTime, startTime);

// 大于等于
wrapper.ge(SysUser::getCreateTime, startTime);

// 小于
wrapper.lt(SysUser::getUpdateTime, endTime);

// 小于等于
wrapper.le(SysUser::getUpdateTime, endTime);

// IN 查询
wrapper.in(SysUser::getId, Arrays.asList("1", "2", "3"));

// NOT IN 查询
wrapper.notIn(SysUser::getStatus, Arrays.asList(0, -1));

// IS NULL
wrapper.isNull(SysUser::getDeleteTime);

// IS NOT NULL
wrapper.isNotNull(SysUser::getPhone);

// 排序
wrapper.orderByDesc(SysUser::getCreateTime);
wrapper.orderByAsc(SysUser::getSort);

// 条件拼接（只在满足条件时添加）
wrapper.eq(StringUtils.isNotBlank(username), SysUser::getUsername, username);
wrapper.like(StringUtils.isNotBlank(realname), SysUser::getRealname, realname);

// OR 条件
wrapper.eq(SysUser::getUsername, "zhangsan")
       .or()
       .eq(SysUser::getPhone, "13800138000");

// 执行查询
List<SysUser> list = sysUserService.list(wrapper);
SysUser one = sysUserService.getOne(wrapper);
long count = sysUserService.count(wrapper);
```

### Q4：如何实现逻辑删除？

**答**：MyBatis Plus 已经配置了逻辑删除，`del_flag` 字段：
- `0`：正常
- `1`：已删除

```java
// 删除（会自动设置 del_flag=1）
sysUserService.removeById(userId);

// 查询（会自动添加 WHERE del_flag=0）
List<SysUser> users = sysUserService.list();
```

### Q5：如何调试 SQL？

**答**：在 `application.yml` 中开启 SQL 日志：

```yaml
mybatis-plus:
  configuration:
    log-impl: org.apache.ibatis.logging.stdout.StdOutImpl
```

或者使用 `p6spy` 插件（更详细的 SQL 日志）。

### Q6：Facade 层返回值必须用标准响应吗？

**答**：是的。Facade 层对外暴露服务，必须使用标准响应：
- `SingleResponse<T>`：单个对象
- `MultiResponse<T>`：列表
- `PageResponse<T>`：分页数据

```java
// 正确
@Override
public SingleResponse<UserInfo> getUserInfo(String userId) {
    UserInfo user = ...;
    return SingleResponse.of(user);
}

// 错误：不要直接返回对象
@Override
public UserInfo getUserInfo(String userId) {
    return ...;
}
```

### Q7：如何添加自定义 SQL？

**答**：

#### Step 1：在 Mapper 接口中定义方法
```java
public interface SysUserMapper extends BaseMapper<SysUser> {
    List<SysUser> selectUsersByDept(@Param("deptId") String deptId);
}
```

#### Step 2：在 XML 中编写 SQL
```xml
<mapper namespace="cn.szhg.admin.infrastructure.mysql.mapper.SysUserMapper">
    <select id="selectUsersByDept" resultType="cn.szhg.admin.domain.entity.SysUser">
        SELECT u.*
        FROM sys_user u
        INNER JOIN sys_user_dept ud ON u.id = ud.user_id
        WHERE ud.dept_id = #{deptId}
          AND u.del_flag = 0
    </select>
</mapper>
```

### Q8：如何处理循环依赖？

**答**：
1. 检查是否真的需要循环依赖（大多数情况可以避免）
2. 使用 `@Lazy` 注解延迟加载
3. 重构代码，提取公共逻辑到第三个 Service

```java
@Service
@RequiredArgsConstructor
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
        implements SysUserService {

    @Lazy  // 延迟加载
    private final SysRoleService sysRoleService;
}
```

---

## 总结

### 开发流程回顾

1. **定义实体**（Entity）：对应数据库表
2. **创建 Mapper**：继承 `BaseMapper<Entity>`
3. **定义 Service 接口**：继承 `IService<Entity>`
4. **实现 Service**：继承 `ServiceImpl<Mapper, Entity>`
5. **创建 Convertor**：使用 MapStruct
6. **实现 Facade**：暴露 RPC 服务，使用 `@DubboService`
7. **测试验证**

### 关键要点

1. **分层清晰**：Facade → Service → Mapper
2. **职责单一**：每层只做自己的事
3. **标准响应**：使用 `SingleResponse`、`MultiResponse`、`PageResponse`
4. **对象转换**：Entity ↔ VO 使用 MapStruct
5. **异常处理**：使用 `AdminErrorCode` 和 `AdminException`
6. **事务管理**：使用 `@Transactional`
7. **日志记录**：使用 `@Slf4j`

### 下一步学习

1. 阅读 `zhjj-api` 模块，了解接口定义
2. 学习 `zhjj-base` 模块，理解标准响应结构
3. 学习 `zhjj-rpc` 模块，理解 Facade 拦截器
4. 实践：尝试开发一个完整的功能模块

---

**祝你开发顺利！如有问题，请随时查阅本文档或询问团队成员。**
