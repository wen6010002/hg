# ExcelUtils 工具类使用指南

## 概述

ExcelUtils 是基于 Alibaba EasyExcel 封装的 Excel 导入导出工具类，在`zhjj-base`模块，位于 `cn.szhg.base.utils.excel.ExcelUtils`。该工具类提供了丰富的 Excel 导入导出功能，包括同步导入、异步导入、数据导出、模板导出等。

## 主要功能

### 1. 数据导入
- 同步导入：适用于小数据量
- 异步导入：支持数据校验，适用于大数据量
- 自定义监听器导入：支持自定义处理逻辑

### 2. 数据导出
- 简单数据导出
- 带合并单元格的数据导出
- 模板导出（单表、多表）

### 3. 模板下载
- 支持下载预定义的 Excel 模板

## 实体类注解说明

### @ExcelProperty（EasyExcel原生注解）

用于配置 Excel 列的基本属性：

```java
@ExcelProperty(value = "姓名", index = 0)
private String name;

@ExcelProperty(value = "年龄", index = 1) 
private Integer age;

@ExcelProperty(value = "创建时间", index = 2)
@DateTimeFormat("yyyy-MM-dd HH:mm:ss")
private Date createTime;
```

**属性说明：**
- `value`：Excel表头名称
- `index`：列索引（可选，不指定则按字段顺序）

### @ExcelPropertyType（自定义注解）

控制字段的导入导出行为：

```java
@ExcelPropertyType(type = ExcelPropertyType.TypeEnum.EXPORT)
private String exportOnlyField; // 仅导出

@ExcelPropertyType(type = ExcelPropertyType.TypeEnum.IMPORT)
private String importOnlyField; // 仅导入

@ExcelPropertyType(type = ExcelPropertyType.TypeEnum.ALL)
private String bothField; // 导入导出都支持（默认）
```

**枚举值：**
- `EXPORT`：仅用于导出
- `IMPORT`：仅用于导入  
- `ALL`：导入导出都支持（默认值）

### 数据校验注解

支持使用 JSR-303 校验注解：

```java
@NotBlank(message = "姓名不能为空")
@ExcelProperty("姓名")
private String name;

@Min(value = 0, message = "年龄不能小于0")
@Max(value = 150, message = "年龄不能大于150")
@ExcelProperty("年龄")
private Integer age;

@Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
@ExcelProperty("手机号")
private String phone;
```

### 数据转换注解

```java
// 日期格式化
@DateTimeFormat("yyyy-MM-dd")
@ExcelProperty("出生日期")
private Date birthDate;

// 数字格式化
@NumberFormat("#.##%")
@ExcelProperty("完成率")
private Double completionRate;
```

## 完整实体类示例

```java
package cn.szhg.demo.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.format.NumberFormat;
import cn.szhg.base.utils.excel.annotation.ExcelPropertyType;
import lombok.Data;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 用户信息导入导出实体
 */
@Data
public class UserExcelVO {

    @ExcelProperty(value = "用户ID", index = 0)
    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.EXPORT)
    private Long userId;

    @NotBlank(message = "姓名不能为空")
    @ExcelProperty(value = "姓名", index = 1)
    private String userName;

    @Min(value = 18, message = "年龄不能小于18岁")
    @Max(value = 65, message = "年龄不能大于65岁")
    @ExcelProperty(value = "年龄", index = 2)
    private Integer age;

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    @ExcelProperty(value = "手机号", index = 3)
    private String phone;

    @Email(message = "邮箱格式不正确")
    @ExcelProperty(value = "邮箱", index = 4)
    private String email;

    @ExcelProperty(value = "部门", index = 5)
    private String deptName;

    @DecimalMin(value = "0", message = "薪资不能为负数")
    @NumberFormat("#.##")
    @ExcelProperty(value = "薪资", index = 6)
    private BigDecimal salary;

    @ExcelProperty(value = "入职时间", index = 7)
    @DateTimeFormat("yyyy-MM-dd")
    private Date joinDate;

    @ExcelProperty(value = "状态", index = 8)
    private String status;

    @ExcelProperty(value = "备注", index = 9)
    @ExcelPropertyType(type = ExcelPropertyType.TypeEnum.IMPORT)
    private String remark;
}
```

## 使用方法

### 1. 数据导入

#### 1.1 同步导入（小数据量）

