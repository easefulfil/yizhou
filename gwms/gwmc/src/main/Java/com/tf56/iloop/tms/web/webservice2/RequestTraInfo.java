
package com.tf56.iloop.tms.web.webservice2;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>requestTraInfo complex type�� Java �ࡣ
 * 
 * <p>����ģʽƬ��ָ�������ڴ����е�Ԥ�����ݡ�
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

    protected com.tf56.iloop.tms.web.webservice2.Datalist datalist;
    protected Header header;

    /**
     * ��ȡdatalist���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link Datalist }
     *     
     */
    public com.tf56.iloop.tms.web.webservice2.Datalist getDatalist() {
        return datalist;
    }

    /**
     * ����datalist���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link Datalist }
     *     
     */
    public void setDatalist(com.tf56.iloop.tms.web.webservice2.Datalist value) {
        this.datalist = value;
    }

    /**
     * ��ȡheader���Ե�ֵ��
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
     * ����header���Ե�ֵ��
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
