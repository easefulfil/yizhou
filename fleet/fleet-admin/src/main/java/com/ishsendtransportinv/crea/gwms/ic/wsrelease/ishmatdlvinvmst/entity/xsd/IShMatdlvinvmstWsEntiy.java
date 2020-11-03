
package com.ishsendtransportinv.crea.gwms.ic.wsrelease.ishmatdlvinvmst.entity.xsd;

import com.ishsendtransportinv.crea.gwms.commom.entity.xsd.Header;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>IShMatdlvinvmstWsEntiy complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="IShMatdlvinvmstWsEntiy"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="dataList" type="{http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd}IShMatdlvinvmstWsDataEntiy" minOccurs="0"/&gt;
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
@XmlType(name = "IShMatdlvinvmstWsEntiy", propOrder = {
    "dataList",
    "header"
})
public class IShMatdlvinvmstWsEntiy {

    @XmlElementRef(name = "dataList", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<IShMatdlvinvmstWsDataEntiy> dataList;
    @XmlElementRef(name = "header", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<Header> header;

    /**
     * 获取dataList属性的值。
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link IShMatdlvinvmstWsDataEntiy }{@code >}
     *     
     */
    public JAXBElement<IShMatdlvinvmstWsDataEntiy> getDataList() {
        return dataList;
    }

    /**
     * 设置dataList属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link IShMatdlvinvmstWsDataEntiy }{@code >}
     *     
     */
    public void setDataList(JAXBElement<IShMatdlvinvmstWsDataEntiy> value) {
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
