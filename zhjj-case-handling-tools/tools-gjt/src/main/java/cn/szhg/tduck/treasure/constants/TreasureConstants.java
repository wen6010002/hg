package cn.szhg.tduck.treasure.constants;

/**
 * TreasureConstants 关纪通常量
 *
 * @author WuChaoRun
 * @createTime 2023/12/25 14:50:45
 */
public interface TreasureConstants {
    /**
     * 收入*
     */
    String BORROW_FLAG_REVENUE = "进";
    /**
     * 支出*
     */
    String BORROW_FLAG_EXPENSE = "出";
    /**
     * 收入*
     */
    String TRADING_FLAG_REVENUE = "收入";
    /**
     * 支出*
     */
    String TRADING_FLAG_EXPENSE = "支出";
    /**
     * 理财收入*
     */
    String FINANCE_TRADING_FLAG_REVENUE = "理财收入";
    /**
     * 理财支出*
     */
    String FINANCE_TRADING_FLAG_EXPENSE = "理财支出";
    /**
     * 理财*
     */
    String FINANCE_STR = "理财";
    /**
     * 默认时间格式*
     */
    String DEFAULT_TRADING_TIME_SLOT_FORMAT = "%Y-%m-%d";

    /**
     * 年分组
     */
    String TRADING_TIME_SLOT_YEAR = "%Y";
    /**
     * 月分组
     */
    String TRADING_TIME_SLOT_MONTH = "%Y-%m";

    /**
     * 已知合法收入*
     */
    String TRADING_FLAG_LAWFUL_REVENUE = "已知合法收入";
    /**
     * 其他收入*
     */
    String TRADING_FLAG_OTHER_REVENUE = "其他收入";
    /**
     * 他人转账规则*
     */
    String TRANSFER_OTHER = " AND treasure_transaction.`name` != treasure_transaction.trading_counterparty_name AND ( CHAR_LENGTH(treasure_transaction.trading_counterparty_name) < 3 )";

    /**
     * 匿名用户*
     */
    String ANONYMOUS_USER_NAME = "匿名用户";
    /**
     * 默认表名*
     */
    String DEFAULT_TABLE_NAME = "treasure_transaction";
    /**
     * 默认时间间隔天数*
     */
    Long DEFAULT_INTERVAL_DAYS = 30L;
    /**
     * 默认流水属性，其它*
     */
    String DEFAULT_STATEMENT_ATTRIBUTE = "其它";
    /**
     * 流水属性：工资*
     */
    String STATEMENT_ATTRIBUTE_SALARY = "工资";
    /**
     * 流水属性：个人转账|公司转账
     */
    String STATEMENT_ATTRIBUTE_TRANSFER = "个人转账|公司转账";
    /**
     * 流水属性：个人转账
     */
    String STATEMENT_ATTRIBUTE_TRANSFER_PERSONAL = "个人转账";
    /**
     * 流水属性：公司转账
     */
    String STATEMENT_ATTRIBUTE_TRANSFER_COMPANY = "公司转账";
    /**
     * 公司
     */
    String STATEMENT_ATTRIBUTE_COMPANY = "公司";
    /**
     * 公司
     */
    Integer STATEMENT_ATTRIBUTE_COMPANY_LENGTH = 5;
    /**
     * 流水属性判断字段，交易对方名称*
     */
    String STATEMENT_ATTRIBUTE_TRADING_COUNTERPARTY_NAME = "tradingCounterpartyName";
    /**
     * 流水属性判断字段，备注*
     */
    String STATEMENT_ATTRIBUTE_REMARKS = "remarks";


}
