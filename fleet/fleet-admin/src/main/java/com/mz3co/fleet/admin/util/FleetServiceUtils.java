package com.mz3co.fleet.admin.util;

import org.apache.commons.lang3.StringUtils;

import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Date;

/**
 * Created by Apple on 8/3/15.
 */
public class FleetServiceUtils {
    /**
     * 根据查询条件以及example类型利用反射机制动态设置本项目所用到的各种查询条件
     * @param option 查询条件
     * @param businessType 业务类型
     * @param queryText 查询参数
     * @param loadTime 某天时间
     * @param timeStart 开始时间
     * @param timeEnd 结束时间
     * @param example example泛型
     */
    public static <T> void getQueryExample(String option, String timeQueryOption, String businessType, String queryText,
                                 String loadTime, String timeStart, String timeEnd, T example) throws IllegalAccessException,
            InstantiationException, NoSuchMethodException, InvocationTargetException,
            ClassNotFoundException {
        Object criteria = example.getClass().getMethod("createCriteria").invoke(example);
        if (!FleetUtils.isEmptyStr(businessType)) {
            criteria.getClass().getMethod("andBusinessTypeEqualTo", String.class).invoke(criteria, businessType);
        }
        if(timeQueryOption!=null && timeQueryOption.equals("startTime")){ // query by loadTime
            if (!FleetUtils.isEmptyStr(loadTime) && !loadTime.equals("")) {
                criteria.getClass().getMethod("andStartTimeGreaterThanOrEqualTo", String.class).invoke(criteria, loadTime + " 00:00");
                criteria.getClass().getMethod("andStartTimeLessThanOrEqualTo", String.class).invoke(criteria, loadTime + " 24:00");
            }
            if (timeStart != null && !timeStart.equals(""))
                criteria.getClass().getMethod("andStartTimeGreaterThanOrEqualTo", String.class).invoke(criteria, timeStart + " 00:00");
            if (timeEnd != null && !timeEnd.equals(""))
                criteria.getClass().getMethod("andStartTimeLessThanOrEqualTo", String.class).invoke(criteria, timeEnd + " 24:00");
        } else if(timeQueryOption!=null && timeQueryOption.equals("leaveTime")) { // query by leaveTime
            if(timeStart!=null && !timeStart.equals(""))
                criteria.getClass().getMethod("andLeaveTimeGreaterThanOrEqualTo", String.class).invoke(criteria, timeStart + " 00:00");
            if(timeEnd!=null && !timeEnd.equals(""))
                criteria.getClass().getMethod("andLeaveTimeLessThanOrEqualTo", String.class).invoke(criteria, timeEnd + " 24:00");
        } else if(timeQueryOption!=null && timeQueryOption.equals("loadTime")){ // query by loadTime
            if(timeStart!=null && !timeStart.equals(""))
                criteria.getClass().getMethod("andStartTimeGreaterThanOrEqualTo", String.class).invoke(criteria, timeStart + " 00:00");
            if(timeEnd!=null && !timeEnd.equals(""))
                criteria.getClass().getMethod("andStartTimeLessThanOrEqualTo", String.class).invoke(criteria, timeEnd + " 24:00");
        } else if(timeQueryOption!=null && timeQueryOption.equals("entryTime")){ // query by entryTime
            if(timeStart!=null && !timeStart.equals(""))
                criteria.getClass().getMethod("andEntryTimeGreaterThanOrEqualTo", String.class).invoke(criteria, timeStart+" 00:00");
            if(timeEnd!=null && !timeEnd.equals(""))
                criteria.getClass().getMethod("andEntryTimeLessThanOrEqualTo", String.class).invoke(criteria, timeEnd+" 24:00");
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
        } else if(!FleetUtils.isEmptyStr(option) && !StringUtils.isEmpty(queryText)){ //not query by time
            if (option.equals("businessId") && MyUtil.isBigDecimal(queryText)) {
                criteria.getClass().getMethod("andBusinessIdEqualTo", BigDecimal.class).invoke(criteria, new BigDecimal(queryText));
            } else if (option.equals("billNo")) {
                criteria.getClass().getMethod("andBillNoEqualTo", String.class).invoke(criteria, queryText);
            } else if (option.equals("boxNo")) {
                criteria.getClass().getMethod("andBoxNoEqualTo", String.class).invoke(criteria, queryText);
            } else if (option.equals("endAddr")) {//按任务地点查询
                criteria.getClass().getMethod("andTaskLike", String.class).invoke(criteria, "%" + queryText.replace(',',' ') + "%");
            }
        }
        criteria.getClass().getMethod("andDelStatusNotEqualTo", Short.class).invoke(criteria, (short) 1);
    }
}
