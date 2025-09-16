package cn.szhg.smartbrain.largeScreen.service;

import cn.szhg.smartbrain.largeScreen.vo.AddCluesDataVO;
import cn.szhg.smartbrain.largeScreen.vo.ClearCustomsDataVO;
import cn.szhg.smartbrain.largeScreen.vo.CluesDataVO;

import java.util.List;

public interface ScreenCluesService {

    /**
     * 获取线索基础数据
     */
    CluesDataVO getCluesData();

    /**
     * 右侧运输工具、货物情况、官员、水客、团伙数据
     */
    ClearCustomsDataVO getClearData();

    /**
     * 新增线索曲线图数据
     */
    List<AddCluesDataVO> getAddCluesData();

}
