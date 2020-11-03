
package com.ishvehiclearriveinfo.crea.gwms.ic.wsrelease.ishvehiclearriveinfo.entity.xsd;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import java.util.ArrayList;
import java.util.List;


/**
 * <p>IShVehiclearriveinfoWsDataEntity complex type�� Java �ࡣ
 * 
 * <p>����ģʽƬ��ָ�������ڴ����е�Ԥ�����ݡ�
 * 
 * <pre>
 * &lt;complexType name="IShVehiclearriveinfoWsDataEntity"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="data" type="{http://entity.ishVehicleArriveInfo.wsRelease.ic.gwms.crea.com/xsd}IShVehiclearriveinfo" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IShVehiclearriveinfoWsDataEntity", propOrder = {
    "data"
})
public class IShVehiclearriveinfoWsDataEntity {

    @XmlElement(nillable = true)
    protected List<IShVehiclearriveinfo> data;

    /**
     * Gets the value of the data property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the data property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getData().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link IShVehiclearriveinfo }
     * 
     * 
     */
    public List<IShVehiclearriveinfo> getData() {
        if (data == null) {
            data = new ArrayList<IShVehiclearriveinfo>();
        }
        return this.data;
    }

}
