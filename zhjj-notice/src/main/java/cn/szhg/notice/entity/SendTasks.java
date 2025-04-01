
package cn.szhg.notice.entity;



import cn.szhg.notice.entity.enums.FileEmergency;
import cn.szhg.notice.entity.enums.TaskLevel;
import cn.szhg.notice.entity.enums.TaskStatus;

import javax.xml.bind.annotation.*;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>anonymous complex type的 Java 类。
 *
 * <p>以下模式片段指定包含在此类中的预期内容。
 *
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="applicationName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="programName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="level" type="{http://tempuri.org/}TaskLevel"/&gt;
 *         &lt;element name="emergency" type="{http://tempuri.org/}FileEmergency"/&gt;
 *         &lt;element name="taskStatus" type="{http://tempuri.org/}TaskStatus"/&gt;
 *         &lt;element name="taskStartTime" type="{http://www.w3.org/2001/XMLSchema}dateTime"/&gt;
 *         &lt;element name="subject" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="resourceID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="urlOriginalString" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="fromUserID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="fromUserName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="sendToUserID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="sendToUserName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "applicationName",
    "programName",
    "level",
    "emergency",
    "taskStatus",
    "taskStartTime",
    "subject",
    "resourceID",
    "urlOriginalString",
    "fromUserID",
    "fromUserName",
    "sendToUserID",
    "sendToUserName"
})
@XmlRootElement(name = "SendTasks")
public class SendTasks {

    protected String applicationName;
    protected String programName;
    @XmlElement(required = true)
    @XmlSchemaType(name = "string")
    protected TaskLevel level;
    @XmlElement(required = true)
    @XmlSchemaType(name = "string")
    protected FileEmergency emergency;
    @XmlElement(required = true)
    @XmlSchemaType(name = "string")
    protected TaskStatus taskStatus;
    @XmlElement(required = true)
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar taskStartTime;
    protected String subject;
    protected String resourceID;
    protected String urlOriginalString;
    protected String fromUserID;
    protected String fromUserName;
    protected String sendToUserID;
    protected String sendToUserName;

    /**
     * 获取applicationName属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getApplicationName() {
        return applicationName;
    }

    /**
     * 设置applicationName属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setApplicationName(String value) {
        this.applicationName = value;
    }

    /**
     * 获取programName属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getProgramName() {
        return programName;
    }

    /**
     * 设置programName属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setProgramName(String value) {
        this.programName = value;
    }

    /**
     * 获取level属性的值。
     *
     * @return
     *     possible object is
     *     {@link TaskLevel }
     *
     */
    public TaskLevel getLevel() {
        return level;
    }

    /**
     * 设置level属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link TaskLevel }
     *
     */
    public void setLevel(TaskLevel value) {
        this.level = value;
    }

    /**
     * 获取emergency属性的值。
     *
     * @return
     *     possible object is
     *     {@link FileEmergency }
     *
     */
    public FileEmergency getEmergency() {
        return emergency;
    }

    /**
     * 设置emergency属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link FileEmergency }
     *
     */
    public void setEmergency(FileEmergency value) {
        this.emergency = value;
    }

    /**
     * 获取taskStatus属性的值。
     *
     * @return
     *     possible object is
     *     {@link TaskStatus }
     *
     */
    public TaskStatus getTaskStatus() {
        return taskStatus;
    }

    /**
     * 设置taskStatus属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link TaskStatus }
     *
     */
    public void setTaskStatus(TaskStatus value) {
        this.taskStatus = value;
    }

    /**
     * 获取taskStartTime属性的值。
     *
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *
     */
    public XMLGregorianCalendar getTaskStartTime() {
        return taskStartTime;
    }

    /**
     * 设置taskStartTime属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *
     */
    public void setTaskStartTime(XMLGregorianCalendar value) {
        this.taskStartTime = value;
    }

    /**
     * 获取subject属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getSubject() {
        return subject;
    }

    /**
     * 设置subject属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setSubject(String value) {
        this.subject = value;
    }

    /**
     * 获取resourceID属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getResourceID() {
        return resourceID;
    }

    /**
     * 设置resourceID属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setResourceID(String value) {
        this.resourceID = value;
    }

    /**
     * 获取urlOriginalString属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getUrlOriginalString() {
        return urlOriginalString;
    }

    /**
     * 设置urlOriginalString属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setUrlOriginalString(String value) {
        this.urlOriginalString = value;
    }

    /**
     * 获取fromUserID属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getFromUserID() {
        return fromUserID;
    }

    /**
     * 设置fromUserID属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setFromUserID(String value) {
        this.fromUserID = value;
    }

    /**
     * 获取fromUserName属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getFromUserName() {
        return fromUserName;
    }

    /**
     * 设置fromUserName属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setFromUserName(String value) {
        this.fromUserName = value;
    }

    /**
     * 获取sendToUserID属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getSendToUserID() {
        return sendToUserID;
    }

    /**
     * 设置sendToUserID属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setSendToUserID(String value) {
        this.sendToUserID = value;
    }

    /**
     * 获取sendToUserName属性的值。
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getSendToUserName() {
        return sendToUserName;
    }

    /**
     * 设置sendToUserName属性的值。
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setSendToUserName(String value) {
        this.sendToUserName = value;
    }

}
