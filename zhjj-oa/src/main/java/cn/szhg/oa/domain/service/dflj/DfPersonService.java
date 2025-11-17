package cn.szhg.oa.domain.service.dflj;

import cn.szhg.oa.domain.entity.dflj.DfPerson;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * dflj子表表业务接口
 *
 * @author jin
 */
public interface DfPersonService extends IService<DfPerson> {

    /**
     * 根据主表ID查询所有子表信息
     */
    List<DfPerson> listByMainId(String mainId);
}