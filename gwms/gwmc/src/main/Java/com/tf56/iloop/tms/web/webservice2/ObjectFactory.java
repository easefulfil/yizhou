
package com.tf56.iloop.tms.web.webservice2;

import com.tf56.iloop.tms.web.webservice2.ResponseTraInfo;
import com.tf56.iloop.tms.web.webservice2.SendTransport;
import com.tf56.iloop.tms.web.webservice2.SendTransportResponse;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.tf56.iloop.tms.web.webservice package. 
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

    private final static QName _SendTransport_QNAME = new QName("http://webservice.web.tms.iloop.tf56.com/", "sendTransport");
    private final static QName _SendTransportResponse_QNAME = new QName("http://webservice.web.tms.iloop.tf56.com/", "sendTransportResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.tf56.iloop.tms.web.webservice
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link SendTransport }
     * 
     */
    public SendTransport createSendTransport() {
        return new SendTransport();
    }

    /**
     * Create an instance of {@link SendTransportResponse }
     * 
     */
    public SendTransportResponse createSendTransportResponse() {
        return new SendTransportResponse();
    }

    /**
     * Create an instance of {@link RequestTraInfo }
     * 
     */
    public RequestTraInfo createRequestTraInfo() {
        return new RequestTraInfo();
    }

    /**
     * Create an instance of {@link Datalist }
     * 
     */
    public Datalist createDatalist() {
        return new Datalist();
    }

    /**
     * Create an instance of {@link Data }
     * 
     */
    public Data createData() {
        return new Data();
    }

    /**
     * Create an instance of {@link MaterialDtls }
     * 
     */
    public MaterialDtls createMaterialDtls() {
        return new MaterialDtls();
    }

    /**
     * Create an instance of {@link MateralDtl }
     * 
     */
    public MateralDtl createMateralDtl() {
        return new MateralDtl();
    }

    /**
     * Create an instance of {@link Header }
     * 
     */
    public Header createHeader() {
        return new Header();
    }

    /**
     * Create an instance of {@link ResponseTraInfo }
     * 
     */
    public ResponseTraInfo createResponseTraInfo() {
        return new ResponseTraInfo();
    }

    /**
     * Create an instance of {@link Result }
     * 
     */
    public Result createResult() {
        return new Result();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SendTransport }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://webservice.web.tms.iloop.tf56.com/", name = "sendTransport")
    public JAXBElement<SendTransport> createSendTransport(SendTransport value) {
        return new JAXBElement<SendTransport>(_SendTransport_QNAME, SendTransport.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SendTransportResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://webservice.web.tms.iloop.tf56.com/", name = "sendTransportResponse")
    public JAXBElement<SendTransportResponse> createSendTransportResponse(SendTransportResponse value) {
        return new JAXBElement<SendTransportResponse>(_SendTransportResponse_QNAME, SendTransportResponse.class, null, value);
    }

}
