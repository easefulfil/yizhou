package com.mz3co.fleet.admin.util;

import com.mz3co.fleet.dataaccess.dao.ContactMapper;
import com.mz3co.fleet.dataaccess.dao.VehicleMapper;
import com.mz3co.fleet.dataaccess.model.*;

import java.lang.reflect.InvocationTargetException;

import com.mz3co.fleet.admin.exception.ExampleNotAvailiableException;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;


/**
 * Created by huangxin on 22/7/15.
 */
public class FleetUtils {
    public static boolean isEmptyStr(String str) {
        return str == null || str.equals("") || str.equals("null") || str.equals("undefined");
    }

    public static Date formatDate(String str) throws ParseException {
        if (isEmptyStr(str)) return null;
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.parse(str);
    }

    /**
     * 利用反射机制过滤"fleetName", "clientName", "vehicleNo"三种queryOption下的name转换成对应的ID
     * @param queryOption 查询字段名称
     * @param queryText 查询条件
     * @param businessType
     *@param clazz 返回的container example类型
     * @param contactMapper contact对应的dao层mapper
     * @param vehicleMapper vehicle对应的dao层mapper    @return 过滤后的查询条件example，假如过滤不成功，则返回空的example
     */
    public static <T> T filterQueryText(String queryOption,String timeQueryOption, String queryText, String businessType, Class<T> clazz,String loadTime,String timeStart,String timeEnd,
                                        ContactMapper contactMapper, VehicleMapper vehicleMapper) throws IllegalAccessException,
                                        InstantiationException, NoSuchMethodException, InvocationTargetException,
                                        ClassNotFoundException, ExampleNotAvailiableException {
        /*
            假如option为fleetName即按车队查询，那么对应的查询条件queryText需要转换为Contact的id，
            假如在Contact表中没办法查到，则无需理会.
            以下操作当且仅当queryText非空的时候
         */
        T example = null;
        String []filterOptions = new String[]{"fleetName", "clientName", "vehicleNo", "transportCompany"};//仅仅过滤这三个options
        if (queryOption == null || queryOption.equals("")) return clazz.newInstance();
        boolean flag = false;//标记需要过滤的option是否在过滤列表里面
        for (String eachOption : filterOptions) {
            if (eachOption.equals(queryOption)) {
                flag = true;
                break;
            }
        }
        if (!flag) {
            example = clazz.newInstance();
            
            Object criteria = example.getClass().getMethod("createCriteria").invoke(example);
            Method andDelStatusNotEqualTo = criteria.getClass().getMethod("andDelStatusNotEqualTo", Short.class);
            andDelStatusNotEqualTo.invoke(criteria, (short) 1);
            queryCondition(queryOption, timeQueryOption, queryText,businessType, loadTime, timeStart, timeEnd, criteria);
            return example;
        }
        if (queryText == null || queryText.equals("")) {
            example = clazz.newInstance();
            
            Object criteria = example.getClass().getMethod("createCriteria").invoke(example);
            Method andDelStatusNotEqualTo = criteria.getClass().getMethod("andDelStatusNotEqualTo", Short.class);
            andDelStatusNotEqualTo.invoke(criteria, (short) 1);
            queryCondition(queryOption, timeQueryOption, queryText,businessType, loadTime, timeStart, timeEnd, criteria);
            return example;
        }
        
        ContactExample contactExample = new ContactExample();
        ContactExample.Criteria contactCriteria = contactExample.createCriteria();
        VehicleExample vehicleExample = new VehicleExample();
        VehicleExample.Criteria vehicalCriteria = vehicleExample.createCriteria();
        if (queryOption.equals("fleetName")) {
            contactCriteria.andCnameLikeInsensitive("%" + queryText + "%");
            List<Contact> contactList = contactMapper.selectByExample(contactExample);
            if (contactList != null && contactList.size() > 0) {
                example = clazz.newInstance();
                for (Contact eachContact : contactList) {
                    Method method = clazz.getMethod("or");
                    Object obj = method.invoke(example);
                    queryCondition(queryOption, timeQueryOption, queryText,businessType, loadTime, timeStart, timeEnd, obj);
                    Method andFleetNameEqualTo = obj.getClass().getMethod("andFleetNameEqualTo", String.class);
                    Object obj2 = andFleetNameEqualTo.invoke(obj, eachContact.getId() + "");
                    //Method andBusinessTypeEqualTo = obj2.getClass().getMethod("andBusinessTypeEqualTo", String.class);
                    //Object obj3 = andBusinessTypeEqualTo.invoke(obj2, businessType);
                    Method andDelStatusNotEqualTo = obj2.getClass().getMethod("andDelStatusNotEqualTo", Short.class);
                    andDelStatusNotEqualTo.invoke(obj2, (short) 1);
                }
            }
        } else if (queryOption.equals("clientName")) {
            contactCriteria.andCnameLikeInsensitive("%" + queryText + "%");
            List<Contact> contactList = contactMapper.selectByExample(contactExample);
            if (contactList != null && contactList.size() > 0) {
                example = clazz.newInstance();
                for (Contact eachContact : contactList) {
                    Method method = clazz.getMethod("or");
                    Object obj = method.invoke(example);
                    queryCondition(queryOption, timeQueryOption, queryText,businessType, loadTime, timeStart, timeEnd, obj);
                    Method andClientNameEqualTo = obj.getClass().getMethod("andClientNameEqualTo", String.class);
                    Object obj2 = andClientNameEqualTo.invoke(obj, eachContact.getId() + "");
                    //Method andBusinessTypeEqualTo = obj2.getClass().getMethod("andBusinessTypeEqualTo", String.class);
                   // Object obj3 = andBusinessTypeEqualTo.invoke(obj2, businessType);
                    Method andDelStatusNotEqualTo = obj2.getClass().getMethod("andDelStatusNotEqualTo", Short.class);
                    andDelStatusNotEqualTo.invoke(obj2, (short) 1);
                }
            }
        } else if (queryOption.equals("vehicleNo")) {
            vehicalCriteria.andVehicleNoLikeInsensitive("%" + queryText + "%");
            List<Vehicle> vehicleList = vehicleMapper.selectByExample(vehicleExample);
            if (vehicleList != null && vehicleList.size() > 0) {
                example = clazz.newInstance();
                for (Vehicle vehicle : vehicleList) {
                    Method method = clazz.getMethod("or");
                    Object obj = method.invoke(example);
                    queryCondition(queryOption, timeQueryOption, queryText,businessType, loadTime, timeStart, timeEnd, obj);
                    Method andVehicleNoEqualTo = obj.getClass().getMethod("andVehicleNoEqualTo", String.class);
                    Object obj2 = andVehicleNoEqualTo.invoke(obj, vehicle.getId() + "");
                    //Method andBusinessTypeEqualTo = obj2.getClass().getMethod("andBusinessTypeEqualTo", String.class);
                   // Object obj3 = andBusinessTypeEqualTo.invoke(obj2, businessType);
                    Method andDelStatusNotEqualTo = obj2.getClass().getMethod("andDelStatusNotEqualTo", Short.class);
                    andDelStatusNotEqualTo.invoke(obj2, (short) 1);
                }
            }
        } else if (queryOption.equals("transportCompany")) {
            contactCriteria.andCnameLikeInsensitive("%" + queryText + "%");
            List<Contact> contactList = contactMapper.selectByExample(contactExample);
            if (contactList != null && contactList.size() > 0) {
                example = clazz.newInstance();
                for (Contact eachContact : contactList) {
                    Method method = clazz.getMethod("or");
                    Object obj = method.invoke(example);
                    queryCondition(queryOption, timeQueryOption, queryText,businessType, loadTime, timeStart, timeEnd, obj);
                    Method andTransportCompanyEqualTo = obj.getClass().getMethod("andTransportCompanyEqualTo", String.class);
                    Object obj2 = andTransportCompanyEqualTo.invoke(obj, eachContact.getId() + "");
                    //Method andBusinessTypeEqualTo = obj2.getClass().getMethod("andBusinessTypeEqualTo", String.class);
                    //Object obj3 = andBusinessTypeEqualTo.invoke(obj2, businessType);
                    Method andDelStatusNotEqualTo = obj2.getClass().getMethod("andDelStatusNotEqualTo", Short.class);
                    andDelStatusNotEqualTo.invoke(obj2, (short) 1);
                }
            }
        }
        if (example == null) throw new ExampleNotAvailiableException();
        return example;
    }

