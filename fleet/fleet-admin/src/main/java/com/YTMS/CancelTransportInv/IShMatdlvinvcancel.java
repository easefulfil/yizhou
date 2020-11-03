
package com.YTMS.CancelTransportInv;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>IShMatdlvinvcancel complex type�� Java �ࡣ
 * 
 * <p>����ģʽƬ��ָ�������ڴ����е�Ԥ�����ݡ�
 * 
 * <pre>
 * &lt;complexType name="IShMatdlvinvcancel"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://activerecord.mybatisplus.baomidou.com/xsd}Model"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="createtime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="dlvcorpname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="dlvcorpsid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="dlvinvlid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="issuccess" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="message" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="remark1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="remark2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="remark3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="tmsinvsid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IShMatdlvinvcancel", propOrder = {
    "createtime",
    "dlvcorpname",
    "dlvcorpsid",
    "dlvinvlid",
    "issuccess",
    "message",
    "remark1",
    "remark2",
    "remark3",
    "tmsinvsid"
})
public class IShMatdlvinvcancel
    extends Model
{

    @XmlElementRef(name = "createtime", namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> createtime;
    @XmlElementRef(name = "dlvcorpname", namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> dlvcorpname;
    @XmlElementRef(name = "dlvcorpsid", namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> dlvcorpsid;
    @XmlElementRef(name = "dlvinvlid", namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> dlvinvlid;
    @XmlElementRef(name = "issuccess", namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> issuccess;
    @XmlElementRef(name = "message", namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> message;
    @XmlElementRef(name = "remark1", namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remark1;
    @XmlElementRef(name = "remark2", namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remark2;
    @XmlElementRef(name = "remark3", namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remark3;
    @XmlElementRef(name = "tmsinvsid", namespace = "http://entity.ishMATDlvInvCancel.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tmsinvsid;

    /**
     * ��ȡcreatetime���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCreatetime() {
        return createtime;
    }

    /**
     * ����createtime���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCreatetime(JAXBElement<String> value) {
        this.createtime = value;
    }

    /**
     * ��ȡdlvcorpname���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getDlvcorpname() {
        return dlvcorpname;
    }

    /**
     * ����dlvcorpname���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDlvcorpname(JAXBElement<String> value) {
        this.dlvcorpname = value;
    }

    /**
     * ��ȡdlvcorpsid���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getDlvcorpsid() {
        return dlvcorpsid;
    }

    /**
     * ����dlvcorpsid���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDlvcorpsid(JAXBElement<String> value) {
        this.dlvcorpsid = value;
    }

    /**
     * ��ȡdlvinvlid���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getDlvinvlid() {
        return dlvinvlid;
    }

    /**
     * ����dlvinvlid���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDlvinvlid(JAXBElement<String> value) {
        this.dlvinvlid = value;
    }

    /**
     * ��ȡissuccess���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getIssuccess() {
        return issuccess;
    }

    /**
     * ����issuccess���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setIssuccess(JAXBElement<String> value) {
        this.issuccess = value;
    }

    /**
     * ��ȡmessage���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMessage() {
        return message;
    }

    /**
     * ����message���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMessage(JAXBElement<String> value) {
        this.message = value;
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
     * ��ȡtmsinvsid���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTmsinvsid() {
        return tmsinvsid;
    }

    /**
     * ����tmsinvsid���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTmsinvsid(JAXBElement<String> value) {
        this.tmsinvsid = value;
    }

}
