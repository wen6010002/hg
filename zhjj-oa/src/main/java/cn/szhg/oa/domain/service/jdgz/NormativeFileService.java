package cn.szhg.oa.domain.service.jdgz;

import cn.szhg.oa.domain.entity.jdgz.NormativeFile;
import cn.szhg.oa.domain.entity.jdgz.request.NormativeFilePageRequest;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 规范性文件服务接口
 */
public interface NormativeFileService extends IService<NormativeFile> {

    /**
     * 分页查询
     * @param request 分页请求
     * @return 分页结果
     */
    Page<NormativeFile> queryPage(NormativeFilePageRequest request);

    /**
     * 保存信息
     * @param normativeFile 规范性文件信息
     * @return 是否保存成功
     */
    Boolean saveInfo(NormativeFile normativeFile);


}
