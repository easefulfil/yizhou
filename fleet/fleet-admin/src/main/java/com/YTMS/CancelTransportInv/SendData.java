
package com.YTMS.CancelTransportInv;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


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
 *         &lt;element name="iShMatdlvinvcancelWsEntity" type="{http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd}IShMatdlvinvcancelWsEntity" minOccurs="0" form="qualified"/&gt;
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
    "iShMatdlvinvcancelWsEntity"
})
@XmlRootElement(name = "sendData", namespace = "http://release.wsRelease.ic.gwms.crea.com")
public class SendData {

    @XmlElementRef(name = "iShMatdlvinvcancelWsEntity", namespace = "http://release.wsRelease.ic.gwms.crea.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IShMatdlvinvcancelWsEntity> iShMatdlvinvcancelWsEntity;

    /**
     * ��ȡiShMatdlvinvcancelWsEntity���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IShMatdlvinvcancelWsEntity }{@code >}
     *     
     */
    public JAXBElement<IShMatdlvinvcancelWsEntity> getIShMatdlvinvcancelWsEntity() {
        return iShMatdlvinvcancelWsEntity;
    }

    /**
     * ����iShMatdlvinvcancelWsEntity���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IShMatdlvinvcancelWsEntity }{@code >}
     *     
     */
    public void setIShMatdlvinvcancelWsEntity(JAXBElement<IShMatdlvinvcancelWsEntity> value) {
        this.iShMatdlvinvcancelWsEntity = value;
    }

}
