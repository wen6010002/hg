package cn.szhg.tduck.treasure.constants;

/**
 * TreasureTransformRuleConstants 转换规则常量
 *
 * @author WuChaoRun
 * @createTime 2023/10/20 10:36:54
 */
public interface TreasureTransformRuleConstants {
    /**
     * 单次读取已有哈希列表的数量 （默认值为 10000）*
     */
    Integer BATCH_READ_HASH_NUM = 10000;
    /**
     * 单次插入的文件数据最大数量 （默认值为 1000）*
     */
    Integer BATCH_INSERT_NUM = 1000;
    /**
     * 一次性加载的文件数据最大数量 （默认值为 3000）*
     */
    Integer BATCH_NUM = 3000;
    /**
     * 补全名称前最大率 （默认值为 10000）*
     */
    Double BEFORE_COMPLETE_NAME_PROCESS_RATE = 90.00;
    /**
     * 进度完成最大率 （默认值为 10000）*
     */
    Double MAX_PROCESS_RATE = 100.00;
    /**
     * 进程-开始 0.01*
     */
    Double PROCESS_START = 0.01;
    /**
     * 进程-读取 0.1*
     */
    Double PROCESS_READ = 0.10;
    /**
     * 进程-清洗 0.5*
     */
    Double PROCESS_REMOVE = 0.50;
    /**
     * 进程-存储 0.4*
     */
    Double PROCESS_SAVE = 0.40;
    /**
     * 反馈单位;
     */
    String FEEDBACK_UNIT = "feedbackUnit";
    /**
     * 名称;
     */
    String NAME = "name";
    /**
     * 身份证;
     */
    String ID_CARD = "idCard";
    /**
     * 查询卡号;
     */
    String QUERY_CARD_NUMBER = "queryCardNumber";
    /**
     * 本方账号;
     */
    String CURRENT_COUNT = "currentCount";
    /**
     * 本方卡号;
     */
    String CURRENT_CARD = "currentCard";
    /**
     * 借贷标志;
     */
    String BORROW_FLAG = "borrowFlag";
    /**
     * 币种;
     */
    String CURRENCY_TYPE = "currencyType";
    /**
     * 交易金额;
     */
    String AMOUNT = "amount";
    /**
     * 交易余额;
     */
    String BALANCE = "balance";
    /**
     * 交易时间;
     */
    String TRADING_TIME = "tradingTime";
    /**
     * 交易流水号;
     */
    String SERIAL_NUMBER = "serialNumber";
    /**
     * 交易对方名称;
     */
    String TRADING_COUNTERPARTY_NAME = "tradingCounterpartyName";
    /**
     * 交易对方账号;
     */
    String TRADING_COUNTERPARTY_COUNT = "tradingCounterpartyCount";
    /**
     * 交易对方卡号;
     */
    String TRADING_COUNTERPARTY_CARD = "tradingCounterpartyCard";
    /**
     * 交易对方证件号码;
     */
    String TRADING_COUNTERPARTY_ID_CARD = "tradingCounterpartyIdCard";
    /**
     * 交易对手余额;
     */
    String TRADING_COUNTERPARTY_BALANCE = "tradingCounterpartyBalance";
    /**
     * 交易对方开户行;
     */
    String TRADING_COUNTERPARTY_BANK = "tradingCounterpartyBank";
    /**
     * 交易网点名称;
     */
    String TRANSACTION_PROXY_NAME = "transactionProxyName";
    /**
     * 交易发生地;
     */
    String TRANSACTION_ADDRESS = "transactionAddress";
    /**
     * 商户名称;
     */
    String COMPANY_NAME = "companyName";
    /**
     * 备注;
     */
    String REMARKS = "remarks";
    /**
     * 备注分割符号代表;
     */
    String REMARK_SEPARATOR_RE_STR = ";|；|\\.|。|,|，|-|、";
    /**
     * 备注分割符号代表;
     */
    String REMARK_SEPARATOR_STR = ";";
}
