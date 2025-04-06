package cn.szhg.api.notice.service;

/**
 * @author lichong
 */
public interface NoticeFacadeService {


    /**
     * 发送h2012通知
     *
     * @param toUserSanTongYiId 发送给关员的三统一id
     * @param toCustomsCode 发送给关员的关号
     * @param message 通知内容
     * @return 是否发送成功
     */
    Boolean sendH2012Notice(String toUserSanTongYiId,String toCustomsCode,String message);


    /**
     * 发送短信通知
     *
     * @param toUserSanTongYiId 发送给关员的三统一id
     * @param toCustomsCode 发送给关员的关号
     * @param message 通知内容
     * @return 是否发送成功
     */
    Boolean sendMsg(String toUserSanTongYiId,String toCustomsCode,String message);
}
