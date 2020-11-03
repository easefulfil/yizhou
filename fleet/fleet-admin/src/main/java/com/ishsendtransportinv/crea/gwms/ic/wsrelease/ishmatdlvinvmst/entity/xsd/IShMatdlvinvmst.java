
package com.ishsendtransportinv.crea.gwms.ic.wsrelease.ishmatdlvinvmst.entity.xsd;

import com.ishsendtransportinv.baomidou.mybatisplus.activerecord.xsd.Model;
import com.ishsendtransportinv.crea.gwms.ic.wsrelease.ishmatdlvinvdtl.entity.xsd.IShMatdlvinvdtl;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;


/**
 * <p>IShMatdlvinvmst complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="IShMatdlvinvmst"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://activerecord.mybatisplus.baomidou.com/xsd}Model"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="calarrivedate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="createdate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="deliverdate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="dlvcorpname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="dlvcorpsid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="dlvinvlid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="dlvitems" type="{http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd}IShMatdlvinvdtl" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="drivername" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="mobileno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="remark1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="remark2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="remark3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="tmsinvsid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="tonnage" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0"/&gt;
 *         &lt;element name="vehiclemark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="vehicletype" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
    protected Double tonnage;
    @XmlElementRef(name = "vehiclemark", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> vehiclemark;
    @XmlElementRef(name = "vehicletype", namespace = "http://entity.ishMATDlvInvMst.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> vehicletype;

    /**
     * 获取calarrivedate属性的值。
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
     * 设置calarrivedate属性的值。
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
     * 获取createdate属性的值。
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
     * 设置createdate属性的值。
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
     * 获取deliverdate属性的值。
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
     * 设置deliverdate属性的值。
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
     * 获取dlvcorpname属性的值。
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
     * 设置dlvcorpname属性的值。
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
     * 获取dlvcorpsid属性的值。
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
     * 设置dlvcorpsid属性的值。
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
     * 获取dlvinvlid属性的值。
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
     * 设置dlvinvlid属性的值。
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
     * 获取drivername属性的值。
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
     * 设置drivername属性的值。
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
     * 获取mobileno属性的值。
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
     * 设置mobileno属性的值。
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
     * 获取remark1属性的值。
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
     * 设置remark1属性的值。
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
     * 获取remark2属性的值。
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
     * 设置remark2属性的值。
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
     * 获取remark3属性的值。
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
     * 设置remark3属性的值。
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
     * 获取tmsinvsid属性的值。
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
     * 设置tmsinvsid属性的值。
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
     * 获取tonnage属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getTonnage() {
        return tonnage;
    }

    /**
     * 设置tonnage属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setTonnage(Double value) {
        this.tonnage = value;
    }

    /**
     * 获取vehiclemark属性的值。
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
     * 设置vehiclemark属性的值。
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
     * 获取vehicletype属性的值。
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
     * 设置vehicletype属性的值。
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
