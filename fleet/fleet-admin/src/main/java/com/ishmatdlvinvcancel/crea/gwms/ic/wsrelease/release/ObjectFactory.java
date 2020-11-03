
package com.ishmatdlvinvcancel.crea.gwms.ic.wsrelease.release;

import com.ishmatdlvinvcancel.crea.gwms.ic.wsrelease.ishmatdlvinvcancel.entity.xsd.DlvInvCancelResultEntity;
import com.ishmatdlvinvcancel.crea.gwms.ic.wsrelease.ishmatdlvinvcancel.entity.xsd.IShMatdlvinvcancelWsEntity;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.crea.gwms.ic.wsrelease.release package. 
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

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.crea.gwms.ic.wsrelease.release
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link SendData }
     * 
     */
    public SendData createSendData() {
        return new SendData();
    }

    /**
     * Create an instance of {@link SendDataResponse }
     * 
     */
    public SendDataResponse createSendDataResponse() {
        return new SendDataResponse();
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

}
