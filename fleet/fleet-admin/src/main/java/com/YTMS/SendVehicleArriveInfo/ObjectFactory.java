
package com.YTMS.SendVehicleArriveInfo;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the SendVehicleArriveInfo package. 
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

    private final static QName _SendDataIShVehiclearriveinfoWsEntity_QNAME = new QName("http://release.wsRelease.ic.gwms.crea.com", "iShVehiclearriveinfoWsEntity");
    private final static QName _IShVehiclearriveinfoCreatetime_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "createtime");
    private final static QName _IShVehiclearriveinfoDlvcorpname_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "dlvcorpname");
    private final static QName _IShVehiclearriveinfoDlvcorpsid_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "dlvcorpsid");
    private final static QName _IShVehiclearriveinfoDlvinvlid_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "dlvinvlid");
    private final static QName _IShVehiclearriveinfoDrivername_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "drivername");
    private final static QName _IShVehiclearriveinfoInvphotodata_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "invphotodata");
    private final static QName _IShVehiclearriveinfoMobileno_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "mobileno");
    private final static QName _IShVehiclearriveinfoRemark1_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "remark1");
    private final static QName _IShVehiclearriveinfoRemark2_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "remark2");
    private final static QName _IShVehiclearriveinfoRemark3_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "remark3");
    private final static QName _IShVehiclearriveinfoTmsinvsid_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "tmsinvsid");
    private final static QName _IShVehiclearriveinfoVehiclemark_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "vehiclemark");
    private final static QName _IShVehiclearriveinfoWsEntityDataList_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "dataList");
    private final static QName _IShVehiclearriveinfoWsEntityHeader_QNAME = new QName("http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", "header");
    private final static QName _HeaderBbType_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "bbType");
    private final static QName _HeaderMsgId_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "msgId");
    private final static QName _HeaderOperTime_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "operTime");
    private final static QName _HeaderSenderSys_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "senderSys");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: SendVehicleArriveInfo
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
     * Create an instance of {@link Model }
     * 
     */
    public Model createModel() {
        return new Model();
    }

    /**
     * Create an instance of {@link SendData }
     * 
     */
    public SendData createSendData() {
        return new SendData();
    }

    /**
     * Create an instance of {@link IShVehiclearriveinfoWsEntity }
     * 
     */
    public IShVehiclearriveinfoWsEntity createIShVehiclearriveinfoWsEntity() {
        return new IShVehiclearriveinfoWsEntity();
    }

    /**
     * Create an instance of {@link IShVehiclearriveinfoWsDataEntity }
     * 
     */
    public IShVehiclearriveinfoWsDataEntity createIShVehiclearriveinfoWsDataEntity() {
        return new IShVehiclearriveinfoWsDataEntity();
    }

    /**
     * Create an instance of {@link IShVehiclearriveinfo }
     * 
     */
    public IShVehiclearriveinfo createIShVehiclearriveinfo() {
        return new IShVehiclearriveinfo();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IShVehiclearriveinfoWsEntity }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://release.wsRelease.ic.gwms.crea.com", name = "iShVehiclearriveinfoWsEntity", scope = SendData.class)
    public JAXBElement<IShVehiclearriveinfoWsEntity> createSendDataIShVehiclearriveinfoWsEntity(IShVehiclearriveinfoWsEntity value) {
        return new JAXBElement<IShVehiclearriveinfoWsEntity>(_SendDataIShVehiclearriveinfoWsEntity_QNAME, IShVehiclearriveinfoWsEntity.class, SendData.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "createtime", scope = IShVehiclearriveinfo.class)
    public JAXBElement<String> createIShVehiclearriveinfoCreatetime(String value) {
        return new JAXBElement<String>(_IShVehiclearriveinfoCreatetime_QNAME, String.class, IShVehiclearriveinfo.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "dlvcorpname", scope = IShVehiclearriveinfo.class)
    public JAXBElement<String> createIShVehiclearriveinfoDlvcorpname(String value) {
        return new JAXBElement<String>(_IShVehiclearriveinfoDlvcorpname_QNAME, String.class, IShVehiclearriveinfo.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "dlvcorpsid", scope = IShVehiclearriveinfo.class)
    public JAXBElement<String> createIShVehiclearriveinfoDlvcorpsid(String value) {
        return new JAXBElement<String>(_IShVehiclearriveinfoDlvcorpsid_QNAME, String.class, IShVehiclearriveinfo.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "dlvinvlid", scope = IShVehiclearriveinfo.class)
    public JAXBElement<String> createIShVehiclearriveinfoDlvinvlid(String value) {
        return new JAXBElement<String>(_IShVehiclearriveinfoDlvinvlid_QNAME, String.class, IShVehiclearriveinfo.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "drivername", scope = IShVehiclearriveinfo.class)
    public JAXBElement<String> createIShVehiclearriveinfoDrivername(String value) {
        return new JAXBElement<String>(_IShVehiclearriveinfoDrivername_QNAME, String.class, IShVehiclearriveinfo.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "invphotodata", scope = IShVehiclearriveinfo.class)
    public JAXBElement<String> createIShVehiclearriveinfoInvphotodata(String value) {
        return new JAXBElement<String>(_IShVehiclearriveinfoInvphotodata_QNAME, String.class, IShVehiclearriveinfo.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "mobileno", scope = IShVehiclearriveinfo.class)
    public JAXBElement<String> createIShVehiclearriveinfoMobileno(String value) {
        return new JAXBElement<String>(_IShVehiclearriveinfoMobileno_QNAME, String.class, IShVehiclearriveinfo.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "remark1", scope = IShVehiclearriveinfo.class)
    public JAXBElement<String> createIShVehiclearriveinfoRemark1(String value) {
        return new JAXBElement<String>(_IShVehiclearriveinfoRemark1_QNAME, String.class, IShVehiclearriveinfo.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "remark2", scope = IShVehiclearriveinfo.class)
    public JAXBElement<String> createIShVehiclearriveinfoRemark2(String value) {
        return new JAXBElement<String>(_IShVehiclearriveinfoRemark2_QNAME, String.class, IShVehiclearriveinfo.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "remark3", scope = IShVehiclearriveinfo.class)
    public JAXBElement<String> createIShVehiclearriveinfoRemark3(String value) {
        return new JAXBElement<String>(_IShVehiclearriveinfoRemark3_QNAME, String.class, IShVehiclearriveinfo.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "tmsinvsid", scope = IShVehiclearriveinfo.class)
    public JAXBElement<String> createIShVehiclearriveinfoTmsinvsid(String value) {
        return new JAXBElement<String>(_IShVehiclearriveinfoTmsinvsid_QNAME, String.class, IShVehiclearriveinfo.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "vehiclemark", scope = IShVehiclearriveinfo.class)
    public JAXBElement<String> createIShVehiclearriveinfoVehiclemark(String value) {
        return new JAXBElement<String>(_IShVehiclearriveinfoVehiclemark_QNAME, String.class, IShVehiclearriveinfo.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IShVehiclearriveinfoWsDataEntity }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "dataList", scope = IShVehiclearriveinfoWsEntity.class)
    public JAXBElement<IShVehiclearriveinfoWsDataEntity> createIShVehiclearriveinfoWsEntityDataList(IShVehiclearriveinfoWsDataEntity value) {
        return new JAXBElement<IShVehiclearriveinfoWsDataEntity>(_IShVehiclearriveinfoWsEntityDataList_QNAME, IShVehiclearriveinfoWsDataEntity.class, IShVehiclearriveinfoWsEntity.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Header }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", name = "header", scope = IShVehiclearriveinfoWsEntity.class)
    public JAXBElement<Header> createIShVehiclearriveinfoWsEntityHeader(Header value) {
        return new JAXBElement<Header>(_IShVehiclearriveinfoWsEntityHeader_QNAME, Header.class, IShVehiclearriveinfoWsEntity.class, value);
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
    @XmlElementDecl(namespace = "http://entity.commom.gwms.crea.com/xsd", name = "senderSys", scope = Header.class)
    public JAXBElement<String> createHeaderSenderSys(String value) {
        return new JAXBElement<String>(_HeaderSenderSys_QNAME, String.class, Header.class, value);
    }

}
