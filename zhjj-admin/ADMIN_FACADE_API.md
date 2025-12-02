# Admin 模块 Facade 接口文档

> 本文档列出 zhjj-admin 模块中所有已实现的 Facade 接口及其方法

---

## 1. SysUserFacadeService - 用户管理服务

| 方法名 | 说明 | 参数 | 返回值 |
|--------|------|------|--------|
| `getUserInfoByUserId` | 根据用户ID获取用户详细信息 | userId | SingleResponse\<UserInfo\> |
| `getUserInfoByUserIds` | 批量查询多个用户的详细信息 | userIds | MultiResponse\<UserInfo\> |
| `pageQuery` | 分页查询用户信息列表 | UserPageQueryRequest | PageResponse\<UserInfo\> |
| `getUserInfoByUsername` | 根据用户名获取用户信息 | username | SingleResponse\<UserInfo\> |
| `getUserInfoByUserNameAndPassword` | 根据用户名和密码验证用户身份 | username, password | SingleResponse\<UserInfo\> |
| `getUserInfo` | 根据用户模型自定义条件查询用户信息 | UserModelCustomInfo | List\<Map\<String, String\>\> |
| `getUserInfoByUsernameOrRealName` | 根据关键字模糊查询用户信息 | keyWord | SingleResponse\<UserInfo\> |
| `getCoveredPeopleNumber` | 统计旅检覆盖人数 | - | SingleResponse\<Long\> |
| `selectUserInfo` | 获取所有海关关员的关号和姓名列表 | - | MultiResponse\<UserInfo\> |
| `selectMyPage` | 干部廉政档案分页查询 | LianzhengRequest | PageResponse\<SysUserSynVO\> |
| `getCountByDept` | 统计指定部门的用户数量 | deptId | SingleResponse\<UserNumInDeptVO\> |

---

## 2. SysMenuFacadeService - 菜单管理服务

| 方法名 | 说明 | 参数 | 返回值 |
|--------|------|------|--------|
| `getMenuById` | 根据菜单ID获取菜单详细信息 | id | SingleResponse\<MenuInfo\> |
| `getMenhuMenusByUserId` | 根据用户ID查询门户菜单列表 | userId | MultiResponse\<MenhuMenuVo\> |
| `getMenuInfosByUserId` | 根据用户ID和菜单类型查询菜单列表 | userId, type | MultiResponse\<MenuInfo\> |
| `getMenuByRoleId` | 根据角色ID和菜单类型查询菜单列表 | roleId, type | MultiResponse\<MenuInfo\> |

---

## 3. SysRoleFacadeService - 角色管理服务

| 方法名 | 说明 | 参数 | 返回值 |
|--------|------|------|--------|
| `getRoleInfoById` | 根据角色ID获取角色详细信息 | roleId | SingleResponse\<RoleInfo\> |
| `pageQuery` | 分页查询角色信息列表 | RolePageQueryRequest | PageResponse\<RoleInfo\> |
| `getRoleListByType` | 根据角色类型获取角色名称列表 | type | MultiResponse\<String\> |

---

## 4. SysDeptFacadeService - 部门管理服务

| 方法名 | 说明 | 参数 | 返回值 |
|--------|------|------|--------|
| `getDeptInfo` | 根据部门ID获取部门详细信息 | deptId | SingleResponse\<DeptInfo\> |
| `getDeptTree` | 获取完整的部门组织树结构 | - | MultiResponse\<TreeNode\> |
| `getPaiZhuJiJianDeptInfos` | 获取所有派驻纪检组部门信息列表 | - | MultiResponse\<DeptInfo\> |
| `getPaiZhuJianDuGuanLiDeptInfos` | 获取所有派驻监督管理部门信息列表 | - | MultiResponse\<DeptInfo\> |
| `getSortByIds` | 批量获取部门的排序字段信息 | deptIds | MultiResponse\<DeptInfo\> |
| `getDeptIdByName` | 根据部门名称精确查询部门ID | name | SingleResponse\<String\> |
| `getDeptList` | 获取系统中所有部门的列表信息 | - | MultiResponse\<DeptInfo\> |

