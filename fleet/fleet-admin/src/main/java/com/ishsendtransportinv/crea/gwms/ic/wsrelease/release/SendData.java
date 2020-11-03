
package com.ishsendtransportinv.crea.gwms.ic.wsrelease.release;

import com.ishsendtransportinv.crea.gwms.ic.wsrelease.ishmatdlvinvmst.entity.xsd.IShMatdlvinvmstWsEntiy;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.*;


/**
 * <p>anonymous complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="iShMatdlvinvmstWsEntiy" type="{http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd}IShMatdlvinvmstWsEntiy" minOccurs="0"/&gt;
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
    "iShMatdlvinvmstWsEntiy"
})
@XmlRootElement(name = "sendData")
public class SendData {

    @XmlElementRef(name = "iShMatdlvinvmstWsEntiy", namespace = "http://release.wsRelease.ic.gwms.crea.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IShMatdlvinvmstWsEntiy> iShMatdlvinvmstWsEntiy;

    /**
     * 获取iShMatdlvinvmstWsEntiy属性的值。
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IShMatdlvinvmstWsEntiy }{@code >}
     *     
     */
    public JAXBElement<IShMatdlvinvmstWsEntiy> getIShMatdlvinvmstWsEntiy() {
        return iShMatdlvinvmstWsEntiy;
    }

    /**
     * 设置iShMatdlvinvmstWsEntiy属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IShMatdlvinvmstWsEntiy }{@code >}
     *     
     */
    public void setIShMatdlvinvmstWsEntiy(JAXBElement<IShMatdlvinvmstWsEntiy> value) {
        this.iShMatdlvinvmstWsEntiy = value;
    }

}
