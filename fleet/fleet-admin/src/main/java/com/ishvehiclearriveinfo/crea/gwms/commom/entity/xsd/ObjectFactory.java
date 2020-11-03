
package com.ishvehiclearriveinfo.crea.gwms.commom.entity.xsd;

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

    private final static QName _RespItemCommonEntityItemId_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "item_id");
    private final static QName _RespItemCommonEntityRemark1_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "remark1");
    private final static QName _RespItemCommonEntityRemark2_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "remark2");
    private final static QName _RespItemCommonEntityRemark3_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "remark3");
    private final static QName _RespItemCommonEntityZeile_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "zeile");
    private final static QName _RespCommonEntityMblnr_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "mblnr");
    private final static QName _RespCommonEntityMsgText_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "msgText");
    private final static QName _RespCommonEntityResult_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "result");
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
     * Create an instance of {@link RespCommonEntity }
     * 
     */
    public RespCommonEntity createRespCommonEntity() {
        return new RespCommonEntity();
    }

    /**
     * Create an instance of {@link RespItemCommonEntity }
     * 
     */
    public RespItemCommonEntity createRespItemCommonEntity() {
        return new RespItemCommonEntity();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "item_id", scope = RespItemCommonEntity.class)
    public JAXBElement<String> createRespItemCommonEntityItemId(String value) {
        return new JAXBElement<String>(_RespItemCommonEntityItemId_QNAME, String.class, RespItemCommonEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "remark1", scope = RespItemCommonEntity.class)
    public JAXBElement<String> createRespItemCommonEntityRemark1(String value) {
        return new JAXBElement<String>(_RespItemCommonEntityRemark1_QNAME, String.class, RespItemCommonEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "remark2", scope = RespItemCommonEntity.class)
    public JAXBElement<String> createRespItemCommonEntityRemark2(String value) {
        return new JAXBElement<String>(_RespItemCommonEntityRemark2_QNAME, String.class, RespItemCommonEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "remark3", scope = RespItemCommonEntity.class)
    public JAXBElement<String> createRespItemCommonEntityRemark3(String value) {
        return new JAXBElement<String>(_RespItemCommonEntityRemark3_QNAME, String.class, RespItemCommonEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "zeile", scope = RespItemCommonEntity.class)
    public JAXBElement<String> createRespItemCommonEntityZeile(String value) {
        return new JAXBElement<String>(_RespItemCommonEntityZeile_QNAME, String.class, RespItemCommonEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "mblnr", scope = RespCommonEntity.class)
    public JAXBElement<String> createRespCommonEntityMblnr(String value) {
        return new JAXBElement<String>(_RespCommonEntityMblnr_QNAME, String.class, RespCommonEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "msgText", scope = RespCommonEntity.class)
    public JAXBElement<String> createRespCommonEntityMsgText(String value) {
        return new JAXBElement<String>(_RespCommonEntityMsgText_QNAME, String.class, RespCommonEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "remark1", scope = RespCommonEntity.class)
    public JAXBElement<String> createRespCommonEntityRemark1(String value) {
        return new JAXBElement<String>(_RespItemCommonEntityRemark1_QNAME, String.class, RespCommonEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "remark2", scope = RespCommonEntity.class)
    public JAXBElement<String> createRespCommonEntityRemark2(String value) {
        return new JAXBElement<String>(_RespItemCommonEntityRemark2_QNAME, String.class, RespCommonEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "remark3", scope = RespCommonEntity.class)
    public JAXBElement<String> createRespCommonEntityRemark3(String value) {
        return new JAXBElement<String>(_RespItemCommonEntityRemark3_QNAME, String.class, RespCommonEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "result", scope = RespCommonEntity.class)
    public JAXBElement<String> createRespCommonEntityResult(String value) {
        return new JAXBElement<String>(_RespCommonEntityResult_QNAME, String.class, RespCommonEntity.class, value);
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
