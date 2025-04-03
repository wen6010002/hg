//package cn.szhg.tduck.system.service.impl;
//
//import cn.hutool.core.util.ObjectUtil;
//import cn.szhg.tduck.common.exception.BaseException;
//import cn.szhg.tduck.system.entity.SysDictDataEntity;
//import cn.szhg.tduck.system.entity.SysDictTypeEntity;
//import cn.szhg.tduck.system.service.SysDictDataService;
//import cn.szhg.tduck.system.service.SysDictTypeService;
//import com.baomidou.mybatisplus.core.toolkit.Wrappers;
//import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
//
//import jakarta.annotation.PostConstruct;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//
///**
// * 数据字典-字典类型 业务层处理
// *
// * @author smalljop
// */
//@Service
//@RequiredArgsConstructor
//public abstract class SysDictTypeServiceImpl  implements SysDictTypeService {
//
//    private final SysDictDataService sysDictDataService;
//
//    /**
//     * 项目启动时,初始化字典到缓存
//     */
//    @PostConstruct
//    public void init() {
//        loadingDictCache();
//    }
//
//    /**
//     * 根据字典类型查询字典数据
//     *
//     * @param dictType 字典类型
//     * @return 字典数据集合信息
//     */
////    @Override
////    public List<SysDictDataEntity> getDictDataByType(String dictType) {
////        List<SysDictDataEntity> dictDataList = DictUtils.getDictCache(dictType);
////        if (ObjectUtil.isNotEmpty(dictDataList)) {
////            return dictDataList;
////        }
////        dictDataList = sysDictDataService.list(Wrappers.<SysDictDataEntity>lambdaQuery().eq(SysDictDataEntity::getDictType, dictType));
////        if (ObjectUtil.isNotEmpty(dictDataList)) {
////            DictUtils.setDictCache(dictType, dictDataList);
////            return dictDataList;
////        }
////        return null;
////    }
////
////    /**
////     * 批量删除字典类型信息
////     *
////     * @param dictIds 需要删除的字典ID
////     */
////    @Override
////    public void deleteDictTypeByIds(List<Long> dictIds) {
////        for (Long dictId : dictIds) {
////            SysDictTypeEntity dictType = this.getById(dictId);
////            if (sysDictDataService.count(Wrappers.<SysDictDataEntity>lambdaQuery().eq(SysDictDataEntity::getDictType, dictType.getDictType())) > 0) {
////                throw new BaseException(String.format("%1$s已分配,不能删除", dictType.getDictName()));
////            }
////            sysDictDataService.removeById(dictId);
////            DictUtils.removeDictCache(dictType.getDictType());
////        }
////    }
////
////    /**
////     * 加载字典缓存数据
////     */
////    @Override
////    public void loadingDictCache() {
////        List<SysDictTypeEntity> dictTypeList = this.list();
////        for (SysDictTypeEntity dictType : dictTypeList) {
////            List<SysDictDataEntity> dictDataList = sysDictDataService.getDictDataList(dictType.getDictType());
////            DictUtils.setDictCache(dictType.getDictType(), dictDataList);
////        }
////    }
////
////    /**
////     * 清空字典缓存数据
////     */
////    @Override
////    public void clearDictCache() {
////        DictUtils.clearDictCache();
////    }
////
////    /**
////     * 重置字典缓存数据
////     */
////    @Override
////    public void resetDictCache() {
////        clearDictCache();
////        loadingDictCache();
////    }
////
////    /**
////     * 新增保存字典类型信息
////     *
////     * @param dict 字典类型信息
////     * @return 结果
////     */
////    @Override
////    public boolean saveDictType(SysDictTypeEntity dict) {
////        boolean flag = this.save(dict);
////        if (flag) {
////            DictUtils.setDictCache(dict.getDictType(), null);
////        }
////        return flag;
////    }
////
////    /**
////     * 修改保存字典类型信息
////     *
////     * @param dict 字典类型信息
////     * @return 结果
////     */
////    @Override
////    @Transactional(rollbackFor = {Exception.class})
////    public boolean updateDictType(SysDictTypeEntity dict) {
////        SysDictTypeEntity oldDict = this.getById(dict.getId());
////        sysDictDataService.update(new SysDictDataEntity() {{
////            setDictType(dict.getDictType());
////        }}, Wrappers.<SysDictDataEntity>lambdaUpdate().eq(SysDictDataEntity::getDictType, oldDict.getDictType()));
////        boolean flag = this.updateById(dict);
////        if (flag) {
////            List<SysDictDataEntity> dictDataList = sysDictDataService.getDictDataList(dict.getDictType());
////            DictUtils.setDictCache(dict.getDictType(), dictDataList);
////        }
////        return flag;
////    }
////
////    /**
////     * 校验字典类型称是否唯一
////     *
////     * @param dict 字典类型
////     * @return 结果
////     */
////    @Override
////    public String checkDictTypeUnique(SysDictTypeEntity dict) {
////        String dictId = ObjectUtil.isNull(dict.getId()) ? "-1L" : dict.getId();
////        SysDictTypeEntity dictType = this.getOne(Wrappers.<SysDictTypeEntity>lambdaQuery()
////                .eq(SysDictTypeEntity::getDictType, dict.getDictType()));
////        if (ObjectUtil.isNotNull(dictType) && ObjectUtil.notEqual(dictType.getId(), dictId)) {
////            return UserConstants.NOT_UNIQUE;
////        }
////        return UserConstants.UNIQUE;
////    }
//
//
//
//
//    @Override
//    public void deleteDictTypeByIds(List<Long> dictIds) {
//
//    }
//
//    @Override
//    public void loadingDictCache() {
//
//    }
//
//    @Override
//    public void clearDictCache() {
//
//    }
//
//    @Override
//    public void resetDictCache() {
//
//    }
//
//
//    public boolean saveDictType(SysDictTypeEntity dict) {
//        return false;
//    }
//
//
//    public boolean updateDictType(SysDictTypeEntity dict) {
//        return false;
//    }
//
//
//    public String checkDictTypeUnique(SysDictTypeEntity dictType) {
//        return "";
//    }
//}
