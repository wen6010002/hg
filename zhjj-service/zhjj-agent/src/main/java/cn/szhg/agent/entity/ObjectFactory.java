
package cn.szhg.agent.entity;



import javax.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.zkbh.modules.bus.notifyService package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {


    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.zkbh.modules.bus.notifyService
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link SendTasks }
     * 
     */
    public SendTasks createSendTasks() {
        return new SendTasks();
    }

    /**
     * Create an instance of {@link SendTasksResponse }
     * 
     */
    public SendTasksResponse createSendTasksResponse() {
        return new SendTasksResponse();
    }

    /**
     * Create an instance of {@link SendNofify }
     * 
     */
    public SendNofify createSendNofify() {
        return new SendNofify();
    }

    /**
     * Create an instance of {@link SendNofifyResponse }
     * 
     */
    public SendNofifyResponse createSendNofifyResponse() {
        return new SendNofifyResponse();
    }

    /**
     * Create an instance of {@link SetTaskAccomplished }
     * 
     */
    public SetTaskAccomplished createSetTaskAccomplished() {
        return new SetTaskAccomplished();
    }

    /**
     * Create an instance of {@link SetTaskAccomplishedResponse }
     * 
     */
    public SetTaskAccomplishedResponse createSetTaskAccomplishedResponse() {
        return new SetTaskAccomplishedResponse();
    }

    /**
     * Create an instance of {@link SendSMS }
     * 
     */
    public SendSMS createSendSMS() {
        return new SendSMS();
    }

    /**
     * Create an instance of {@link SendSMSResponse }
     * 
     */
    public SendSMSResponse createSendSMSResponse() {
        return new SendSMSResponse();
    }

}
