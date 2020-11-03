
package com.YTMS.CancelTransportInv;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>DlvInvCancelResultEntity complex type�� Java �ࡣ
 * 
 * <p>����ģʽƬ��ָ�������ڴ����е�Ԥ�����ݡ�
 * 
 * <pre>
 * &lt;complexType name="DlvInvCancelResultEntity"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd}IShMatdlvinvcancelWsEntity"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="result" type="{http://entity.commom.gwms.crea.com/xsd}Result" minOccurs="0" form="qualified"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DlvInvCancelResultEntity", propOrder = {
    "result"
})
public class DlvInvCancelResultEntity
    extends IShMatdlvinvcancelWsEntity
{

    @XmlElementRef(name = "result", namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<Result> result;

    /**
     * ��ȡresult���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Result }{@code >}
     *     
     */
    public JAXBElement<Result> getResult() {
        return result;
    }

    /**
     * ����result���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Result }{@code >}
     *     
     */
    public void setResult(JAXBElement<Result> value) {
        this.result = value;
    }

}
