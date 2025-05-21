package cn.szhg.agent.service.H4AService;

import lombok.extern.slf4j.Slf4j;

import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import javax.xml.ws.WebEndpoint;
import javax.xml.ws.WebServiceClient;
import javax.xml.ws.WebServiceFeature;
import java.net.MalformedURLException;
import java.net.URL;

@Slf4j
@WebServiceClient(name = "NotifyService",
        wsdlLocation = "http://szhb2012wgweb1/HBPlusWebApp/CommonService/NotifyService.asmx?wsdl",
        targetNamespace = "http://tempuri.org/")
public class NotifyService extends Service {
    public final static URL WSDL_LOCATION;
    public final static QName SERVICE = new QName("http://tempuri.org/", "NotifyService");
    public final static QName NotifyServiceSoap12 = new QName("http://tempuri.org/", "NotifyServiceSoap12");
    public final static QName NotifyServiceSoap = new QName("http://tempuri.org/", "NotifyServiceSoap");

    static {
        URL url = null;
        try {
            url = new URL("http://szhb2012wgweb1/HBPlusWebApp/CommonService/NotifyService.asmx?wsdl");
        } catch (MalformedURLException e) {
            log.info("Can not initialize the default wsdl from {}", "http://szhb2012wgweb1/HBPlusWebApp/CommonService/NotifyService.asmx?wsdl", e);
        }
        WSDL_LOCATION = url;
    }

    public NotifyService(URL wsdlLocation) {
        super(wsdlLocation, SERVICE);
    }



    public NotifyService(URL wsdlLocation, QName serviceName) {
        super(wsdlLocation, serviceName);
    }

    public NotifyService() {
        super(WSDL_LOCATION, SERVICE);
    }

    @WebEndpoint(name = "NotifyServiceSoap12")
    public NotifyServiceSoap getNotifyServiceSoap12() {
        return super.getPort(NotifyServiceSoap12, NotifyServiceSoap.class);
    }

    @WebEndpoint(name = "NotifyServiceSoap12")
    public NotifyServiceSoap getNotifyServiceSoap12(WebServiceFeature... features) {
        return super.getPort(NotifyServiceSoap12, NotifyServiceSoap.class, features);
    }

    @WebEndpoint(name = "NotifyServiceSoap")
    public NotifyServiceSoap getNotifyServiceSoap() {
        return super.getPort(NotifyServiceSoap, NotifyServiceSoap.class);
    }

    @WebEndpoint(name = "NotifyServiceSoap")
    public NotifyServiceSoap getNotifyServiceSoap(WebServiceFeature... features) {
        return super.getPort(NotifyServiceSoap, NotifyServiceSoap.class, features);
    }
}
