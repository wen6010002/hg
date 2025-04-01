
package cn.szhg.notice.entity.enums;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>TaskStatus的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 * <p>
 * <pre>
 * &lt;simpleType name="TaskStatus"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="Ban"/&gt;
 *     &lt;enumeration value="BiYue"/&gt;
 *     &lt;enumeration value="PuYue"/&gt;
 *     &lt;enumeration value="GuanZhu"/&gt;
 *     &lt;enumeration value="FanKui"/&gt;
 *     &lt;enumeration value="TongZhi"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 *
 */
@XmlType(name = "TaskStatus")
@XmlEnum
public enum TaskStatus {

    @XmlEnumValue("Ban")
    BAN("Ban"),
    @XmlEnumValue("BiYue")
    BI_YUE("BiYue"),
    @XmlEnumValue("PuYue")
    PU_YUE("PuYue"),
    @XmlEnumValue("GuanZhu")
    GUAN_ZHU("GuanZhu"),
    @XmlEnumValue("FanKui")
    FAN_KUI("FanKui"),
    @XmlEnumValue("TongZhi")
    TONG_ZHI("TongZhi");
    private final String value;

    TaskStatus(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static TaskStatus fromValue(String v) {
        for (TaskStatus c: TaskStatus.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
