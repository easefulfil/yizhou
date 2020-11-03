
package com.tf56.iloop.tms.web.webservice2;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>responseTraInfo complex type�� Java �ࡣ
 * 
 * <p>����ģʽƬ��ָ�������ڴ����е�Ԥ�����ݡ�
 * 
 * <pre>
 * &lt;complexType name="responseTraInfo"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="dataList" type="{http://webservice.web.tms.iloop.tf56.com/}datalist" minOccurs="0"/&gt;
 *         &lt;element name="header" type="{http://webservice.web.tms.iloop.tf56.com/}header" minOccurs="0"/&gt;
 *         &lt;element name="RESULT" type="{http://webservice.web.tms.iloop.tf56.com/}result" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "responseTraInfo", propOrder = {
    "dataList",
    "header",
    "result"
})
public class ResponseTraInfo {

    protected Datalist dataList;
    protected Header header;
    @XmlElement(name = "RESULT")
    protected Result result;

    /**
     * ��ȡdataList���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link Datalist }
     *     
     */
    public Datalist getDataList() {
        return dataList;
    }

    /**
     * ����dataList���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link Datalist }
     *     
     */
    public void setDataList(Datalist value) {
        this.dataList = value;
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

    /**
     * ��ȡresult���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link Result }
     *     
     */
    public Result getRESULT() {
        return result;
    }

    /**
     * ����result���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link Result }
     *     
     */
    public void setRESULT(Result value) {
        this.result = value;
    }

}
