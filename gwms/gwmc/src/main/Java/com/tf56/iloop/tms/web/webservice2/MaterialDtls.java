
package com.tf56.iloop.tms.web.webservice2;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;


/**
 * <p>materialDtls complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="materialDtls"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="materalDtl" type="{http://webservice.web.tms.iloop.tf56.com/}materalDtl" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "materialDtls", propOrder = {
    "materalDtl"
})
public class MaterialDtls {

    @XmlElement(nillable = true)
    protected List<com.tf56.iloop.tms.web.webservice2.MateralDtl> materalDtl;

    /**
     * Gets the value of the materalDtl property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the materalDtl property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getMateralDtl().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link MateralDtl }
     * 
     * 
     */
    public List<com.tf56.iloop.tms.web.webservice2.MateralDtl> getMateralDtl() {
        if (materalDtl == null) {
            materalDtl = new ArrayList<com.tf56.iloop.tms.web.webservice2.MateralDtl>();
        }
        return this.materalDtl;
    }

}
