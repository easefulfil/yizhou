
package com.tf56.iloop.tms.web.webservice;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>requestTraInfo complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="requestTraInfo"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="datalist" type="{http://webservice.web.tms.iloop.tf56.com/}datalist" minOccurs="0"/&gt;
 *         &lt;element name="header" type="{http://webservice.web.tms.iloop.tf56.com/}header" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "requestTraInfo", propOrder = {
    "datalist",
    "header"
})
public class RequestTraInfo {

    protected Datalist datalist;
    protected Header header;

    /**
     * 获取datalist属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Datalist }
     *     
     */
    public Datalist getDatalist() {
        return datalist;
    }

    /**
     * 设置datalist属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Datalist }
     *     
     */
    public void setDatalist(Datalist value) {
        this.datalist = value;
    }

    /**
     * 获取header属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Header }
     *     
     */
    public Header getHeader() {
        return header;
    }

    /**
     * 设置header属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Header }
     *     
     */
    public void setHeader(Header value) {
        this.header = value;
    }

}
