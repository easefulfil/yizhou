package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class GwmsTransportInvExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public GwmsTransportInvExample() {
        oredCriteria = new ArrayList<Criteria>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    public void setPage(Page page) {
        this.page=page;
    }

    public Page getPage() {
        return page;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<Criterion>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        protected void addCriterionForJDBCDate(String condition, Date value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            addCriterion(condition, new java.sql.Date(value.getTime()), property);
        }

        protected void addCriterionForJDBCDate(String condition, List<Date> values, String property) {
            if (values == null || values.size() == 0) {
                throw new RuntimeException("Value list for " + property + " cannot be null or empty");
            }
            List<java.sql.Date> dateList = new ArrayList<java.sql.Date>();
            Iterator<Date> iter = values.iterator();
            while (iter.hasNext()) {
                dateList.add(new java.sql.Date(iter.next().getTime()));
            }
            addCriterion(condition, dateList, property);
        }

        protected void addCriterionForJDBCDate(String condition, Date value1, Date value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            addCriterion(condition, new java.sql.Date(value1.getTime()), new java.sql.Date(value2.getTime()), property);
        }

        public Criteria andInvIdIsNull() {
            addCriterion("INV_ID is null");
            return (Criteria) this;
        }

        public Criteria andInvIdIsNotNull() {
            addCriterion("INV_ID is not null");
            return (Criteria) this;
        }

        public Criteria andInvIdEqualTo(BigDecimal value) {
            addCriterion("INV_ID =", value, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdNotEqualTo(BigDecimal value) {
            addCriterion("INV_ID <>", value, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdGreaterThan(BigDecimal value) {
            addCriterion("INV_ID >", value, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("INV_ID >=", value, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdLessThan(BigDecimal value) {
            addCriterion("INV_ID <", value, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("INV_ID <=", value, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdIn(List<BigDecimal> values) {
            addCriterion("INV_ID in", values, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdNotIn(List<BigDecimal> values) {
            addCriterion("INV_ID not in", values, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("INV_ID between", value1, value2, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("INV_ID not between", value1, value2, "invId");
            return (Criteria) this;
        }

        public Criteria andBulkVehicleIdIsNull() {
            addCriterion("BULK_VEHICLE_ID is null");
            return (Criteria) this;
        }

        public Criteria andBulkVehicleIdIsNotNull() {
            addCriterion("BULK_VEHICLE_ID is not null");
            return (Criteria) this;
        }

        public Criteria andBulkVehicleIdEqualTo(BigDecimal value) {
            addCriterion("BULK_VEHICLE_ID =", value, "bulkVehicleId");
            return (Criteria) this;
        }

        public Criteria andBulkVehicleIdNotEqualTo(BigDecimal value) {
            addCriterion("BULK_VEHICLE_ID <>", value, "bulkVehicleId");
            return (Criteria) this;
        }

        public Criteria andBulkVehicleIdGreaterThan(BigDecimal value) {
            addCriterion("BULK_VEHICLE_ID >", value, "bulkVehicleId");
            return (Criteria) this;
        }

        public Criteria andBulkVehicleIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("BULK_VEHICLE_ID >=", value, "bulkVehicleId");
            return (Criteria) this;
        }

        public Criteria andBulkVehicleIdLessThan(BigDecimal value) {
            addCriterion("BULK_VEHICLE_ID <", value, "bulkVehicleId");
            return (Criteria) this;
        }

        public Criteria andBulkVehicleIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("BULK_VEHICLE_ID <=", value, "bulkVehicleId");
            return (Criteria) this;
        }

        public Criteria andBulkVehicleIdIn(List<BigDecimal> values) {
            addCriterion("BULK_VEHICLE_ID in", values, "bulkVehicleId");
            return (Criteria) this;
        }

        public Criteria andBulkVehicleIdNotIn(List<BigDecimal> values) {
            addCriterion("BULK_VEHICLE_ID not in", values, "bulkVehicleId");
            return (Criteria) this;
        }

        public Criteria andBulkVehicleIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("BULK_VEHICLE_ID between", value1, value2, "bulkVehicleId");
            return (Criteria) this;
        }

        public Criteria andBulkVehicleIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("BULK_VEHICLE_ID not between", value1, value2, "bulkVehicleId");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidIsNull() {
            addCriterion("TMS_INV_SID is null");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidIsNotNull() {
            addCriterion("TMS_INV_SID is not null");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidEqualTo(String value) {
            addCriterion("TMS_INV_SID =", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidNotEqualTo(String value) {
            addCriterion("TMS_INV_SID <>", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidGreaterThan(String value) {
            addCriterion("TMS_INV_SID >", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidGreaterThanOrEqualTo(String value) {
            addCriterion("TMS_INV_SID >=", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidLessThan(String value) {
            addCriterion("TMS_INV_SID <", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidLessThanOrEqualTo(String value) {
            addCriterion("TMS_INV_SID <=", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidLike(String value) {
            addCriterion("TMS_INV_SID like", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidNotLike(String value) {
            addCriterion("TMS_INV_SID not like", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidIn(List<String> values) {
            addCriterion("TMS_INV_SID in", values, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidNotIn(List<String> values) {
            addCriterion("TMS_INV_SID not in", values, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidBetween(String value1, String value2) {
            addCriterion("TMS_INV_SID between", value1, value2, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidNotBetween(String value1, String value2) {
            addCriterion("TMS_INV_SID not between", value1, value2, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidIsNull() {
            addCriterion("DLV_CORP_SID is null");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidIsNotNull() {
            addCriterion("DLV_CORP_SID is not null");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidEqualTo(String value) {
            addCriterion("DLV_CORP_SID =", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidNotEqualTo(String value) {
            addCriterion("DLV_CORP_SID <>", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidGreaterThan(String value) {
            addCriterion("DLV_CORP_SID >", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidGreaterThanOrEqualTo(String value) {
            addCriterion("DLV_CORP_SID >=", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidLessThan(String value) {
            addCriterion("DLV_CORP_SID <", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidLessThanOrEqualTo(String value) {
            addCriterion("DLV_CORP_SID <=", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidLike(String value) {
            addCriterion("DLV_CORP_SID like", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidNotLike(String value) {
            addCriterion("DLV_CORP_SID not like", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidIn(List<String> values) {
            addCriterion("DLV_CORP_SID in", values, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidNotIn(List<String> values) {
            addCriterion("DLV_CORP_SID not in", values, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidBetween(String value1, String value2) {
            addCriterion("DLV_CORP_SID between", value1, value2, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidNotBetween(String value1, String value2) {
            addCriterion("DLV_CORP_SID not between", value1, value2, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameIsNull() {
            addCriterion("DIV_CORP_NAME is null");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameIsNotNull() {
            addCriterion("DIV_CORP_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameEqualTo(String value) {
            addCriterion("DIV_CORP_NAME =", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameNotEqualTo(String value) {
            addCriterion("DIV_CORP_NAME <>", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameGreaterThan(String value) {
            addCriterion("DIV_CORP_NAME >", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameGreaterThanOrEqualTo(String value) {
            addCriterion("DIV_CORP_NAME >=", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameLessThan(String value) {
            addCriterion("DIV_CORP_NAME <", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameLessThanOrEqualTo(String value) {
            addCriterion("DIV_CORP_NAME <=", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameLike(String value) {
            addCriterion("DIV_CORP_NAME like", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameNotLike(String value) {
            addCriterion("DIV_CORP_NAME not like", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameIn(List<String> values) {
            addCriterion("DIV_CORP_NAME in", values, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameNotIn(List<String> values) {
            addCriterion("DIV_CORP_NAME not in", values, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameBetween(String value1, String value2) {
            addCriterion("DIV_CORP_NAME between", value1, value2, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameNotBetween(String value1, String value2) {
            addCriterion("DIV_CORP_NAME not between", value1, value2, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkIsNull() {
            addCriterion("VEHICLE_MARK is null");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkIsNotNull() {
            addCriterion("VEHICLE_MARK is not null");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkEqualTo(String value) {
            addCriterion("VEHICLE_MARK =", value, "vehicleMark");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkNotEqualTo(String value) {
            addCriterion("VEHICLE_MARK <>", value, "vehicleMark");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkGreaterThan(String value) {
            addCriterion("VEHICLE_MARK >", value, "vehicleMark");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkGreaterThanOrEqualTo(String value) {
            addCriterion("VEHICLE_MARK >=", value, "vehicleMark");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkLessThan(String value) {
            addCriterion("VEHICLE_MARK <", value, "vehicleMark");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkLessThanOrEqualTo(String value) {
            addCriterion("VEHICLE_MARK <=", value, "vehicleMark");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkLike(String value) {
            addCriterion("VEHICLE_MARK like", value, "vehicleMark");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkNotLike(String value) {
            addCriterion("VEHICLE_MARK not like", value, "vehicleMark");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkIn(List<String> values) {
            addCriterion("VEHICLE_MARK in", values, "vehicleMark");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkNotIn(List<String> values) {
            addCriterion("VEHICLE_MARK not in", values, "vehicleMark");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkBetween(String value1, String value2) {
            addCriterion("VEHICLE_MARK between", value1, value2, "vehicleMark");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkNotBetween(String value1, String value2) {
            addCriterion("VEHICLE_MARK not between", value1, value2, "vehicleMark");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeIsNull() {
            addCriterion("VEHICLE_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeIsNotNull() {
            addCriterion("VEHICLE_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeEqualTo(String value) {
            addCriterion("VEHICLE_TYPE =", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeNotEqualTo(String value) {
            addCriterion("VEHICLE_TYPE <>", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeGreaterThan(String value) {
            addCriterion("VEHICLE_TYPE >", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeGreaterThanOrEqualTo(String value) {
            addCriterion("VEHICLE_TYPE >=", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeLessThan(String value) {
            addCriterion("VEHICLE_TYPE <", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeLessThanOrEqualTo(String value) {
            addCriterion("VEHICLE_TYPE <=", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeLike(String value) {
            addCriterion("VEHICLE_TYPE like", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeNotLike(String value) {
            addCriterion("VEHICLE_TYPE not like", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeIn(List<String> values) {
            addCriterion("VEHICLE_TYPE in", values, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeNotIn(List<String> values) {
            addCriterion("VEHICLE_TYPE not in", values, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeBetween(String value1, String value2) {
            addCriterion("VEHICLE_TYPE between", value1, value2, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeNotBetween(String value1, String value2) {
            addCriterion("VEHICLE_TYPE not between", value1, value2, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andDriverNameIsNull() {
            addCriterion("DRIVER_NAME is null");
            return (Criteria) this;
        }

        public Criteria andDriverNameIsNotNull() {
            addCriterion("DRIVER_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andDriverNameEqualTo(String value) {
            addCriterion("DRIVER_NAME =", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameNotEqualTo(String value) {
            addCriterion("DRIVER_NAME <>", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameGreaterThan(String value) {
            addCriterion("DRIVER_NAME >", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameGreaterThanOrEqualTo(String value) {
            addCriterion("DRIVER_NAME >=", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameLessThan(String value) {
            addCriterion("DRIVER_NAME <", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameLessThanOrEqualTo(String value) {
            addCriterion("DRIVER_NAME <=", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameLike(String value) {
            addCriterion("DRIVER_NAME like", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameNotLike(String value) {
            addCriterion("DRIVER_NAME not like", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameIn(List<String> values) {
            addCriterion("DRIVER_NAME in", values, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameNotIn(List<String> values) {
            addCriterion("DRIVER_NAME not in", values, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameBetween(String value1, String value2) {
            addCriterion("DRIVER_NAME between", value1, value2, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameNotBetween(String value1, String value2) {
            addCriterion("DRIVER_NAME not between", value1, value2, "driverName");
            return (Criteria) this;
        }

        public Criteria andMobileNoIsNull() {
            addCriterion("MOBILE_NO is null");
            return (Criteria) this;
        }

        public Criteria andMobileNoIsNotNull() {
            addCriterion("MOBILE_NO is not null");
            return (Criteria) this;
        }

        public Criteria andMobileNoEqualTo(String value) {
            addCriterion("MOBILE_NO =", value, "mobileNo");
            return (Criteria) this;
        }

        public Criteria andMobileNoNotEqualTo(String value) {
            addCriterion("MOBILE_NO <>", value, "mobileNo");
            return (Criteria) this;
        }

        public Criteria andMobileNoGreaterThan(String value) {
            addCriterion("MOBILE_NO >", value, "mobileNo");
            return (Criteria) this;
        }

        public Criteria andMobileNoGreaterThanOrEqualTo(String value) {
            addCriterion("MOBILE_NO >=", value, "mobileNo");
            return (Criteria) this;
        }

        public Criteria andMobileNoLessThan(String value) {
            addCriterion("MOBILE_NO <", value, "mobileNo");
            return (Criteria) this;
        }

        public Criteria andMobileNoLessThanOrEqualTo(String value) {
            addCriterion("MOBILE_NO <=", value, "mobileNo");
            return (Criteria) this;
        }

        public Criteria andMobileNoLike(String value) {
            addCriterion("MOBILE_NO like", value, "mobileNo");
            return (Criteria) this;
        }

        public Criteria andMobileNoNotLike(String value) {
            addCriterion("MOBILE_NO not like", value, "mobileNo");
            return (Criteria) this;
        }

        public Criteria andMobileNoIn(List<String> values) {
            addCriterion("MOBILE_NO in", values, "mobileNo");
            return (Criteria) this;
        }

        public Criteria andMobileNoNotIn(List<String> values) {
            addCriterion("MOBILE_NO not in", values, "mobileNo");
            return (Criteria) this;
        }

        public Criteria andMobileNoBetween(String value1, String value2) {
            addCriterion("MOBILE_NO between", value1, value2, "mobileNo");
            return (Criteria) this;
        }

        public Criteria andMobileNoNotBetween(String value1, String value2) {
            addCriterion("MOBILE_NO not between", value1, value2, "mobileNo");
            return (Criteria) this;
        }

        public Criteria andCreateDateIsNull() {
            addCriterion("CREATE_DATE is null");
            return (Criteria) this;
        }

        public Criteria andCreateDateIsNotNull() {
            addCriterion("CREATE_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andCreateDateEqualTo(Date value) {
            addCriterionForJDBCDate("CREATE_DATE =", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("CREATE_DATE <>", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateGreaterThan(Date value) {
            addCriterionForJDBCDate("CREATE_DATE >", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("CREATE_DATE >=", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateLessThan(Date value) {
            addCriterionForJDBCDate("CREATE_DATE <", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("CREATE_DATE <=", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateIn(List<Date> values) {
            addCriterionForJDBCDate("CREATE_DATE in", values, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("CREATE_DATE not in", values, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("CREATE_DATE between", value1, value2, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("CREATE_DATE not between", value1, value2, "createDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateIsNull() {
            addCriterion("DELIVER_DATE is null");
            return (Criteria) this;
        }

        public Criteria andDeliverDateIsNotNull() {
            addCriterion("DELIVER_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andDeliverDateEqualTo(Date value) {
            addCriterionForJDBCDate("DELIVER_DATE =", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("DELIVER_DATE <>", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateGreaterThan(Date value) {
            addCriterionForJDBCDate("DELIVER_DATE >", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("DELIVER_DATE >=", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateLessThan(Date value) {
            addCriterionForJDBCDate("DELIVER_DATE <", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("DELIVER_DATE <=", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateIn(List<Date> values) {
            addCriterionForJDBCDate("DELIVER_DATE in", values, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("DELIVER_DATE not in", values, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("DELIVER_DATE between", value1, value2, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("DELIVER_DATE not between", value1, value2, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andCalArriveDateIsNull() {
            addCriterion("CAL_ARRIVE_DATE is null");
            return (Criteria) this;
        }

        public Criteria andCalArriveDateIsNotNull() {
            addCriterion("CAL_ARRIVE_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andCalArriveDateEqualTo(Date value) {
            addCriterionForJDBCDate("CAL_ARRIVE_DATE =", value, "calArriveDate");
            return (Criteria) this;
        }

        public Criteria andCalArriveDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("CAL_ARRIVE_DATE <>", value, "calArriveDate");
            return (Criteria) this;
        }

        public Criteria andCalArriveDateGreaterThan(Date value) {
            addCriterionForJDBCDate("CAL_ARRIVE_DATE >", value, "calArriveDate");
            return (Criteria) this;
        }

        public Criteria andCalArriveDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("CAL_ARRIVE_DATE >=", value, "calArriveDate");
            return (Criteria) this;
        }

        public Criteria andCalArriveDateLessThan(Date value) {
            addCriterionForJDBCDate("CAL_ARRIVE_DATE <", value, "calArriveDate");
            return (Criteria) this;
        }

        public Criteria andCalArriveDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("CAL_ARRIVE_DATE <=", value, "calArriveDate");
            return (Criteria) this;
        }

        public Criteria andCalArriveDateIn(List<Date> values) {
            addCriterionForJDBCDate("CAL_ARRIVE_DATE in", values, "calArriveDate");
            return (Criteria) this;
        }

        public Criteria andCalArriveDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("CAL_ARRIVE_DATE not in", values, "calArriveDate");
            return (Criteria) this;
        }

        public Criteria andCalArriveDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("CAL_ARRIVE_DATE between", value1, value2, "calArriveDate");
            return (Criteria) this;
        }

        public Criteria andCalArriveDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("CAL_ARRIVE_DATE not between", value1, value2, "calArriveDate");
            return (Criteria) this;
        }

        public Criteria andTonnageIsNull() {
            addCriterion("TONNAGE is null");
            return (Criteria) this;
        }

        public Criteria andTonnageIsNotNull() {
            addCriterion("TONNAGE is not null");
            return (Criteria) this;
        }

        public Criteria andTonnageEqualTo(Double value) {
            addCriterion("TONNAGE =", value, "tonnage");
            return (Criteria) this;
        }

        public Criteria andTonnageNotEqualTo(Double value) {
            addCriterion("TONNAGE <>", value, "tonnage");
            return (Criteria) this;
        }

        public Criteria andTonnageGreaterThan(Double value) {
            addCriterion("TONNAGE >", value, "tonnage");
            return (Criteria) this;
        }

        public Criteria andTonnageGreaterThanOrEqualTo(Double value) {
            addCriterion("TONNAGE >=", value, "tonnage");
            return (Criteria) this;
        }

        public Criteria andTonnageLessThan(Double value) {
            addCriterion("TONNAGE <", value, "tonnage");
            return (Criteria) this;
        }

        public Criteria andTonnageLessThanOrEqualTo(Double value) {
            addCriterion("TONNAGE <=", value, "tonnage");
            return (Criteria) this;
        }

        public Criteria andTonnageIn(List<Double> values) {
            addCriterion("TONNAGE in", values, "tonnage");
            return (Criteria) this;
        }

        public Criteria andTonnageNotIn(List<Double> values) {
            addCriterion("TONNAGE not in", values, "tonnage");
            return (Criteria) this;
        }

        public Criteria andTonnageBetween(Double value1, Double value2) {
            addCriterion("TONNAGE between", value1, value2, "tonnage");
            return (Criteria) this;
        }

        public Criteria andTonnageNotBetween(Double value1, Double value2) {
            addCriterion("TONNAGE not between", value1, value2, "tonnage");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeIsNull() {
            addCriterion("CONFIRM_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeIsNotNull() {
            addCriterion("CONFIRM_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeEqualTo(String value) {
            addCriterion("CONFIRM_TYPE =", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeNotEqualTo(String value) {
            addCriterion("CONFIRM_TYPE <>", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeGreaterThan(String value) {
            addCriterion("CONFIRM_TYPE >", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeGreaterThanOrEqualTo(String value) {
            addCriterion("CONFIRM_TYPE >=", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeLessThan(String value) {
            addCriterion("CONFIRM_TYPE <", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeLessThanOrEqualTo(String value) {
            addCriterion("CONFIRM_TYPE <=", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeLike(String value) {
            addCriterion("CONFIRM_TYPE like", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeNotLike(String value) {
            addCriterion("CONFIRM_TYPE not like", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeIn(List<String> values) {
            addCriterion("CONFIRM_TYPE in", values, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeNotIn(List<String> values) {
            addCriterion("CONFIRM_TYPE not in", values, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeBetween(String value1, String value2) {
            addCriterion("CONFIRM_TYPE between", value1, value2, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeNotBetween(String value1, String value2) {
            addCriterion("CONFIRM_TYPE not between", value1, value2, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmDateIsNull() {
            addCriterion("CONFIRM_DATE is null");
            return (Criteria) this;
        }

        public Criteria andConfirmDateIsNotNull() {
            addCriterion("CONFIRM_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andConfirmDateEqualTo(Date value) {
            addCriterionForJDBCDate("CONFIRM_DATE =", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("CONFIRM_DATE <>", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateGreaterThan(Date value) {
            addCriterionForJDBCDate("CONFIRM_DATE >", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("CONFIRM_DATE >=", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateLessThan(Date value) {
            addCriterionForJDBCDate("CONFIRM_DATE <", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("CONFIRM_DATE <=", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateIn(List<Date> values) {
            addCriterionForJDBCDate("CONFIRM_DATE in", values, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("CONFIRM_DATE not in", values, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("CONFIRM_DATE between", value1, value2, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("CONFIRM_DATE not between", value1, value2, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataIsNull() {
            addCriterion("INV_PHOTO_DATA is null");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataIsNotNull() {
            addCriterion("INV_PHOTO_DATA is not null");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataEqualTo(String value) {
            addCriterion("INV_PHOTO_DATA =", value, "invPhotoData");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataNotEqualTo(String value) {
            addCriterion("INV_PHOTO_DATA <>", value, "invPhotoData");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataGreaterThan(String value) {
            addCriterion("INV_PHOTO_DATA >", value, "invPhotoData");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataGreaterThanOrEqualTo(String value) {
            addCriterion("INV_PHOTO_DATA >=", value, "invPhotoData");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataLessThan(String value) {
            addCriterion("INV_PHOTO_DATA <", value, "invPhotoData");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataLessThanOrEqualTo(String value) {
            addCriterion("INV_PHOTO_DATA <=", value, "invPhotoData");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataLike(String value) {
            addCriterion("INV_PHOTO_DATA like", value, "invPhotoData");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataNotLike(String value) {
            addCriterion("INV_PHOTO_DATA not like", value, "invPhotoData");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataIn(List<String> values) {
            addCriterion("INV_PHOTO_DATA in", values, "invPhotoData");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataNotIn(List<String> values) {
            addCriterion("INV_PHOTO_DATA not in", values, "invPhotoData");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataBetween(String value1, String value2) {
            addCriterion("INV_PHOTO_DATA between", value1, value2, "invPhotoData");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataNotBetween(String value1, String value2) {
            addCriterion("INV_PHOTO_DATA not between", value1, value2, "invPhotoData");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateIsNull() {
            addCriterion("INV_PHOTO_DATA_DATE is null");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateIsNotNull() {
            addCriterion("INV_PHOTO_DATA_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateEqualTo(String value) {
            addCriterion("INV_PHOTO_DATA_DATE =", value, "invPhotoDataDate");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateNotEqualTo(String value) {
            addCriterion("INV_PHOTO_DATA_DATE <>", value, "invPhotoDataDate");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateGreaterThan(String value) {
            addCriterion("INV_PHOTO_DATA_DATE >", value, "invPhotoDataDate");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateGreaterThanOrEqualTo(String value) {
            addCriterion("INV_PHOTO_DATA_DATE >=", value, "invPhotoDataDate");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateLessThan(String value) {
            addCriterion("INV_PHOTO_DATA_DATE <", value, "invPhotoDataDate");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateLessThanOrEqualTo(String value) {
            addCriterion("INV_PHOTO_DATA_DATE <=", value, "invPhotoDataDate");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateLike(String value) {
            addCriterion("INV_PHOTO_DATA_DATE like", value, "invPhotoDataDate");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateNotLike(String value) {
            addCriterion("INV_PHOTO_DATA_DATE not like", value, "invPhotoDataDate");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateIn(List<String> values) {
            addCriterion("INV_PHOTO_DATA_DATE in", values, "invPhotoDataDate");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateNotIn(List<String> values) {
            addCriterion("INV_PHOTO_DATA_DATE not in", values, "invPhotoDataDate");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateBetween(String value1, String value2) {
            addCriterion("INV_PHOTO_DATA_DATE between", value1, value2, "invPhotoDataDate");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateNotBetween(String value1, String value2) {
            addCriterion("INV_PHOTO_DATA_DATE not between", value1, value2, "invPhotoDataDate");
            return (Criteria) this;
        }

        public Criteria andRemark1IsNull() {
            addCriterion("REMARK1 is null");
            return (Criteria) this;
        }

        public Criteria andRemark1IsNotNull() {
            addCriterion("REMARK1 is not null");
            return (Criteria) this;
        }

        public Criteria andRemark1EqualTo(String value) {
            addCriterion("REMARK1 =", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1NotEqualTo(String value) {
            addCriterion("REMARK1 <>", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1GreaterThan(String value) {
            addCriterion("REMARK1 >", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1GreaterThanOrEqualTo(String value) {
            addCriterion("REMARK1 >=", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1LessThan(String value) {
            addCriterion("REMARK1 <", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1LessThanOrEqualTo(String value) {
            addCriterion("REMARK1 <=", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1Like(String value) {
            addCriterion("REMARK1 like", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1NotLike(String value) {
            addCriterion("REMARK1 not like", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1In(List<String> values) {
            addCriterion("REMARK1 in", values, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1NotIn(List<String> values) {
            addCriterion("REMARK1 not in", values, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1Between(String value1, String value2) {
            addCriterion("REMARK1 between", value1, value2, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1NotBetween(String value1, String value2) {
            addCriterion("REMARK1 not between", value1, value2, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark2IsNull() {
            addCriterion("REMARK2 is null");
            return (Criteria) this;
        }

        public Criteria andRemark2IsNotNull() {
            addCriterion("REMARK2 is not null");
            return (Criteria) this;
        }

        public Criteria andRemark2EqualTo(String value) {
            addCriterion("REMARK2 =", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2NotEqualTo(String value) {
            addCriterion("REMARK2 <>", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2GreaterThan(String value) {
            addCriterion("REMARK2 >", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2GreaterThanOrEqualTo(String value) {
            addCriterion("REMARK2 >=", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2LessThan(String value) {
            addCriterion("REMARK2 <", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2LessThanOrEqualTo(String value) {
            addCriterion("REMARK2 <=", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2Like(String value) {
            addCriterion("REMARK2 like", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2NotLike(String value) {
            addCriterion("REMARK2 not like", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2In(List<String> values) {
            addCriterion("REMARK2 in", values, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2NotIn(List<String> values) {
            addCriterion("REMARK2 not in", values, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2Between(String value1, String value2) {
            addCriterion("REMARK2 between", value1, value2, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2NotBetween(String value1, String value2) {
            addCriterion("REMARK2 not between", value1, value2, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark3IsNull() {
            addCriterion("REMARK3 is null");
            return (Criteria) this;
        }

        public Criteria andRemark3IsNotNull() {
            addCriterion("REMARK3 is not null");
            return (Criteria) this;
        }

        public Criteria andRemark3EqualTo(String value) {
            addCriterion("REMARK3 =", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3NotEqualTo(String value) {
            addCriterion("REMARK3 <>", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3GreaterThan(String value) {
            addCriterion("REMARK3 >", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3GreaterThanOrEqualTo(String value) {
            addCriterion("REMARK3 >=", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3LessThan(String value) {
            addCriterion("REMARK3 <", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3LessThanOrEqualTo(String value) {
            addCriterion("REMARK3 <=", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3Like(String value) {
            addCriterion("REMARK3 like", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3NotLike(String value) {
            addCriterion("REMARK3 not like", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3In(List<String> values) {
            addCriterion("REMARK3 in", values, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3NotIn(List<String> values) {
            addCriterion("REMARK3 not in", values, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3Between(String value1, String value2) {
            addCriterion("REMARK3 between", value1, value2, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3NotBetween(String value1, String value2) {
            addCriterion("REMARK3 not between", value1, value2, "remark3");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkIsNull() {
            addCriterion("TONNAGE_REMARK is null");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkIsNotNull() {
            addCriterion("TONNAGE_REMARK is not null");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkEqualTo(String value) {
            addCriterion("TONNAGE_REMARK =", value, "tonnageRemark");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkNotEqualTo(String value) {
            addCriterion("TONNAGE_REMARK <>", value, "tonnageRemark");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkGreaterThan(String value) {
            addCriterion("TONNAGE_REMARK >", value, "tonnageRemark");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkGreaterThanOrEqualTo(String value) {
            addCriterion("TONNAGE_REMARK >=", value, "tonnageRemark");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkLessThan(String value) {
            addCriterion("TONNAGE_REMARK <", value, "tonnageRemark");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkLessThanOrEqualTo(String value) {
            addCriterion("TONNAGE_REMARK <=", value, "tonnageRemark");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkLike(String value) {
            addCriterion("TONNAGE_REMARK like", value, "tonnageRemark");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkNotLike(String value) {
            addCriterion("TONNAGE_REMARK not like", value, "tonnageRemark");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkIn(List<String> values) {
            addCriterion("TONNAGE_REMARK in", values, "tonnageRemark");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkNotIn(List<String> values) {
            addCriterion("TONNAGE_REMARK not in", values, "tonnageRemark");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkBetween(String value1, String value2) {
            addCriterion("TONNAGE_REMARK between", value1, value2, "tonnageRemark");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkNotBetween(String value1, String value2) {
            addCriterion("TONNAGE_REMARK not between", value1, value2, "tonnageRemark");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidLikeInsensitive(String value) {
            addCriterion("upper(TMS_INV_SID) like", value.toUpperCase(), "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidLikeInsensitive(String value) {
            addCriterion("upper(DLV_CORP_SID) like", value.toUpperCase(), "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameLikeInsensitive(String value) {
            addCriterion("upper(DIV_CORP_NAME) like", value.toUpperCase(), "divCorpName");
            return (Criteria) this;
        }

        public Criteria andVehicleMarkLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_MARK) like", value.toUpperCase(), "vehicleMark");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_TYPE) like", value.toUpperCase(), "vehicleType");
            return (Criteria) this;
        }

        public Criteria andDriverNameLikeInsensitive(String value) {
            addCriterion("upper(DRIVER_NAME) like", value.toUpperCase(), "driverName");
            return (Criteria) this;
        }

        public Criteria andMobileNoLikeInsensitive(String value) {
            addCriterion("upper(MOBILE_NO) like", value.toUpperCase(), "mobileNo");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeLikeInsensitive(String value) {
            addCriterion("upper(CONFIRM_TYPE) like", value.toUpperCase(), "confirmType");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataLikeInsensitive(String value) {
            addCriterion("upper(INV_PHOTO_DATA) like", value.toUpperCase(), "invPhotoData");
            return (Criteria) this;
        }

        public Criteria andInvPhotoDataDateLikeInsensitive(String value) {
            addCriterion("upper(INV_PHOTO_DATA_DATE) like", value.toUpperCase(), "invPhotoDataDate");
            return (Criteria) this;
        }

        public Criteria andRemark1LikeInsensitive(String value) {
            addCriterion("upper(REMARK1) like", value.toUpperCase(), "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark2LikeInsensitive(String value) {
            addCriterion("upper(REMARK2) like", value.toUpperCase(), "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark3LikeInsensitive(String value) {
            addCriterion("upper(REMARK3) like", value.toUpperCase(), "remark3");
            return (Criteria) this;
        }

        public Criteria andTonnageRemarkLikeInsensitive(String value) {
            addCriterion("upper(TONNAGE_REMARK) like", value.toUpperCase(), "tonnageRemark");
            return (Criteria) this;
        }
    }

    public static class Criteria extends GeneratedCriteria {

        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}