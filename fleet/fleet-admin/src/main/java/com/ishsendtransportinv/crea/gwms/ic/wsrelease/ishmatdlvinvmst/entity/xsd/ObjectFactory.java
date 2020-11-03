
package com.ishsendtransportinv.crea.gwms.ic.wsrelease.ishmatdlvinvmst.entity.xsd;

import com.ishsendtransportinv.crea.gwms.commom.entity.xsd.Header;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.crea.gwms.ic.wsrelease.ishmatdlvinvmst.entity.xsd package. 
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

    private final static QName _IShMatdlvinvmstCalarrivedate_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "calarrivedate");
    private final static QName _IShMatdlvinvmstCreatedate_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "createdate");
    private final static QName _IShMatdlvinvmstDeliverdate_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "deliverdate");
    private final static QName _IShMatdlvinvmstDlvcorpname_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "dlvcorpname");
    private final static QName _IShMatdlvinvmstDlvcorpsid_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "dlvcorpsid");
    private final static QName _IShMatdlvinvmstDlvinvlid_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "dlvinvlid");
    private final static QName _IShMatdlvinvmstDrivername_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "drivername");
    private final static QName _IShMatdlvinvmstMobileno_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "mobileno");
    private final static QName _IShMatdlvinvmstRemark1_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "remark1");
    private final static QName _IShMatdlvinvmstRemark2_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "remark2");
    private final static QName _IShMatdlvinvmstRemark3_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "remark3");
    private final static QName _IShMatdlvinvmstTmsinvsid_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "tmsinvsid");
    private final static QName _IShMatdlvinvmstVehiclemark_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "vehiclemark");
    private final static QName _IShMatdlvinvmstVehicletype_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "vehicletype");
    private final static QName _IShMatdlvinvmstWsEntiyDataList_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "dataList");
    private final static QName _IShMatdlvinvmstWsEntiyHeader_QNAME = new QName("http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", "header");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.crea.gwms.ic.wsrelease.ishmatdlvinvmst.entity.xsd
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link IShMatdlvinvmstWsEntiy }
     * 
     */
    public IShMatdlvinvmstWsEntiy createIShMatdlvinvmstWsEntiy() {
        return new IShMatdlvinvmstWsEntiy();
    }

    /**
     * Create an instance of {@link IShMatdlvinvmstWsDataEntiy }
     * 
     */
    public IShMatdlvinvmstWsDataEntiy createIShMatdlvinvmstWsDataEntiy() {
        return new IShMatdlvinvmstWsDataEntiy();
    }

    /**
     * Create an instance of {@link IShMatdlvinvmst }
     * 
     */
    public IShMatdlvinvmst createIShMatdlvinvmst() {
        return new IShMatdlvinvmst();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "calarrivedate", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstCalarrivedate(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstCalarrivedate_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "createdate", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstCreatedate(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstCreatedate_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "deliverdate", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstDeliverdate(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstDeliverdate_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "dlvcorpname", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstDlvcorpname(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstDlvcorpname_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "dlvcorpsid", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstDlvcorpsid(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstDlvcorpsid_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "dlvinvlid", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstDlvinvlid(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstDlvinvlid_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "drivername", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstDrivername(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstDrivername_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "mobileno", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstMobileno(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstMobileno_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "remark1", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstRemark1(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstRemark1_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "remark2", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstRemark2(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstRemark2_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "remark3", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstRemark3(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstRemark3_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "tmsinvsid", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstTmsinvsid(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstTmsinvsid_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "vehiclemark", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstVehiclemark(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstVehiclemark_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "vehicletype", scope = IShMatdlvinvmst.class)
    public JAXBElement<String> createIShMatdlvinvmstVehicletype(String value) {
        return new JAXBElement<String>(_IShMatdlvinvmstVehicletype_QNAME, String.class, IShMatdlvinvmst.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IShMatdlvinvmstWsDataEntiy }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "dataList", scope = IShMatdlvinvmstWsEntiy.class)
    public JAXBElement<IShMatdlvinvmstWsDataEntiy> createIShMatdlvinvmstWsEntiyDataList( IShMatdlvinvmstWsDataEntiy value) {
        return new JAXBElement<IShMatdlvinvmstWsDataEntiy>(_IShMatdlvinvmstWsEntiyDataList_QNAME, IShMatdlvinvmstWsDataEntiy.class, IShMatdlvinvmstWsEntiy.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Header }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", name = "header", scope = IShMatdlvinvmstWsEntiy.class)
    public JAXBElement<Header> createIShMatdlvinvmstWsEntiyHeader( Header value) {
        return new JAXBElement<Header>(_IShMatdlvinvmstWsEntiyHeader_QNAME, Header.class, IShMatdlvinvmstWsEntiy.class, value);
    }

}
