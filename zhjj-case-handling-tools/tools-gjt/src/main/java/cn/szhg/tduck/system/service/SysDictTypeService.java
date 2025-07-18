//package cn.szhg.tduck.system.service;
//
//import cn.szhg.tduck.system.entity.SysDictDataEntity;
//import cn.szhg.tduck.system.entity.SysDictTypeEntity;
//import com.baomidou.mybatisplus.extension.service.IService;
//
//
//import java.util.List;
//
///**
// * 数据字典-字典类型 业务层
// *
// * @author smalljop
// */
//public interface SysDictTypeService extends IService<SysDictTypeEntity> {
//
//
//    /**
//     * 根据字典类型查询信息
//     *
//     * @param dictType 字典类型
//     * @return 字典类型
//     */
//    List<SysDictDataEntity> getDictDataByType(String dictType);
//
//    /**
//     * 批量删除字典类型信息
//     *
//     * @param dictIds 需要删除的字典ID
//     */
//    void deleteDictTypeByIds(List<Long> dictIds);
//
//    /**
//     * 加载字典缓存数据
//     */
//    void loadingDictCache();
//
//    /**
//     * 清空字典缓存数据
//     */
//    void clearDictCache();
//
//    /**
//     * 重置字典缓存数据
//     */
//    void resetDictCache();
//
//
//    /**
//     * 新增保存字典类型信息
//     *
//     * @param dict 字典类型信息
//     * @return 结果
//     */
//    boolean saveDictType(SysDictTypeEntity dict);
//
//    /**
//     * 修改保存字典类型信息
//     *
//     * @param dict 字典类型信息
//     * @return 结果
//     */
//    boolean updateDictType(SysDictTypeEntity dict);
//
//    /**
//     * 校验字典类型称是否唯一
//     *
//     * @param dictType 字典类型
//     * @return 结果
//     */
//    String checkDictTypeUnique(SysDictTypeEntity dictType);
//}
