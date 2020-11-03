package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class FrozenVehicleExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public FrozenVehicleExample() {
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

        public Criteria andIdIsNull() {
            addCriterion("ID is null");
            return (Criteria) this;
        }

        public Criteria andIdIsNotNull() {
            addCriterion("ID is not null");
            return (Criteria) this;
        }

        public Criteria andIdEqualTo(BigDecimal value) {
            addCriterion("ID =", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotEqualTo(BigDecimal value) {
            addCriterion("ID <>", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThan(BigDecimal value) {
            addCriterion("ID >", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("ID >=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThan(BigDecimal value) {
            addCriterion("ID <", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("ID <=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdIn(List<BigDecimal> values) {
            addCriterion("ID in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotIn(List<BigDecimal> values) {
            addCriterion("ID not in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("ID between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("ID not between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andBusinessIdIsNull() {
            addCriterion("BUSINESS_ID is null");
            return (Criteria) this;
        }

        public Criteria andBusinessIdIsNotNull() {
            addCriterion("BUSINESS_ID is not null");
            return (Criteria) this;
        }

        public Criteria andBusinessIdEqualTo(BigDecimal value) {
            addCriterion("BUSINESS_ID =", value, "businessId");
            return (Criteria) this;
        }

        public Criteria andBusinessIdNotEqualTo(BigDecimal value) {
            addCriterion("BUSINESS_ID <>", value, "businessId");
            return (Criteria) this;
        }

        public Criteria andBusinessIdGreaterThan(BigDecimal value) {
            addCriterion("BUSINESS_ID >", value, "businessId");
            return (Criteria) this;
        }

        public Criteria andBusinessIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("BUSINESS_ID >=", value, "businessId");
            return (Criteria) this;
        }

        public Criteria andBusinessIdLessThan(BigDecimal value) {
            addCriterion("BUSINESS_ID <", value, "businessId");
            return (Criteria) this;
        }

        public Criteria andBusinessIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("BUSINESS_ID <=", value, "businessId");
            return (Criteria) this;
        }

        public Criteria andBusinessIdIn(List<BigDecimal> values) {
            addCriterion("BUSINESS_ID in", values, "businessId");
            return (Criteria) this;
        }

        public Criteria andBusinessIdNotIn(List<BigDecimal> values) {
            addCriterion("BUSINESS_ID not in", values, "businessId");
            return (Criteria) this;
        }

        public Criteria andBusinessIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("BUSINESS_ID between", value1, value2, "businessId");
            return (Criteria) this;
        }

        public Criteria andBusinessIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("BUSINESS_ID not between", value1, value2, "businessId");
            return (Criteria) this;
        }

        public Criteria andVehicleNoIsNull() {
            addCriterion("VEHICLE_NO is null");
            return (Criteria) this;
        }

        public Criteria andVehicleNoIsNotNull() {
            addCriterion("VEHICLE_NO is not null");
            return (Criteria) this;
        }

        public Criteria andVehicleNoEqualTo(String value) {
            addCriterion("VEHICLE_NO =", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoNotEqualTo(String value) {
            addCriterion("VEHICLE_NO <>", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoGreaterThan(String value) {
            addCriterion("VEHICLE_NO >", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoGreaterThanOrEqualTo(String value) {
            addCriterion("VEHICLE_NO >=", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoLessThan(String value) {
            addCriterion("VEHICLE_NO <", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoLessThanOrEqualTo(String value) {
            addCriterion("VEHICLE_NO <=", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoLike(String value) {
            addCriterion("VEHICLE_NO like", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoNotLike(String value) {
            addCriterion("VEHICLE_NO not like", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoIn(List<String> values) {
            addCriterion("VEHICLE_NO in", values, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoNotIn(List<String> values) {
            addCriterion("VEHICLE_NO not in", values, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoBetween(String value1, String value2) {
            addCriterion("VEHICLE_NO between", value1, value2, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoNotBetween(String value1, String value2) {
            addCriterion("VEHICLE_NO not between", value1, value2, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusIsNull() {
            addCriterion("VEHICLE_STATUS is null");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusIsNotNull() {
            addCriterion("VEHICLE_STATUS is not null");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusEqualTo(String value) {
            addCriterion("VEHICLE_STATUS =", value, "vehicleStatus");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusNotEqualTo(String value) {
            addCriterion("VEHICLE_STATUS <>", value, "vehicleStatus");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusGreaterThan(String value) {
            addCriterion("VEHICLE_STATUS >", value, "vehicleStatus");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusGreaterThanOrEqualTo(String value) {
            addCriterion("VEHICLE_STATUS >=", value, "vehicleStatus");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusLessThan(String value) {
            addCriterion("VEHICLE_STATUS <", value, "vehicleStatus");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusLessThanOrEqualTo(String value) {
            addCriterion("VEHICLE_STATUS <=", value, "vehicleStatus");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusLike(String value) {
            addCriterion("VEHICLE_STATUS like", value, "vehicleStatus");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusNotLike(String value) {
            addCriterion("VEHICLE_STATUS not like", value, "vehicleStatus");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusIn(List<String> values) {
            addCriterion("VEHICLE_STATUS in", values, "vehicleStatus");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusNotIn(List<String> values) {
            addCriterion("VEHICLE_STATUS not in", values, "vehicleStatus");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusBetween(String value1, String value2) {
            addCriterion("VEHICLE_STATUS between", value1, value2, "vehicleStatus");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusNotBetween(String value1, String value2) {
            addCriterion("VEHICLE_STATUS not between", value1, value2, "vehicleStatus");
            return (Criteria) this;
        }

        public Criteria andRatedTonIsNull() {
            addCriterion("RATED_TON is null");
            return (Criteria) this;
        }

        public Criteria andRatedTonIsNotNull() {
            addCriterion("RATED_TON is not null");
            return (Criteria) this;
        }

        public Criteria andRatedTonEqualTo(String value) {
            addCriterion("RATED_TON =", value, "ratedTon");
            return (Criteria) this;
        }

        public Criteria andRatedTonNotEqualTo(String value) {
            addCriterion("RATED_TON <>", value, "ratedTon");
            return (Criteria) this;
        }

        public Criteria andRatedTonGreaterThan(String value) {
            addCriterion("RATED_TON >", value, "ratedTon");
            return (Criteria) this;
        }

        public Criteria andRatedTonGreaterThanOrEqualTo(String value) {
            addCriterion("RATED_TON >=", value, "ratedTon");
            return (Criteria) this;
        }

        public Criteria andRatedTonLessThan(String value) {
            addCriterion("RATED_TON <", value, "ratedTon");
            return (Criteria) this;
        }

        public Criteria andRatedTonLessThanOrEqualTo(String value) {
            addCriterion("RATED_TON <=", value, "ratedTon");
            return (Criteria) this;
        }

        public Criteria andRatedTonLike(String value) {
            addCriterion("RATED_TON like", value, "ratedTon");
            return (Criteria) this;
        }

        public Criteria andRatedTonNotLike(String value) {
            addCriterion("RATED_TON not like", value, "ratedTon");
            return (Criteria) this;
        }

        public Criteria andRatedTonIn(List<String> values) {
            addCriterion("RATED_TON in", values, "ratedTon");
            return (Criteria) this;
        }

        public Criteria andRatedTonNotIn(List<String> values) {
            addCriterion("RATED_TON not in", values, "ratedTon");
            return (Criteria) this;
        }

        public Criteria andRatedTonBetween(String value1, String value2) {
            addCriterion("RATED_TON between", value1, value2, "ratedTon");
            return (Criteria) this;
        }

        public Criteria andRatedTonNotBetween(String value1, String value2) {
            addCriterion("RATED_TON not between", value1, value2, "ratedTon");
            return (Criteria) this;
        }

        public Criteria andDriverCodeIsNull() {
            addCriterion("DRIVER_CODE is null");
            return (Criteria) this;
        }

        public Criteria andDriverCodeIsNotNull() {
            addCriterion("DRIVER_CODE is not null");
            return (Criteria) this;
        }

        public Criteria andDriverCodeEqualTo(String value) {
            addCriterion("DRIVER_CODE =", value, "driverCode");
            return (Criteria) this;
        }

        public Criteria andDriverCodeNotEqualTo(String value) {
            addCriterion("DRIVER_CODE <>", value, "driverCode");
            return (Criteria) this;
        }

        public Criteria andDriverCodeGreaterThan(String value) {
            addCriterion("DRIVER_CODE >", value, "driverCode");
            return (Criteria) this;
        }

        public Criteria andDriverCodeGreaterThanOrEqualTo(String value) {
            addCriterion("DRIVER_CODE >=", value, "driverCode");
            return (Criteria) this;
        }

        public Criteria andDriverCodeLessThan(String value) {
            addCriterion("DRIVER_CODE <", value, "driverCode");
            return (Criteria) this;
        }

        public Criteria andDriverCodeLessThanOrEqualTo(String value) {
            addCriterion("DRIVER_CODE <=", value, "driverCode");
            return (Criteria) this;
        }

        public Criteria andDriverCodeLike(String value) {
            addCriterion("DRIVER_CODE like", value, "driverCode");
            return (Criteria) this;
        }

        public Criteria andDriverCodeNotLike(String value) {
            addCriterion("DRIVER_CODE not like", value, "driverCode");
            return (Criteria) this;
        }

        public Criteria andDriverCodeIn(List<String> values) {
            addCriterion("DRIVER_CODE in", values, "driverCode");
            return (Criteria) this;
        }

        public Criteria andDriverCodeNotIn(List<String> values) {
            addCriterion("DRIVER_CODE not in", values, "driverCode");
            return (Criteria) this;
        }

        public Criteria andDriverCodeBetween(String value1, String value2) {
            addCriterion("DRIVER_CODE between", value1, value2, "driverCode");
            return (Criteria) this;
        }

        public Criteria andDriverCodeNotBetween(String value1, String value2) {
            addCriterion("DRIVER_CODE not between", value1, value2, "driverCode");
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

        public Criteria andClientCodeIsNull() {
            addCriterion("CLIENT_CODE is null");
            return (Criteria) this;
        }

        public Criteria andClientCodeIsNotNull() {
            addCriterion("CLIENT_CODE is not null");
            return (Criteria) this;
        }

        public Criteria andClientCodeEqualTo(String value) {
            addCriterion("CLIENT_CODE =", value, "clientCode");
            return (Criteria) this;
        }

        public Criteria andClientCodeNotEqualTo(String value) {
            addCriterion("CLIENT_CODE <>", value, "clientCode");
            return (Criteria) this;
        }

        public Criteria andClientCodeGreaterThan(String value) {
            addCriterion("CLIENT_CODE >", value, "clientCode");
            return (Criteria) this;
        }

        public Criteria andClientCodeGreaterThanOrEqualTo(String value) {
            addCriterion("CLIENT_CODE >=", value, "clientCode");
            return (Criteria) this;
        }

        public Criteria andClientCodeLessThan(String value) {
            addCriterion("CLIENT_CODE <", value, "clientCode");
            return (Criteria) this;
        }

        public Criteria andClientCodeLessThanOrEqualTo(String value) {
            addCriterion("CLIENT_CODE <=", value, "clientCode");
            return (Criteria) this;
        }

        public Criteria andClientCodeLike(String value) {
            addCriterion("CLIENT_CODE like", value, "clientCode");
            return (Criteria) this;
        }

        public Criteria andClientCodeNotLike(String value) {
            addCriterion("CLIENT_CODE not like", value, "clientCode");
            return (Criteria) this;
        }

        public Criteria andClientCodeIn(List<String> values) {
            addCriterion("CLIENT_CODE in", values, "clientCode");
            return (Criteria) this;
        }

        public Criteria andClientCodeNotIn(List<String> values) {
            addCriterion("CLIENT_CODE not in", values, "clientCode");
            return (Criteria) this;
        }

        public Criteria andClientCodeBetween(String value1, String value2) {
            addCriterion("CLIENT_CODE between", value1, value2, "clientCode");
            return (Criteria) this;
        }

        public Criteria andClientCodeNotBetween(String value1, String value2) {
            addCriterion("CLIENT_CODE not between", value1, value2, "clientCode");
            return (Criteria) this;
        }

        public Criteria andClientNameIsNull() {
            addCriterion("CLIENT_NAME is null");
            return (Criteria) this;
        }

        public Criteria andClientNameIsNotNull() {
            addCriterion("CLIENT_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andClientNameEqualTo(String value) {
            addCriterion("CLIENT_NAME =", value, "clientName");
            return (Criteria) this;
        }

        public Criteria andClientNameNotEqualTo(String value) {
            addCriterion("CLIENT_NAME <>", value, "clientName");
            return (Criteria) this;
        }

        public Criteria andClientNameGreaterThan(String value) {
            addCriterion("CLIENT_NAME >", value, "clientName");
            return (Criteria) this;
        }

        public Criteria andClientNameGreaterThanOrEqualTo(String value) {
            addCriterion("CLIENT_NAME >=", value, "clientName");
            return (Criteria) this;
        }

        public Criteria andClientNameLessThan(String value) {
            addCriterion("CLIENT_NAME <", value, "clientName");
            return (Criteria) this;
        }

        public Criteria andClientNameLessThanOrEqualTo(String value) {
            addCriterion("CLIENT_NAME <=", value, "clientName");
            return (Criteria) this;
        }

        public Criteria andClientNameLike(String value) {
            addCriterion("CLIENT_NAME like", value, "clientName");
            return (Criteria) this;
        }

        public Criteria andClientNameNotLike(String value) {
            addCriterion("CLIENT_NAME not like", value, "clientName");
            return (Criteria) this;
        }

        public Criteria andClientNameIn(List<String> values) {
            addCriterion("CLIENT_NAME in", values, "clientName");
            return (Criteria) this;
        }

        public Criteria andClientNameNotIn(List<String> values) {
            addCriterion("CLIENT_NAME not in", values, "clientName");
            return (Criteria) this;
        }

        public Criteria andClientNameBetween(String value1, String value2) {
            addCriterion("CLIENT_NAME between", value1, value2, "clientName");
            return (Criteria) this;
        }

        public Criteria andClientNameNotBetween(String value1, String value2) {
            addCriterion("CLIENT_NAME not between", value1, value2, "clientName");
            return (Criteria) this;
        }

        public Criteria andStartFromIsNull() {
            addCriterion("START_FROM is null");
            return (Criteria) this;
        }

        public Criteria andStartFromIsNotNull() {
            addCriterion("START_FROM is not null");
            return (Criteria) this;
        }

        public Criteria andStartFromEqualTo(String value) {
            addCriterion("START_FROM =", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromNotEqualTo(String value) {
            addCriterion("START_FROM <>", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromGreaterThan(String value) {
            addCriterion("START_FROM >", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromGreaterThanOrEqualTo(String value) {
            addCriterion("START_FROM >=", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromLessThan(String value) {
            addCriterion("START_FROM <", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromLessThanOrEqualTo(String value) {
            addCriterion("START_FROM <=", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromLike(String value) {
            addCriterion("START_FROM like", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromNotLike(String value) {
            addCriterion("START_FROM not like", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromIn(List<String> values) {
            addCriterion("START_FROM in", values, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromNotIn(List<String> values) {
            addCriterion("START_FROM not in", values, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromBetween(String value1, String value2) {
            addCriterion("START_FROM between", value1, value2, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromNotBetween(String value1, String value2) {
            addCriterion("START_FROM not between", value1, value2, "startFrom");
            return (Criteria) this;
        }

        public Criteria andIsOutsideIsNull() {
            addCriterion("IS_OUTSIDE is null");
            return (Criteria) this;
        }

        public Criteria andIsOutsideIsNotNull() {
            addCriterion("IS_OUTSIDE is not null");
            return (Criteria) this;
        }

        public Criteria andIsOutsideEqualTo(String value) {
            addCriterion("IS_OUTSIDE =", value, "isOutside");
            return (Criteria) this;
        }

        public Criteria andIsOutsideNotEqualTo(String value) {
            addCriterion("IS_OUTSIDE <>", value, "isOutside");
            return (Criteria) this;
        }

        public Criteria andIsOutsideGreaterThan(String value) {
            addCriterion("IS_OUTSIDE >", value, "isOutside");
            return (Criteria) this;
        }

        public Criteria andIsOutsideGreaterThanOrEqualTo(String value) {
            addCriterion("IS_OUTSIDE >=", value, "isOutside");
            return (Criteria) this;
        }

        public Criteria andIsOutsideLessThan(String value) {
            addCriterion("IS_OUTSIDE <", value, "isOutside");
            return (Criteria) this;
        }

        public Criteria andIsOutsideLessThanOrEqualTo(String value) {
            addCriterion("IS_OUTSIDE <=", value, "isOutside");
            return (Criteria) this;
        }

        public Criteria andIsOutsideLike(String value) {
            addCriterion("IS_OUTSIDE like", value, "isOutside");
            return (Criteria) this;
        }

        public Criteria andIsOutsideNotLike(String value) {
            addCriterion("IS_OUTSIDE not like", value, "isOutside");
            return (Criteria) this;
        }

        public Criteria andIsOutsideIn(List<String> values) {
            addCriterion("IS_OUTSIDE in", values, "isOutside");
            return (Criteria) this;
        }

        public Criteria andIsOutsideNotIn(List<String> values) {
            addCriterion("IS_OUTSIDE not in", values, "isOutside");
            return (Criteria) this;
        }

        public Criteria andIsOutsideBetween(String value1, String value2) {
            addCriterion("IS_OUTSIDE between", value1, value2, "isOutside");
            return (Criteria) this;
        }

        public Criteria andIsOutsideNotBetween(String value1, String value2) {
            addCriterion("IS_OUTSIDE not between", value1, value2, "isOutside");
            return (Criteria) this;
        }

        public Criteria andIsTrayIsNull() {
            addCriterion("IS_TRAY is null");
            return (Criteria) this;
        }

        public Criteria andIsTrayIsNotNull() {
            addCriterion("IS_TRAY is not null");
            return (Criteria) this;
        }

        public Criteria andIsTrayEqualTo(String value) {
            addCriterion("IS_TRAY =", value, "isTray");
            return (Criteria) this;
        }

        public Criteria andIsTrayNotEqualTo(String value) {
            addCriterion("IS_TRAY <>", value, "isTray");
            return (Criteria) this;
        }

        public Criteria andIsTrayGreaterThan(String value) {
            addCriterion("IS_TRAY >", value, "isTray");
            return (Criteria) this;
        }

        public Criteria andIsTrayGreaterThanOrEqualTo(String value) {
            addCriterion("IS_TRAY >=", value, "isTray");
            return (Criteria) this;
        }

        public Criteria andIsTrayLessThan(String value) {
            addCriterion("IS_TRAY <", value, "isTray");
            return (Criteria) this;
        }

        public Criteria andIsTrayLessThanOrEqualTo(String value) {
            addCriterion("IS_TRAY <=", value, "isTray");
            return (Criteria) this;
        }

        public Criteria andIsTrayLike(String value) {
            addCriterion("IS_TRAY like", value, "isTray");
            return (Criteria) this;
        }

        public Criteria andIsTrayNotLike(String value) {
            addCriterion("IS_TRAY not like", value, "isTray");
            return (Criteria) this;
        }

        public Criteria andIsTrayIn(List<String> values) {
            addCriterion("IS_TRAY in", values, "isTray");
            return (Criteria) this;
        }

        public Criteria andIsTrayNotIn(List<String> values) {
            addCriterion("IS_TRAY not in", values, "isTray");
            return (Criteria) this;
        }

        public Criteria andIsTrayBetween(String value1, String value2) {
            addCriterion("IS_TRAY between", value1, value2, "isTray");
            return (Criteria) this;
        }

        public Criteria andIsTrayNotBetween(String value1, String value2) {
            addCriterion("IS_TRAY not between", value1, value2, "isTray");
            return (Criteria) this;
        }

        public Criteria andIsCarryIsNull() {
            addCriterion("IS_CARRY is null");
            return (Criteria) this;
        }

        public Criteria andIsCarryIsNotNull() {
            addCriterion("IS_CARRY is not null");
            return (Criteria) this;
        }

        public Criteria andIsCarryEqualTo(String value) {
            addCriterion("IS_CARRY =", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryNotEqualTo(String value) {
            addCriterion("IS_CARRY <>", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryGreaterThan(String value) {
            addCriterion("IS_CARRY >", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryGreaterThanOrEqualTo(String value) {
            addCriterion("IS_CARRY >=", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryLessThan(String value) {
            addCriterion("IS_CARRY <", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryLessThanOrEqualTo(String value) {
            addCriterion("IS_CARRY <=", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryLike(String value) {
            addCriterion("IS_CARRY like", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryNotLike(String value) {
            addCriterion("IS_CARRY not like", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryIn(List<String> values) {
            addCriterion("IS_CARRY in", values, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryNotIn(List<String> values) {
            addCriterion("IS_CARRY not in", values, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryBetween(String value1, String value2) {
            addCriterion("IS_CARRY between", value1, value2, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryNotBetween(String value1, String value2) {
            addCriterion("IS_CARRY not between", value1, value2, "isCarry");
            return (Criteria) this;
        }

        public Criteria andRealMileageIsNull() {
            addCriterion("REAL_MILEAGE is null");
            return (Criteria) this;
        }

        public Criteria andRealMileageIsNotNull() {
            addCriterion("REAL_MILEAGE is not null");
            return (Criteria) this;
        }

        public Criteria andRealMileageEqualTo(String value) {
            addCriterion("REAL_MILEAGE =", value, "realMileage");
            return (Criteria) this;
        }

        public Criteria andRealMileageNotEqualTo(String value) {
            addCriterion("REAL_MILEAGE <>", value, "realMileage");
            return (Criteria) this;
        }

        public Criteria andRealMileageGreaterThan(String value) {
            addCriterion("REAL_MILEAGE >", value, "realMileage");
            return (Criteria) this;
        }

        public Criteria andRealMileageGreaterThanOrEqualTo(String value) {
            addCriterion("REAL_MILEAGE >=", value, "realMileage");
            return (Criteria) this;
        }

        public Criteria andRealMileageLessThan(String value) {
            addCriterion("REAL_MILEAGE <", value, "realMileage");
            return (Criteria) this;
        }

        public Criteria andRealMileageLessThanOrEqualTo(String value) {
            addCriterion("REAL_MILEAGE <=", value, "realMileage");
            return (Criteria) this;
        }

        public Criteria andRealMileageLike(String value) {
            addCriterion("REAL_MILEAGE like", value, "realMileage");
            return (Criteria) this;
        }

        public Criteria andRealMileageNotLike(String value) {
            addCriterion("REAL_MILEAGE not like", value, "realMileage");
            return (Criteria) this;
        }

        public Criteria andRealMileageIn(List<String> values) {
            addCriterion("REAL_MILEAGE in", values, "realMileage");
            return (Criteria) this;
        }

        public Criteria andRealMileageNotIn(List<String> values) {
            addCriterion("REAL_MILEAGE not in", values, "realMileage");
            return (Criteria) this;
        }

        public Criteria andRealMileageBetween(String value1, String value2) {
            addCriterion("REAL_MILEAGE between", value1, value2, "realMileage");
            return (Criteria) this;
        }

        public Criteria andRealMileageNotBetween(String value1, String value2) {
            addCriterion("REAL_MILEAGE not between", value1, value2, "realMileage");
            return (Criteria) this;
        }

        public Criteria andRealTonIsNull() {
            addCriterion("REAL_TON is null");
            return (Criteria) this;
        }

        public Criteria andRealTonIsNotNull() {
            addCriterion("REAL_TON is not null");
            return (Criteria) this;
        }

        public Criteria andRealTonEqualTo(String value) {
            addCriterion("REAL_TON =", value, "realTon");
            return (Criteria) this;
        }

        public Criteria andRealTonNotEqualTo(String value) {
            addCriterion("REAL_TON <>", value, "realTon");
            return (Criteria) this;
        }

        public Criteria andRealTonGreaterThan(String value) {
            addCriterion("REAL_TON >", value, "realTon");
            return (Criteria) this;
        }

        public Criteria andRealTonGreaterThanOrEqualTo(String value) {
            addCriterion("REAL_TON >=", value, "realTon");
            return (Criteria) this;
        }

        public Criteria andRealTonLessThan(String value) {
            addCriterion("REAL_TON <", value, "realTon");
            return (Criteria) this;
        }

        public Criteria andRealTonLessThanOrEqualTo(String value) {
            addCriterion("REAL_TON <=", value, "realTon");
            return (Criteria) this;
        }

        public Criteria andRealTonLike(String value) {
            addCriterion("REAL_TON like", value, "realTon");
            return (Criteria) this;
        }

        public Criteria andRealTonNotLike(String value) {
            addCriterion("REAL_TON not like", value, "realTon");
            return (Criteria) this;
        }

        public Criteria andRealTonIn(List<String> values) {
            addCriterion("REAL_TON in", values, "realTon");
            return (Criteria) this;
        }

        public Criteria andRealTonNotIn(List<String> values) {
            addCriterion("REAL_TON not in", values, "realTon");
            return (Criteria) this;
        }

        public Criteria andRealTonBetween(String value1, String value2) {
            addCriterion("REAL_TON between", value1, value2, "realTon");
            return (Criteria) this;
        }

        public Criteria andRealTonNotBetween(String value1, String value2) {
            addCriterion("REAL_TON not between", value1, value2, "realTon");
            return (Criteria) this;
        }

        public Criteria andRealPieceIsNull() {
            addCriterion("REAL_PIECE is null");
            return (Criteria) this;
        }

        public Criteria andRealPieceIsNotNull() {
            addCriterion("REAL_PIECE is not null");
            return (Criteria) this;
        }

        public Criteria andRealPieceEqualTo(String value) {
            addCriterion("REAL_PIECE =", value, "realPiece");
            return (Criteria) this;
        }

        public Criteria andRealPieceNotEqualTo(String value) {
            addCriterion("REAL_PIECE <>", value, "realPiece");
            return (Criteria) this;
        }

        public Criteria andRealPieceGreaterThan(String value) {
            addCriterion("REAL_PIECE >", value, "realPiece");
            return (Criteria) this;
        }

        public Criteria andRealPieceGreaterThanOrEqualTo(String value) {
            addCriterion("REAL_PIECE >=", value, "realPiece");
            return (Criteria) this;
        }

        public Criteria andRealPieceLessThan(String value) {
            addCriterion("REAL_PIECE <", value, "realPiece");
            return (Criteria) this;
        }

        public Criteria andRealPieceLessThanOrEqualTo(String value) {
            addCriterion("REAL_PIECE <=", value, "realPiece");
            return (Criteria) this;
        }

        public Criteria andRealPieceLike(String value) {
            addCriterion("REAL_PIECE like", value, "realPiece");
            return (Criteria) this;
        }

        public Criteria andRealPieceNotLike(String value) {
            addCriterion("REAL_PIECE not like", value, "realPiece");
            return (Criteria) this;
        }

        public Criteria andRealPieceIn(List<String> values) {
            addCriterion("REAL_PIECE in", values, "realPiece");
            return (Criteria) this;
        }

        public Criteria andRealPieceNotIn(List<String> values) {
            addCriterion("REAL_PIECE not in", values, "realPiece");
            return (Criteria) this;
        }

        public Criteria andRealPieceBetween(String value1, String value2) {
            addCriterion("REAL_PIECE between", value1, value2, "realPiece");
            return (Criteria) this;
        }

        public Criteria andRealPieceNotBetween(String value1, String value2) {
            addCriterion("REAL_PIECE not between", value1, value2, "realPiece");
            return (Criteria) this;
        }

        public Criteria andOutputValueIsNull() {
            addCriterion("OUTPUT_VALUE is null");
            return (Criteria) this;
        }

        public Criteria andOutputValueIsNotNull() {
            addCriterion("OUTPUT_VALUE is not null");
            return (Criteria) this;
        }

        public Criteria andOutputValueEqualTo(String value) {
            addCriterion("OUTPUT_VALUE =", value, "outputValue");
            return (Criteria) this;
        }

        public Criteria andOutputValueNotEqualTo(String value) {
            addCriterion("OUTPUT_VALUE <>", value, "outputValue");
            return (Criteria) this;
        }

        public Criteria andOutputValueGreaterThan(String value) {
            addCriterion("OUTPUT_VALUE >", value, "outputValue");
            return (Criteria) this;
        }

        public Criteria andOutputValueGreaterThanOrEqualTo(String value) {
            addCriterion("OUTPUT_VALUE >=", value, "outputValue");
            return (Criteria) this;
        }

        public Criteria andOutputValueLessThan(String value) {
            addCriterion("OUTPUT_VALUE <", value, "outputValue");
            return (Criteria) this;
        }

        public Criteria andOutputValueLessThanOrEqualTo(String value) {
            addCriterion("OUTPUT_VALUE <=", value, "outputValue");
            return (Criteria) this;
        }

        public Criteria andOutputValueLike(String value) {
            addCriterion("OUTPUT_VALUE like", value, "outputValue");
            return (Criteria) this;
        }

        public Criteria andOutputValueNotLike(String value) {
            addCriterion("OUTPUT_VALUE not like", value, "outputValue");
            return (Criteria) this;
        }

        public Criteria andOutputValueIn(List<String> values) {
            addCriterion("OUTPUT_VALUE in", values, "outputValue");
            return (Criteria) this;
        }

        public Criteria andOutputValueNotIn(List<String> values) {
            addCriterion("OUTPUT_VALUE not in", values, "outputValue");
            return (Criteria) this;
        }

        public Criteria andOutputValueBetween(String value1, String value2) {
            addCriterion("OUTPUT_VALUE between", value1, value2, "outputValue");
            return (Criteria) this;
        }

        public Criteria andOutputValueNotBetween(String value1, String value2) {
            addCriterion("OUTPUT_VALUE not between", value1, value2, "outputValue");
            return (Criteria) this;
        }

        public Criteria andOutputFromIsNull() {
            addCriterion("OUTPUT_FROM is null");
            return (Criteria) this;
        }

        public Criteria andOutputFromIsNotNull() {
            addCriterion("OUTPUT_FROM is not null");
            return (Criteria) this;
        }

        public Criteria andOutputFromEqualTo(String value) {
            addCriterion("OUTPUT_FROM =", value, "outputFrom");
            return (Criteria) this;
        }

        public Criteria andOutputFromNotEqualTo(String value) {
            addCriterion("OUTPUT_FROM <>", value, "outputFrom");
            return (Criteria) this;
        }

        public Criteria andOutputFromGreaterThan(String value) {
            addCriterion("OUTPUT_FROM >", value, "outputFrom");
            return (Criteria) this;
        }

        public Criteria andOutputFromGreaterThanOrEqualTo(String value) {
            addCriterion("OUTPUT_FROM >=", value, "outputFrom");
            return (Criteria) this;
        }

        public Criteria andOutputFromLessThan(String value) {
            addCriterion("OUTPUT_FROM <", value, "outputFrom");
            return (Criteria) this;
        }

        public Criteria andOutputFromLessThanOrEqualTo(String value) {
            addCriterion("OUTPUT_FROM <=", value, "outputFrom");
            return (Criteria) this;
        }

        public Criteria andOutputFromLike(String value) {
            addCriterion("OUTPUT_FROM like", value, "outputFrom");
            return (Criteria) this;
        }

        public Criteria andOutputFromNotLike(String value) {
            addCriterion("OUTPUT_FROM not like", value, "outputFrom");
            return (Criteria) this;
        }

        public Criteria andOutputFromIn(List<String> values) {
            addCriterion("OUTPUT_FROM in", values, "outputFrom");
            return (Criteria) this;
        }

        public Criteria andOutputFromNotIn(List<String> values) {
            addCriterion("OUTPUT_FROM not in", values, "outputFrom");
            return (Criteria) this;
        }

        public Criteria andOutputFromBetween(String value1, String value2) {
            addCriterion("OUTPUT_FROM between", value1, value2, "outputFrom");
            return (Criteria) this;
        }

        public Criteria andOutputFromNotBetween(String value1, String value2) {
            addCriterion("OUTPUT_FROM not between", value1, value2, "outputFrom");
            return (Criteria) this;
        }

        public Criteria andTaskIsNull() {
            addCriterion("TASK is null");
            return (Criteria) this;
        }

        public Criteria andTaskIsNotNull() {
            addCriterion("TASK is not null");
            return (Criteria) this;
        }

        public Criteria andTaskEqualTo(String value) {
            addCriterion("TASK =", value, "task");
            return (Criteria) this;
        }

        public Criteria andTaskNotEqualTo(String value) {
            addCriterion("TASK <>", value, "task");
            return (Criteria) this;
        }

        public Criteria andTaskGreaterThan(String value) {
            addCriterion("TASK >", value, "task");
            return (Criteria) this;
        }

        public Criteria andTaskGreaterThanOrEqualTo(String value) {
            addCriterion("TASK >=", value, "task");
            return (Criteria) this;
        }

        public Criteria andTaskLessThan(String value) {
            addCriterion("TASK <", value, "task");
            return (Criteria) this;
        }

        public Criteria andTaskLessThanOrEqualTo(String value) {
            addCriterion("TASK <=", value, "task");
            return (Criteria) this;
        }

        public Criteria andTaskLike(String value) {
            addCriterion("TASK like", value, "task");
            return (Criteria) this;
        }

        public Criteria andTaskNotLike(String value) {
            addCriterion("TASK not like", value, "task");
            return (Criteria) this;
        }

        public Criteria andTaskIn(List<String> values) {
            addCriterion("TASK in", values, "task");
            return (Criteria) this;
        }

        public Criteria andTaskNotIn(List<String> values) {
            addCriterion("TASK not in", values, "task");
            return (Criteria) this;
        }

        public Criteria andTaskBetween(String value1, String value2) {
            addCriterion("TASK between", value1, value2, "task");
            return (Criteria) this;
        }

        public Criteria andTaskNotBetween(String value1, String value2) {
            addCriterion("TASK not between", value1, value2, "task");
            return (Criteria) this;
        }

        public Criteria andTransportDateIsNull() {
            addCriterion("TRANSPORT_DATE is null");
            return (Criteria) this;
        }

        public Criteria andTransportDateIsNotNull() {
            addCriterion("TRANSPORT_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andTransportDateEqualTo(Date value) {
            addCriterionForJDBCDate("TRANSPORT_DATE =", value, "transportDate");
            return (Criteria) this;
        }

        public Criteria andTransportDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("TRANSPORT_DATE <>", value, "transportDate");
            return (Criteria) this;
        }

        public Criteria andTransportDateGreaterThan(Date value) {
            addCriterionForJDBCDate("TRANSPORT_DATE >", value, "transportDate");
            return (Criteria) this;
        }

        public Criteria andTransportDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("TRANSPORT_DATE >=", value, "transportDate");
            return (Criteria) this;
        }

        public Criteria andTransportDateLessThan(Date value) {
            addCriterionForJDBCDate("TRANSPORT_DATE <", value, "transportDate");
            return (Criteria) this;
        }

        public Criteria andTransportDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("TRANSPORT_DATE <=", value, "transportDate");
            return (Criteria) this;
        }

        public Criteria andTransportDateIn(List<Date> values) {
            addCriterionForJDBCDate("TRANSPORT_DATE in", values, "transportDate");
            return (Criteria) this;
        }

        public Criteria andTransportDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("TRANSPORT_DATE not in", values, "transportDate");
            return (Criteria) this;
        }

        public Criteria andTransportDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("TRANSPORT_DATE between", value1, value2, "transportDate");
            return (Criteria) this;
        }

        public Criteria andTransportDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("TRANSPORT_DATE not between", value1, value2, "transportDate");
            return (Criteria) this;
        }

        public Criteria andEntryDateIsNull() {
            addCriterion("ENTRY_DATE is null");
            return (Criteria) this;
        }

        public Criteria andEntryDateIsNotNull() {
            addCriterion("ENTRY_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andEntryDateEqualTo(Date value) {
            addCriterionForJDBCDate("ENTRY_DATE =", value, "entryDate");
            return (Criteria) this;
        }

        public Criteria andEntryDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("ENTRY_DATE <>", value, "entryDate");
            return (Criteria) this;
        }

        public Criteria andEntryDateGreaterThan(Date value) {
            addCriterionForJDBCDate("ENTRY_DATE >", value, "entryDate");
            return (Criteria) this;
        }

        public Criteria andEntryDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("ENTRY_DATE >=", value, "entryDate");
            return (Criteria) this;
        }

        public Criteria andEntryDateLessThan(Date value) {
            addCriterionForJDBCDate("ENTRY_DATE <", value, "entryDate");
            return (Criteria) this;
        }

        public Criteria andEntryDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("ENTRY_DATE <=", value, "entryDate");
            return (Criteria) this;
        }

        public Criteria andEntryDateIn(List<Date> values) {
            addCriterionForJDBCDate("ENTRY_DATE in", values, "entryDate");
            return (Criteria) this;
        }

        public Criteria andEntryDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("ENTRY_DATE not in", values, "entryDate");
            return (Criteria) this;
        }

        public Criteria andEntryDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("ENTRY_DATE between", value1, value2, "entryDate");
            return (Criteria) this;
        }

        public Criteria andEntryDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("ENTRY_DATE not between", value1, value2, "entryDate");
            return (Criteria) this;
        }

        public Criteria andBackDateIsNull() {
            addCriterion("BACK_DATE is null");
            return (Criteria) this;
        }

        public Criteria andBackDateIsNotNull() {
            addCriterion("BACK_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andBackDateEqualTo(Date value) {
            addCriterionForJDBCDate("BACK_DATE =", value, "backDate");
            return (Criteria) this;
        }

        public Criteria andBackDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("BACK_DATE <>", value, "backDate");
            return (Criteria) this;
        }

        public Criteria andBackDateGreaterThan(Date value) {
            addCriterionForJDBCDate("BACK_DATE >", value, "backDate");
            return (Criteria) this;
        }

        public Criteria andBackDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("BACK_DATE >=", value, "backDate");
            return (Criteria) this;
        }

        public Criteria andBackDateLessThan(Date value) {
            addCriterionForJDBCDate("BACK_DATE <", value, "backDate");
            return (Criteria) this;
        }

        public Criteria andBackDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("BACK_DATE <=", value, "backDate");
            return (Criteria) this;
        }

        public Criteria andBackDateIn(List<Date> values) {
            addCriterionForJDBCDate("BACK_DATE in", values, "backDate");
            return (Criteria) this;
        }

        public Criteria andBackDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("BACK_DATE not in", values, "backDate");
            return (Criteria) this;
        }

        public Criteria andBackDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("BACK_DATE between", value1, value2, "backDate");
            return (Criteria) this;
        }

        public Criteria andBackDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("BACK_DATE not between", value1, value2, "backDate");
            return (Criteria) this;
        }

        public Criteria andIsBackIsNull() {
            addCriterion("IS_BACK is null");
            return (Criteria) this;
        }

        public Criteria andIsBackIsNotNull() {
            addCriterion("IS_BACK is not null");
            return (Criteria) this;
        }

        public Criteria andIsBackEqualTo(String value) {
            addCriterion("IS_BACK =", value, "isBack");
            return (Criteria) this;
        }

        public Criteria andIsBackNotEqualTo(String value) {
            addCriterion("IS_BACK <>", value, "isBack");
            return (Criteria) this;
        }

        public Criteria andIsBackGreaterThan(String value) {
            addCriterion("IS_BACK >", value, "isBack");
            return (Criteria) this;
        }

        public Criteria andIsBackGreaterThanOrEqualTo(String value) {
            addCriterion("IS_BACK >=", value, "isBack");
            return (Criteria) this;
        }

        public Criteria andIsBackLessThan(String value) {
            addCriterion("IS_BACK <", value, "isBack");
            return (Criteria) this;
        }

        public Criteria andIsBackLessThanOrEqualTo(String value) {
            addCriterion("IS_BACK <=", value, "isBack");
            return (Criteria) this;
        }

        public Criteria andIsBackLike(String value) {
            addCriterion("IS_BACK like", value, "isBack");
            return (Criteria) this;
        }

        public Criteria andIsBackNotLike(String value) {
            addCriterion("IS_BACK not like", value, "isBack");
            return (Criteria) this;
        }

        public Criteria andIsBackIn(List<String> values) {
            addCriterion("IS_BACK in", values, "isBack");
            return (Criteria) this;
        }

        public Criteria andIsBackNotIn(List<String> values) {
            addCriterion("IS_BACK not in", values, "isBack");
            return (Criteria) this;
        }

        public Criteria andIsBackBetween(String value1, String value2) {
            addCriterion("IS_BACK between", value1, value2, "isBack");
            return (Criteria) this;
        }

        public Criteria andIsBackNotBetween(String value1, String value2) {
            addCriterion("IS_BACK not between", value1, value2, "isBack");
            return (Criteria) this;
        }

        public Criteria andRemarkIsNull() {
            addCriterion("REMARK is null");
            return (Criteria) this;
        }

        public Criteria andRemarkIsNotNull() {
            addCriterion("REMARK is not null");
            return (Criteria) this;
        }

        public Criteria andRemarkEqualTo(String value) {
            addCriterion("REMARK =", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkNotEqualTo(String value) {
            addCriterion("REMARK <>", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkGreaterThan(String value) {
            addCriterion("REMARK >", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkGreaterThanOrEqualTo(String value) {
            addCriterion("REMARK >=", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkLessThan(String value) {
            addCriterion("REMARK <", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkLessThanOrEqualTo(String value) {
            addCriterion("REMARK <=", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkLike(String value) {
            addCriterion("REMARK like", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkNotLike(String value) {
            addCriterion("REMARK not like", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkIn(List<String> values) {
            addCriterion("REMARK in", values, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkNotIn(List<String> values) {
            addCriterion("REMARK not in", values, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkBetween(String value1, String value2) {
            addCriterion("REMARK between", value1, value2, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkNotBetween(String value1, String value2) {
            addCriterion("REMARK not between", value1, value2, "remark");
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

        public Criteria andSelfCodeIsNull() {
            addCriterion("SELF_CODE is null");
            return (Criteria) this;
        }

        public Criteria andSelfCodeIsNotNull() {
            addCriterion("SELF_CODE is not null");
            return (Criteria) this;
        }

        public Criteria andSelfCodeEqualTo(String value) {
            addCriterion("SELF_CODE =", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeNotEqualTo(String value) {
            addCriterion("SELF_CODE <>", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeGreaterThan(String value) {
            addCriterion("SELF_CODE >", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeGreaterThanOrEqualTo(String value) {
            addCriterion("SELF_CODE >=", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeLessThan(String value) {
            addCriterion("SELF_CODE <", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeLessThanOrEqualTo(String value) {
            addCriterion("SELF_CODE <=", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeLike(String value) {
            addCriterion("SELF_CODE like", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeNotLike(String value) {
            addCriterion("SELF_CODE not like", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeIn(List<String> values) {
            addCriterion("SELF_CODE in", values, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeNotIn(List<String> values) {
            addCriterion("SELF_CODE not in", values, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeBetween(String value1, String value2) {
            addCriterion("SELF_CODE between", value1, value2, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeNotBetween(String value1, String value2) {
            addCriterion("SELF_CODE not between", value1, value2, "selfCode");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyIsNull() {
            addCriterion("BUSINESS_COMPANY is null");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyIsNotNull() {
            addCriterion("BUSINESS_COMPANY is not null");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyEqualTo(String value) {
            addCriterion("BUSINESS_COMPANY =", value, "businessCompany");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyNotEqualTo(String value) {
            addCriterion("BUSINESS_COMPANY <>", value, "businessCompany");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyGreaterThan(String value) {
            addCriterion("BUSINESS_COMPANY >", value, "businessCompany");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyGreaterThanOrEqualTo(String value) {
            addCriterion("BUSINESS_COMPANY >=", value, "businessCompany");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyLessThan(String value) {
            addCriterion("BUSINESS_COMPANY <", value, "businessCompany");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyLessThanOrEqualTo(String value) {
            addCriterion("BUSINESS_COMPANY <=", value, "businessCompany");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyLike(String value) {
            addCriterion("BUSINESS_COMPANY like", value, "businessCompany");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyNotLike(String value) {
            addCriterion("BUSINESS_COMPANY not like", value, "businessCompany");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyIn(List<String> values) {
            addCriterion("BUSINESS_COMPANY in", values, "businessCompany");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyNotIn(List<String> values) {
            addCriterion("BUSINESS_COMPANY not in", values, "businessCompany");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyBetween(String value1, String value2) {
            addCriterion("BUSINESS_COMPANY between", value1, value2, "businessCompany");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyNotBetween(String value1, String value2) {
            addCriterion("BUSINESS_COMPANY not between", value1, value2, "businessCompany");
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

        public Criteria andSingleDoubleIsNull() {
            addCriterion("SINGLE_DOUBLE is null");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleIsNotNull() {
            addCriterion("SINGLE_DOUBLE is not null");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleEqualTo(String value) {
            addCriterion("SINGLE_DOUBLE =", value, "singleDouble");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleNotEqualTo(String value) {
            addCriterion("SINGLE_DOUBLE <>", value, "singleDouble");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleGreaterThan(String value) {
            addCriterion("SINGLE_DOUBLE >", value, "singleDouble");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleGreaterThanOrEqualTo(String value) {
            addCriterion("SINGLE_DOUBLE >=", value, "singleDouble");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleLessThan(String value) {
            addCriterion("SINGLE_DOUBLE <", value, "singleDouble");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleLessThanOrEqualTo(String value) {
            addCriterion("SINGLE_DOUBLE <=", value, "singleDouble");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleLike(String value) {
            addCriterion("SINGLE_DOUBLE like", value, "singleDouble");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleNotLike(String value) {
            addCriterion("SINGLE_DOUBLE not like", value, "singleDouble");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleIn(List<String> values) {
            addCriterion("SINGLE_DOUBLE in", values, "singleDouble");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleNotIn(List<String> values) {
            addCriterion("SINGLE_DOUBLE not in", values, "singleDouble");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleBetween(String value1, String value2) {
            addCriterion("SINGLE_DOUBLE between", value1, value2, "singleDouble");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleNotBetween(String value1, String value2) {
            addCriterion("SINGLE_DOUBLE not between", value1, value2, "singleDouble");
            return (Criteria) this;
        }

        public Criteria andAssistantIsNull() {
            addCriterion("ASSISTANT is null");
            return (Criteria) this;
        }

        public Criteria andAssistantIsNotNull() {
            addCriterion("ASSISTANT is not null");
            return (Criteria) this;
        }

        public Criteria andAssistantEqualTo(String value) {
            addCriterion("ASSISTANT =", value, "assistant");
            return (Criteria) this;
        }

        public Criteria andAssistantNotEqualTo(String value) {
            addCriterion("ASSISTANT <>", value, "assistant");
            return (Criteria) this;
        }

        public Criteria andAssistantGreaterThan(String value) {
            addCriterion("ASSISTANT >", value, "assistant");
            return (Criteria) this;
        }

        public Criteria andAssistantGreaterThanOrEqualTo(String value) {
            addCriterion("ASSISTANT >=", value, "assistant");
            return (Criteria) this;
        }

        public Criteria andAssistantLessThan(String value) {
            addCriterion("ASSISTANT <", value, "assistant");
            return (Criteria) this;
        }

        public Criteria andAssistantLessThanOrEqualTo(String value) {
            addCriterion("ASSISTANT <=", value, "assistant");
            return (Criteria) this;
        }

        public Criteria andAssistantLike(String value) {
            addCriterion("ASSISTANT like", value, "assistant");
            return (Criteria) this;
        }

        public Criteria andAssistantNotLike(String value) {
            addCriterion("ASSISTANT not like", value, "assistant");
            return (Criteria) this;
        }

        public Criteria andAssistantIn(List<String> values) {
            addCriterion("ASSISTANT in", values, "assistant");
            return (Criteria) this;
        }

        public Criteria andAssistantNotIn(List<String> values) {
            addCriterion("ASSISTANT not in", values, "assistant");
            return (Criteria) this;
        }

        public Criteria andAssistantBetween(String value1, String value2) {
            addCriterion("ASSISTANT between", value1, value2, "assistant");
            return (Criteria) this;
        }

        public Criteria andAssistantNotBetween(String value1, String value2) {
            addCriterion("ASSISTANT not between", value1, value2, "assistant");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyIsNull() {
            addCriterion("TRANSPORT_COMPANY is null");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyIsNotNull() {
            addCriterion("TRANSPORT_COMPANY is not null");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyEqualTo(String value) {
            addCriterion("TRANSPORT_COMPANY =", value, "transportCompany");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyNotEqualTo(String value) {
            addCriterion("TRANSPORT_COMPANY <>", value, "transportCompany");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyGreaterThan(String value) {
            addCriterion("TRANSPORT_COMPANY >", value, "transportCompany");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyGreaterThanOrEqualTo(String value) {
            addCriterion("TRANSPORT_COMPANY >=", value, "transportCompany");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyLessThan(String value) {
            addCriterion("TRANSPORT_COMPANY <", value, "transportCompany");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyLessThanOrEqualTo(String value) {
            addCriterion("TRANSPORT_COMPANY <=", value, "transportCompany");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyLike(String value) {
            addCriterion("TRANSPORT_COMPANY like", value, "transportCompany");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyNotLike(String value) {
            addCriterion("TRANSPORT_COMPANY not like", value, "transportCompany");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyIn(List<String> values) {
            addCriterion("TRANSPORT_COMPANY in", values, "transportCompany");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyNotIn(List<String> values) {
            addCriterion("TRANSPORT_COMPANY not in", values, "transportCompany");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyBetween(String value1, String value2) {
            addCriterion("TRANSPORT_COMPANY between", value1, value2, "transportCompany");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyNotBetween(String value1, String value2) {
            addCriterion("TRANSPORT_COMPANY not between", value1, value2, "transportCompany");
            return (Criteria) this;
        }

        public Criteria andDriverTelIsNull() {
            addCriterion("DRIVER_TEL is null");
            return (Criteria) this;
        }

        public Criteria andDriverTelIsNotNull() {
            addCriterion("DRIVER_TEL is not null");
            return (Criteria) this;
        }

        public Criteria andDriverTelEqualTo(String value) {
            addCriterion("DRIVER_TEL =", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelNotEqualTo(String value) {
            addCriterion("DRIVER_TEL <>", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelGreaterThan(String value) {
            addCriterion("DRIVER_TEL >", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelGreaterThanOrEqualTo(String value) {
            addCriterion("DRIVER_TEL >=", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelLessThan(String value) {
            addCriterion("DRIVER_TEL <", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelLessThanOrEqualTo(String value) {
            addCriterion("DRIVER_TEL <=", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelLike(String value) {
            addCriterion("DRIVER_TEL like", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelNotLike(String value) {
            addCriterion("DRIVER_TEL not like", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelIn(List<String> values) {
            addCriterion("DRIVER_TEL in", values, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelNotIn(List<String> values) {
            addCriterion("DRIVER_TEL not in", values, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelBetween(String value1, String value2) {
            addCriterion("DRIVER_TEL between", value1, value2, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelNotBetween(String value1, String value2) {
            addCriterion("DRIVER_TEL not between", value1, value2, "driverTel");
            return (Criteria) this;
        }

        public Criteria andClientEmailIsNull() {
            addCriterion("CLIENT_EMAIL is null");
            return (Criteria) this;
        }

        public Criteria andClientEmailIsNotNull() {
            addCriterion("CLIENT_EMAIL is not null");
            return (Criteria) this;
        }

        public Criteria andClientEmailEqualTo(String value) {
            addCriterion("CLIENT_EMAIL =", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailNotEqualTo(String value) {
            addCriterion("CLIENT_EMAIL <>", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailGreaterThan(String value) {
            addCriterion("CLIENT_EMAIL >", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailGreaterThanOrEqualTo(String value) {
            addCriterion("CLIENT_EMAIL >=", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailLessThan(String value) {
            addCriterion("CLIENT_EMAIL <", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailLessThanOrEqualTo(String value) {
            addCriterion("CLIENT_EMAIL <=", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailLike(String value) {
            addCriterion("CLIENT_EMAIL like", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailNotLike(String value) {
            addCriterion("CLIENT_EMAIL not like", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailIn(List<String> values) {
            addCriterion("CLIENT_EMAIL in", values, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailNotIn(List<String> values) {
            addCriterion("CLIENT_EMAIL not in", values, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailBetween(String value1, String value2) {
            addCriterion("CLIENT_EMAIL between", value1, value2, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailNotBetween(String value1, String value2) {
            addCriterion("CLIENT_EMAIL not between", value1, value2, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeIsNull() {
            addCriterion("BUSINESS_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeIsNotNull() {
            addCriterion("BUSINESS_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeEqualTo(String value) {
            addCriterion("BUSINESS_TYPE =", value, "businessType");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeNotEqualTo(String value) {
            addCriterion("BUSINESS_TYPE <>", value, "businessType");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeGreaterThan(String value) {
            addCriterion("BUSINESS_TYPE >", value, "businessType");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeGreaterThanOrEqualTo(String value) {
            addCriterion("BUSINESS_TYPE >=", value, "businessType");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeLessThan(String value) {
            addCriterion("BUSINESS_TYPE <", value, "businessType");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeLessThanOrEqualTo(String value) {
            addCriterion("BUSINESS_TYPE <=", value, "businessType");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeLike(String value) {
            addCriterion("BUSINESS_TYPE like", value, "businessType");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeNotLike(String value) {
            addCriterion("BUSINESS_TYPE not like", value, "businessType");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeIn(List<String> values) {
            addCriterion("BUSINESS_TYPE in", values, "businessType");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeNotIn(List<String> values) {
            addCriterion("BUSINESS_TYPE not in", values, "businessType");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeBetween(String value1, String value2) {
            addCriterion("BUSINESS_TYPE between", value1, value2, "businessType");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeNotBetween(String value1, String value2) {
            addCriterion("BUSINESS_TYPE not between", value1, value2, "businessType");
            return (Criteria) this;
        }

        public Criteria andCheckSignIsNull() {
            addCriterion("CHECK_SIGN is null");
            return (Criteria) this;
        }

        public Criteria andCheckSignIsNotNull() {
            addCriterion("CHECK_SIGN is not null");
            return (Criteria) this;
        }

        public Criteria andCheckSignEqualTo(String value) {
            addCriterion("CHECK_SIGN =", value, "checkSign");
            return (Criteria) this;
        }

        public Criteria andCheckSignNotEqualTo(String value) {
            addCriterion("CHECK_SIGN <>", value, "checkSign");
            return (Criteria) this;
        }

        public Criteria andCheckSignGreaterThan(String value) {
            addCriterion("CHECK_SIGN >", value, "checkSign");
            return (Criteria) this;
        }

        public Criteria andCheckSignGreaterThanOrEqualTo(String value) {
            addCriterion("CHECK_SIGN >=", value, "checkSign");
            return (Criteria) this;
        }

        public Criteria andCheckSignLessThan(String value) {
            addCriterion("CHECK_SIGN <", value, "checkSign");
            return (Criteria) this;
        }

        public Criteria andCheckSignLessThanOrEqualTo(String value) {
            addCriterion("CHECK_SIGN <=", value, "checkSign");
            return (Criteria) this;
        }

        public Criteria andCheckSignLike(String value) {
            addCriterion("CHECK_SIGN like", value, "checkSign");
            return (Criteria) this;
        }

        public Criteria andCheckSignNotLike(String value) {
            addCriterion("CHECK_SIGN not like", value, "checkSign");
            return (Criteria) this;
        }

        public Criteria andCheckSignIn(List<String> values) {
            addCriterion("CHECK_SIGN in", values, "checkSign");
            return (Criteria) this;
        }

        public Criteria andCheckSignNotIn(List<String> values) {
            addCriterion("CHECK_SIGN not in", values, "checkSign");
            return (Criteria) this;
        }

        public Criteria andCheckSignBetween(String value1, String value2) {
            addCriterion("CHECK_SIGN between", value1, value2, "checkSign");
            return (Criteria) this;
        }

        public Criteria andCheckSignNotBetween(String value1, String value2) {
            addCriterion("CHECK_SIGN not between", value1, value2, "checkSign");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkIsNull() {
            addCriterion("EXTERNAL_REMARK is null");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkIsNotNull() {
            addCriterion("EXTERNAL_REMARK is not null");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkEqualTo(String value) {
            addCriterion("EXTERNAL_REMARK =", value, "externalRemark");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkNotEqualTo(String value) {
            addCriterion("EXTERNAL_REMARK <>", value, "externalRemark");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkGreaterThan(String value) {
            addCriterion("EXTERNAL_REMARK >", value, "externalRemark");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkGreaterThanOrEqualTo(String value) {
            addCriterion("EXTERNAL_REMARK >=", value, "externalRemark");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkLessThan(String value) {
            addCriterion("EXTERNAL_REMARK <", value, "externalRemark");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkLessThanOrEqualTo(String value) {
            addCriterion("EXTERNAL_REMARK <=", value, "externalRemark");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkLike(String value) {
            addCriterion("EXTERNAL_REMARK like", value, "externalRemark");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkNotLike(String value) {
            addCriterion("EXTERNAL_REMARK not like", value, "externalRemark");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkIn(List<String> values) {
            addCriterion("EXTERNAL_REMARK in", values, "externalRemark");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkNotIn(List<String> values) {
            addCriterion("EXTERNAL_REMARK not in", values, "externalRemark");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkBetween(String value1, String value2) {
            addCriterion("EXTERNAL_REMARK between", value1, value2, "externalRemark");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkNotBetween(String value1, String value2) {
            addCriterion("EXTERNAL_REMARK not between", value1, value2, "externalRemark");
            return (Criteria) this;
        }

        public Criteria andTemperatureIsNull() {
            addCriterion("TEMPERATURE is null");
            return (Criteria) this;
        }

        public Criteria andTemperatureIsNotNull() {
            addCriterion("TEMPERATURE is not null");
            return (Criteria) this;
        }

        public Criteria andTemperatureEqualTo(String value) {
            addCriterion("TEMPERATURE =", value, "temperature");
            return (Criteria) this;
        }

        public Criteria andTemperatureNotEqualTo(String value) {
            addCriterion("TEMPERATURE <>", value, "temperature");
            return (Criteria) this;
        }

        public Criteria andTemperatureGreaterThan(String value) {
            addCriterion("TEMPERATURE >", value, "temperature");
            return (Criteria) this;
        }

        public Criteria andTemperatureGreaterThanOrEqualTo(String value) {
            addCriterion("TEMPERATURE >=", value, "temperature");
            return (Criteria) this;
        }

        public Criteria andTemperatureLessThan(String value) {
            addCriterion("TEMPERATURE <", value, "temperature");
            return (Criteria) this;
        }

        public Criteria andTemperatureLessThanOrEqualTo(String value) {
            addCriterion("TEMPERATURE <=", value, "temperature");
            return (Criteria) this;
        }

        public Criteria andTemperatureLike(String value) {
            addCriterion("TEMPERATURE like", value, "temperature");
            return (Criteria) this;
        }

        public Criteria andTemperatureNotLike(String value) {
            addCriterion("TEMPERATURE not like", value, "temperature");
            return (Criteria) this;
        }

        public Criteria andTemperatureIn(List<String> values) {
            addCriterion("TEMPERATURE in", values, "temperature");
            return (Criteria) this;
        }

        public Criteria andTemperatureNotIn(List<String> values) {
            addCriterion("TEMPERATURE not in", values, "temperature");
            return (Criteria) this;
        }

        public Criteria andTemperatureBetween(String value1, String value2) {
            addCriterion("TEMPERATURE between", value1, value2, "temperature");
            return (Criteria) this;
        }

        public Criteria andTemperatureNotBetween(String value1, String value2) {
            addCriterion("TEMPERATURE not between", value1, value2, "temperature");
            return (Criteria) this;
        }

        public Criteria andHumidityIsNull() {
            addCriterion("HUMIDITY is null");
            return (Criteria) this;
        }

        public Criteria andHumidityIsNotNull() {
            addCriterion("HUMIDITY is not null");
            return (Criteria) this;
        }

        public Criteria andHumidityEqualTo(String value) {
            addCriterion("HUMIDITY =", value, "humidity");
            return (Criteria) this;
        }

        public Criteria andHumidityNotEqualTo(String value) {
            addCriterion("HUMIDITY <>", value, "humidity");
            return (Criteria) this;
        }

        public Criteria andHumidityGreaterThan(String value) {
            addCriterion("HUMIDITY >", value, "humidity");
            return (Criteria) this;
        }

        public Criteria andHumidityGreaterThanOrEqualTo(String value) {
            addCriterion("HUMIDITY >=", value, "humidity");
            return (Criteria) this;
        }

        public Criteria andHumidityLessThan(String value) {
            addCriterion("HUMIDITY <", value, "humidity");
            return (Criteria) this;
        }

        public Criteria andHumidityLessThanOrEqualTo(String value) {
            addCriterion("HUMIDITY <=", value, "humidity");
            return (Criteria) this;
        }

        public Criteria andHumidityLike(String value) {
            addCriterion("HUMIDITY like", value, "humidity");
            return (Criteria) this;
        }

        public Criteria andHumidityNotLike(String value) {
            addCriterion("HUMIDITY not like", value, "humidity");
            return (Criteria) this;
        }

        public Criteria andHumidityIn(List<String> values) {
            addCriterion("HUMIDITY in", values, "humidity");
            return (Criteria) this;
        }

        public Criteria andHumidityNotIn(List<String> values) {
            addCriterion("HUMIDITY not in", values, "humidity");
            return (Criteria) this;
        }

        public Criteria andHumidityBetween(String value1, String value2) {
            addCriterion("HUMIDITY between", value1, value2, "humidity");
            return (Criteria) this;
        }

        public Criteria andHumidityNotBetween(String value1, String value2) {
            addCriterion("HUMIDITY not between", value1, value2, "humidity");
            return (Criteria) this;
        }

        public Criteria andGoodsDesIsNull() {
            addCriterion("GOODS_DES is null");
            return (Criteria) this;
        }

        public Criteria andGoodsDesIsNotNull() {
            addCriterion("GOODS_DES is not null");
            return (Criteria) this;
        }

        public Criteria andGoodsDesEqualTo(String value) {
            addCriterion("GOODS_DES =", value, "goodsDes");
            return (Criteria) this;
        }

        public Criteria andGoodsDesNotEqualTo(String value) {
            addCriterion("GOODS_DES <>", value, "goodsDes");
            return (Criteria) this;
        }

        public Criteria andGoodsDesGreaterThan(String value) {
            addCriterion("GOODS_DES >", value, "goodsDes");
            return (Criteria) this;
        }

        public Criteria andGoodsDesGreaterThanOrEqualTo(String value) {
            addCriterion("GOODS_DES >=", value, "goodsDes");
            return (Criteria) this;
        }

        public Criteria andGoodsDesLessThan(String value) {
            addCriterion("GOODS_DES <", value, "goodsDes");
            return (Criteria) this;
        }

        public Criteria andGoodsDesLessThanOrEqualTo(String value) {
            addCriterion("GOODS_DES <=", value, "goodsDes");
            return (Criteria) this;
        }

        public Criteria andGoodsDesLike(String value) {
            addCriterion("GOODS_DES like", value, "goodsDes");
            return (Criteria) this;
        }

        public Criteria andGoodsDesNotLike(String value) {
            addCriterion("GOODS_DES not like", value, "goodsDes");
            return (Criteria) this;
        }

        public Criteria andGoodsDesIn(List<String> values) {
            addCriterion("GOODS_DES in", values, "goodsDes");
            return (Criteria) this;
        }

        public Criteria andGoodsDesNotIn(List<String> values) {
            addCriterion("GOODS_DES not in", values, "goodsDes");
            return (Criteria) this;
        }

        public Criteria andGoodsDesBetween(String value1, String value2) {
            addCriterion("GOODS_DES between", value1, value2, "goodsDes");
            return (Criteria) this;
        }

        public Criteria andGoodsDesNotBetween(String value1, String value2) {
            addCriterion("GOODS_DES not between", value1, value2, "goodsDes");
            return (Criteria) this;
        }

        public Criteria andPackingIsNull() {
            addCriterion("PACKING is null");
            return (Criteria) this;
        }

        public Criteria andPackingIsNotNull() {
            addCriterion("PACKING is not null");
            return (Criteria) this;
        }

        public Criteria andPackingEqualTo(String value) {
            addCriterion("PACKING =", value, "packing");
            return (Criteria) this;
        }

        public Criteria andPackingNotEqualTo(String value) {
            addCriterion("PACKING <>", value, "packing");
            return (Criteria) this;
        }

        public Criteria andPackingGreaterThan(String value) {
            addCriterion("PACKING >", value, "packing");
            return (Criteria) this;
        }

        public Criteria andPackingGreaterThanOrEqualTo(String value) {
            addCriterion("PACKING >=", value, "packing");
            return (Criteria) this;
        }

        public Criteria andPackingLessThan(String value) {
            addCriterion("PACKING <", value, "packing");
            return (Criteria) this;
        }

        public Criteria andPackingLessThanOrEqualTo(String value) {
            addCriterion("PACKING <=", value, "packing");
            return (Criteria) this;
        }

        public Criteria andPackingLike(String value) {
            addCriterion("PACKING like", value, "packing");
            return (Criteria) this;
        }

        public Criteria andPackingNotLike(String value) {
            addCriterion("PACKING not like", value, "packing");
            return (Criteria) this;
        }

        public Criteria andPackingIn(List<String> values) {
            addCriterion("PACKING in", values, "packing");
            return (Criteria) this;
        }

        public Criteria andPackingNotIn(List<String> values) {
            addCriterion("PACKING not in", values, "packing");
            return (Criteria) this;
        }

        public Criteria andPackingBetween(String value1, String value2) {
            addCriterion("PACKING between", value1, value2, "packing");
            return (Criteria) this;
        }

        public Criteria andPackingNotBetween(String value1, String value2) {
            addCriterion("PACKING not between", value1, value2, "packing");
            return (Criteria) this;
        }

        public Criteria andSpecificationIsNull() {
            addCriterion("SPECIFICATION is null");
            return (Criteria) this;
        }

        public Criteria andSpecificationIsNotNull() {
            addCriterion("SPECIFICATION is not null");
            return (Criteria) this;
        }

        public Criteria andSpecificationEqualTo(String value) {
            addCriterion("SPECIFICATION =", value, "specification");
            return (Criteria) this;
        }

        public Criteria andSpecificationNotEqualTo(String value) {
            addCriterion("SPECIFICATION <>", value, "specification");
            return (Criteria) this;
        }

        public Criteria andSpecificationGreaterThan(String value) {
            addCriterion("SPECIFICATION >", value, "specification");
            return (Criteria) this;
        }

        public Criteria andSpecificationGreaterThanOrEqualTo(String value) {
            addCriterion("SPECIFICATION >=", value, "specification");
            return (Criteria) this;
        }

        public Criteria andSpecificationLessThan(String value) {
            addCriterion("SPECIFICATION <", value, "specification");
            return (Criteria) this;
        }

        public Criteria andSpecificationLessThanOrEqualTo(String value) {
            addCriterion("SPECIFICATION <=", value, "specification");
            return (Criteria) this;
        }

        public Criteria andSpecificationLike(String value) {
            addCriterion("SPECIFICATION like", value, "specification");
            return (Criteria) this;
        }

        public Criteria andSpecificationNotLike(String value) {
            addCriterion("SPECIFICATION not like", value, "specification");
            return (Criteria) this;
        }

        public Criteria andSpecificationIn(List<String> values) {
            addCriterion("SPECIFICATION in", values, "specification");
            return (Criteria) this;
        }

        public Criteria andSpecificationNotIn(List<String> values) {
            addCriterion("SPECIFICATION not in", values, "specification");
            return (Criteria) this;
        }

        public Criteria andSpecificationBetween(String value1, String value2) {
            addCriterion("SPECIFICATION between", value1, value2, "specification");
            return (Criteria) this;
        }

        public Criteria andSpecificationNotBetween(String value1, String value2) {
            addCriterion("SPECIFICATION not between", value1, value2, "specification");
            return (Criteria) this;
        }

        public Criteria andVehicleNoLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_NO) like", value.toUpperCase(), "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleStatusLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_STATUS) like", value.toUpperCase(), "vehicleStatus");
            return (Criteria) this;
        }

        public Criteria andRatedTonLikeInsensitive(String value) {
            addCriterion("upper(RATED_TON) like", value.toUpperCase(), "ratedTon");
            return (Criteria) this;
        }

        public Criteria andDriverCodeLikeInsensitive(String value) {
            addCriterion("upper(DRIVER_CODE) like", value.toUpperCase(), "driverCode");
            return (Criteria) this;
        }

        public Criteria andDriverNameLikeInsensitive(String value) {
            addCriterion("upper(DRIVER_NAME) like", value.toUpperCase(), "driverName");
            return (Criteria) this;
        }

        public Criteria andClientCodeLikeInsensitive(String value) {
            addCriterion("upper(CLIENT_CODE) like", value.toUpperCase(), "clientCode");
            return (Criteria) this;
        }

        public Criteria andClientNameLikeInsensitive(String value) {
            addCriterion("upper(CLIENT_NAME) like", value.toUpperCase(), "clientName");
            return (Criteria) this;
        }

        public Criteria andStartFromLikeInsensitive(String value) {
            addCriterion("upper(START_FROM) like", value.toUpperCase(), "startFrom");
            return (Criteria) this;
        }

        public Criteria andIsOutsideLikeInsensitive(String value) {
            addCriterion("upper(IS_OUTSIDE) like", value.toUpperCase(), "isOutside");
            return (Criteria) this;
        }

        public Criteria andIsTrayLikeInsensitive(String value) {
            addCriterion("upper(IS_TRAY) like", value.toUpperCase(), "isTray");
            return (Criteria) this;
        }

        public Criteria andIsCarryLikeInsensitive(String value) {
            addCriterion("upper(IS_CARRY) like", value.toUpperCase(), "isCarry");
            return (Criteria) this;
        }

        public Criteria andRealMileageLikeInsensitive(String value) {
            addCriterion("upper(REAL_MILEAGE) like", value.toUpperCase(), "realMileage");
            return (Criteria) this;
        }

        public Criteria andRealTonLikeInsensitive(String value) {
            addCriterion("upper(REAL_TON) like", value.toUpperCase(), "realTon");
            return (Criteria) this;
        }

        public Criteria andRealPieceLikeInsensitive(String value) {
            addCriterion("upper(REAL_PIECE) like", value.toUpperCase(), "realPiece");
            return (Criteria) this;
        }

        public Criteria andOutputValueLikeInsensitive(String value) {
            addCriterion("upper(OUTPUT_VALUE) like", value.toUpperCase(), "outputValue");
            return (Criteria) this;
        }

        public Criteria andOutputFromLikeInsensitive(String value) {
            addCriterion("upper(OUTPUT_FROM) like", value.toUpperCase(), "outputFrom");
            return (Criteria) this;
        }

        public Criteria andTaskLikeInsensitive(String value) {
            addCriterion("upper(TASK) like", value.toUpperCase(), "task");
            return (Criteria) this;
        }

        public Criteria andIsBackLikeInsensitive(String value) {
            addCriterion("upper(IS_BACK) like", value.toUpperCase(), "isBack");
            return (Criteria) this;
        }

        public Criteria andRemarkLikeInsensitive(String value) {
            addCriterion("upper(REMARK) like", value.toUpperCase(), "remark");
            return (Criteria) this;
        }

        public Criteria andSelfCodeLikeInsensitive(String value) {
            addCriterion("upper(SELF_CODE) like", value.toUpperCase(), "selfCode");
            return (Criteria) this;
        }

        public Criteria andBusinessCompanyLikeInsensitive(String value) {
            addCriterion("upper(BUSINESS_COMPANY) like", value.toUpperCase(), "businessCompany");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_TYPE) like", value.toUpperCase(), "vehicleType");
            return (Criteria) this;
        }

        public Criteria andSingleDoubleLikeInsensitive(String value) {
            addCriterion("upper(SINGLE_DOUBLE) like", value.toUpperCase(), "singleDouble");
            return (Criteria) this;
        }

        public Criteria andAssistantLikeInsensitive(String value) {
            addCriterion("upper(ASSISTANT) like", value.toUpperCase(), "assistant");
            return (Criteria) this;
        }

        public Criteria andTransportCompanyLikeInsensitive(String value) {
            addCriterion("upper(TRANSPORT_COMPANY) like", value.toUpperCase(), "transportCompany");
            return (Criteria) this;
        }

        public Criteria andDriverTelLikeInsensitive(String value) {
            addCriterion("upper(DRIVER_TEL) like", value.toUpperCase(), "driverTel");
            return (Criteria) this;
        }

        public Criteria andClientEmailLikeInsensitive(String value) {
            addCriterion("upper(CLIENT_EMAIL) like", value.toUpperCase(), "clientEmail");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeLikeInsensitive(String value) {
            addCriterion("upper(BUSINESS_TYPE) like", value.toUpperCase(), "businessType");
            return (Criteria) this;
        }

        public Criteria andCheckSignLikeInsensitive(String value) {
            addCriterion("upper(CHECK_SIGN) like", value.toUpperCase(), "checkSign");
            return (Criteria) this;
        }

        public Criteria andExternalRemarkLikeInsensitive(String value) {
            addCriterion("upper(EXTERNAL_REMARK) like", value.toUpperCase(), "externalRemark");
            return (Criteria) this;
        }

        public Criteria andTemperatureLikeInsensitive(String value) {
            addCriterion("upper(TEMPERATURE) like", value.toUpperCase(), "temperature");
            return (Criteria) this;
        }

        public Criteria andHumidityLikeInsensitive(String value) {
            addCriterion("upper(HUMIDITY) like", value.toUpperCase(), "humidity");
            return (Criteria) this;
        }

        public Criteria andGoodsDesLikeInsensitive(String value) {
            addCriterion("upper(GOODS_DES) like", value.toUpperCase(), "goodsDes");
            return (Criteria) this;
        }

        public Criteria andPackingLikeInsensitive(String value) {
            addCriterion("upper(PACKING) like", value.toUpperCase(), "packing");
            return (Criteria) this;
        }

        public Criteria andSpecificationLikeInsensitive(String value) {
            addCriterion("upper(SPECIFICATION) like", value.toUpperCase(), "specification");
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