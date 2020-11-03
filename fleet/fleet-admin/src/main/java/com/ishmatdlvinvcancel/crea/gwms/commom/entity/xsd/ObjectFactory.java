
package com.ishmatdlvinvcancel.crea.gwms.commom.entity.xsd;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.crea.gwms.commom.entity.xsd package. 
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

    private final static QName _ResultIssuccess_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "issuccess");
    private final static QName _ResultMessage_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "message");
    private final static QName _HeaderBbType_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "bbType");
    private final static QName _HeaderMsgId_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "msgId");
    private final static QName _HeaderOperTime_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "operTime");
    private final static QName _HeaderSendTime_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "sendTime");
    private final static QName _HeaderSenderSys_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "senderSys");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.crea.gwms.commom.entity.xsd
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Header }
     * 
     */
    public Header createHeader() {
        return new Header();
    }

    /**
     * Create an instance of {@link Result }
     * 
     */
    public Result createResult() {
        return new Result();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "issuccess", scope = Result.class)
    public JAXBElement<String> createResultIssuccess(String value) {
        return new JAXBElement<String>(_ResultIssuccess_QNAME, String.class, Result.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "message", scope = Result.class)
    public JAXBElement<String> createResultMessage(String value) {
        return new JAXBElement<String>(_ResultMessage_QNAME, String.class, Result.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "bbType", scope = Header.class)
    public JAXBElement<String> createHeaderBbType(String value) {
        return new JAXBElement<String>(_HeaderBbType_QNAME, String.class, Header.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "msgId", scope = Header.class)
    public JAXBElement<String> createHeaderMsgId(String value) {
        return new JAXBElement<String>(_HeaderMsgId_QNAME, String.class, Header.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "operTime", scope = Header.class)
    public JAXBElement<String> createHeaderOperTime(String value) {
        return new JAXBElement<String>(_HeaderOperTime_QNAME, String.class, Header.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "sendTime", scope = Header.class)
    public JAXBElement<String> createHeaderSendTime(String value) {
        return new JAXBElement<String>(_HeaderSendTime_QNAME, String.class, Header.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "senderSys", scope = Header.class)
    public JAXBElement<String> createHeaderSenderSys(String value) {
        return new JAXBElement<String>(_HeaderSenderSys_QNAME, String.class, Header.class, value);
    }

}
