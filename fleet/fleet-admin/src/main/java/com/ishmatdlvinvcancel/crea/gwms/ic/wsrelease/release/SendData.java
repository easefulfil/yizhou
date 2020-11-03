
package com.ishmatdlvinvcancel.crea.gwms.ic.wsrelease.release;

import com.ishmatdlvinvcancel.crea.gwms.ic.wsrelease.ishmatdlvinvcancel.entity.xsd.IShMatdlvinvcancelWsEntity;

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
 *         &lt;element name="iShMatdlvinvcancelWsEntity" type="{http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd}IShMatdlvinvcancelWsEntity" minOccurs="0"/&gt;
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
@XmlRootElement(name = "sendData")
public class SendData {

    @XmlElementRef(name = "iShMatdlvinvcancelWsEntity", namespace = "http://release.wsRelease.ic.gwms.crea.com", type = JAXBElement.class, required = false)
    protected JAXBElement<IShMatdlvinvcancelWsEntity> iShMatdlvinvcancelWsEntity;

    /**
     * 获取iShMatdlvinvcancelWsEntity属性的值。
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
     * 设置iShMatdlvinvcancelWsEntity属性的值。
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
