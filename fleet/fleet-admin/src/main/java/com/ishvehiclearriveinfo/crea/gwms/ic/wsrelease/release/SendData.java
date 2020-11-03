
package com.ishvehiclearriveinfo.crea.gwms.ic.wsrelease.release;

import com.ishvehiclearriveinfo.crea.gwms.ic.wsrelease.ishvehiclearriveinfo.entity.xsd.IShVehiclearriveinfoWsEntity;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.*;


/**
 * <p>anonymous complex type�� Java �ࡣ
 * 
 * <p>����ģʽƬ��ָ�������ڴ����е�Ԥ�����ݡ�
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="iShVehiclearriveinfoWsEntity" type="{http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd}IShVehiclearriveinfoWsEntity" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "iShVehiclearriveinfoWsEntity"
})
@XmlRootElement(name = "sendData")
public class SendData {

    @XmlElementRef(name = "iShVehiclearriveinfoWsEntity", namespace = "http://release.wsRelease.ic.gwms.crea.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IShVehiclearriveinfoWsEntity> iShVehiclearriveinfoWsEntity;

    /**
     * ��ȡiShVehiclearriveinfoWsEntity���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IShVehiclearriveinfoWsEntity }{@code >}
     *     
     */
    public JAXBElement<IShVehiclearriveinfoWsEntity> getIShVehiclearriveinfoWsEntity() {
        return iShVehiclearriveinfoWsEntity;
    }

    /**
     * ����iShVehiclearriveinfoWsEntity���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IShVehiclearriveinfoWsEntity }{@code >}
     *     
     */
    public void setIShVehiclearriveinfoWsEntity(JAXBElement<IShVehiclearriveinfoWsEntity> value) {
        this.iShVehiclearriveinfoWsEntity = value;
    }

}
