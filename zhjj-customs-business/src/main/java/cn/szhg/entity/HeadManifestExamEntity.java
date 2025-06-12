package cn.szhg.entity;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@TableName("head_manifest_exam")
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain=true)
public class HeadManifestExamEntity {


    @TableField(value = "ENTRY_ID")
    private String entryId;

    @TableField(value = "MANIFEST_ID")
    private String manifestId;

    @TableField(value = "INSPECTION_RECORD_NO")
    private String inspectionRecordNo;

    @TableField(value = "AGENT_NAME")
    private String agentName;
}
