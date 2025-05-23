package cn.szhg.smartbrain.modeling.vo.nonlaw;


import cn.szhg.mysql.entity.BaseEntity;
import cn.szhg.smartbrain.modeling.vo.ModelHomeVo;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;


@Data
public class BenchmarkingRiskVo extends ModelHomeVo {

    /** 先行公司 */
    @TableField(value = "antecedents")
    private String antecedents;

    /** 后行公司 */
    @TableField(value = "consequents")
    private String consequents;

    /** 先行支持度 */
    @TableField(value = "antecedents_supports")
    private String antecedentsSupports;

    /** 后行支持度 */
    @TableField(value = "consequents_supports")
    private String consequentsSupports;

    /** 先行中标率 */
    @TableField(value = "antecedents_winning_rate")
    private String antecedentsWinningRate;

    /** 后行中标率 */
    @TableField(value = "consequents_winning_rate")
    private String consequentsWinningRate;

    /** 先行公司参与次数 */
    @TableField(value = "firstCount")
    private String firstCount;

    /** 后行公司参与次数 */
    @TableField(value = "secondCount")
    private String secondCount;

    /** 先行公司平均中标金额占比 */
    @TableField(value = "firstRate")
    private String firstRate;

    /** 后行公司平均中标金额占比*/
    @TableField(value = "secondRate")
    private String secondRate;

    /** 置信度*/
    @TableField(value = "confidence")
    private String confidence;

    /** 提升度 */
    @TableField(value = "lift")
    private String lift;

    /** 标书限制条件相似度 */
    @TableField(value = "similarity_of_documents")
    private String similarityOfDocuments;


    /** 问题时间 */
    @TableField(value = "problem_time")
    private String problemTime;
}

