
package com.ishvehiclearriveinfo.crea.gwms.ic.wsrelease.ishvehiclearriveinfo.entity.xsd;

import com.ishvehiclearriveinfo.crea.gwms.commom.entity.xsd.Header;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>IShVehiclearriveinfoWsEntity complex type�� Java �ࡣ
 * 
 * <p>����ģʽƬ��ָ�������ڴ����е�Ԥ�����ݡ�
 * 
 * <pre>
 * &lt;complexType name="IShVehiclearriveinfoWsEntity"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="dataList" type="{http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd}IShVehiclearriveinfoWsDataEntity" minOccurs="0"/&gt;
 *         &lt;element name="header" type="{http://entity.commom.gwms.crea.com/xsd}Header" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IShVehiclearriveinfoWsEntity", propOrder = {
    "dataList",
    "header"
})
public class IShVehiclearriveinfoWsEntity {

    @XmlElementRef(name = "dataList", namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<IShVehiclearriveinfoWsDataEntity> dataList;
    @XmlElementRef(name = "header", namespace = "http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<Header> header;

    /**
     * ��ȡdataList���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IShVehiclearriveinfoWsDataEntity }{@code >}
     *     
     */
    public JAXBElement<IShVehiclearriveinfoWsDataEntity> getDataList() {
        return dataList;
    }

    /**
     * ����dataList���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IShVehiclearriveinfoWsDataEntity }{@code >}
     *     
     */
    public void setDataList(JAXBElement<IShVehiclearriveinfoWsDataEntity> value) {
        this.dataList = value;
    }

    /**
     * ��ȡheader���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Header }{@code >}
     *     
     */
    public JAXBElement<Header> getHeader() {
        return header;
    }

    /**
     * ����header���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Header }{@code >}
     *     
     */
    public void setHeader(JAXBElement<Header> value) {
        this.header = value;
    }

}
