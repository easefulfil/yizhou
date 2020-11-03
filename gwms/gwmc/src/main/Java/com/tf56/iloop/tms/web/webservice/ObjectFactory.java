
package com.tf56.iloop.tms.web.webservice;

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

    private final static QName _ConfirmTransport_QNAME = new QName("http://webservice.web.tms.iloop.tf56.com/", "confirmTransport");
    private final static QName _ConfirmTransportResponse_QNAME = new QName("http://webservice.web.tms.iloop.tf56.com/", "confirmTransportResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.tf56.iloop.tms.web.webservice
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ConfirmTransport }
     * 
     */
    public ConfirmTransport createConfirmTransport() {
        return new ConfirmTransport();
    }

    /**
     * Create an instance of {@link ConfirmTransportResponse }
     * 
     */
    public ConfirmTransportResponse createConfirmTransportResponse() {
        return new ConfirmTransportResponse();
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
     * Create an instance of {@link Header }
     * 
     */
    public Header createHeader() {
        return new Header();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConfirmTransport }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://webservice.web.tms.iloop.tf56.com/", name = "confirmTransport")
    public JAXBElement<ConfirmTransport> createConfirmTransport(ConfirmTransport value) {
        return new JAXBElement<ConfirmTransport>(_ConfirmTransport_QNAME, ConfirmTransport.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConfirmTransportResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://webservice.web.tms.iloop.tf56.com/", name = "confirmTransportResponse")
    public JAXBElement<ConfirmTransportResponse> createConfirmTransportResponse(ConfirmTransportResponse value) {
        return new JAXBElement<ConfirmTransportResponse>(_ConfirmTransportResponse_QNAME, ConfirmTransportResponse.class, null, value);
    }

}