```java
@RestController
@RequestMapping("/user")
public class UserController {

    @PostMapping("/import/sync")
    public Result<String> importUserSync(@RequestParam("file") MultipartFile file) {
        try (InputStream inputStream = file.getInputStream()) {
            List<UserExcelVO> users = ExcelUtils.importExcel(inputStream, UserExcelVO.class);
            
            // 处理导入的数据
            userService.batchInsert(users);
            
            return Result.success("导入成功，共导入" + users.size() + "条数据");
        } catch (IOException e) {
            return Result.error("文件读取失败");
        }
    }
}
```

#### 1.2 异步导入（带校验）

```java
@PostMapping("/import/async")
public Result<String> importUserAsync(@RequestParam("file") MultipartFile file) {
    try (InputStream inputStream = file.getInputStream()) {
        // 开启数据校验
        ExcelResult<UserExcelVO> result = ExcelUtils.importExcel(inputStream, UserExcelVO.class, true);
        
        List<UserExcelVO> successList = result.getList();
        List<String> errorList = result.getErrorList();
        
        if (!errorList.isEmpty()) {
            // 有错误数据，返回错误信息
            return Result.error("导入失败：" + String.join("; ", errorList));
        }
        
        // 处理成功的数据
        userService.batchInsert(successList);
        
        return Result.success("导入成功，共导入" + successList.size() + "条数据");
    } catch (IOException e) {
        return Result.error("文件读取失败");
    }
}
```

#### 1.3 自定义监听器导入

```java
@Component
public class UserImportListener extends AnalysisEventListener<UserExcelVO> implements ExcelListener<UserExcelVO> {

    private static final int BATCH_SIZE = 1000;
    private List<UserExcelVO> cachedDataList = new ArrayList<>();
    private ExcelResult<UserExcelVO> excelResult = new DefautExcelResult<>();

    @Autowired
    private UserService userService;

    @Override
    public void invoke(UserExcelVO data, AnalysisContext context) {
        // 数据校验
        validateData(data, context.readRowHolder().getRowIndex());
        
        cachedDataList.add(data);
        
        // 批量处理
        if (cachedDataList.size() >= BATCH_SIZE) {
            saveData();
            cachedDataList.clear();
        }
        
        excelResult.getList().add(data);
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        // 处理剩余数据
        if (!cachedDataList.isEmpty()) {
            saveData();
        }
    }

    private void saveData() {
        userService.batchInsert(cachedDataList);
    }

    private void validateData(UserExcelVO data, int rowIndex) {
        // 自定义校验逻辑
        if (userService.existsByPhone(data.getPhone())) {
            excelResult.getErrorList().add("第" + (rowIndex + 1) + "行：手机号已存在");
        }
    }

    @Override
    public ExcelResult<UserExcelVO> getExcelResult() {
        return excelResult;
    }
}

// 控制器中使用
@PostMapping("/import/custom")
public Result<String> importUserCustom(@RequestParam("file") MultipartFile file) {
    try (InputStream inputStream = file.getInputStream()) {
        UserImportListener listener = new UserImportListener();
        ExcelResult<UserExcelVO> result = ExcelUtils.importExcel(inputStream, UserExcelVO.class, listener);
        
        if (!result.getErrorList().isEmpty()) {
            return Result.error("导入失败：" + String.join("; ", result.getErrorList()));
        }
        
        return Result.success("导入成功，共导入" + result.getList().size() + "条数据");
    } catch (IOException e) {
        return Result.error("文件读取失败");
    }
}
```

### 2. 数据导出

#### 2.1 简单导出

```java
@GetMapping("/export")
public void exportUsers() {
    List<UserExcelVO> users = userService.getAllUsers();
    ExcelUtils.exportExcel(users, "用户信息", UserExcelVO.class);
}
```

#### 2.2 带合并单元格的导出

```java
@GetMapping("/export/merge")
public void exportUsersWithMerge() {
    List<UserExcelVO> users = userService.getAllUsers();
    HttpServletResponse response = ServletUtils.getResponse();
    ExcelUtils.exportExcel(users, "用户信息", UserExcelVO.class, true, response);
}
```

#### 2.3 自定义响应对象导出

```java
@GetMapping("/export/custom")
public void exportUsersCustom(HttpServletResponse response) {
    List<UserExcelVO> users = userService.getAllUsers();
    ExcelUtils.exportExcel(users, "用户信息", UserExcelVO.class, false, response);
}
```

### 3. 模板导出

#### 3.1 单表模板导出

