
package com.ishsendtransportinv.baomidou.mybatisplus.activerecord.xsd;

import com.ishsendtransportinv.crea.gwms.ic.wsrelease.ishmatdlvinvdtl.entity.xsd.IShMatdlvinvdtl;
import com.ishsendtransportinv.crea.gwms.ic.wsrelease.ishmatdlvinvmst.entity.xsd.IShMatdlvinvmst;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Model complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="Model"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Model")
@XmlSeeAlso({
    IShMatdlvinvdtl.class,
    IShMatdlvinvmst.class
})
public class Model {


}
