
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
 *         &lt;element name="return" type="{http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd}DlvInvCancelResultEntity" minOccurs="0" form="qualified"/&gt;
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
    "_return"
})
@XmlRootElement(name = "sendDataResponse", namespace = "http://release.wsRelease.ic.gwms.crea.com")
public class SendDataResponse {

    @XmlElementRef(name = "return", namespace = "http://release.wsRelease.ic.gwms.crea.com", type = JAXBElement.class, required = false)
    protected JAXBElement<DlvInvCancelResultEntity> _return;

    /**
     * ��ȡreturn���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link DlvInvCancelResultEntity }{@code >}
     *     
     */
    public JAXBElement<DlvInvCancelResultEntity> getReturn() {
        return _return;
    }

    /**
     * ����return���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link DlvInvCancelResultEntity }{@code >}
     *     
     */
    public void setReturn(JAXBElement<DlvInvCancelResultEntity> value) {
        this._return = value;
    }

}
