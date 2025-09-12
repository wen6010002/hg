package cn.szhg.smartbrain.largeScreen.service;

import cn.szhg.smartbrain.largeScreen.vo.ClearCustomsDataVO;
import cn.szhg.smartbrain.largeScreen.vo.CluesDataVO;

public interface ScreenCluesService {

    /**
     * 获取线索基础数据
     */
    CluesDataVO getCluesData();

    ClearCustomsDataVO getClearData();
}
