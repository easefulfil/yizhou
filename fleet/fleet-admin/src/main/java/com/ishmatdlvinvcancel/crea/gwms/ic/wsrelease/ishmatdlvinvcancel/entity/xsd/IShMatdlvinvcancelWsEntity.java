
package com.ishmatdlvinvcancel.crea.gwms.ic.wsrelease.ishmatdlvinvcancel.entity.xsd;

import com.ishmatdlvinvcancel.crea.gwms.commom.entity.xsd.Header;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.*;


/**
 * <p>IShMatdlvinvcancelWsEntity complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="IShMatdlvinvcancelWsEntity"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="dataList" type="{http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd}IShMatdlvinvcancelWsDataEntity" minOccurs="0"/&gt;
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
@XmlType(name = "IShMatdlvinvcancelWsEntity", propOrder = {
    "dataList",
    "header"
})
@XmlSeeAlso({
    DlvInvCancelResultEntity.class
})
public class IShMatdlvinvcancelWsEntity {

    @XmlElementRef(name = "dataList", namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<IShMatdlvinvcancelWsDataEntity> dataList;
    @XmlElementRef(name = "header", namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<Header> header;

    /**
     * 获取dataList属性的值。
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IShMatdlvinvcancelWsDataEntity }{@code >}
     *     
     */
    public JAXBElement<IShMatdlvinvcancelWsDataEntity> getDataList() {
        return dataList;
    }

    /**
     * 设置dataList属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IShMatdlvinvcancelWsDataEntity }{@code >}
     *     
     */
    public void setDataList(JAXBElement<IShMatdlvinvcancelWsDataEntity> value) {
        this.dataList = value;
    }

    /**
     * 获取header属性的值。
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
     * 设置header属性的值。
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
