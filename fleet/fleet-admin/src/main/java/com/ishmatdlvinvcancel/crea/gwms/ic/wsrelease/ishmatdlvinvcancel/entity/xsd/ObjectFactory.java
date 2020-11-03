
package com.ishmatdlvinvcancel.crea.gwms.ic.wsrelease.ishmatdlvinvcancel.entity.xsd;

import com.ishmatdlvinvcancel.crea.gwms.commom.entity.xsd.Header;
import com.ishmatdlvinvcancel.crea.gwms.commom.entity.xsd.Result;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.crea.gwms.ic.wsrelease.ishmatdlvinvcancel.entity.xsd package. 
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

    private final static QName _IShMatdlvinvcancelWsEntityDataList_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "dataList");
    private final static QName _IShMatdlvinvcancelWsEntityHeader_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "header");
    private final static QName _DlvInvCancelResultEntityResult_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "result");
    private final static QName _IShMatdlvinvcancelCreatetime_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "createtime");
    private final static QName _IShMatdlvinvcancelDlvcorpname_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "dlvcorpname");
    private final static QName _IShMatdlvinvcancelDlvcorpsid_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "dlvcorpsid");
    private final static QName _IShMatdlvinvcancelDlvinvlid_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "dlvinvlid");
    private final static QName _IShMatdlvinvcancelIssuccess_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "issuccess");
    private final static QName _IShMatdlvinvcancelMessage_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "message");
    private final static QName _IShMatdlvinvcancelRemark1_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "remark1");
    private final static QName _IShMatdlvinvcancelRemark2_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "remark2");
    private final static QName _IShMatdlvinvcancelRemark3_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "remark3");
    private final static QName _IShMatdlvinvcancelTmsinvsid_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "tmsinvsid");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.crea.gwms.ic.wsrelease.ishmatdlvinvcancel.entity.xsd
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link IShMatdlvinvcancelWsEntity }
     * 
     */
    public IShMatdlvinvcancelWsEntity createIShMatdlvinvcancelWsEntity() {
        return new IShMatdlvinvcancelWsEntity();
    }

    /**
     * Create an instance of {@link IShMatdlvinvcancelWsDataEntity }
     * 
     */
    public IShMatdlvinvcancelWsDataEntity createIShMatdlvinvcancelWsDataEntity() {
        return new IShMatdlvinvcancelWsDataEntity();
    }

    /**
     * Create an instance of {@link IShMatdlvinvcancel }
     * 
     */
    public IShMatdlvinvcancel createIShMatdlvinvcancel() {
        return new IShMatdlvinvcancel();
    }

    /**
     * Create an instance of {@link DlvInvCancelResultEntity }
     * 
     */
    public DlvInvCancelResultEntity createDlvInvCancelResultEntity() {
        return new DlvInvCancelResultEntity();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IShMatdlvinvcancelWsDataEntity }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", name = "dataList", scope = IShMatdlvinvcancelWsEntity.class)
    public JAXBElement<IShMatdlvinvcancelWsDataEntity> createIShMatdlvinvcancelWsEntityDataList(IShMatdlvinvcancelWsDataEntity value) {
        return new JAXBElement<IShMatdlvinvcancelWsDataEntity>(_IShMatdlvinvcancelWsEntityDataList_QNAME, IShMatdlvinvcancelWsDataEntity.class, IShMatdlvinvcancelWsEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Header }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", name = "header", scope = IShMatdlvinvcancelWsEntity.class)
    public JAXBElement<Header> createIShMatdlvinvcancelWsEntityHeader( Header value) {
        return new JAXBElement<Header>(_IShMatdlvinvcancelWsEntityHeader_QNAME, Header.class, IShMatdlvinvcancelWsEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Result }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", name = "result", scope = DlvInvCancelResultEntity.class)
    public JAXBElement<Result> createDlvInvCancelResultEntityResult(Result value) {
        return new JAXBElement<Result>(_DlvInvCancelResultEntityResult_QNAME, Result.class, DlvInvCancelResultEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", name = "createtime", scope = IShMatdlvinvcancel.class)
    public JAXBElement<String> createIShMatdlvinvcancelCreatetime(String value) {
        return new JAXBElement<String>(_IShMatdlvinvcancelCreatetime_QNAME, String.class, IShMatdlvinvcancel.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", name = "dlvcorpname", scope = IShMatdlvinvcancel.class)
    public JAXBElement<String> createIShMatdlvinvcancelDlvcorpname(String value) {
        return new JAXBElement<String>(_IShMatdlvinvcancelDlvcorpname_QNAME, String.class, IShMatdlvinvcancel.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", name = "dlvcorpsid", scope = IShMatdlvinvcancel.class)
    public JAXBElement<String> createIShMatdlvinvcancelDlvcorpsid(String value) {
        return new JAXBElement<String>(_IShMatdlvinvcancelDlvcorpsid_QNAME, String.class, IShMatdlvinvcancel.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", name = "dlvinvlid", scope = IShMatdlvinvcancel.class)
    public JAXBElement<String> createIShMatdlvinvcancelDlvinvlid(String value) {
        return new JAXBElement<String>(_IShMatdlvinvcancelDlvinvlid_QNAME, String.class, IShMatdlvinvcancel.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", name = "issuccess", scope = IShMatdlvinvcancel.class)
    public JAXBElement<String> createIShMatdlvinvcancelIssuccess(String value) {
        return new JAXBElement<String>(_IShMatdlvinvcancelIssuccess_QNAME, String.class, IShMatdlvinvcancel.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", name = "message", scope = IShMatdlvinvcancel.class)
    public JAXBElement<String> createIShMatdlvinvcancelMessage(String value) {
        return new JAXBElement<String>(_IShMatdlvinvcancelMessage_QNAME, String.class, IShMatdlvinvcancel.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", name = "remark1", scope = IShMatdlvinvcancel.class)
    public JAXBElement<String> createIShMatdlvinvcancelRemark1(String value) {
        return new JAXBElement<String>(_IShMatdlvinvcancelRemark1_QNAME, String.class, IShMatdlvinvcancel.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", name = "remark2", scope = IShMatdlvinvcancel.class)
    public JAXBElement<String> createIShMatdlvinvcancelRemark2(String value) {
        return new JAXBElement<String>(_IShMatdlvinvcancelRemark2_QNAME, String.class, IShMatdlvinvcancel.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", name = "remark3", scope = IShMatdlvinvcancel.class)
    public JAXBElement<String> createIShMatdlvinvcancelRemark3(String value) {
        return new JAXBElement<String>(_IShMatdlvinvcancelRemark3_QNAME, String.class, IShMatdlvinvcancel.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", name = "tmsinvsid", scope = IShMatdlvinvcancel.class)
    public JAXBElement<String> createIShMatdlvinvcancelTmsinvsid(String value) {
        return new JAXBElement<String>(_IShMatdlvinvcancelTmsinvsid_QNAME, String.class, IShMatdlvinvcancel.class, value);
    }

}
