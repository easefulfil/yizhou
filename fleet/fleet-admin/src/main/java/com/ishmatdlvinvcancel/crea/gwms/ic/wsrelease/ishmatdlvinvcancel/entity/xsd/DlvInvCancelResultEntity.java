
package com.ishmatdlvinvcancel.crea.gwms.ic.wsrelease.ishmatdlvinvcancel.entity.xsd;

import com.ishmatdlvinvcancel.crea.gwms.commom.entity.xsd.Result;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>DlvInvCancelResultEntity complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="DlvInvCancelResultEntity"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd}IShMatdlvinvcancelWsEntity"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="result" type="{http://entity.commom.gwms.crea.com/xsd}Result" minOccurs="0"/&gt;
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
     * 获取result属性的值。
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
     * 设置result属性的值。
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