```java
@GetMapping("/export/template")
public void exportTemplate() {
    // 准备模板数据
    List<Object> dataList = new ArrayList<>();
    
    Map<String, Object> data1 = new HashMap<>();
    data1.put("userName", "张三");
    data1.put("age", 25);
    data1.put("deptName", "技术部");
    dataList.add(data1);
    
    Map<String, Object> data2 = new HashMap<>();
    data2.put("userName", "李四");
    data2.put("age", 30);
    data2.put("deptName", "销售部");
    dataList.add(data2);
    
    ExcelUtils.exportTemplate(dataList, "用户报表", "templates/user_template.xlsx");
}
```

#### 3.2 多表模板导出

```java
@GetMapping("/export/multi-template")
public void exportMultiTemplate() {
    Map<String, Object> data = new HashMap<>();
    
    // 用户列表数据
    List<UserExcelVO> users = userService.getAllUsers();
    data.put("users", users);
    
    // 部门统计数据
    List<DeptStatVO> deptStats = deptService.getDeptStats();
    data.put("deptStats", deptStats);
    
    // 汇总数据
    Map<String, Object> summary = new HashMap<>();
    summary.put("totalUsers", users.size());
    summary.put("totalDepts", deptStats.size());
    summary.put("reportDate", new Date());
    data.put("summary", summary);
    
    HttpServletResponse response = ServletUtils.getResponse();
    ExcelUtils.exportTemplateMultiList(data, "综合报表", "templates/multi_template.xlsx", response);
}
```

### 4. 模板下载

```java
@GetMapping("/template/download")
public void downloadTemplate() {
    ExcelUtils.downloadTemplate("用户导入模板", "templates/user_import_template.xlsx");
}
```

## Excel模板文件格式

### 单表模板格式
模板中使用 `{.属性名}` 的格式：

```
用户信息表
姓名：{.userName}
年龄：{.age}
部门：{.deptName}
```

### 多表模板格式
模板中使用 `{key.属性名}` 的格式：

```
报表标题：{summary.reportDate}
总用户数：{summary.totalUsers}

用户列表：
姓名        年龄        部门
{users.userName}  {users.age}  {users.deptName}

部门统计：
部门名称    人数
{deptStats.deptName}  {deptStats.userCount}
```

## 错误处理

### 常见异常处理

```java
@PostMapping("/import")
public Result<String> importData(@RequestParam("file") MultipartFile file) {
    try (InputStream inputStream = file.getInputStream()) {
        ExcelResult<UserExcelVO> result = ExcelUtils.importExcel(inputStream, UserExcelVO.class, true);
        
        if (!result.getErrorList().isEmpty()) {
            // 记录错误日志
            log.error("Excel导入失败：{}", result.getErrorList());
            return Result.error("导入失败", result.getErrorList());
        }
        
        return Result.success("导入成功");
        
    } catch (IOException e) {
        log.error("文件读取失败", e);
        return Result.error("文件读取失败");
    } catch (Exception e) {
        log.error("导入异常", e);
        return Result.error("系统异常，请联系管理员");
    }
}
```


## 注意事项

1. **模板文件路径**：模板文件必须放在 `resources` 目录下
2. **字段顺序**：导入时字段顺序必须与Excel列顺序一致
3. **数据类型**：确保Excel数据类型与实体类字段类型匹配
4. **校验规则**：合理设置校验规则，避免过于严格导致导入失败
5. **异常处理**：做好异常处理，给用户友好的错误提示
6. **内存管理**：处理大文件时注意内存使用，避免内存溢出

## 扩展功能

### 自定义转换器

```java
public class CustomDateConverter implements Converter<Date> {
    
    @Override
    public Class<Date> supportJavaTypeKey() {
        return Date.class;
    }
    
    @Override
    public CellDataTypeEnum supportExcelTypeKey() {
        return CellDataTypeEnum.STRING;
    }
    
    @Override
    public Date convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
        String dateStr = cellData.getStringValue();
        // 自定义日期解析逻辑
        return parseDate(dateStr);
    }
    
    @Override
    public WriteCellData<String> convertToExcelData(Date value, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
        return new WriteCellData<>(formatDate(value));
    }
}
```

### 自定义样式

```java
public class CustomCellStyleStrategy extends AbstractCellStyleStrategy {
    
    @Override
    protected void setHeadCellStyle(Cell cell, Head head, Integer relativeRowIndex) {
        // 设置表头样式
    }
    
    @Override
    protected void setContentCellStyle(Cell cell, Head head, Integer relativeRowIndex) {
        // 设置内容样式
    }
}
```

通过以上指南，您可以快速上手使用 ExcelUtils 工具类进行 Excel 的导入导出操作。