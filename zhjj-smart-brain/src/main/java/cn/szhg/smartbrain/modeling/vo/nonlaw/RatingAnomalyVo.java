package cn.szhg.smartbrain.modeling.vo.nonlaw;


import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

/**
 * 评分异常模型出参
 */
@Data
public class RatingAnomalyVo extends ModelHomeVo {

    /** 中标企业 */
    @TableField(value = "bid_company")
    private String bidCompany;

    /** 项目名称 */
    @TableField(value = "project_name")
    private String projectName;


    /** 主观得分 */
    @TableField(value = "subject_score")
    private String subjectScore;

    /** 客观得分 */
    @TableField(value = "object_score")
    private String objectScore;

    /** 投标时间 */
    @TableField(value = "bidding_time")
    private String biddingTime;

}

