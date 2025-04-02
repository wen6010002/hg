
package cn.szhg.notice.entity.enums;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>FileEmergency的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 * <p>
 * <pre>
 * &lt;simpleType name="FileEmergency"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="None"/&gt;
 *     &lt;enumeration value="JiJian"/&gt;
 *     &lt;enumeration value="PingJi"/&gt;
 *     &lt;enumeration value="JiaJi"/&gt;
 *     &lt;enumeration value="TeJi"/&gt;
 *     &lt;enumeration value="TeTi"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 *
 */
@XmlType(name = "FileEmergency")
@XmlEnum
public enum FileEmergency {

    @XmlEnumValue("None")
    NONE("None"),
    @XmlEnumValue("JiJian")
    JI_JIAN("JiJian"),
    @XmlEnumValue("PingJi")
    PING_JI("PingJi"),
    @XmlEnumValue("JiaJi")
    JIA_JI("JiaJi"),
    @XmlEnumValue("TeJi")
    TE_JI("TeJi"),
    @XmlEnumValue("TeTi")
    TE_TI("TeTi");
    private final String value;

    FileEmergency(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static FileEmergency fromValue(String v) {
        for (FileEmergency c: FileEmergency.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
