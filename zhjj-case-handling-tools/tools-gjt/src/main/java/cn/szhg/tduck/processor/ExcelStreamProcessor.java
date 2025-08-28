package cn.szhg.tduck.processor;

import cn.szhg.tduck.treasure.dto.TreasureTransactionDto;
import org.springframework.beans.BeansException;
import org.springframework.lang.Nullable;

/**
 * excel读取流处理接口
 */
public interface ExcelStreamProcessor{


    /**
     * excel读取前置处理
     * @param repeatDto 数据对象
     * @return treasureTransactionEntities 加工后的数据对象
     * @throws BeansException 抛出异常
     */
    @Nullable
    default Object postProcessBeforeDataRead(TreasureTransactionDto repeatDto) throws BeansException {
        return repeatDto;
    }


    /**
     * excel读取前置处理
     * @param repeatDto 数据对象
     * @return treasureTransactionEntities 加工后的数据对象
     * @throws BeansException 抛出异常
     */
    @Nullable
    default Object postProcessAfterDataRead(TreasureTransactionDto repeatDto) throws BeansException {
        return repeatDto;
    }
}
