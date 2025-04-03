//package cn.szhg.tduck.system.service.impl;
//
//import cn.hutool.core.util.ObjectUtil;
//import cn.hutool.core.util.StrUtil;
//import cn.szhg.tduck.system.entity.SysDictDataEntity;
//import cn.szhg.tduck.system.service.SysDictDataService;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
///**
// * 数据字典-字典数据 业务层处理
// *
// * @author smalljop
// */
//@Service
//@RequiredArgsConstructor
//public abstract class SysDictDataServiceImpl implements SysDictDataService {
////    private final SysDictDataMapper dictDataMapper;
////
////    /**
////     * 根据字典类型和字典键值查询字典数据信息
////     *
////     * @param dictType  字典类型
////     * @param dictValue 字典键值
////     * @return 字典标签
////     */
////    @Override
////    public String getDictLabel(String dictType, String dictValue) {
////        SysDictDataEntity data = dictDataMapper.selectOne(Wrappers.<SysDictDataEntity>lambdaQuery()
////                .eq(SysDictDataEntity::getDictType, dictType).eq(SysDictDataEntity::getDictValue, dictValue).select(SysDictDataEntity::getDictLabel).last(CommonConstants.SQL_LIMIT_ONE));
////        if (ObjectUtil.isNotNull(data)) {
////            return data.getDictLabel();
////        }
////        return StrUtil.EMPTY;
////    }
////
////    /**
////     * 根据字典类型获取字典数据列表
////     *
////     * @param dictType 字典类型
////     * @return 字典数据列表
////     */
////    @Override
////    public List<SysDictDataEntity> getDictDataList(String dictType) {
////        return dictDataMapper.selectList(Wrappers.<SysDictDataEntity>lambdaQuery()
////                .eq(SysDictDataEntity::getDictType, dictType).eq(SysDictDataEntity::getStatus, SystemStatusEnum.OK.getCode()).orderByAsc(SysDictDataEntity::getSort));
////    }
////
////    /**
////     * 批量删除字典数据信息
////     *
////     * @param dictIds 需要删除的字典数据ID
////     */
////    @Override
////    public void deleteDictDataByIds(List<String> dictIds) {
////        for (String dictId : dictIds) {
////            SysDictDataEntity data = getById(dictId);
////            int row = dictDataMapper.deleteById(dictId);
////            this.setDictCache(data, row);
////        }
////    }
////
////    /**
////     * 新增保存字典数据信息
////     *
////     * @param data 字典数据信息
////     * @return 结果
////     */
////    @Override
////    public int saveDictData(SysDictDataEntity data) {
////        int row = dictDataMapper.insert(data);
////        setDictCache(data, row);
////        return row;
////    }
////
////    /**
////     * 修改保存字典数据信息
////     *
////     * @param data 字典数据信息
////     * @return 结果
////     */
////    @Override
////    public int updateDictData(SysDictDataEntity data) {
////        int row = dictDataMapper.updateById(data);
////        setDictCache(data, row);
////        return row;
////    }
////
////    /**
////     * 设置缓存
////     *
////     * @param data 字典数据
////     * @param row  结果
////     */
////    private void setDictCache(SysDictDataEntity data, int row) {
////        if (row > 0) {
////            List<SysDictDataEntity> dictDataList = dictDataMapper.selectList(Wrappers.<SysDictDataEntity>lambdaQuery()
////                    .eq(SysDictDataEntity::getDictType, data.getDictType()).eq(SysDictDataEntity::getStatus, SystemStatusEnum.OK.getCode()).orderByAsc(SysDictDataEntity::getSort));
////            DictUtils.setDictCache(data.getDictType(), dictDataList);
////        }
////    }
//
//
////    @Override
////    public List<SysDictDataEntity> getDictDataList(String dictType) {
////        return List.of();
////    }
//
//    @Override
//    public String getDictLabel(String dictType, String dictValue) {
//        return "";
//    }
//
//    @Override
//    public void deleteDictDataByIds(List<String> dictIds) {
//
//    }
//
//
//    public int saveDictData(SysDictDataEntity data) {
//        return 0;
//    }
//
//
//    public int updateDictData(SysDictDataEntity data) {
//        return 0;
//    }
//}
//
//
//