---

## 5. SysPermissionFacadeService - 权限管理服务

| 方法名 | 说明 | 参数 | 返回值 |
|--------|------|------|--------|
| `pageQuery` | 分页查询权限信息列表 | PermissionPageQueryRequest | PageResponse\<PermissionInfo\> |
| `getPermissionInfoById` | 根据权限ID获取权限详细信息 | permissionId | SingleResponse\<PermissionInfo\> |

---

## 6. SysRolePermissionFacadeService - 角色权限关系服务

| 方法名 | 说明 | 参数 | 返回值 |
|--------|------|------|--------|
| `getPermissionInfoByUserId` | 根据用户ID获取该用户拥有的所有权限信息 | userId | MultiResponse\<PermissionInfo\> |
| `getPermissionInfoByRoleId` | 根据角色ID获取该角色配置的所有权限信息 | roleId | MultiResponse\<PermissionInfo\> |
| `updateRolePermissions` | 更新角色的权限配置（批量设置） | roleId, permissionIds | SingleResponse\<Boolean\> |

---

## 7. SysUserDeptFacadeService - 用户部门关系服务

| 方法名 | 说明 | 参数 | 返回值 |
|--------|------|------|--------|
| `getDeptsByUserId` | 根据用户ID获取该用户所属的所有部门信息 | userId | MultiResponse\<DeptInfo\> |
| `getUsersByDeptId` | 根据部门ID获取该部门下的所有用户信息 | deptId | MultiResponse\<UserInfo\> |
| `getUserDeptsByDeptIds` | 批量查询多个部门的用户关联信息 | deptIds | MultiResponse\<UserDeptInfo\> |
| `getCheckUser` | 根据用户ID获取该用户的审批流程组织树 | userId | MultiResponse\<TreeNode\> |
| `getAllUserDeptRelations` | 获取系统中所有的用户-部门关联关系 | - | MultiResponse\<UserDeptRelation\> |

---

## 8. SysUserRoleFacadeService - 用户角色关系服务

| 方法名 | 说明 | 参数 | 返回值 |
|--------|------|------|--------|
| `getRoleInfoByUserId` | 根据用户ID获取该用户拥有的所有角色信息 | userId | MultiResponse\<RoleInfo\> |
| `updateUserRoles` | 更新用户的角色配置（批量设置） | userId, roleIds | SingleResponse\<Boolean\> |

---

## 9. SysUserModelCustomsFacadeService - 用户模型自定义关系服务

| 方法名 | 说明 | 参数 | 返回值 |
|--------|------|------|--------|
| `getUserModelCustomsInfosByUserId` | 根据用户ID获取该用户关联的所有自定义模型配置信息 | userId | MultiResponse\<UserModelCustomInfo\> |

---

## 10. ModelInfoFacadeService - 模型信息服务

| 方法名 | 说明 | 参数 | 返回值 |
|--------|------|------|--------|
| `selectModelInfoWithMenuId` | 查询所有的模型信息及关联的菜单ID | - | MultiResponse\<ModelInfoWithMenuId\> |
| `getModelTableNameList` | 获取所有模型对应的数据库表名列表 | - | MultiResponse\<String\> |

---

## 接口调用说明

### 本地调用
```java
@Autowired
private SysUserFacadeService sysUserFacadeService;

SingleResponse<UserInfo> response = sysUserFacadeService.getUserInfoByUserId(userId);
```

### 远程调用（Dubbo RPC）
```java
@DubboReference(version = "1.0.0")
private SysUserFacadeService sysUserFacadeService;

SingleResponse<UserInfo> response = sysUserFacadeService.getUserInfoByUserId(userId);
```

### 标准响应类型
- **SingleResponse\<T\>**: 单个对象响应
- **MultiResponse\<T\>**: 列表响应
- **PageResponse\<T\>**: 分页响应

---

## 统计信息

- **接口总数**: 10
- **方法总数**: 47
- **服务类型**: Dubbo RPC 服务
- **版本**: 1.0.0

---

*文档生成时间: 2025-11-28*
*模块版本: 1.0.0-SNAPSHOT*
