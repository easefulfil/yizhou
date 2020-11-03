
package com.YTMS.CancelTransportInv;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the CancelTransportInv package. 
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

    private final static QName _SendDataIShMatdlvinvcancelWsEntity_QNAME = new QName("http://release.wsRelease.ic.gwms.crea.com", "iShMatdlvinvcancelWsEntity");
    private final static QName _SendDataResponseReturn_QNAME = new QName("http://release.wsRelease.ic.gwms.crea.com", "return");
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
    private final static QName _IShMatdlvinvcancelWsEntityDataList_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "dataList");
    private final static QName _IShMatdlvinvcancelWsEntityHeader_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "header");
    private final static QName _DlvInvCancelResultEntityResult_QNAME = new QName("http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", "result");
    private final static QName _ResultIssuccess_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "issuccess");
    private final static QName _ResultMessage_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "message");
    private final static QName _HeaderBbType_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "bbType");
    private final static QName _HeaderMsgId_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "msgId");
    private final static QName _HeaderOperTime_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "operTime");
    private final static QName _HeaderSendTime_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "sendTime");
    private final static QName _HeaderSenderSys_QNAME = new QName("http://entity.commom.gwms.crea.com/xsd", "senderSys");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: CancelTransportInv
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
     * Create an instance of {@link IShMatdlvinvcancelWsEntity }
     * 
     */
    public IShMatdlvinvcancelWsEntity createIShMatdlvinvcancelWsEntity() {
        return new IShMatdlvinvcancelWsEntity();
    }

    /**
     * Create an instance of {@link SendDataResponse }
     * 
     */
    public SendDataResponse createSendDataResponse() {
        return new SendDataResponse();
    }

    /**
     * Create an instance of {@link DlvInvCancelResultEntity }
     * 
     */
    public DlvInvCancelResultEntity createDlvInvCancelResultEntity() {
        return new DlvInvCancelResultEntity();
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
     * Create an instance of {@link JAXBElement }{@code <}{@link IShMatdlvinvcancelWsEntity }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://release.wsRelease.ic.gwms.crea.com", name = "iShMatdlvinvcancelWsEntity", scope = SendData.class)
    public JAXBElement<IShMatdlvinvcancelWsEntity> createSendDataIShMatdlvinvcancelWsEntity(IShMatdlvinvcancelWsEntity value) {
        return new JAXBElement<IShMatdlvinvcancelWsEntity>(_SendDataIShMatdlvinvcancelWsEntity_QNAME, IShMatdlvinvcancelWsEntity.class, SendData.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link DlvInvCancelResultEntity }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://release.wsRelease.ic.gwms.crea.com", name = "return", scope = SendDataResponse.class)
    public JAXBElement<DlvInvCancelResultEntity> createSendDataResponseReturn(DlvInvCancelResultEntity value) {
        return new JAXBElement<DlvInvCancelResultEntity>(_SendDataResponseReturn_QNAME, DlvInvCancelResultEntity.class, SendDataResponse.class, value);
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
    public JAXBElement<Header> createIShMatdlvinvcancelWsEntityHeader(Header value) {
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
