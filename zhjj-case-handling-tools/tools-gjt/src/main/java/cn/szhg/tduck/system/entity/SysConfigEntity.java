package cn.szhg.tduck.system.entity;

import cn.szhg.tduck.common.entity.SysBaseEntity;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.baomidou.mybatisplus.annotation.TableName;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 参数配置表 sys_config
 *
 * @author smalljop
 */
@Schema(description = "参数配置对象类")
@Data
@ExcelIgnoreUnannotated
@TableName("sys_config")
@EqualsAndHashCode(callSuper = false)
public class SysConfigEntity extends SysBaseEntity<SysConfigEntity> {

    private static final long serialVersionUID = 1L;

    /**
     * 参数名称
     */
    @Schema(description = "参数名称")
    @ExcelProperty(value = "参数名称")
    @NotBlank(message = "参数名称不能为空")
    @Size(max = 100, message = "参数名称不能超过100个字符")
    private String configName;

    /**
     * 参数键名
     */
    @Schema(description = "参数键名")
    @ExcelProperty(value = "参数键名")
    @NotBlank(message = "参数键名长度不能为空")
    @Size(max = 100, message = "参数键名长度不能超过100个字符")
    private String configKey;

    /**
     * 参数键值
     */
    @Schema(description = "参数键值")
    @ExcelProperty(value = "参数键值")
    @NotBlank(message = "参数键值不能为空")
    @Size(max = 500, message = "参数键值长度不能超过500个字符")
    private String configValue;

    /**
     * 系统内置（Y是 N否）
     */
    @Schema(description = "系统内置（Y是 N否）")
//    @ExcelProperty(value = "系统内置", converter = ExcelDictConvert.class)
//    @ExcelDictFormat(readConverterExp = "Y=是,N=否")
    private String configType;

    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;

}
