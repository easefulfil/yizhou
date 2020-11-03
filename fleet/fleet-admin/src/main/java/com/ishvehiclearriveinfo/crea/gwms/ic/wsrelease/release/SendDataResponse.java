
package com.ishvehiclearriveinfo.crea.gwms.ic.wsrelease.release;

import com.ishvehiclearriveinfo.crea.gwms.commom.entity.xsd.RespCommonEntity;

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
 *         &lt;element name="return" type="{http://entity.commom.gwms.crea.com/xsd}RespCommonEntity" minOccurs="0"/&gt;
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
@XmlRootElement(name = "sendDataResponse")
public class SendDataResponse {

    @XmlElementRef(name = "return", namespace = "http://release.wsRelease.ic.gwms.crea.com", type = JAXBElement.class, required = false)
    protected JAXBElement<RespCommonEntity> _return;

    /**
     * ��ȡreturn���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link RespCommonEntity }{@code >}
     *     
     */
    public JAXBElement<RespCommonEntity> getReturn() {
        return _return;
    }

    /**
     * ����return���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link RespCommonEntity }{@code >}
     *     
     */
    public void setReturn(JAXBElement<RespCommonEntity> value) {
        this._return = value;
    }

}
