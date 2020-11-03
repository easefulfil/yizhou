
package com.ishsendtransportinv.crea.gwms.ic.wsrelease.ishmatdlvinvdtl.entity.xsd;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.crea.gwms.ic.wsrelease.ishmatdlvinvdtl.entity.xsd package. 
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

    private final static QName _IShMatdlvinvdtlDlvinvlid_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "dlvinvlid");
    private final static QName _IShMatdlvinvdtlFrombuildingname_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "frombuildingname");
    private final static QName _IShMatdlvinvdtlFrombuildingsid_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "frombuildingsid");
    private final static QName _IShMatdlvinvdtlFromcorpname_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "fromcorpname");
    private final static QName _IShMatdlvinvdtlFromcorpsid_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "fromcorpsid");
    private final static QName _IShMatdlvinvdtlFromstorname_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "fromstorname");
    private final static QName _IShMatdlvinvdtlFromstorsid_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "fromstorsid");
    private final static QName _IShMatdlvinvdtlMaterialbatch_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "materialbatch");
    private final static QName _IShMatdlvinvdtlMaterialcode_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "materialcode");
    private final static QName _IShMatdlvinvdtlMaterialname_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "materialname");
    private final static QName _IShMatdlvinvdtlQuantityunit_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "quantityunit");
    private final static QName _IShMatdlvinvdtlQuantityunit2_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "quantityunit2");
    private final static QName _IShMatdlvinvdtlRemark11_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "remark11");
    private final static QName _IShMatdlvinvdtlRemark12_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "remark12");
    private final static QName _IShMatdlvinvdtlRemark13_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "remark13");
    private final static QName _IShMatdlvinvdtlSuppliersid_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "suppliersid");
    private final static QName _IShMatdlvinvdtlTaskinvsid_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "taskinvsid");
    private final static QName _IShMatdlvinvdtlTocorpname_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "tocorpname");
    private final static QName _IShMatdlvinvdtlTocorpsid_QNAME = new QName("http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", "tocorpsid");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.crea.gwms.ic.wsrelease.ishmatdlvinvdtl.entity.xsd
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link IShMatdlvinvdtl }
     * 
     */
    public IShMatdlvinvdtl createIShMatdlvinvdtl() {
        return new IShMatdlvinvdtl();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "dlvinvlid", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlDlvinvlid(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlDlvinvlid_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "frombuildingname", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlFrombuildingname(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlFrombuildingname_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "frombuildingsid", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlFrombuildingsid(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlFrombuildingsid_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "fromcorpname", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlFromcorpname(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlFromcorpname_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "fromcorpsid", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlFromcorpsid(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlFromcorpsid_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "fromstorname", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlFromstorname(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlFromstorname_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "fromstorsid", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlFromstorsid(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlFromstorsid_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "materialbatch", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlMaterialbatch(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlMaterialbatch_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "materialcode", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlMaterialcode(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlMaterialcode_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "materialname", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlMaterialname(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlMaterialname_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "quantityunit", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlQuantityunit(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlQuantityunit_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "quantityunit2", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlQuantityunit2(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlQuantityunit2_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "remark11", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlRemark11(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlRemark11_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "remark12", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlRemark12(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlRemark12_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "remark13", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlRemark13(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlRemark13_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "suppliersid", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlSuppliersid(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlSuppliersid_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "taskinvsid", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlTaskinvsid(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlTaskinvsid_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "tocorpname", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlTocorpname(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlTocorpname_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", name = "tocorpsid", scope = IShMatdlvinvdtl.class)
    public JAXBElement<String> createIShMatdlvinvdtlTocorpsid(String value) {
        return new JAXBElement<String>(_IShMatdlvinvdtlTocorpsid_QNAME, String.class, IShMatdlvinvdtl.class, value);
    }

}
