package cn.szhg.api.customsbusiness.service;



import cn.szhg.api.customsbusiness.dto.check.CheckDetailRequestDto;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailResponseVo;
import cn.szhg.api.customsbusiness.vo.check.CheckDetailWorkFlowVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;


import java.util.List;

/**
 * @author taosen
 */
public interface CheckFacadeService {


    /**
     *固定查询模型监管人数
     * @return 人数
     */
    Integer selectPersonName();

    /**
     * 连续跟科详情页
     * @return
     */
     List<CheckDetailResponseVo>selectGoodsFollowDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取中控未查验模型详情数据
     */
    List<CheckDetailResponseVo> selectHitNotCheckDetail(CheckDetailRequestDto checkDetailRequestDto);


    /**
     * 获取查验集中度模型详情数据
     */
    List<CheckDetailResponseVo> selectCheckFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取查验改派集中度模型详情数据
     * @param checkDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> selectModifyDistributionFocusDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取解控前删单模型详情数据
     * @param checkDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> selectControlDeleteOrderDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取流程日志数据，要分页
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailWorkFlowVo> selectDetailWorkflow(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取查验记录异常模型详情数据
     * @param checkDetailRequestDto
     * @return
     */
    List<CheckDetailResponseVo> selectCheckRecordAbnormalDetail(CheckDetailRequestDto checkDetailRequestDto);

    /**
     * 获取查验记录异常模型详情数据日志数据
     * @param checkDetailRequestDto
     * @return
     */
    Page<CheckDetailWorkFlowVo> selectCheckRecordAbnormalWorkflow(CheckDetailRequestDto checkDetailRequestDto);


}
