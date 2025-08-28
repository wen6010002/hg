package cn.szhg.smartbrain.modeling.entity.nonlaw;


import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 评分异常模型实体
 */
@Data
@TableName("rating_anomaly_model_clue")
public class RatingAnomalyEntity extends BaseEntity {

    /** 中标企业 */
    @TableField(value = "bid_company")
    private String bidCompany;

    /** 项目名称 */
    @TableField(value = "project_name")
    private String projectName;

    /** 标书设定的投标人条件 */
    @TableField(value = "conditions_of_bidding_document")
    private String conditionsOfBiddingDocument;

    /** 主观得分 */
    @TableField(value = "subject_score")
    private String subjectScore;

    /** 客观得分 */
    @TableField(value = "object_score")
    private String objectScore;

    /** 投标时间 */
    @TableField(value = "bidding_time")
    private String biddingTime;


    /** 所属关区代码 */
    @TableField(value = "customs_code")
    private String customsCode;

    /** 处理人*/
    @TableField(value = "operator")
    private String operator;

    /** 线索状态 */
    @TableField(value = "active")
    private Integer active;
}

