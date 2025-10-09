package cn.szhg.oa.domain.service.dflj;

import cn.szhg.api.oa.response.data.BusDfljTable;
import cn.szhg.base.utils.IPUtil;
import cn.szhg.oa.domain.entity.dflj.DfljTable;
import cn.szhg.oa.domain.entity.dflj.DfljTablePerson;
import cn.szhg.oa.domain.entity.dflj.request.DfljTablePageQueryRequest;
import cn.szhg.web.vo.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import java.time.LocalDate;
import java.util.List;

/**
 * 档案流转表服务接口
 * @author system
 * @since 2025-08-20
 */
public interface DfljTableService extends IService<DfljTable> {



    /**
     * 党廉分页查询
     * @param request 参数对象
     * @return 分页对象
     */
    IPage<DfljTable> queryPage(DfljTablePageQueryRequest request);

    /**
     * 根据关号和状态查询
     */
    List<BusDfljTable> getDataByCodeAndStatus(String code, String status);



    /**
     * 删除档案流转记录（仅允许删除草稿状态的记录）
     * @param id 记录ID
     * @return 是否删除成功
     */
    boolean deleteById(String id);



    /**
     * 添加党风廉政意见 申请
     * @param dfljTable 党廉信息
     * @return 是否添加成功
     */
    Boolean addDfljTable(DfljTable dfljTable);



    /**
     * 添加党风廉政意见 申请
     * @param dfljTable 党廉信息
     * @return 是否修改成功
     */
    Boolean updateDfljTable(DfljTable dfljTable);


    /**
     * 提交党风廉政意见 申请
     * @param id 党廉信息
     * @return 是否提交成功
     */
    Boolean submitDfljTable(String id);


    /**
     * 预览党廉对象
     * @param id 党廉信息
     * @return 是否提交成功
     */
    DfljTable previewDfljTable(String id);

    /**
     * 预览党廉对象
     * @param createTimeStart 开始时间 createTimeEnd 结束时间
     * @return 是否提交成功
     */
    Object statisticsDfljTable(LocalDate createTimeStart, LocalDate createTimeEnd);


    void exportDataDfljTable(DfljTablePageQueryRequest request);

    void exportLetterDfljTable(DfljTablePageQueryRequest request);

    /**
     * 撤回申请
     * @param id 主键id
     * @return 是否撤回成功
     */
    Result rollBack(String id);

    IPage<DfljTable> queryPageForLianzheng(DfljTablePageQueryRequest request);
}
