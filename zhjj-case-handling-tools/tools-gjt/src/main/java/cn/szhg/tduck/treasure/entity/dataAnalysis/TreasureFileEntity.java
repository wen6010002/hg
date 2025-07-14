package cn.szhg.tduck.treasure.entity.dataAnalysis;

import cn.hutool.core.date.DatePattern;
import cn.hutool.core.util.ObjectUtil;
import cn.szhg.tduck.common.entity.TreasureBaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 数据宝典-文件 treasure_file
 *
 * @author wuchaorun
 */
@Schema(description = "关纪通文件对象")
@Data
@TableName("treasure_file")
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TreasureFileEntity extends TreasureBaseEntity<TreasureFileEntity> {

    @Serial
    private static final long serialVersionUID = 1L;


    /**
     * 进度
     */
    @Schema(description = "提取进度")
    @TableField(exist = false)
    private Integer progress;

    /**
     * 文件名称
     */
    @Schema(description = "文件名称")
    private String fileName;

    /**
     * 文件路径
     */
    @Schema(description = "文件路径")
    private String filePath;

    /**
     * 上传时间
     **/
    @Schema(description = "上传时间")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private LocalDateTime uploadTime;

    /**
     * 上传IP
     */
    @Schema(description = "上传IP")
    private String uploadIp;

    /**
     * 文件状态（0:未处理;1:已提取;2:提取异常;）
     */
    @Schema(description = "文件状态（0:未处理;1:已提取;2:提取异常;）")
    private Integer status;

    /**
     * 文件状态：跟原文件进行数据重复(0:正常;1:源文件重复)
     */
    @Schema(description = "文件状态2")
    private String fileStatus;


    //todo 需不需要创建一个集合来存取不匹配的字段

    /**
     * 转换状态（0:未转换;1:转换成功;2:转换异常）
     */
    @Schema(description = "转换状态（0:未转换;1:转换成功;2:转换异常）")
    private String transformStatus;
    /**
     * 转换规则id
     */
    @Schema(description = "转换规则id")
    private String transformId;
    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remarks;
    /**
     * 所属专案id
     */
    @Schema(description = "所属专案id")
    private String caseId;

//    /**
//     * 文件file_id
//     */
//    @Schema(description = "文件file_id")
//    private String fileId;

    /**
     * sheetNum
     */
    @Schema(description = "sheetNum")
    private Integer sheetNum;
    /**
     * 文件名称
     */
    @Schema(description = "文件名称")
    @TableField(exist = false)
    private String name;

    /**
     * sheet名称
     */
    @Schema(description = "sheet名称")
    private String sheetName;

    /**
     * 文件路径
     */
    @Schema(description = "文件路径")
    @TableField(exist = false)
    private String url;


    /**
     * sheet集合
     * @return
     */
    @Schema(description = "多个sheet")
    @TableField(exist = false)
    private List<TreasureFileEntity> children;



    public String getFileName() {
        if (ObjectUtil.isNull(this.fileName)) {
            return this.name;
        }
        return this.fileName;
    }

    public String getFilePath() {
        if (ObjectUtil.isNull(this.filePath)) {
            return this.url;
        }
        return this.filePath;
    }

    public String getName() {
        if (ObjectUtil.isNull(this.name)) {
            return this.fileName;
        }
        return this.name;
    }

    public String getUrl() {
        if (ObjectUtil.isNull(this.url)) {
            return this.filePath;
        }
        return this.url;
    }

    // 充血模型
//    @TableField(exist = false)
//    private int process;
//
//    public void xxx(){
//        this.process+=10;
            // 更新缓存
//    }

}
