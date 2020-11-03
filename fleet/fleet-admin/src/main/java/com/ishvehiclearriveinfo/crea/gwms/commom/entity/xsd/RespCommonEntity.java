
package com.ishvehiclearriveinfo.crea.gwms.commom.entity.xsd;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;


/**
 * <p>RespCommonEntity complex type�� Java �ࡣ
 * 
 * <p>����ģʽƬ��ָ�������ڴ����е�Ԥ�����ݡ�
 * 
 * <pre>
 * &lt;complexType name="RespCommonEntity"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="mblnr" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="msgText" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="remark1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="remark2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="remark3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="respItemCommonEntities" type="{http://entity.commom.gwms.crea.com/xsd}RespItemCommonEntity" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="result" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RespCommonEntity", propOrder = {
    "mblnr",
    "msgText",
    "remark1",
    "remark2",
    "remark3",
    "respItemCommonEntities",
    "result"
})
public class RespCommonEntity {

    @XmlElementRef(name = "mblnr", namespace = "http://entity.commom.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> mblnr;
    @XmlElementRef(name = "msgText", namespace = "http://entity.commom.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> msgText;
    @XmlElementRef(name = "remark1", namespace = "http://entity.commom.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remark1;
    @XmlElementRef(name = "remark2", namespace = "http://entity.commom.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remark2;
    @XmlElementRef(name = "remark3", namespace = "http://entity.commom.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remark3;
    @XmlElement(nillable = true)
    protected List<RespItemCommonEntity> respItemCommonEntities;
    @XmlElementRef(name = "result", namespace = "http://entity.commom.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> result;

    /**
     * ��ȡmblnr���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMblnr() {
        return mblnr;
    }

    /**
     * ����mblnr���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMblnr(JAXBElement<String> value) {
        this.mblnr = value;
    }

    /**
     * ��ȡmsgText���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMsgText() {
        return msgText;
    }

    /**
     * ����msgText���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMsgText(JAXBElement<String> value) {
        this.msgText = value;
    }

    /**
     * ��ȡremark1���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRemark1() {
        return remark1;
    }

    /**
     * ����remark1���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRemark1(JAXBElement<String> value) {
        this.remark1 = value;
    }

    /**
     * ��ȡremark2���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRemark2() {
        return remark2;
    }

    /**
     * ����remark2���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRemark2(JAXBElement<String> value) {
        this.remark2 = value;
    }

    /**
     * ��ȡremark3���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRemark3() {
        return remark3;
    }

    /**
     * ����remark3���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRemark3(JAXBElement<String> value) {
        this.remark3 = value;
    }

    /**
     * Gets the value of the respItemCommonEntities property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the respItemCommonEntities property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRespItemCommonEntities().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link RespItemCommonEntity }
     * 
     * 
     */
    public List<RespItemCommonEntity> getRespItemCommonEntities() {
        if (respItemCommonEntities == null) {
            respItemCommonEntities = new ArrayList<RespItemCommonEntity>();
        }
        return this.respItemCommonEntities;
    }

    /**
     * ��ȡresult���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getResult() {
        return result;
    }

    /**
     * ����result���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setResult(JAXBElement<String> value) {
        this.result = value;
    }

}
