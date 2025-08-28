//package cn.szhg.tduck.system.service;
//
//
//import cn.szhg.tduck.system.entity.SysDictDataEntity;
//import com.baomidou.mybatisplus.extension.service.IService;
//
//
//import java.util.List;
//
///**
// * 数据字典-字典数据 业务层
// *
// * @author smalljop
// */
//public interface SysDictDataService extends IService<SysDictDataEntity> {
//
//    /**
//     * 根据字典类型和字典键值查询字典数据信息
//     *
//     * @param dictType  字典类型
//     * @param dictValue 字典键值
//     * @return 字典标签
//     */
//    String getDictLabel(String dictType, String dictValue);
//
//    /**
//     * 根据字典类型获取字典数据列表
//     *
//     * @param dictType 字典类型
//     * @return 字典数据列表
//     */
//    List<SysDictDataEntity> getDictDataList(String dictType);
//
//    /**
//     * 批量删除字典数据信息
//     *
//     * @param dictIds 需要删除的字典数据ID
//     */
//    void deleteDictDataByIds(List<String> dictIds);
//
//    /**
//     * 新增保存字典数据信息
//     *
//     * @param data 字典数据信息
//     * @return 结果
//     */
//    int saveDictData(SysDictDataEntity data);
//
//    /**
//     * 修改保存字典数据信息
//     *
//     * @param data 字典数据信息
//     * @return 结果
//     */
//    int updateDictData(SysDictDataEntity data);
//}
