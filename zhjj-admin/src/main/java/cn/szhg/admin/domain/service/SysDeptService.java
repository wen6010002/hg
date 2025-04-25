package cn.szhg.admin.domain.service;

import cn.szhg.admin.domain.entity.SysDept;
import cn.szhg.api.admin.request.DeptPageQueryRequest;
import cn.szhg.api.admin.response.data.DeptInfo;
import cn.szhg.base.entity.TreeNode;
import cn.szhg.base.response.PageResponse;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author 30597
 * @description 针对表【sys_dept】的数据库操作Service
 * @createDate 2025-04-14 10:40:50
 */
public interface SysDeptService extends IService<SysDept> {

    List<TreeNode> getAllDeptTreeList();

    List<SysDept> getByUserId(String userId);

    PageResponse<DeptInfo> pageQuery(DeptPageQueryRequest request);
}