    private static void queryCondition(String queryOption,
            String timeQueryOption, String queryText, String businessType,
            String loadTime, String timeStart, String timeEnd, Object criteria)
            throws IllegalAccessException, InvocationTargetException,
            NoSuchMethodException {
        if (!FleetUtils.isEmptyStr(businessType)) {
            criteria.getClass().getMethod("andBusinessTypeEqualTo", String.class).invoke(criteria, businessType);
        }
        /*if(!FleetUtils.isEmptyStr(loadTime) && !loadTime.equals("")){
        	Object criteria = example.getClass().getMethod("createCriteria").invoke(example);
        	criteria.getClass().getMethod("andStartTimeGreaterThanOrEqualTo", String.class).invoke(criteria, loadTime);
        	criteria.getClass().getMethod("andStartTimeLessThan", String.class).invoke(criteria, DateHandler.addDay(loadTime, 1));
        }*/
        //判断queryOption==timeQueryOption，避免选择其他时间类型查询的时候会进入此处按startTime查询，导致查询结果不正确
        if((queryOption!=null && queryOption.equals("startTime") && queryOption==timeQueryOption)||(!FleetUtils.isEmptyStr(loadTime) && !loadTime.equals(""))){ // query by loadTime
            if (!FleetUtils.isEmptyStr(loadTime) && !loadTime.equals("")) {
                criteria.getClass().getMethod("andStartTimeGreaterThanOrEqualTo", String.class).invoke(criteria, loadTime);
                criteria.getClass().getMethod("andStartTimeLessThan", String.class).invoke(criteria, DateHandler.addDay(loadTime, 1));
            }
            if (timeStart != null && !timeStart.equals(""))
                criteria.getClass().getMethod("andStartTimeGreaterThanOrEqualTo", String.class).invoke(criteria, timeStart);
            if (timeEnd != null && !timeEnd.equals(""))
                criteria.getClass().getMethod("andStartTimeLessThanOrEqualTo", String.class).invoke(criteria, DateHandler.addDay(timeEnd, 1));
        }
        if(timeQueryOption!=null && timeQueryOption.equals("startTime")){ // query by loadTime
            if (!FleetUtils.isEmptyStr(loadTime) && !loadTime.equals("")) {
                criteria.getClass().getMethod("andStartTimeGreaterThanOrEqualTo", String.class).invoke(criteria, loadTime);
                criteria.getClass().getMethod("andStartTimeLessThanOrEqualTo", String.class).invoke(criteria, DateHandler.addDay(loadTime, 1));
            }
            if (timeStart != null && !timeStart.equals(""))
                criteria.getClass().getMethod("andStartTimeGreaterThanOrEqualTo", String.class).invoke(criteria, timeStart);
            if (timeEnd != null && !timeEnd.equals(""))
                criteria.getClass().getMethod("andStartTimeLessThanOrEqualTo", String.class).invoke(criteria, DateHandler.addDay(timeEnd, 1));
        } else if(timeQueryOption!=null && timeQueryOption.equals("leaveTime")) { // query by leaveTime
            if(timeStart!=null && !timeStart.equals(""))
                criteria.getClass().getMethod("andLeaveTimeGreaterThanOrEqualTo", String.class).invoke(criteria, timeStart);
            if(timeEnd!=null && !timeEnd.equals(""))
                criteria.getClass().getMethod("andLeaveTimeLessThanOrEqualTo", String.class).invoke(criteria, DateHandler.addDay(timeEnd, 1));
        } else if(timeQueryOption!=null && timeQueryOption.equals("loadTime")){ // query by loadTime
            if(timeStart!=null && !timeStart.equals(""))
                criteria.getClass().getMethod("andStartTimeGreaterThanOrEqualTo", String.class).invoke(criteria, timeStart);
            if(timeEnd!=null && !timeEnd.equals(""))
                criteria.getClass().getMethod("andStartTimeLessThanOrEqualTo", String.class).invoke(criteria, DateHandler.addDay(timeEnd, 1));
        } else if(timeQueryOption!=null && timeQueryOption.equals("entryTime")){ // query by entryTime
            if(timeStart!=null && !timeStart.equals(""))
                criteria.getClass().getMethod("andEntryTimeGreaterThanOrEqualTo", String.class).invoke(criteria, timeStart);
            if(timeEnd!=null && !timeEnd.equals(""))
                criteria.getClass().getMethod("andEntryTimeLessThanOrEqualTo", String.class).invoke(criteria, DateHandler.addDay(timeEnd, 1));
        } else if(timeQueryOption!=null && timeQueryOption.equals("entryDate")) { // query by entryDate
            try {
                if (timeStart != null && !timeStart.equals(""))
                    criteria.getClass().getMethod("andEntryDateGreaterThanOrEqualTo", Date.class).invoke(criteria, FleetUtils.formatDate(timeStart));
                if (timeEnd != null && !timeEnd.equals(""))
                    criteria.getClass().getMethod("andEntryDateLessThanOrEqualTo", Date.class).invoke(criteria, FleetUtils.formatDate(timeEnd));
                }
            catch (ParseException e) {
                e.printStackTrace();
            }
        } else if(timeQueryOption!=null && timeQueryOption.equals("transportDate")) { // query by entryDate
            try {
                if (timeStart != null && !timeStart.equals(""))
                    criteria.getClass().getMethod("andTransportDateGreaterThanOrEqualTo", Date.class).invoke(criteria, FleetUtils.formatDate(timeStart));
                if (timeEnd != null && !timeEnd.equals(""))
                    criteria.getClass().getMethod("andTransportDateLessThanOrEqualTo", Date.class).invoke(criteria, FleetUtils.formatDate(timeEnd));
            }
            catch (ParseException e) {
                e.printStackTrace();
            }
        } 
        if(!FleetUtils.isEmptyStr(queryOption) && !StringUtils.isEmpty(queryText)){ //not query by time
            if (queryOption.equals("businessId") && MyUtil.isBigDecimal(queryText)) {
                criteria.getClass().getMethod("andBusinessIdEqualTo", BigDecimal.class).invoke(criteria, new BigDecimal(queryText));
            } else if (queryOption.equals("billNo")) {
                criteria.getClass().getMethod("andBillNoLikeInsensitive", String.class).invoke(criteria, "%"+queryText+"%");
            } else if (queryOption.equals("boxNo")) {
                criteria.getClass().getMethod("andBoxNoLikeInsensitive", String.class).invoke(criteria, "%"+queryText+"%");
            } else if (queryOption.equals("endAddr")) {//按任务地点查询
            	criteria.getClass().getMethod("andEndAddrLikeInsensitive", String.class).invoke(criteria, "%" + queryText.replace(',',' ') + "%");
                //criteria.getClass().getMethod("andTaskLikeInsensitive", String.class).invoke(criteria, "%" + queryText.replace(',',' ') + "%");
            } else if(queryOption.equals("selfCode")){
            	criteria.getClass().getMethod("andSelfCodeLikeInsensitive", String.class).invoke(criteria, "%" + queryText.replace(',',' ') + "%");
            } else if(queryOption.equals("driverName")){
            	criteria.getClass().getMethod("andDriverNameLikeInsensitive", String.class).invoke(criteria, "%" + queryText.replace(',',' ') + "%");
            }
        }//else if(!FleetUtils.isEmptyStr(queryOption) && !StringUtils.isEmpty(queryText))
        criteria.getClass().getMethod("andDelStatusNotEqualTo", Short.class).invoke(criteria, (short) 1);
    }

    public static <T> T getFleetGenericExample(String queryOption, String timeQueryOption, String queryText, String businessType,
                                        Class<T> exampleClass, ContactMapper contactMapper,
                                        VehicleMapper vehicleMapper, String loadTime,
                                        String timeStart, String timeEnd) throws IllegalAccessException,
            InstantiationException, NoSuchMethodException, InvocationTargetException,
            ClassNotFoundException, ExampleNotAvailiableException {
        T example = null;

        example = filterQueryText(queryOption, timeQueryOption, queryText, businessType, exampleClass,loadTime, timeStart, timeEnd,
                    contactMapper, vehicleMapper);

//        boolean isNull = example == null;
        if (example == null) {
            example = exampleClass.newInstance();
        }
        //if (isNull)
            //FleetServiceUtils.getQueryExample(queryOption, timeQueryOption, businessType, queryText,loadTime, timeStart, timeEnd, example);
        return example;
    }
}
