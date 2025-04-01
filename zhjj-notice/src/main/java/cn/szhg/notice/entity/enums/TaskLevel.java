
package cn.szhg.notice.entity.enums;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>TaskLevel的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 * <p>
 * <pre>
 * &lt;simpleType name="TaskLevel"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="None"/&gt;
 *     &lt;enumeration value="VeryLow"/&gt;
 *     &lt;enumeration value="Low"/&gt;
 *     &lt;enumeration value="Normal"/&gt;
 *     &lt;enumeration value="High"/&gt;
 *     &lt;enumeration value="VeryHigh"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 *
 */
@XmlType(name = "TaskLevel")
@XmlEnum
public enum TaskLevel {

    @XmlEnumValue("None")
    NONE("None"),
    @XmlEnumValue("VeryLow")
    VERY_LOW("VeryLow"),
    @XmlEnumValue("Low")
    LOW("Low"),
    @XmlEnumValue("Normal")
    NORMAL("Normal"),
    @XmlEnumValue("High")
    HIGH("High"),
    @XmlEnumValue("VeryHigh")
    VERY_HIGH("VeryHigh");
    private final String value;

    TaskLevel(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static TaskLevel fromValue(String v) {
        for (TaskLevel c: TaskLevel.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
