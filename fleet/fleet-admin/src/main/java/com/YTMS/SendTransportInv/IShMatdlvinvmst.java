
package com.YTMS.SendTransportInv;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>IShMatdlvinvmst complex type�� Java �ࡣ
 * 
 * <p>����ģʽƬ��ָ�������ڴ����е�Ԥ�����ݡ�
 * 
 * <pre>
 * &lt;complexType name="IShMatdlvinvmst"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://activerecord.mybatisplus.baomidou.com/xsd}Model"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="calarrivedate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="createdate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="deliverdate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="dlvcorpname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="dlvcorpsid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="dlvinvlid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="dlvitems" type="{http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd}IShMatdlvinvdtl" maxOccurs="unbounded" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="drivername" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="mobileno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="remark1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="remark2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="remark3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="tmsinvsid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="tonnage" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="vehiclemark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="vehicletype" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IShMatdlvinvmst", propOrder = {
    "calarrivedate",
    "createdate",
    "deliverdate",
    "dlvcorpname",
    "dlvcorpsid",
    "dlvinvlid",
    "dlvitems",
    "drivername",
    "mobileno",
    "remark1",
    "remark2",
    "remark3",
    "tmsinvsid",
    "tonnage",
    "vehiclemark",
    "vehicletype"
})
public class IShMatdlvinvmst
    extends Model
{

    @XmlElementRef(name = "calarrivedate", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> calarrivedate;
    @XmlElementRef(name = "createdate", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> createdate;
    @XmlElementRef(name = "deliverdate", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> deliverdate;
    @XmlElementRef(name = "dlvcorpname", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> dlvcorpname;
    @XmlElementRef(name = "dlvcorpsid", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> dlvcorpsid;
    @XmlElementRef(name = "dlvinvlid", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> dlvinvlid;
    @XmlElement(nillable = true)
    protected List<IShMatdlvinvdtl> dlvitems;
    @XmlElementRef(name = "drivername", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> drivername;
    @XmlElementRef(name = "mobileno", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> mobileno;
    @XmlElementRef(name = "remark1", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remark1;
    @XmlElementRef(name = "remark2", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remark2;
    @XmlElementRef(name = "remark3", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remark3;
    @XmlElementRef(name = "tmsinvsid", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tmsinvsid;
    @XmlElementRef(name = "tonnage", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<BigDecimal> tonnage;
    @XmlElementRef(name = "vehiclemark", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> vehiclemark;
    @XmlElementRef(name = "vehicletype", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> vehicletype;

    /**
     * ��ȡcalarrivedate���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCalarrivedate() {
        return calarrivedate;
    }

    /**
     * ����calarrivedate���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCalarrivedate(JAXBElement<String> value) {
        this.calarrivedate = value;
    }

    /**
     * ��ȡcreatedate���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCreatedate() {
        return createdate;
    }

    /**
     * ����createdate���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCreatedate(JAXBElement<String> value) {
        this.createdate = value;
    }

    /**
     * ��ȡdeliverdate���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getDeliverdate() {
        return deliverdate;
    }

    /**
     * ����deliverdate���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDeliverdate(JAXBElement<String> value) {
        this.deliverdate = value;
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
     * Gets the value of the dlvitems property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the dlvitems property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDlvitems().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link IShMatdlvinvdtl }
     * 
     * 
     */
    public List<IShMatdlvinvdtl> getDlvitems() {
        if (dlvitems == null) {
            dlvitems = new ArrayList<IShMatdlvinvdtl>();
        }
        return this.dlvitems;
    }

    /**
     * ��ȡdrivername���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getDrivername() {
        return drivername;
    }

    /**
     * ����drivername���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setDrivername(JAXBElement<String> value) {
        this.drivername = value;
    }

    /**
     * ��ȡmobileno���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMobileno() {
        return mobileno;
    }

    /**
     * ����mobileno���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMobileno(JAXBElement<String> value) {
        this.mobileno = value;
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

    /**
     * ��ȡtonnage���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public JAXBElement<BigDecimal> getTonnage() {
        return tonnage;
    }

    /**
     * ����tonnage���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link BigDecimal }{@code >}
     *     
     */
    public void setTonnage(JAXBElement<BigDecimal> value) {
        this.tonnage = value;
    }

    /**
     * ��ȡvehiclemark���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getVehiclemark() {
        return vehiclemark;
    }

    /**
     * ����vehiclemark���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setVehiclemark(JAXBElement<String> value) {
        this.vehiclemark = value;
    }

    /**
     * ��ȡvehicletype���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getVehicletype() {
        return vehicletype;
    }

    /**
     * ����vehicletype���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setVehicletype(JAXBElement<String> value) {
        this.vehicletype = value;
    }

}
