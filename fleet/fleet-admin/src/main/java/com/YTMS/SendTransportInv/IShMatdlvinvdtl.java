
package com.YTMS.SendTransportInv;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>IShMatdlvinvdtl complex type�� Java �ࡣ
 * 
 * <p>����ģʽƬ��ָ�������ڴ����е�Ԥ�����ݡ�
 * 
 * <pre>
 * &lt;complexType name="IShMatdlvinvdtl"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://activerecord.mybatisplus.baomidou.com/xsd}Model"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="dlvinvlid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="frombuildingname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="frombuildingsid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="fromcorpname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="fromcorpsid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="fromstorname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="fromstorsid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="materialbatch" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="materialcode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="materialname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="quantity" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="quantity2" type="{http://www.w3.org/2001/XMLSchema}double" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="quantityunit" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="quantityunit2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="remark11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="remark12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="remark13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="suppliersid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="taskinvsid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="tocorpname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *         &lt;element name="tocorpsid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0" form="qualified"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IShMatdlvinvdtl", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", propOrder = {
    "dlvinvlid",
    "frombuildingname",
    "frombuildingsid",
    "fromcorpname",
    "fromcorpsid",
    "fromstorname",
    "fromstorsid",
    "materialbatch",
    "materialcode",
    "materialname",
    "quantity",
    "quantity2",
    "quantityunit",
    "quantityunit2",
    "remark11",
    "remark12",
    "remark13",
    "suppliersid",
    "taskinvsid",
    "tocorpname",
    "tocorpsid"
})
public class IShMatdlvinvdtl
    extends Model
{

    @XmlElementRef(name = "dlvinvlid", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> dlvinvlid;
    @XmlElementRef(name = "frombuildingname", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> frombuildingname;
    @XmlElementRef(name = "frombuildingsid", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> frombuildingsid;
    @XmlElementRef(name = "fromcorpname", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> fromcorpname;
    @XmlElementRef(name = "fromcorpsid", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> fromcorpsid;
    @XmlElementRef(name = "fromstorname", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> fromstorname;
    @XmlElementRef(name = "fromstorsid", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> fromstorsid;
    @XmlElementRef(name = "materialbatch", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> materialbatch;
    @XmlElementRef(name = "materialcode", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> materialcode;
    @XmlElementRef(name = "materialname", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> materialname;
    protected Double quantity;
    protected Double quantity2;
    @XmlElementRef(name = "quantityunit", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> quantityunit;
    @XmlElementRef(name = "quantityunit2", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> quantityunit2;
    @XmlElementRef(name = "remark11", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remark11;
    @XmlElementRef(name = "remark12", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remark12;
    @XmlElementRef(name = "remark13", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> remark13;
    @XmlElementRef(name = "suppliersid", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> suppliersid;
    @XmlElementRef(name = "taskinvsid", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> taskinvsid;
    @XmlElementRef(name = "tocorpname", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tocorpname;
    @XmlElementRef(name = "tocorpsid", namespace = "http://entity.ishMATDlvInvDtl.wsRelease.ic.gwms.crea.com/xsd", type = JAXBElement.class, required = false)
    protected JAXBElement<String> tocorpsid;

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
     * ��ȡfrombuildingname���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getFrombuildingname() {
        return frombuildingname;
    }

    /**
     * ����frombuildingname���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setFrombuildingname(JAXBElement<String> value) {
        this.frombuildingname = value;
    }

    /**
     * ��ȡfrombuildingsid���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getFrombuildingsid() {
        return frombuildingsid;
    }

    /**
     * ����frombuildingsid���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setFrombuildingsid(JAXBElement<String> value) {
        this.frombuildingsid = value;
    }

    /**
     * ��ȡfromcorpname���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getFromcorpname() {
        return fromcorpname;
    }

    /**
     * ����fromcorpname���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setFromcorpname(JAXBElement<String> value) {
        this.fromcorpname = value;
    }

    /**
     * ��ȡfromcorpsid���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getFromcorpsid() {
        return fromcorpsid;
    }

    /**
     * ����fromcorpsid���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setFromcorpsid(JAXBElement<String> value) {
        this.fromcorpsid = value;
    }

    /**
     * ��ȡfromstorname���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getFromstorname() {
        return fromstorname;
    }

    /**
     * ����fromstorname���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setFromstorname(JAXBElement<String> value) {
        this.fromstorname = value;
    }

    /**
     * ��ȡfromstorsid���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getFromstorsid() {
        return fromstorsid;
    }

    /**
     * ����fromstorsid���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setFromstorsid(JAXBElement<String> value) {
        this.fromstorsid = value;
    }

    /**
     * ��ȡmaterialbatch���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMaterialbatch() {
        return materialbatch;
    }

    /**
     * ����materialbatch���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMaterialbatch(JAXBElement<String> value) {
        this.materialbatch = value;
    }

    /**
     * ��ȡmaterialcode���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMaterialcode() {
        return materialcode;
    }

    /**
     * ����materialcode���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMaterialcode(JAXBElement<String> value) {
        this.materialcode = value;
    }

    /**
     * ��ȡmaterialname���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getMaterialname() {
        return materialname;
    }

    /**
     * ����materialname���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setMaterialname(JAXBElement<String> value) {
        this.materialname = value;
    }

    /**
     * ��ȡquantity���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getQuantity() {
        return quantity;
    }

    /**
     * ����quantity���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setQuantity(Double value) {
        this.quantity = value;
    }

    /**
     * ��ȡquantity2���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link Double }
     *     
     */
    public Double getQuantity2() {
        return quantity2;
    }

    /**
     * ����quantity2���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link Double }
     *     
     */
    public void setQuantity2(Double value) {
        this.quantity2 = value;
    }

    /**
     * ��ȡquantityunit���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getQuantityunit() {
        return quantityunit;
    }

    /**
     * ����quantityunit���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setQuantityunit(JAXBElement<String> value) {
        this.quantityunit = value;
    }

    /**
     * ��ȡquantityunit2���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getQuantityunit2() {
        return quantityunit2;
    }

    /**
     * ����quantityunit2���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setQuantityunit2(JAXBElement<String> value) {
        this.quantityunit2 = value;
    }

    /**
     * ��ȡremark11���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRemark11() {
        return remark11;
    }

    /**
     * ����remark11���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRemark11(JAXBElement<String> value) {
        this.remark11 = value;
    }

    /**
     * ��ȡremark12���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRemark12() {
        return remark12;
    }

    /**
     * ����remark12���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRemark12(JAXBElement<String> value) {
        this.remark12 = value;
    }

    /**
     * ��ȡremark13���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRemark13() {
        return remark13;
    }

    /**
     * ����remark13���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRemark13(JAXBElement<String> value) {
        this.remark13 = value;
    }

    /**
     * ��ȡsuppliersid���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getSuppliersid() {
        return suppliersid;
    }

    /**
     * ����suppliersid���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setSuppliersid(JAXBElement<String> value) {
        this.suppliersid = value;
    }

    /**
     * ��ȡtaskinvsid���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTaskinvsid() {
        return taskinvsid;
    }

    /**
     * ����taskinvsid���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTaskinvsid(JAXBElement<String> value) {
        this.taskinvsid = value;
    }

    /**
     * ��ȡtocorpname���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTocorpname() {
        return tocorpname;
    }

    /**
     * ����tocorpname���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTocorpname(JAXBElement<String> value) {
        this.tocorpname = value;
    }

    /**
     * ��ȡtocorpsid���Ե�ֵ��
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTocorpsid() {
        return tocorpsid;
    }

    /**
     * ����tocorpsid���Ե�ֵ��
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTocorpsid(JAXBElement<String> value) {
        this.tocorpsid = value;
    }

}
