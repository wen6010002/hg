package cn.szhg.videoanalysisweb.domain.entity;

import cn.szhg.mysql.entity.BaseEntity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 视频浓缩系统-车牌对象 treasure_license
 *
 * @author tduck
 * @date 2023-10-18 15:20:48
 */
@Data
@TableName("treasure_license")
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class TreasureLicenseEntity extends BaseEntity {

    private static final long serialVersionUID = 1L;

    /**
     * 国内车牌
     */
    private String domesticLicense;

    /**
     * 港牌
     */
    private String foreignLicense;

    /**
     * 专案id
     */
    @TableField(exist = false)
    private String caseId;

}
