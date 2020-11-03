package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.util.ArrayList;
import java.util.List;

public class MileageExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public MileageExample() {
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

        public Criteria andIdIsNull() {
            addCriterion("ID is null");
            return (Criteria) this;
        }

        public Criteria andIdIsNotNull() {
            addCriterion("ID is not null");
            return (Criteria) this;
        }

        public Criteria andIdEqualTo(Long value) {
            addCriterion("ID =", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotEqualTo(Long value) {
            addCriterion("ID <>", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThan(Long value) {
            addCriterion("ID >", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThanOrEqualTo(Long value) {
            addCriterion("ID >=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThan(Long value) {
            addCriterion("ID <", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThanOrEqualTo(Long value) {
            addCriterion("ID <=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdIn(List<Long> values) {
            addCriterion("ID in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotIn(List<Long> values) {
            addCriterion("ID not in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdBetween(Long value1, Long value2) {
            addCriterion("ID between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotBetween(Long value1, Long value2) {
            addCriterion("ID not between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andStartAddrIsNull() {
            addCriterion("START_ADDR is null");
            return (Criteria) this;
        }

        public Criteria andStartAddrIsNotNull() {
            addCriterion("START_ADDR is not null");
            return (Criteria) this;
        }

        public Criteria andStartAddrEqualTo(String value) {
            addCriterion("START_ADDR =", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrNotEqualTo(String value) {
            addCriterion("START_ADDR <>", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrGreaterThan(String value) {
            addCriterion("START_ADDR >", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrGreaterThanOrEqualTo(String value) {
            addCriterion("START_ADDR >=", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrLessThan(String value) {
            addCriterion("START_ADDR <", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrLessThanOrEqualTo(String value) {
            addCriterion("START_ADDR <=", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrLike(String value) {
            addCriterion("START_ADDR like", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrNotLike(String value) {
            addCriterion("START_ADDR not like", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrIn(List<String> values) {
            addCriterion("START_ADDR in", values, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrNotIn(List<String> values) {
            addCriterion("START_ADDR not in", values, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrBetween(String value1, String value2) {
            addCriterion("START_ADDR between", value1, value2, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrNotBetween(String value1, String value2) {
            addCriterion("START_ADDR not between", value1, value2, "startAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrIsNull() {
            addCriterion("END_ADDR is null");
            return (Criteria) this;
        }

        public Criteria andEndAddrIsNotNull() {
            addCriterion("END_ADDR is not null");
            return (Criteria) this;
        }

        public Criteria andEndAddrEqualTo(String value) {
            addCriterion("END_ADDR =", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrNotEqualTo(String value) {
            addCriterion("END_ADDR <>", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrGreaterThan(String value) {
            addCriterion("END_ADDR >", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrGreaterThanOrEqualTo(String value) {
            addCriterion("END_ADDR >=", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrLessThan(String value) {
            addCriterion("END_ADDR <", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrLessThanOrEqualTo(String value) {
            addCriterion("END_ADDR <=", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrLike(String value) {
            addCriterion("END_ADDR like", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrNotLike(String value) {
            addCriterion("END_ADDR not like", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrIn(List<String> values) {
            addCriterion("END_ADDR in", values, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrNotIn(List<String> values) {
            addCriterion("END_ADDR not in", values, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrBetween(String value1, String value2) {
            addCriterion("END_ADDR between", value1, value2, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrNotBetween(String value1, String value2) {
            addCriterion("END_ADDR not between", value1, value2, "endAddr");
            return (Criteria) this;
        }

        public Criteria andProvinceIsNull() {
            addCriterion("PROVINCE is null");
            return (Criteria) this;
        }

        public Criteria andProvinceIsNotNull() {
            addCriterion("PROVINCE is not null");
            return (Criteria) this;
        }

        public Criteria andProvinceEqualTo(String value) {
            addCriterion("PROVINCE =", value, "province");
            return (Criteria) this;
        }

        public Criteria andProvinceNotEqualTo(String value) {
            addCriterion("PROVINCE <>", value, "province");
            return (Criteria) this;
        }

        public Criteria andProvinceGreaterThan(String value) {
            addCriterion("PROVINCE >", value, "province");
            return (Criteria) this;
        }

        public Criteria andProvinceGreaterThanOrEqualTo(String value) {
            addCriterion("PROVINCE >=", value, "province");
            return (Criteria) this;
        }

        public Criteria andProvinceLessThan(String value) {
            addCriterion("PROVINCE <", value, "province");
            return (Criteria) this;
        }

        public Criteria andProvinceLessThanOrEqualTo(String value) {
            addCriterion("PROVINCE <=", value, "province");
            return (Criteria) this;
        }

        public Criteria andProvinceLike(String value) {
            addCriterion("PROVINCE like", value, "province");
            return (Criteria) this;
        }

        public Criteria andProvinceNotLike(String value) {
            addCriterion("PROVINCE not like", value, "province");
            return (Criteria) this;
        }

        public Criteria andProvinceIn(List<String> values) {
            addCriterion("PROVINCE in", values, "province");
            return (Criteria) this;
        }

        public Criteria andProvinceNotIn(List<String> values) {
            addCriterion("PROVINCE not in", values, "province");
            return (Criteria) this;
        }

        public Criteria andProvinceBetween(String value1, String value2) {
            addCriterion("PROVINCE between", value1, value2, "province");
            return (Criteria) this;
        }

        public Criteria andProvinceNotBetween(String value1, String value2) {
            addCriterion("PROVINCE not between", value1, value2, "province");
            return (Criteria) this;
        }

        public Criteria andCityIsNull() {
            addCriterion("CITY is null");
            return (Criteria) this;
        }

        public Criteria andCityIsNotNull() {
            addCriterion("CITY is not null");
            return (Criteria) this;
        }

        public Criteria andCityEqualTo(String value) {
            addCriterion("CITY =", value, "city");
            return (Criteria) this;
        }

        public Criteria andCityNotEqualTo(String value) {
            addCriterion("CITY <>", value, "city");
            return (Criteria) this;
        }

        public Criteria andCityGreaterThan(String value) {
            addCriterion("CITY >", value, "city");
            return (Criteria) this;
        }

        public Criteria andCityGreaterThanOrEqualTo(String value) {
            addCriterion("CITY >=", value, "city");
            return (Criteria) this;
        }

        public Criteria andCityLessThan(String value) {
            addCriterion("CITY <", value, "city");
            return (Criteria) this;
        }

        public Criteria andCityLessThanOrEqualTo(String value) {
            addCriterion("CITY <=", value, "city");
            return (Criteria) this;
        }

        public Criteria andCityLike(String value) {
            addCriterion("CITY like", value, "city");
            return (Criteria) this;
        }

        public Criteria andCityNotLike(String value) {
            addCriterion("CITY not like", value, "city");
            return (Criteria) this;
        }

        public Criteria andCityIn(List<String> values) {
            addCriterion("CITY in", values, "city");
            return (Criteria) this;
        }

        public Criteria andCityNotIn(List<String> values) {
            addCriterion("CITY not in", values, "city");
            return (Criteria) this;
        }

        public Criteria andCityBetween(String value1, String value2) {
            addCriterion("CITY between", value1, value2, "city");
            return (Criteria) this;
        }

        public Criteria andCityNotBetween(String value1, String value2) {
            addCriterion("CITY not between", value1, value2, "city");
            return (Criteria) this;
        }

        public Criteria andInOrOutIsNull() {
            addCriterion("IN_OR_OUT is null");
            return (Criteria) this;
        }

        public Criteria andInOrOutIsNotNull() {
            addCriterion("IN_OR_OUT is not null");
            return (Criteria) this;
        }

        public Criteria andInOrOutEqualTo(String value) {
            addCriterion("IN_OR_OUT =", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutNotEqualTo(String value) {
            addCriterion("IN_OR_OUT <>", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutGreaterThan(String value) {
            addCriterion("IN_OR_OUT >", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutGreaterThanOrEqualTo(String value) {
            addCriterion("IN_OR_OUT >=", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutLessThan(String value) {
            addCriterion("IN_OR_OUT <", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutLessThanOrEqualTo(String value) {
            addCriterion("IN_OR_OUT <=", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutLike(String value) {
            addCriterion("IN_OR_OUT like", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutNotLike(String value) {
            addCriterion("IN_OR_OUT not like", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutIn(List<String> values) {
            addCriterion("IN_OR_OUT in", values, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutNotIn(List<String> values) {
            addCriterion("IN_OR_OUT not in", values, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutBetween(String value1, String value2) {
            addCriterion("IN_OR_OUT between", value1, value2, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutNotBetween(String value1, String value2) {
            addCriterion("IN_OR_OUT not between", value1, value2, "inOrOut");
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

        public Criteria andIsPinIsNull() {
            addCriterion("IS_PIN is null");
            return (Criteria) this;
        }

        public Criteria andIsPinIsNotNull() {
            addCriterion("IS_PIN is not null");
            return (Criteria) this;
        }

        public Criteria andIsPinEqualTo(String value) {
            addCriterion("IS_PIN =", value, "isPin");
            return (Criteria) this;
        }

        public Criteria andIsPinNotEqualTo(String value) {
            addCriterion("IS_PIN <>", value, "isPin");
            return (Criteria) this;
        }

        public Criteria andIsPinGreaterThan(String value) {
            addCriterion("IS_PIN >", value, "isPin");
            return (Criteria) this;
        }

        public Criteria andIsPinGreaterThanOrEqualTo(String value) {
            addCriterion("IS_PIN >=", value, "isPin");
            return (Criteria) this;
        }

        public Criteria andIsPinLessThan(String value) {
            addCriterion("IS_PIN <", value, "isPin");
            return (Criteria) this;
        }

        public Criteria andIsPinLessThanOrEqualTo(String value) {
            addCriterion("IS_PIN <=", value, "isPin");
            return (Criteria) this;
        }

        public Criteria andIsPinLike(String value) {
            addCriterion("IS_PIN like", value, "isPin");
            return (Criteria) this;
        }

        public Criteria andIsPinNotLike(String value) {
            addCriterion("IS_PIN not like", value, "isPin");
            return (Criteria) this;
        }

        public Criteria andIsPinIn(List<String> values) {
            addCriterion("IS_PIN in", values, "isPin");
            return (Criteria) this;
        }

        public Criteria andIsPinNotIn(List<String> values) {
            addCriterion("IS_PIN not in", values, "isPin");
            return (Criteria) this;
        }

        public Criteria andIsPinBetween(String value1, String value2) {
            addCriterion("IS_PIN between", value1, value2, "isPin");
            return (Criteria) this;
        }

        public Criteria andIsPinNotBetween(String value1, String value2) {
            addCriterion("IS_PIN not between", value1, value2, "isPin");
            return (Criteria) this;
        }

        public Criteria andBaseTonIsNull() {
            addCriterion("BASE_TON is null");
            return (Criteria) this;
        }

        public Criteria andBaseTonIsNotNull() {
            addCriterion("BASE_TON is not null");
            return (Criteria) this;
        }

        public Criteria andBaseTonEqualTo(String value) {
            addCriterion("BASE_TON =", value, "baseTon");
            return (Criteria) this;
        }

        public Criteria andBaseTonNotEqualTo(String value) {
            addCriterion("BASE_TON <>", value, "baseTon");
            return (Criteria) this;
        }

        public Criteria andBaseTonGreaterThan(String value) {
            addCriterion("BASE_TON >", value, "baseTon");
            return (Criteria) this;
        }

        public Criteria andBaseTonGreaterThanOrEqualTo(String value) {
            addCriterion("BASE_TON >=", value, "baseTon");
            return (Criteria) this;
        }

        public Criteria andBaseTonLessThan(String value) {
            addCriterion("BASE_TON <", value, "baseTon");
            return (Criteria) this;
        }

        public Criteria andBaseTonLessThanOrEqualTo(String value) {
            addCriterion("BASE_TON <=", value, "baseTon");
            return (Criteria) this;
        }

        public Criteria andBaseTonLike(String value) {
            addCriterion("BASE_TON like", value, "baseTon");
            return (Criteria) this;
        }

        public Criteria andBaseTonNotLike(String value) {
            addCriterion("BASE_TON not like", value, "baseTon");
            return (Criteria) this;
        }

        public Criteria andBaseTonIn(List<String> values) {
            addCriterion("BASE_TON in", values, "baseTon");
            return (Criteria) this;
        }

        public Criteria andBaseTonNotIn(List<String> values) {
            addCriterion("BASE_TON not in", values, "baseTon");
            return (Criteria) this;
        }

        public Criteria andBaseTonBetween(String value1, String value2) {
            addCriterion("BASE_TON between", value1, value2, "baseTon");
            return (Criteria) this;
        }

        public Criteria andBaseTonNotBetween(String value1, String value2) {
            addCriterion("BASE_TON not between", value1, value2, "baseTon");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayIsNull() {
            addCriterion("SCATTER_OR_TRAY is null");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayIsNotNull() {
            addCriterion("SCATTER_OR_TRAY is not null");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayEqualTo(String value) {
            addCriterion("SCATTER_OR_TRAY =", value, "scatterOrTray");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayNotEqualTo(String value) {
            addCriterion("SCATTER_OR_TRAY <>", value, "scatterOrTray");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayGreaterThan(String value) {
            addCriterion("SCATTER_OR_TRAY >", value, "scatterOrTray");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayGreaterThanOrEqualTo(String value) {
            addCriterion("SCATTER_OR_TRAY >=", value, "scatterOrTray");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayLessThan(String value) {
            addCriterion("SCATTER_OR_TRAY <", value, "scatterOrTray");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayLessThanOrEqualTo(String value) {
            addCriterion("SCATTER_OR_TRAY <=", value, "scatterOrTray");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayLike(String value) {
            addCriterion("SCATTER_OR_TRAY like", value, "scatterOrTray");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayNotLike(String value) {
            addCriterion("SCATTER_OR_TRAY not like", value, "scatterOrTray");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayIn(List<String> values) {
            addCriterion("SCATTER_OR_TRAY in", values, "scatterOrTray");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayNotIn(List<String> values) {
            addCriterion("SCATTER_OR_TRAY not in", values, "scatterOrTray");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayBetween(String value1, String value2) {
            addCriterion("SCATTER_OR_TRAY between", value1, value2, "scatterOrTray");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayNotBetween(String value1, String value2) {
            addCriterion("SCATTER_OR_TRAY not between", value1, value2, "scatterOrTray");
            return (Criteria) this;
        }

        public Criteria andScaleIsNull() {
            addCriterion("SCALE is null");
            return (Criteria) this;
        }

        public Criteria andScaleIsNotNull() {
            addCriterion("SCALE is not null");
            return (Criteria) this;
        }

        public Criteria andScaleEqualTo(String value) {
            addCriterion("SCALE =", value, "scale");
            return (Criteria) this;
        }

        public Criteria andScaleNotEqualTo(String value) {
            addCriterion("SCALE <>", value, "scale");
            return (Criteria) this;
        }

        public Criteria andScaleGreaterThan(String value) {
            addCriterion("SCALE >", value, "scale");
            return (Criteria) this;
        }

        public Criteria andScaleGreaterThanOrEqualTo(String value) {
            addCriterion("SCALE >=", value, "scale");
            return (Criteria) this;
        }

        public Criteria andScaleLessThan(String value) {
            addCriterion("SCALE <", value, "scale");
            return (Criteria) this;
        }

        public Criteria andScaleLessThanOrEqualTo(String value) {
            addCriterion("SCALE <=", value, "scale");
            return (Criteria) this;
        }

        public Criteria andScaleLike(String value) {
            addCriterion("SCALE like", value, "scale");
            return (Criteria) this;
        }

        public Criteria andScaleNotLike(String value) {
            addCriterion("SCALE not like", value, "scale");
            return (Criteria) this;
        }

        public Criteria andScaleIn(List<String> values) {
            addCriterion("SCALE in", values, "scale");
            return (Criteria) this;
        }

        public Criteria andScaleNotIn(List<String> values) {
            addCriterion("SCALE not in", values, "scale");
            return (Criteria) this;
        }

        public Criteria andScaleBetween(String value1, String value2) {
            addCriterion("SCALE between", value1, value2, "scale");
            return (Criteria) this;
        }

        public Criteria andScaleNotBetween(String value1, String value2) {
            addCriterion("SCALE not between", value1, value2, "scale");
            return (Criteria) this;
        }

        public Criteria andDelStatusIsNull() {
            addCriterion("DEL_STATUS is null");
            return (Criteria) this;
        }

        public Criteria andDelStatusIsNotNull() {
            addCriterion("DEL_STATUS is not null");
            return (Criteria) this;
        }

        public Criteria andDelStatusEqualTo(Short value) {
            addCriterion("DEL_STATUS =", value, "delStatus");
            return (Criteria) this;
        }

        public Criteria andDelStatusNotEqualTo(Short value) {
            addCriterion("DEL_STATUS <>", value, "delStatus");
            return (Criteria) this;
        }

        public Criteria andDelStatusGreaterThan(Short value) {
            addCriterion("DEL_STATUS >", value, "delStatus");
            return (Criteria) this;
        }

        public Criteria andDelStatusGreaterThanOrEqualTo(Short value) {
            addCriterion("DEL_STATUS >=", value, "delStatus");
            return (Criteria) this;
        }

        public Criteria andDelStatusLessThan(Short value) {
            addCriterion("DEL_STATUS <", value, "delStatus");
            return (Criteria) this;
        }

        public Criteria andDelStatusLessThanOrEqualTo(Short value) {
            addCriterion("DEL_STATUS <=", value, "delStatus");
            return (Criteria) this;
        }

        public Criteria andDelStatusIn(List<Short> values) {
            addCriterion("DEL_STATUS in", values, "delStatus");
            return (Criteria) this;
        }

        public Criteria andDelStatusNotIn(List<Short> values) {
            addCriterion("DEL_STATUS not in", values, "delStatus");
            return (Criteria) this;
        }

        public Criteria andDelStatusBetween(Short value1, Short value2) {
            addCriterion("DEL_STATUS between", value1, value2, "delStatus");
            return (Criteria) this;
        }

        public Criteria andDelStatusNotBetween(Short value1, Short value2) {
            addCriterion("DEL_STATUS not between", value1, value2, "delStatus");
            return (Criteria) this;
        }

        public Criteria andStartAddrLikeInsensitive(String value) {
            addCriterion("upper(START_ADDR) like", value.toUpperCase(), "startAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrLikeInsensitive(String value) {
            addCriterion("upper(END_ADDR) like", value.toUpperCase(), "endAddr");
            return (Criteria) this;
        }

        public Criteria andProvinceLikeInsensitive(String value) {
            addCriterion("upper(PROVINCE) like", value.toUpperCase(), "province");
            return (Criteria) this;
        }

        public Criteria andCityLikeInsensitive(String value) {
            addCriterion("upper(CITY) like", value.toUpperCase(), "city");
            return (Criteria) this;
        }

        public Criteria andInOrOutLikeInsensitive(String value) {
            addCriterion("upper(IN_OR_OUT) like", value.toUpperCase(), "inOrOut");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_TYPE) like", value.toUpperCase(), "vehicleType");
            return (Criteria) this;
        }

        public Criteria andIsPinLikeInsensitive(String value) {
            addCriterion("upper(IS_PIN) like", value.toUpperCase(), "isPin");
            return (Criteria) this;
        }

        public Criteria andBaseTonLikeInsensitive(String value) {
            addCriterion("upper(BASE_TON) like", value.toUpperCase(), "baseTon");
            return (Criteria) this;
        }

        public Criteria andScatterOrTrayLikeInsensitive(String value) {
            addCriterion("upper(SCATTER_OR_TRAY) like", value.toUpperCase(), "scatterOrTray");
            return (Criteria) this;
        }

        public Criteria andScaleLikeInsensitive(String value) {
            addCriterion("upper(SCALE) like", value.toUpperCase(), "scale");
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