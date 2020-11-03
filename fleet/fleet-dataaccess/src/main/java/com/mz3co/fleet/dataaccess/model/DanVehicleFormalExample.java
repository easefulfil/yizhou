package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class DanVehicleFormalExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public DanVehicleFormalExample() {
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

        public Criteria andFleetNameIsNull() {
            addCriterion("FLEET_NAME is null");
            return (Criteria) this;
        }

        public Criteria andFleetNameIsNotNull() {
            addCriterion("FLEET_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andFleetNameEqualTo(String value) {
            addCriterion("FLEET_NAME =", value, "fleetName");
            return (Criteria) this;
        }

        public Criteria andFleetNameNotEqualTo(String value) {
            addCriterion("FLEET_NAME <>", value, "fleetName");
            return (Criteria) this;
        }

        public Criteria andFleetNameGreaterThan(String value) {
            addCriterion("FLEET_NAME >", value, "fleetName");
            return (Criteria) this;
        }

        public Criteria andFleetNameGreaterThanOrEqualTo(String value) {
            addCriterion("FLEET_NAME >=", value, "fleetName");
            return (Criteria) this;
        }

        public Criteria andFleetNameLessThan(String value) {
            addCriterion("FLEET_NAME <", value, "fleetName");
            return (Criteria) this;
        }

        public Criteria andFleetNameLessThanOrEqualTo(String value) {
            addCriterion("FLEET_NAME <=", value, "fleetName");
            return (Criteria) this;
        }

        public Criteria andFleetNameLike(String value) {
            addCriterion("FLEET_NAME like", value, "fleetName");
            return (Criteria) this;
        }

        public Criteria andFleetNameNotLike(String value) {
            addCriterion("FLEET_NAME not like", value, "fleetName");
            return (Criteria) this;
        }

        public Criteria andFleetNameIn(List<String> values) {
            addCriterion("FLEET_NAME in", values, "fleetName");
            return (Criteria) this;
        }

        public Criteria andFleetNameNotIn(List<String> values) {
            addCriterion("FLEET_NAME not in", values, "fleetName");
            return (Criteria) this;
        }

        public Criteria andFleetNameBetween(String value1, String value2) {
            addCriterion("FLEET_NAME between", value1, value2, "fleetName");
            return (Criteria) this;
        }

        public Criteria andFleetNameNotBetween(String value1, String value2) {
            addCriterion("FLEET_NAME not between", value1, value2, "fleetName");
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

        public Criteria andDriverTelIsNull() {
            addCriterion("DRIVER_TEL is null");
            return (Criteria) this;
        }

        public Criteria andDriverTelIsNotNull() {
            addCriterion("DRIVER_TEL is not null");
            return (Criteria) this;
        }

        public Criteria andDriverTelEqualTo(Long value) {
            addCriterion("DRIVER_TEL =", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelNotEqualTo(Long value) {
            addCriterion("DRIVER_TEL <>", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelGreaterThan(Long value) {
            addCriterion("DRIVER_TEL >", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelGreaterThanOrEqualTo(Long value) {
            addCriterion("DRIVER_TEL >=", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelLessThan(Long value) {
            addCriterion("DRIVER_TEL <", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelLessThanOrEqualTo(Long value) {
            addCriterion("DRIVER_TEL <=", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelIn(List<Long> values) {
            addCriterion("DRIVER_TEL in", values, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelNotIn(List<Long> values) {
            addCriterion("DRIVER_TEL not in", values, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelBetween(Long value1, Long value2) {
            addCriterion("DRIVER_TEL between", value1, value2, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelNotBetween(Long value1, Long value2) {
            addCriterion("DRIVER_TEL not between", value1, value2, "driverTel");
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

        public Criteria andClientTelIsNull() {
            addCriterion("CLIENT_TEL is null");
            return (Criteria) this;
        }

        public Criteria andClientTelIsNotNull() {
            addCriterion("CLIENT_TEL is not null");
            return (Criteria) this;
        }

        public Criteria andClientTelEqualTo(String value) {
            addCriterion("CLIENT_TEL =", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelNotEqualTo(String value) {
            addCriterion("CLIENT_TEL <>", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelGreaterThan(String value) {
            addCriterion("CLIENT_TEL >", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelGreaterThanOrEqualTo(String value) {
            addCriterion("CLIENT_TEL >=", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelLessThan(String value) {
            addCriterion("CLIENT_TEL <", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelLessThanOrEqualTo(String value) {
            addCriterion("CLIENT_TEL <=", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelLike(String value) {
            addCriterion("CLIENT_TEL like", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelNotLike(String value) {
            addCriterion("CLIENT_TEL not like", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelIn(List<String> values) {
            addCriterion("CLIENT_TEL in", values, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelNotIn(List<String> values) {
            addCriterion("CLIENT_TEL not in", values, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelBetween(String value1, String value2) {
            addCriterion("CLIENT_TEL between", value1, value2, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelNotBetween(String value1, String value2) {
            addCriterion("CLIENT_TEL not between", value1, value2, "clientTel");
            return (Criteria) this;
        }

        public Criteria andBillNoIsNull() {
            addCriterion("BILL_NO is null");
            return (Criteria) this;
        }

        public Criteria andBillNoIsNotNull() {
            addCriterion("BILL_NO is not null");
            return (Criteria) this;
        }

        public Criteria andBillNoEqualTo(String value) {
            addCriterion("BILL_NO =", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoNotEqualTo(String value) {
            addCriterion("BILL_NO <>", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoGreaterThan(String value) {
            addCriterion("BILL_NO >", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoGreaterThanOrEqualTo(String value) {
            addCriterion("BILL_NO >=", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoLessThan(String value) {
            addCriterion("BILL_NO <", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoLessThanOrEqualTo(String value) {
            addCriterion("BILL_NO <=", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoLike(String value) {
            addCriterion("BILL_NO like", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoNotLike(String value) {
            addCriterion("BILL_NO not like", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoIn(List<String> values) {
            addCriterion("BILL_NO in", values, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoNotIn(List<String> values) {
            addCriterion("BILL_NO not in", values, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoBetween(String value1, String value2) {
            addCriterion("BILL_NO between", value1, value2, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoNotBetween(String value1, String value2) {
            addCriterion("BILL_NO not between", value1, value2, "billNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoIsNull() {
            addCriterion("BOX_NO is null");
            return (Criteria) this;
        }

        public Criteria andBoxNoIsNotNull() {
            addCriterion("BOX_NO is not null");
            return (Criteria) this;
        }

        public Criteria andBoxNoEqualTo(String value) {
            addCriterion("BOX_NO =", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoNotEqualTo(String value) {
            addCriterion("BOX_NO <>", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoGreaterThan(String value) {
            addCriterion("BOX_NO >", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoGreaterThanOrEqualTo(String value) {
            addCriterion("BOX_NO >=", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoLessThan(String value) {
            addCriterion("BOX_NO <", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoLessThanOrEqualTo(String value) {
            addCriterion("BOX_NO <=", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoLike(String value) {
            addCriterion("BOX_NO like", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoNotLike(String value) {
            addCriterion("BOX_NO not like", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoIn(List<String> values) {
            addCriterion("BOX_NO in", values, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoNotIn(List<String> values) {
            addCriterion("BOX_NO not in", values, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoBetween(String value1, String value2) {
            addCriterion("BOX_NO between", value1, value2, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoNotBetween(String value1, String value2) {
            addCriterion("BOX_NO not between", value1, value2, "boxNo");
            return (Criteria) this;
        }

        public Criteria andSealNoIsNull() {
            addCriterion("SEAL_NO is null");
            return (Criteria) this;
        }

        public Criteria andSealNoIsNotNull() {
            addCriterion("SEAL_NO is not null");
            return (Criteria) this;
        }

        public Criteria andSealNoEqualTo(String value) {
            addCriterion("SEAL_NO =", value, "sealNo");
            return (Criteria) this;
        }

        public Criteria andSealNoNotEqualTo(String value) {
            addCriterion("SEAL_NO <>", value, "sealNo");
            return (Criteria) this;
        }

        public Criteria andSealNoGreaterThan(String value) {
            addCriterion("SEAL_NO >", value, "sealNo");
            return (Criteria) this;
        }

        public Criteria andSealNoGreaterThanOrEqualTo(String value) {
            addCriterion("SEAL_NO >=", value, "sealNo");
            return (Criteria) this;
        }

        public Criteria andSealNoLessThan(String value) {
            addCriterion("SEAL_NO <", value, "sealNo");
            return (Criteria) this;
        }

        public Criteria andSealNoLessThanOrEqualTo(String value) {
            addCriterion("SEAL_NO <=", value, "sealNo");
            return (Criteria) this;
        }

        public Criteria andSealNoLike(String value) {
            addCriterion("SEAL_NO like", value, "sealNo");
            return (Criteria) this;
        }

        public Criteria andSealNoNotLike(String value) {
            addCriterion("SEAL_NO not like", value, "sealNo");
            return (Criteria) this;
        }

        public Criteria andSealNoIn(List<String> values) {
            addCriterion("SEAL_NO in", values, "sealNo");
            return (Criteria) this;
        }

        public Criteria andSealNoNotIn(List<String> values) {
            addCriterion("SEAL_NO not in", values, "sealNo");
            return (Criteria) this;
        }

        public Criteria andSealNoBetween(String value1, String value2) {
            addCriterion("SEAL_NO between", value1, value2, "sealNo");
            return (Criteria) this;
        }

        public Criteria andSealNoNotBetween(String value1, String value2) {
            addCriterion("SEAL_NO not between", value1, value2, "sealNo");
            return (Criteria) this;
        }

        public Criteria andBoxTypeIsNull() {
            addCriterion("BOX_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andBoxTypeIsNotNull() {
            addCriterion("BOX_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andBoxTypeEqualTo(String value) {
            addCriterion("BOX_TYPE =", value, "boxType");
            return (Criteria) this;
        }

        public Criteria andBoxTypeNotEqualTo(String value) {
            addCriterion("BOX_TYPE <>", value, "boxType");
            return (Criteria) this;
        }

        public Criteria andBoxTypeGreaterThan(String value) {
            addCriterion("BOX_TYPE >", value, "boxType");
            return (Criteria) this;
        }

        public Criteria andBoxTypeGreaterThanOrEqualTo(String value) {
            addCriterion("BOX_TYPE >=", value, "boxType");
            return (Criteria) this;
        }

        public Criteria andBoxTypeLessThan(String value) {
            addCriterion("BOX_TYPE <", value, "boxType");
            return (Criteria) this;
        }

        public Criteria andBoxTypeLessThanOrEqualTo(String value) {
            addCriterion("BOX_TYPE <=", value, "boxType");
            return (Criteria) this;
        }

        public Criteria andBoxTypeLike(String value) {
            addCriterion("BOX_TYPE like", value, "boxType");
            return (Criteria) this;
        }

        public Criteria andBoxTypeNotLike(String value) {
            addCriterion("BOX_TYPE not like", value, "boxType");
            return (Criteria) this;
        }

        public Criteria andBoxTypeIn(List<String> values) {
            addCriterion("BOX_TYPE in", values, "boxType");
            return (Criteria) this;
        }

        public Criteria andBoxTypeNotIn(List<String> values) {
            addCriterion("BOX_TYPE not in", values, "boxType");
            return (Criteria) this;
        }

        public Criteria andBoxTypeBetween(String value1, String value2) {
            addCriterion("BOX_TYPE between", value1, value2, "boxType");
            return (Criteria) this;
        }

        public Criteria andBoxTypeNotBetween(String value1, String value2) {
            addCriterion("BOX_TYPE not between", value1, value2, "boxType");
            return (Criteria) this;
        }

        public Criteria andClosingDateIsNull() {
            addCriterion("CLOSING_DATE is null");
            return (Criteria) this;
        }

        public Criteria andClosingDateIsNotNull() {
            addCriterion("CLOSING_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andClosingDateEqualTo(Date value) {
            addCriterionForJDBCDate("CLOSING_DATE =", value, "closingDate");
            return (Criteria) this;
        }

        public Criteria andClosingDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("CLOSING_DATE <>", value, "closingDate");
            return (Criteria) this;
        }

        public Criteria andClosingDateGreaterThan(Date value) {
            addCriterionForJDBCDate("CLOSING_DATE >", value, "closingDate");
            return (Criteria) this;
        }

        public Criteria andClosingDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("CLOSING_DATE >=", value, "closingDate");
            return (Criteria) this;
        }

        public Criteria andClosingDateLessThan(Date value) {
            addCriterionForJDBCDate("CLOSING_DATE <", value, "closingDate");
            return (Criteria) this;
        }

        public Criteria andClosingDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("CLOSING_DATE <=", value, "closingDate");
            return (Criteria) this;
        }

        public Criteria andClosingDateIn(List<Date> values) {
            addCriterionForJDBCDate("CLOSING_DATE in", values, "closingDate");
            return (Criteria) this;
        }

        public Criteria andClosingDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("CLOSING_DATE not in", values, "closingDate");
            return (Criteria) this;
        }

        public Criteria andClosingDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("CLOSING_DATE between", value1, value2, "closingDate");
            return (Criteria) this;
        }

        public Criteria andClosingDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("CLOSING_DATE not between", value1, value2, "closingDate");
            return (Criteria) this;
        }

        public Criteria andReachTimeIsNull() {
            addCriterion("REACH_TIME is null");
            return (Criteria) this;
        }

        public Criteria andReachTimeIsNotNull() {
            addCriterion("REACH_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andReachTimeEqualTo(String value) {
            addCriterion("REACH_TIME =", value, "reachTime");
            return (Criteria) this;
        }

        public Criteria andReachTimeNotEqualTo(String value) {
            addCriterion("REACH_TIME <>", value, "reachTime");
            return (Criteria) this;
        }

        public Criteria andReachTimeGreaterThan(String value) {
            addCriterion("REACH_TIME >", value, "reachTime");
            return (Criteria) this;
        }

        public Criteria andReachTimeGreaterThanOrEqualTo(String value) {
            addCriterion("REACH_TIME >=", value, "reachTime");
            return (Criteria) this;
        }

        public Criteria andReachTimeLessThan(String value) {
            addCriterion("REACH_TIME <", value, "reachTime");
            return (Criteria) this;
        }

        public Criteria andReachTimeLessThanOrEqualTo(String value) {
            addCriterion("REACH_TIME <=", value, "reachTime");
            return (Criteria) this;
        }

        public Criteria andReachTimeLike(String value) {
            addCriterion("REACH_TIME like", value, "reachTime");
            return (Criteria) this;
        }

        public Criteria andReachTimeNotLike(String value) {
            addCriterion("REACH_TIME not like", value, "reachTime");
            return (Criteria) this;
        }

        public Criteria andReachTimeIn(List<String> values) {
            addCriterion("REACH_TIME in", values, "reachTime");
            return (Criteria) this;
        }

        public Criteria andReachTimeNotIn(List<String> values) {
            addCriterion("REACH_TIME not in", values, "reachTime");
            return (Criteria) this;
        }

        public Criteria andReachTimeBetween(String value1, String value2) {
            addCriterion("REACH_TIME between", value1, value2, "reachTime");
            return (Criteria) this;
        }

        public Criteria andReachTimeNotBetween(String value1, String value2) {
            addCriterion("REACH_TIME not between", value1, value2, "reachTime");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeIsNull() {
            addCriterion("LEAVE_TIME is null");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeIsNotNull() {
            addCriterion("LEAVE_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeEqualTo(String value) {
            addCriterion("LEAVE_TIME =", value, "leaveTime");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeNotEqualTo(String value) {
            addCriterion("LEAVE_TIME <>", value, "leaveTime");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeGreaterThan(String value) {
            addCriterion("LEAVE_TIME >", value, "leaveTime");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeGreaterThanOrEqualTo(String value) {
            addCriterion("LEAVE_TIME >=", value, "leaveTime");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeLessThan(String value) {
            addCriterion("LEAVE_TIME <", value, "leaveTime");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeLessThanOrEqualTo(String value) {
            addCriterion("LEAVE_TIME <=", value, "leaveTime");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeLike(String value) {
            addCriterion("LEAVE_TIME like", value, "leaveTime");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeNotLike(String value) {
            addCriterion("LEAVE_TIME not like", value, "leaveTime");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeIn(List<String> values) {
            addCriterion("LEAVE_TIME in", values, "leaveTime");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeNotIn(List<String> values) {
            addCriterion("LEAVE_TIME not in", values, "leaveTime");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeBetween(String value1, String value2) {
            addCriterion("LEAVE_TIME between", value1, value2, "leaveTime");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeNotBetween(String value1, String value2) {
            addCriterion("LEAVE_TIME not between", value1, value2, "leaveTime");
            return (Criteria) this;
        }

        public Criteria andEntryTimeIsNull() {
            addCriterion("ENTRY_TIME is null");
            return (Criteria) this;
        }

        public Criteria andEntryTimeIsNotNull() {
            addCriterion("ENTRY_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andEntryTimeEqualTo(String value) {
            addCriterion("ENTRY_TIME =", value, "entryTime");
            return (Criteria) this;
        }

        public Criteria andEntryTimeNotEqualTo(String value) {
            addCriterion("ENTRY_TIME <>", value, "entryTime");
            return (Criteria) this;
        }

        public Criteria andEntryTimeGreaterThan(String value) {
            addCriterion("ENTRY_TIME >", value, "entryTime");
            return (Criteria) this;
        }

        public Criteria andEntryTimeGreaterThanOrEqualTo(String value) {
            addCriterion("ENTRY_TIME >=", value, "entryTime");
            return (Criteria) this;
        }

        public Criteria andEntryTimeLessThan(String value) {
            addCriterion("ENTRY_TIME <", value, "entryTime");
            return (Criteria) this;
        }

        public Criteria andEntryTimeLessThanOrEqualTo(String value) {
            addCriterion("ENTRY_TIME <=", value, "entryTime");
            return (Criteria) this;
        }

        public Criteria andEntryTimeLike(String value) {
            addCriterion("ENTRY_TIME like", value, "entryTime");
            return (Criteria) this;
        }

        public Criteria andEntryTimeNotLike(String value) {
            addCriterion("ENTRY_TIME not like", value, "entryTime");
            return (Criteria) this;
        }

        public Criteria andEntryTimeIn(List<String> values) {
            addCriterion("ENTRY_TIME in", values, "entryTime");
            return (Criteria) this;
        }

        public Criteria andEntryTimeNotIn(List<String> values) {
            addCriterion("ENTRY_TIME not in", values, "entryTime");
            return (Criteria) this;
        }

        public Criteria andEntryTimeBetween(String value1, String value2) {
            addCriterion("ENTRY_TIME between", value1, value2, "entryTime");
            return (Criteria) this;
        }

        public Criteria andEntryTimeNotBetween(String value1, String value2) {
            addCriterion("ENTRY_TIME not between", value1, value2, "entryTime");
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

        public Criteria andFactoryTelIsNull() {
            addCriterion("FACTORY_TEL is null");
            return (Criteria) this;
        }

        public Criteria andFactoryTelIsNotNull() {
            addCriterion("FACTORY_TEL is not null");
            return (Criteria) this;
        }

        public Criteria andFactoryTelEqualTo(Long value) {
            addCriterion("FACTORY_TEL =", value, "factoryTel");
            return (Criteria) this;
        }

        public Criteria andFactoryTelNotEqualTo(Long value) {
            addCriterion("FACTORY_TEL <>", value, "factoryTel");
            return (Criteria) this;
        }

        public Criteria andFactoryTelGreaterThan(Long value) {
            addCriterion("FACTORY_TEL >", value, "factoryTel");
            return (Criteria) this;
        }

        public Criteria andFactoryTelGreaterThanOrEqualTo(Long value) {
            addCriterion("FACTORY_TEL >=", value, "factoryTel");
            return (Criteria) this;
        }

        public Criteria andFactoryTelLessThan(Long value) {
            addCriterion("FACTORY_TEL <", value, "factoryTel");
            return (Criteria) this;
        }

        public Criteria andFactoryTelLessThanOrEqualTo(Long value) {
            addCriterion("FACTORY_TEL <=", value, "factoryTel");
            return (Criteria) this;
        }

        public Criteria andFactoryTelIn(List<Long> values) {
            addCriterion("FACTORY_TEL in", values, "factoryTel");
            return (Criteria) this;
        }

        public Criteria andFactoryTelNotIn(List<Long> values) {
            addCriterion("FACTORY_TEL not in", values, "factoryTel");
            return (Criteria) this;
        }

        public Criteria andFactoryTelBetween(Long value1, Long value2) {
            addCriterion("FACTORY_TEL between", value1, value2, "factoryTel");
            return (Criteria) this;
        }

        public Criteria andFactoryTelNotBetween(Long value1, Long value2) {
            addCriterion("FACTORY_TEL not between", value1, value2, "factoryTel");
            return (Criteria) this;
        }

        public Criteria andWhiteConIsNull() {
            addCriterion("WHITE_CON is null");
            return (Criteria) this;
        }

        public Criteria andWhiteConIsNotNull() {
            addCriterion("WHITE_CON is not null");
            return (Criteria) this;
        }

        public Criteria andWhiteConEqualTo(String value) {
            addCriterion("WHITE_CON =", value, "whiteCon");
            return (Criteria) this;
        }

        public Criteria andWhiteConNotEqualTo(String value) {
            addCriterion("WHITE_CON <>", value, "whiteCon");
            return (Criteria) this;
        }

        public Criteria andWhiteConGreaterThan(String value) {
            addCriterion("WHITE_CON >", value, "whiteCon");
            return (Criteria) this;
        }

        public Criteria andWhiteConGreaterThanOrEqualTo(String value) {
            addCriterion("WHITE_CON >=", value, "whiteCon");
            return (Criteria) this;
        }

        public Criteria andWhiteConLessThan(String value) {
            addCriterion("WHITE_CON <", value, "whiteCon");
            return (Criteria) this;
        }

        public Criteria andWhiteConLessThanOrEqualTo(String value) {
            addCriterion("WHITE_CON <=", value, "whiteCon");
            return (Criteria) this;
        }

        public Criteria andWhiteConLike(String value) {
            addCriterion("WHITE_CON like", value, "whiteCon");
            return (Criteria) this;
        }

        public Criteria andWhiteConNotLike(String value) {
            addCriterion("WHITE_CON not like", value, "whiteCon");
            return (Criteria) this;
        }

        public Criteria andWhiteConIn(List<String> values) {
            addCriterion("WHITE_CON in", values, "whiteCon");
            return (Criteria) this;
        }

        public Criteria andWhiteConNotIn(List<String> values) {
            addCriterion("WHITE_CON not in", values, "whiteCon");
            return (Criteria) this;
        }

        public Criteria andWhiteConBetween(String value1, String value2) {
            addCriterion("WHITE_CON between", value1, value2, "whiteCon");
            return (Criteria) this;
        }

        public Criteria andWhiteConNotBetween(String value1, String value2) {
            addCriterion("WHITE_CON not between", value1, value2, "whiteCon");
            return (Criteria) this;
        }

        public Criteria andVoyIsNull() {
            addCriterion("VOY is null");
            return (Criteria) this;
        }

        public Criteria andVoyIsNotNull() {
            addCriterion("VOY is not null");
            return (Criteria) this;
        }

        public Criteria andVoyEqualTo(String value) {
            addCriterion("VOY =", value, "voy");
            return (Criteria) this;
        }

        public Criteria andVoyNotEqualTo(String value) {
            addCriterion("VOY <>", value, "voy");
            return (Criteria) this;
        }

        public Criteria andVoyGreaterThan(String value) {
            addCriterion("VOY >", value, "voy");
            return (Criteria) this;
        }

        public Criteria andVoyGreaterThanOrEqualTo(String value) {
            addCriterion("VOY >=", value, "voy");
            return (Criteria) this;
        }

        public Criteria andVoyLessThan(String value) {
            addCriterion("VOY <", value, "voy");
            return (Criteria) this;
        }

        public Criteria andVoyLessThanOrEqualTo(String value) {
            addCriterion("VOY <=", value, "voy");
            return (Criteria) this;
        }

        public Criteria andVoyLike(String value) {
            addCriterion("VOY like", value, "voy");
            return (Criteria) this;
        }

        public Criteria andVoyNotLike(String value) {
            addCriterion("VOY not like", value, "voy");
            return (Criteria) this;
        }

        public Criteria andVoyIn(List<String> values) {
            addCriterion("VOY in", values, "voy");
            return (Criteria) this;
        }

        public Criteria andVoyNotIn(List<String> values) {
            addCriterion("VOY not in", values, "voy");
            return (Criteria) this;
        }

        public Criteria andVoyBetween(String value1, String value2) {
            addCriterion("VOY between", value1, value2, "voy");
            return (Criteria) this;
        }

        public Criteria andVoyNotBetween(String value1, String value2) {
            addCriterion("VOY not between", value1, value2, "voy");
            return (Criteria) this;
        }

        public Criteria andVesselIsNull() {
            addCriterion("VESSEL is null");
            return (Criteria) this;
        }

        public Criteria andVesselIsNotNull() {
            addCriterion("VESSEL is not null");
            return (Criteria) this;
        }

        public Criteria andVesselEqualTo(String value) {
            addCriterion("VESSEL =", value, "vessel");
            return (Criteria) this;
        }

        public Criteria andVesselNotEqualTo(String value) {
            addCriterion("VESSEL <>", value, "vessel");
            return (Criteria) this;
        }

        public Criteria andVesselGreaterThan(String value) {
            addCriterion("VESSEL >", value, "vessel");
            return (Criteria) this;
        }

        public Criteria andVesselGreaterThanOrEqualTo(String value) {
            addCriterion("VESSEL >=", value, "vessel");
            return (Criteria) this;
        }

        public Criteria andVesselLessThan(String value) {
            addCriterion("VESSEL <", value, "vessel");
            return (Criteria) this;
        }

        public Criteria andVesselLessThanOrEqualTo(String value) {
            addCriterion("VESSEL <=", value, "vessel");
            return (Criteria) this;
        }

        public Criteria andVesselLike(String value) {
            addCriterion("VESSEL like", value, "vessel");
            return (Criteria) this;
        }

        public Criteria andVesselNotLike(String value) {
            addCriterion("VESSEL not like", value, "vessel");
            return (Criteria) this;
        }

        public Criteria andVesselIn(List<String> values) {
            addCriterion("VESSEL in", values, "vessel");
            return (Criteria) this;
        }

        public Criteria andVesselNotIn(List<String> values) {
            addCriterion("VESSEL not in", values, "vessel");
            return (Criteria) this;
        }

        public Criteria andVesselBetween(String value1, String value2) {
            addCriterion("VESSEL between", value1, value2, "vessel");
            return (Criteria) this;
        }

        public Criteria andVesselNotBetween(String value1, String value2) {
            addCriterion("VESSEL not between", value1, value2, "vessel");
            return (Criteria) this;
        }

        public Criteria andEntryAddrIsNull() {
            addCriterion("ENTRY_ADDR is null");
            return (Criteria) this;
        }

        public Criteria andEntryAddrIsNotNull() {
            addCriterion("ENTRY_ADDR is not null");
            return (Criteria) this;
        }

        public Criteria andEntryAddrEqualTo(String value) {
            addCriterion("ENTRY_ADDR =", value, "entryAddr");
            return (Criteria) this;
        }

        public Criteria andEntryAddrNotEqualTo(String value) {
            addCriterion("ENTRY_ADDR <>", value, "entryAddr");
            return (Criteria) this;
        }

        public Criteria andEntryAddrGreaterThan(String value) {
            addCriterion("ENTRY_ADDR >", value, "entryAddr");
            return (Criteria) this;
        }

        public Criteria andEntryAddrGreaterThanOrEqualTo(String value) {
            addCriterion("ENTRY_ADDR >=", value, "entryAddr");
            return (Criteria) this;
        }

        public Criteria andEntryAddrLessThan(String value) {
            addCriterion("ENTRY_ADDR <", value, "entryAddr");
            return (Criteria) this;
        }

        public Criteria andEntryAddrLessThanOrEqualTo(String value) {
            addCriterion("ENTRY_ADDR <=", value, "entryAddr");
            return (Criteria) this;
        }

        public Criteria andEntryAddrLike(String value) {
            addCriterion("ENTRY_ADDR like", value, "entryAddr");
            return (Criteria) this;
        }

        public Criteria andEntryAddrNotLike(String value) {
            addCriterion("ENTRY_ADDR not like", value, "entryAddr");
            return (Criteria) this;
        }

        public Criteria andEntryAddrIn(List<String> values) {
            addCriterion("ENTRY_ADDR in", values, "entryAddr");
            return (Criteria) this;
        }

        public Criteria andEntryAddrNotIn(List<String> values) {
            addCriterion("ENTRY_ADDR not in", values, "entryAddr");
            return (Criteria) this;
        }

        public Criteria andEntryAddrBetween(String value1, String value2) {
            addCriterion("ENTRY_ADDR between", value1, value2, "entryAddr");
            return (Criteria) this;
        }

        public Criteria andEntryAddrNotBetween(String value1, String value2) {
            addCriterion("ENTRY_ADDR not between", value1, value2, "entryAddr");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusIsNull() {
            addCriterion("WAYBILL_STATUS is null");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusIsNotNull() {
            addCriterion("WAYBILL_STATUS is not null");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusEqualTo(String value) {
            addCriterion("WAYBILL_STATUS =", value, "waybillStatus");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusNotEqualTo(String value) {
            addCriterion("WAYBILL_STATUS <>", value, "waybillStatus");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusGreaterThan(String value) {
            addCriterion("WAYBILL_STATUS >", value, "waybillStatus");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusGreaterThanOrEqualTo(String value) {
            addCriterion("WAYBILL_STATUS >=", value, "waybillStatus");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusLessThan(String value) {
            addCriterion("WAYBILL_STATUS <", value, "waybillStatus");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusLessThanOrEqualTo(String value) {
            addCriterion("WAYBILL_STATUS <=", value, "waybillStatus");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusLike(String value) {
            addCriterion("WAYBILL_STATUS like", value, "waybillStatus");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusNotLike(String value) {
            addCriterion("WAYBILL_STATUS not like", value, "waybillStatus");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusIn(List<String> values) {
            addCriterion("WAYBILL_STATUS in", values, "waybillStatus");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusNotIn(List<String> values) {
            addCriterion("WAYBILL_STATUS not in", values, "waybillStatus");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusBetween(String value1, String value2) {
            addCriterion("WAYBILL_STATUS between", value1, value2, "waybillStatus");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusNotBetween(String value1, String value2) {
            addCriterion("WAYBILL_STATUS not between", value1, value2, "waybillStatus");
            return (Criteria) this;
        }

        public Criteria andAmountIsNull() {
            addCriterion("AMOUNT is null");
            return (Criteria) this;
        }

        public Criteria andAmountIsNotNull() {
            addCriterion("AMOUNT is not null");
            return (Criteria) this;
        }

        public Criteria andAmountEqualTo(String value) {
            addCriterion("AMOUNT =", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountNotEqualTo(String value) {
            addCriterion("AMOUNT <>", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountGreaterThan(String value) {
            addCriterion("AMOUNT >", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountGreaterThanOrEqualTo(String value) {
            addCriterion("AMOUNT >=", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountLessThan(String value) {
            addCriterion("AMOUNT <", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountLessThanOrEqualTo(String value) {
            addCriterion("AMOUNT <=", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountLike(String value) {
            addCriterion("AMOUNT like", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountNotLike(String value) {
            addCriterion("AMOUNT not like", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountIn(List<String> values) {
            addCriterion("AMOUNT in", values, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountNotIn(List<String> values) {
            addCriterion("AMOUNT not in", values, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountBetween(String value1, String value2) {
            addCriterion("AMOUNT between", value1, value2, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountNotBetween(String value1, String value2) {
            addCriterion("AMOUNT not between", value1, value2, "amount");
            return (Criteria) this;
        }

        public Criteria andTonIsNull() {
            addCriterion("TON is null");
            return (Criteria) this;
        }

        public Criteria andTonIsNotNull() {
            addCriterion("TON is not null");
            return (Criteria) this;
        }

        public Criteria andTonEqualTo(String value) {
            addCriterion("TON =", value, "ton");
            return (Criteria) this;
        }

        public Criteria andTonNotEqualTo(String value) {
            addCriterion("TON <>", value, "ton");
            return (Criteria) this;
        }

        public Criteria andTonGreaterThan(String value) {
            addCriterion("TON >", value, "ton");
            return (Criteria) this;
        }

        public Criteria andTonGreaterThanOrEqualTo(String value) {
            addCriterion("TON >=", value, "ton");
            return (Criteria) this;
        }

        public Criteria andTonLessThan(String value) {
            addCriterion("TON <", value, "ton");
            return (Criteria) this;
        }

        public Criteria andTonLessThanOrEqualTo(String value) {
            addCriterion("TON <=", value, "ton");
            return (Criteria) this;
        }

        public Criteria andTonLike(String value) {
            addCriterion("TON like", value, "ton");
            return (Criteria) this;
        }

        public Criteria andTonNotLike(String value) {
            addCriterion("TON not like", value, "ton");
            return (Criteria) this;
        }

        public Criteria andTonIn(List<String> values) {
            addCriterion("TON in", values, "ton");
            return (Criteria) this;
        }

        public Criteria andTonNotIn(List<String> values) {
            addCriterion("TON not in", values, "ton");
            return (Criteria) this;
        }

        public Criteria andTonBetween(String value1, String value2) {
            addCriterion("TON between", value1, value2, "ton");
            return (Criteria) this;
        }

        public Criteria andTonNotBetween(String value1, String value2) {
            addCriterion("TON not between", value1, value2, "ton");
            return (Criteria) this;
        }

        public Criteria andCubeIsNull() {
            addCriterion("CUBE is null");
            return (Criteria) this;
        }

        public Criteria andCubeIsNotNull() {
            addCriterion("CUBE is not null");
            return (Criteria) this;
        }

        public Criteria andCubeEqualTo(String value) {
            addCriterion("CUBE =", value, "cube");
            return (Criteria) this;
        }

        public Criteria andCubeNotEqualTo(String value) {
            addCriterion("CUBE <>", value, "cube");
            return (Criteria) this;
        }

        public Criteria andCubeGreaterThan(String value) {
            addCriterion("CUBE >", value, "cube");
            return (Criteria) this;
        }

        public Criteria andCubeGreaterThanOrEqualTo(String value) {
            addCriterion("CUBE >=", value, "cube");
            return (Criteria) this;
        }

        public Criteria andCubeLessThan(String value) {
            addCriterion("CUBE <", value, "cube");
            return (Criteria) this;
        }

        public Criteria andCubeLessThanOrEqualTo(String value) {
            addCriterion("CUBE <=", value, "cube");
            return (Criteria) this;
        }

        public Criteria andCubeLike(String value) {
            addCriterion("CUBE like", value, "cube");
            return (Criteria) this;
        }

        public Criteria andCubeNotLike(String value) {
            addCriterion("CUBE not like", value, "cube");
            return (Criteria) this;
        }

        public Criteria andCubeIn(List<String> values) {
            addCriterion("CUBE in", values, "cube");
            return (Criteria) this;
        }

        public Criteria andCubeNotIn(List<String> values) {
            addCriterion("CUBE not in", values, "cube");
            return (Criteria) this;
        }

        public Criteria andCubeBetween(String value1, String value2) {
            addCriterion("CUBE between", value1, value2, "cube");
            return (Criteria) this;
        }

        public Criteria andCubeNotBetween(String value1, String value2) {
            addCriterion("CUBE not between", value1, value2, "cube");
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

        public Criteria andCarryTypeIsNull() {
            addCriterion("CARRY_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andCarryTypeIsNotNull() {
            addCriterion("CARRY_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andCarryTypeEqualTo(String value) {
            addCriterion("CARRY_TYPE =", value, "carryType");
            return (Criteria) this;
        }

        public Criteria andCarryTypeNotEqualTo(String value) {
            addCriterion("CARRY_TYPE <>", value, "carryType");
            return (Criteria) this;
        }

        public Criteria andCarryTypeGreaterThan(String value) {
            addCriterion("CARRY_TYPE >", value, "carryType");
            return (Criteria) this;
        }

        public Criteria andCarryTypeGreaterThanOrEqualTo(String value) {
            addCriterion("CARRY_TYPE >=", value, "carryType");
            return (Criteria) this;
        }

        public Criteria andCarryTypeLessThan(String value) {
            addCriterion("CARRY_TYPE <", value, "carryType");
            return (Criteria) this;
        }

        public Criteria andCarryTypeLessThanOrEqualTo(String value) {
            addCriterion("CARRY_TYPE <=", value, "carryType");
            return (Criteria) this;
        }

        public Criteria andCarryTypeLike(String value) {
            addCriterion("CARRY_TYPE like", value, "carryType");
            return (Criteria) this;
        }

        public Criteria andCarryTypeNotLike(String value) {
            addCriterion("CARRY_TYPE not like", value, "carryType");
            return (Criteria) this;
        }

        public Criteria andCarryTypeIn(List<String> values) {
            addCriterion("CARRY_TYPE in", values, "carryType");
            return (Criteria) this;
        }

        public Criteria andCarryTypeNotIn(List<String> values) {
            addCriterion("CARRY_TYPE not in", values, "carryType");
            return (Criteria) this;
        }

        public Criteria andCarryTypeBetween(String value1, String value2) {
            addCriterion("CARRY_TYPE between", value1, value2, "carryType");
            return (Criteria) this;
        }

        public Criteria andCarryTypeNotBetween(String value1, String value2) {
            addCriterion("CARRY_TYPE not between", value1, value2, "carryType");
            return (Criteria) this;
        }

        public Criteria andProductIsNull() {
            addCriterion("PRODUCT is null");
            return (Criteria) this;
        }

        public Criteria andProductIsNotNull() {
            addCriterion("PRODUCT is not null");
            return (Criteria) this;
        }

        public Criteria andProductEqualTo(String value) {
            addCriterion("PRODUCT =", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductNotEqualTo(String value) {
            addCriterion("PRODUCT <>", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductGreaterThan(String value) {
            addCriterion("PRODUCT >", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductGreaterThanOrEqualTo(String value) {
            addCriterion("PRODUCT >=", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductLessThan(String value) {
            addCriterion("PRODUCT <", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductLessThanOrEqualTo(String value) {
            addCriterion("PRODUCT <=", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductLike(String value) {
            addCriterion("PRODUCT like", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductNotLike(String value) {
            addCriterion("PRODUCT not like", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductIn(List<String> values) {
            addCriterion("PRODUCT in", values, "product");
            return (Criteria) this;
        }

        public Criteria andProductNotIn(List<String> values) {
            addCriterion("PRODUCT not in", values, "product");
            return (Criteria) this;
        }

        public Criteria andProductBetween(String value1, String value2) {
            addCriterion("PRODUCT between", value1, value2, "product");
            return (Criteria) this;
        }

        public Criteria andProductNotBetween(String value1, String value2) {
            addCriterion("PRODUCT not between", value1, value2, "product");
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

        public Criteria andEndTimeIsNull() {
            addCriterion("END_TIME is null");
            return (Criteria) this;
        }

        public Criteria andEndTimeIsNotNull() {
            addCriterion("END_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andEndTimeEqualTo(String value) {
            addCriterion("END_TIME =", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeNotEqualTo(String value) {
            addCriterion("END_TIME <>", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeGreaterThan(String value) {
            addCriterion("END_TIME >", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeGreaterThanOrEqualTo(String value) {
            addCriterion("END_TIME >=", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeLessThan(String value) {
            addCriterion("END_TIME <", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeLessThanOrEqualTo(String value) {
            addCriterion("END_TIME <=", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeLike(String value) {
            addCriterion("END_TIME like", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeNotLike(String value) {
            addCriterion("END_TIME not like", value, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeIn(List<String> values) {
            addCriterion("END_TIME in", values, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeNotIn(List<String> values) {
            addCriterion("END_TIME not in", values, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeBetween(String value1, String value2) {
            addCriterion("END_TIME between", value1, value2, "endTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeNotBetween(String value1, String value2) {
            addCriterion("END_TIME not between", value1, value2, "endTime");
            return (Criteria) this;
        }

        public Criteria andPutTypeIsNull() {
            addCriterion("PUT_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andPutTypeIsNotNull() {
            addCriterion("PUT_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andPutTypeEqualTo(String value) {
            addCriterion("PUT_TYPE =", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeNotEqualTo(String value) {
            addCriterion("PUT_TYPE <>", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeGreaterThan(String value) {
            addCriterion("PUT_TYPE >", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeGreaterThanOrEqualTo(String value) {
            addCriterion("PUT_TYPE >=", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeLessThan(String value) {
            addCriterion("PUT_TYPE <", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeLessThanOrEqualTo(String value) {
            addCriterion("PUT_TYPE <=", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeLike(String value) {
            addCriterion("PUT_TYPE like", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeNotLike(String value) {
            addCriterion("PUT_TYPE not like", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeIn(List<String> values) {
            addCriterion("PUT_TYPE in", values, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeNotIn(List<String> values) {
            addCriterion("PUT_TYPE not in", values, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeBetween(String value1, String value2) {
            addCriterion("PUT_TYPE between", value1, value2, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeNotBetween(String value1, String value2) {
            addCriterion("PUT_TYPE not between", value1, value2, "putType");
            return (Criteria) this;
        }

        public Criteria andMoneyIsNull() {
            addCriterion("MONEY is null");
            return (Criteria) this;
        }

        public Criteria andMoneyIsNotNull() {
            addCriterion("MONEY is not null");
            return (Criteria) this;
        }

        public Criteria andMoneyEqualTo(String value) {
            addCriterion("MONEY =", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyNotEqualTo(String value) {
            addCriterion("MONEY <>", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyGreaterThan(String value) {
            addCriterion("MONEY >", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyGreaterThanOrEqualTo(String value) {
            addCriterion("MONEY >=", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyLessThan(String value) {
            addCriterion("MONEY <", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyLessThanOrEqualTo(String value) {
            addCriterion("MONEY <=", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyLike(String value) {
            addCriterion("MONEY like", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyNotLike(String value) {
            addCriterion("MONEY not like", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyIn(List<String> values) {
            addCriterion("MONEY in", values, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyNotIn(List<String> values) {
            addCriterion("MONEY not in", values, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyBetween(String value1, String value2) {
            addCriterion("MONEY between", value1, value2, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyNotBetween(String value1, String value2) {
            addCriterion("MONEY not between", value1, value2, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalIsNull() {
            addCriterion("MONEY_TOTAL is null");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalIsNotNull() {
            addCriterion("MONEY_TOTAL is not null");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalEqualTo(String value) {
            addCriterion("MONEY_TOTAL =", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalNotEqualTo(String value) {
            addCriterion("MONEY_TOTAL <>", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalGreaterThan(String value) {
            addCriterion("MONEY_TOTAL >", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalGreaterThanOrEqualTo(String value) {
            addCriterion("MONEY_TOTAL >=", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalLessThan(String value) {
            addCriterion("MONEY_TOTAL <", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalLessThanOrEqualTo(String value) {
            addCriterion("MONEY_TOTAL <=", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalLike(String value) {
            addCriterion("MONEY_TOTAL like", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalNotLike(String value) {
            addCriterion("MONEY_TOTAL not like", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalIn(List<String> values) {
            addCriterion("MONEY_TOTAL in", values, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalNotIn(List<String> values) {
            addCriterion("MONEY_TOTAL not in", values, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalBetween(String value1, String value2) {
            addCriterion("MONEY_TOTAL between", value1, value2, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalNotBetween(String value1, String value2) {
            addCriterion("MONEY_TOTAL not between", value1, value2, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andCarryRateIsNull() {
            addCriterion("CARRY_RATE is null");
            return (Criteria) this;
        }

        public Criteria andCarryRateIsNotNull() {
            addCriterion("CARRY_RATE is not null");
            return (Criteria) this;
        }

        public Criteria andCarryRateEqualTo(String value) {
            addCriterion("CARRY_RATE =", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateNotEqualTo(String value) {
            addCriterion("CARRY_RATE <>", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateGreaterThan(String value) {
            addCriterion("CARRY_RATE >", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateGreaterThanOrEqualTo(String value) {
            addCriterion("CARRY_RATE >=", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateLessThan(String value) {
            addCriterion("CARRY_RATE <", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateLessThanOrEqualTo(String value) {
            addCriterion("CARRY_RATE <=", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateLike(String value) {
            addCriterion("CARRY_RATE like", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateNotLike(String value) {
            addCriterion("CARRY_RATE not like", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateIn(List<String> values) {
            addCriterion("CARRY_RATE in", values, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateNotIn(List<String> values) {
            addCriterion("CARRY_RATE not in", values, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateBetween(String value1, String value2) {
            addCriterion("CARRY_RATE between", value1, value2, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateNotBetween(String value1, String value2) {
            addCriterion("CARRY_RATE not between", value1, value2, "carryRate");
            return (Criteria) this;
        }

        public Criteria andMilesIsNull() {
            addCriterion("MILES is null");
            return (Criteria) this;
        }

        public Criteria andMilesIsNotNull() {
            addCriterion("MILES is not null");
            return (Criteria) this;
        }

        public Criteria andMilesEqualTo(String value) {
            addCriterion("MILES =", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesNotEqualTo(String value) {
            addCriterion("MILES <>", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesGreaterThan(String value) {
            addCriterion("MILES >", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesGreaterThanOrEqualTo(String value) {
            addCriterion("MILES >=", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesLessThan(String value) {
            addCriterion("MILES <", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesLessThanOrEqualTo(String value) {
            addCriterion("MILES <=", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesLike(String value) {
            addCriterion("MILES like", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesNotLike(String value) {
            addCriterion("MILES not like", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesIn(List<String> values) {
            addCriterion("MILES in", values, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesNotIn(List<String> values) {
            addCriterion("MILES not in", values, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesBetween(String value1, String value2) {
            addCriterion("MILES between", value1, value2, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesNotBetween(String value1, String value2) {
            addCriterion("MILES not between", value1, value2, "miles");
            return (Criteria) this;
        }

        public Criteria andBackFlagIsNull() {
            addCriterion("BACK_FLAG is null");
            return (Criteria) this;
        }

        public Criteria andBackFlagIsNotNull() {
            addCriterion("BACK_FLAG is not null");
            return (Criteria) this;
        }

        public Criteria andBackFlagEqualTo(String value) {
            addCriterion("BACK_FLAG =", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagNotEqualTo(String value) {
            addCriterion("BACK_FLAG <>", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagGreaterThan(String value) {
            addCriterion("BACK_FLAG >", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagGreaterThanOrEqualTo(String value) {
            addCriterion("BACK_FLAG >=", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagLessThan(String value) {
            addCriterion("BACK_FLAG <", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagLessThanOrEqualTo(String value) {
            addCriterion("BACK_FLAG <=", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagLike(String value) {
            addCriterion("BACK_FLAG like", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagNotLike(String value) {
            addCriterion("BACK_FLAG not like", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagIn(List<String> values) {
            addCriterion("BACK_FLAG in", values, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagNotIn(List<String> values) {
            addCriterion("BACK_FLAG not in", values, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagBetween(String value1, String value2) {
            addCriterion("BACK_FLAG between", value1, value2, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagNotBetween(String value1, String value2) {
            addCriterion("BACK_FLAG not between", value1, value2, "backFlag");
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

        public Criteria andStartTimeIsNull() {
            addCriterion("START_TIME is null");
            return (Criteria) this;
        }

        public Criteria andStartTimeIsNotNull() {
            addCriterion("START_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andStartTimeEqualTo(String value) {
            addCriterion("START_TIME =", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeNotEqualTo(String value) {
            addCriterion("START_TIME <>", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeGreaterThan(String value) {
            addCriterion("START_TIME >", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeGreaterThanOrEqualTo(String value) {
            addCriterion("START_TIME >=", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeLessThan(String value) {
            addCriterion("START_TIME <", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeLessThanOrEqualTo(String value) {
            addCriterion("START_TIME <=", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeLike(String value) {
            addCriterion("START_TIME like", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeNotLike(String value) {
            addCriterion("START_TIME not like", value, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeIn(List<String> values) {
            addCriterion("START_TIME in", values, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeNotIn(List<String> values) {
            addCriterion("START_TIME not in", values, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeBetween(String value1, String value2) {
            addCriterion("START_TIME between", value1, value2, "startTime");
            return (Criteria) this;
        }

        public Criteria andStartTimeNotBetween(String value1, String value2) {
            addCriterion("START_TIME not between", value1, value2, "startTime");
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

        public Criteria andOtherCostIsNull() {
            addCriterion("OTHER_COST is null");
            return (Criteria) this;
        }

        public Criteria andOtherCostIsNotNull() {
            addCriterion("OTHER_COST is not null");
            return (Criteria) this;
        }

        public Criteria andOtherCostEqualTo(String value) {
            addCriterion("OTHER_COST =", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostNotEqualTo(String value) {
            addCriterion("OTHER_COST <>", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostGreaterThan(String value) {
            addCriterion("OTHER_COST >", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostGreaterThanOrEqualTo(String value) {
            addCriterion("OTHER_COST >=", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostLessThan(String value) {
            addCriterion("OTHER_COST <", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostLessThanOrEqualTo(String value) {
            addCriterion("OTHER_COST <=", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostLike(String value) {
            addCriterion("OTHER_COST like", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostNotLike(String value) {
            addCriterion("OTHER_COST not like", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostIn(List<String> values) {
            addCriterion("OTHER_COST in", values, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostNotIn(List<String> values) {
            addCriterion("OTHER_COST not in", values, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostBetween(String value1, String value2) {
            addCriterion("OTHER_COST between", value1, value2, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostNotBetween(String value1, String value2) {
            addCriterion("OTHER_COST not between", value1, value2, "otherCost");
            return (Criteria) this;
        }

        public Criteria andEditTimeIsNull() {
            addCriterion("EDIT_TIME is null");
            return (Criteria) this;
        }

        public Criteria andEditTimeIsNotNull() {
            addCriterion("EDIT_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andEditTimeEqualTo(String value) {
            addCriterion("EDIT_TIME =", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeNotEqualTo(String value) {
            addCriterion("EDIT_TIME <>", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeGreaterThan(String value) {
            addCriterion("EDIT_TIME >", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeGreaterThanOrEqualTo(String value) {
            addCriterion("EDIT_TIME >=", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeLessThan(String value) {
            addCriterion("EDIT_TIME <", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeLessThanOrEqualTo(String value) {
            addCriterion("EDIT_TIME <=", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeLike(String value) {
            addCriterion("EDIT_TIME like", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeNotLike(String value) {
            addCriterion("EDIT_TIME not like", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeIn(List<String> values) {
            addCriterion("EDIT_TIME in", values, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeNotIn(List<String> values) {
            addCriterion("EDIT_TIME not in", values, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeBetween(String value1, String value2) {
            addCriterion("EDIT_TIME between", value1, value2, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeNotBetween(String value1, String value2) {
            addCriterion("EDIT_TIME not between", value1, value2, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditNameIsNull() {
            addCriterion("EDIT_NAME is null");
            return (Criteria) this;
        }

        public Criteria andEditNameIsNotNull() {
            addCriterion("EDIT_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andEditNameEqualTo(String value) {
            addCriterion("EDIT_NAME =", value, "editName");
            return (Criteria) this;
        }

        public Criteria andEditNameNotEqualTo(String value) {
            addCriterion("EDIT_NAME <>", value, "editName");
            return (Criteria) this;
        }

        public Criteria andEditNameGreaterThan(String value) {
            addCriterion("EDIT_NAME >", value, "editName");
            return (Criteria) this;
        }

        public Criteria andEditNameGreaterThanOrEqualTo(String value) {
            addCriterion("EDIT_NAME >=", value, "editName");
            return (Criteria) this;
        }

        public Criteria andEditNameLessThan(String value) {
            addCriterion("EDIT_NAME <", value, "editName");
            return (Criteria) this;
        }

        public Criteria andEditNameLessThanOrEqualTo(String value) {
            addCriterion("EDIT_NAME <=", value, "editName");
            return (Criteria) this;
        }

        public Criteria andEditNameLike(String value) {
            addCriterion("EDIT_NAME like", value, "editName");
            return (Criteria) this;
        }

        public Criteria andEditNameNotLike(String value) {
            addCriterion("EDIT_NAME not like", value, "editName");
            return (Criteria) this;
        }

        public Criteria andEditNameIn(List<String> values) {
            addCriterion("EDIT_NAME in", values, "editName");
            return (Criteria) this;
        }

        public Criteria andEditNameNotIn(List<String> values) {
            addCriterion("EDIT_NAME not in", values, "editName");
            return (Criteria) this;
        }

        public Criteria andEditNameBetween(String value1, String value2) {
            addCriterion("EDIT_NAME between", value1, value2, "editName");
            return (Criteria) this;
        }

        public Criteria andEditNameNotBetween(String value1, String value2) {
            addCriterion("EDIT_NAME not between", value1, value2, "editName");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleIsNull() {
            addCriterion("EXTERNAL_VEHICLE is null");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleIsNotNull() {
            addCriterion("EXTERNAL_VEHICLE is not null");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleEqualTo(String value) {
            addCriterion("EXTERNAL_VEHICLE =", value, "externalVehicle");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleNotEqualTo(String value) {
            addCriterion("EXTERNAL_VEHICLE <>", value, "externalVehicle");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleGreaterThan(String value) {
            addCriterion("EXTERNAL_VEHICLE >", value, "externalVehicle");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleGreaterThanOrEqualTo(String value) {
            addCriterion("EXTERNAL_VEHICLE >=", value, "externalVehicle");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleLessThan(String value) {
            addCriterion("EXTERNAL_VEHICLE <", value, "externalVehicle");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleLessThanOrEqualTo(String value) {
            addCriterion("EXTERNAL_VEHICLE <=", value, "externalVehicle");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleLike(String value) {
            addCriterion("EXTERNAL_VEHICLE like", value, "externalVehicle");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleNotLike(String value) {
            addCriterion("EXTERNAL_VEHICLE not like", value, "externalVehicle");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleIn(List<String> values) {
            addCriterion("EXTERNAL_VEHICLE in", values, "externalVehicle");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleNotIn(List<String> values) {
            addCriterion("EXTERNAL_VEHICLE not in", values, "externalVehicle");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleBetween(String value1, String value2) {
            addCriterion("EXTERNAL_VEHICLE between", value1, value2, "externalVehicle");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleNotBetween(String value1, String value2) {
            addCriterion("EXTERNAL_VEHICLE not between", value1, value2, "externalVehicle");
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

        public Criteria andMoneyOutIsNull() {
            addCriterion("MONEY_OUT is null");
            return (Criteria) this;
        }

        public Criteria andMoneyOutIsNotNull() {
            addCriterion("MONEY_OUT is not null");
            return (Criteria) this;
        }

        public Criteria andMoneyOutEqualTo(String value) {
            addCriterion("MONEY_OUT =", value, "moneyOut");
            return (Criteria) this;
        }

        public Criteria andMoneyOutNotEqualTo(String value) {
            addCriterion("MONEY_OUT <>", value, "moneyOut");
            return (Criteria) this;
        }

        public Criteria andMoneyOutGreaterThan(String value) {
            addCriterion("MONEY_OUT >", value, "moneyOut");
            return (Criteria) this;
        }

        public Criteria andMoneyOutGreaterThanOrEqualTo(String value) {
            addCriterion("MONEY_OUT >=", value, "moneyOut");
            return (Criteria) this;
        }

        public Criteria andMoneyOutLessThan(String value) {
            addCriterion("MONEY_OUT <", value, "moneyOut");
            return (Criteria) this;
        }

        public Criteria andMoneyOutLessThanOrEqualTo(String value) {
            addCriterion("MONEY_OUT <=", value, "moneyOut");
            return (Criteria) this;
        }

        public Criteria andMoneyOutLike(String value) {
            addCriterion("MONEY_OUT like", value, "moneyOut");
            return (Criteria) this;
        }

        public Criteria andMoneyOutNotLike(String value) {
            addCriterion("MONEY_OUT not like", value, "moneyOut");
            return (Criteria) this;
        }

        public Criteria andMoneyOutIn(List<String> values) {
            addCriterion("MONEY_OUT in", values, "moneyOut");
            return (Criteria) this;
        }

        public Criteria andMoneyOutNotIn(List<String> values) {
            addCriterion("MONEY_OUT not in", values, "moneyOut");
            return (Criteria) this;
        }

        public Criteria andMoneyOutBetween(String value1, String value2) {
            addCriterion("MONEY_OUT between", value1, value2, "moneyOut");
            return (Criteria) this;
        }

        public Criteria andMoneyOutNotBetween(String value1, String value2) {
            addCriterion("MONEY_OUT not between", value1, value2, "moneyOut");
            return (Criteria) this;
        }

        public Criteria andMilesOutIsNull() {
            addCriterion("MILES_OUT is null");
            return (Criteria) this;
        }

        public Criteria andMilesOutIsNotNull() {
            addCriterion("MILES_OUT is not null");
            return (Criteria) this;
        }

        public Criteria andMilesOutEqualTo(String value) {
            addCriterion("MILES_OUT =", value, "milesOut");
            return (Criteria) this;
        }

        public Criteria andMilesOutNotEqualTo(String value) {
            addCriterion("MILES_OUT <>", value, "milesOut");
            return (Criteria) this;
        }

        public Criteria andMilesOutGreaterThan(String value) {
            addCriterion("MILES_OUT >", value, "milesOut");
            return (Criteria) this;
        }

        public Criteria andMilesOutGreaterThanOrEqualTo(String value) {
            addCriterion("MILES_OUT >=", value, "milesOut");
            return (Criteria) this;
        }

        public Criteria andMilesOutLessThan(String value) {
            addCriterion("MILES_OUT <", value, "milesOut");
            return (Criteria) this;
        }

        public Criteria andMilesOutLessThanOrEqualTo(String value) {
            addCriterion("MILES_OUT <=", value, "milesOut");
            return (Criteria) this;
        }

        public Criteria andMilesOutLike(String value) {
            addCriterion("MILES_OUT like", value, "milesOut");
            return (Criteria) this;
        }

        public Criteria andMilesOutNotLike(String value) {
            addCriterion("MILES_OUT not like", value, "milesOut");
            return (Criteria) this;
        }

        public Criteria andMilesOutIn(List<String> values) {
            addCriterion("MILES_OUT in", values, "milesOut");
            return (Criteria) this;
        }

        public Criteria andMilesOutNotIn(List<String> values) {
            addCriterion("MILES_OUT not in", values, "milesOut");
            return (Criteria) this;
        }

        public Criteria andMilesOutBetween(String value1, String value2) {
            addCriterion("MILES_OUT between", value1, value2, "milesOut");
            return (Criteria) this;
        }

        public Criteria andMilesOutNotBetween(String value1, String value2) {
            addCriterion("MILES_OUT not between", value1, value2, "milesOut");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutIsNull() {
            addCriterion("CARRY_RATE_OUT is null");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutIsNotNull() {
            addCriterion("CARRY_RATE_OUT is not null");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutEqualTo(String value) {
            addCriterion("CARRY_RATE_OUT =", value, "carryRateOut");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutNotEqualTo(String value) {
            addCriterion("CARRY_RATE_OUT <>", value, "carryRateOut");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutGreaterThan(String value) {
            addCriterion("CARRY_RATE_OUT >", value, "carryRateOut");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutGreaterThanOrEqualTo(String value) {
            addCriterion("CARRY_RATE_OUT >=", value, "carryRateOut");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutLessThan(String value) {
            addCriterion("CARRY_RATE_OUT <", value, "carryRateOut");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutLessThanOrEqualTo(String value) {
            addCriterion("CARRY_RATE_OUT <=", value, "carryRateOut");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutLike(String value) {
            addCriterion("CARRY_RATE_OUT like", value, "carryRateOut");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutNotLike(String value) {
            addCriterion("CARRY_RATE_OUT not like", value, "carryRateOut");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutIn(List<String> values) {
            addCriterion("CARRY_RATE_OUT in", values, "carryRateOut");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutNotIn(List<String> values) {
            addCriterion("CARRY_RATE_OUT not in", values, "carryRateOut");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutBetween(String value1, String value2) {
            addCriterion("CARRY_RATE_OUT between", value1, value2, "carryRateOut");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutNotBetween(String value1, String value2) {
            addCriterion("CARRY_RATE_OUT not between", value1, value2, "carryRateOut");
            return (Criteria) this;
        }

        public Criteria andPackIsNull() {
            addCriterion("PACK is null");
            return (Criteria) this;
        }

        public Criteria andPackIsNotNull() {
            addCriterion("PACK is not null");
            return (Criteria) this;
        }

        public Criteria andPackEqualTo(String value) {
            addCriterion("PACK =", value, "pack");
            return (Criteria) this;
        }

        public Criteria andPackNotEqualTo(String value) {
            addCriterion("PACK <>", value, "pack");
            return (Criteria) this;
        }

        public Criteria andPackGreaterThan(String value) {
            addCriterion("PACK >", value, "pack");
            return (Criteria) this;
        }

        public Criteria andPackGreaterThanOrEqualTo(String value) {
            addCriterion("PACK >=", value, "pack");
            return (Criteria) this;
        }

        public Criteria andPackLessThan(String value) {
            addCriterion("PACK <", value, "pack");
            return (Criteria) this;
        }

        public Criteria andPackLessThanOrEqualTo(String value) {
            addCriterion("PACK <=", value, "pack");
            return (Criteria) this;
        }

        public Criteria andPackLike(String value) {
            addCriterion("PACK like", value, "pack");
            return (Criteria) this;
        }

        public Criteria andPackNotLike(String value) {
            addCriterion("PACK not like", value, "pack");
            return (Criteria) this;
        }

        public Criteria andPackIn(List<String> values) {
            addCriterion("PACK in", values, "pack");
            return (Criteria) this;
        }

        public Criteria andPackNotIn(List<String> values) {
            addCriterion("PACK not in", values, "pack");
            return (Criteria) this;
        }

        public Criteria andPackBetween(String value1, String value2) {
            addCriterion("PACK between", value1, value2, "pack");
            return (Criteria) this;
        }

        public Criteria andPackNotBetween(String value1, String value2) {
            addCriterion("PACK not between", value1, value2, "pack");
            return (Criteria) this;
        }

        public Criteria andStandardIsNull() {
            addCriterion("STANDARD is null");
            return (Criteria) this;
        }

        public Criteria andStandardIsNotNull() {
            addCriterion("STANDARD is not null");
            return (Criteria) this;
        }

        public Criteria andStandardEqualTo(String value) {
            addCriterion("STANDARD =", value, "standard");
            return (Criteria) this;
        }

        public Criteria andStandardNotEqualTo(String value) {
            addCriterion("STANDARD <>", value, "standard");
            return (Criteria) this;
        }

        public Criteria andStandardGreaterThan(String value) {
            addCriterion("STANDARD >", value, "standard");
            return (Criteria) this;
        }

        public Criteria andStandardGreaterThanOrEqualTo(String value) {
            addCriterion("STANDARD >=", value, "standard");
            return (Criteria) this;
        }

        public Criteria andStandardLessThan(String value) {
            addCriterion("STANDARD <", value, "standard");
            return (Criteria) this;
        }

        public Criteria andStandardLessThanOrEqualTo(String value) {
            addCriterion("STANDARD <=", value, "standard");
            return (Criteria) this;
        }

        public Criteria andStandardLike(String value) {
            addCriterion("STANDARD like", value, "standard");
            return (Criteria) this;
        }

        public Criteria andStandardNotLike(String value) {
            addCriterion("STANDARD not like", value, "standard");
            return (Criteria) this;
        }

        public Criteria andStandardIn(List<String> values) {
            addCriterion("STANDARD in", values, "standard");
            return (Criteria) this;
        }

        public Criteria andStandardNotIn(List<String> values) {
            addCriterion("STANDARD not in", values, "standard");
            return (Criteria) this;
        }

        public Criteria andStandardBetween(String value1, String value2) {
            addCriterion("STANDARD between", value1, value2, "standard");
            return (Criteria) this;
        }

        public Criteria andStandardNotBetween(String value1, String value2) {
            addCriterion("STANDARD not between", value1, value2, "standard");
            return (Criteria) this;
        }

        public Criteria andLotIsNull() {
            addCriterion("LOT is null");
            return (Criteria) this;
        }

        public Criteria andLotIsNotNull() {
            addCriterion("LOT is not null");
            return (Criteria) this;
        }

        public Criteria andLotEqualTo(String value) {
            addCriterion("LOT =", value, "lot");
            return (Criteria) this;
        }

        public Criteria andLotNotEqualTo(String value) {
            addCriterion("LOT <>", value, "lot");
            return (Criteria) this;
        }

        public Criteria andLotGreaterThan(String value) {
            addCriterion("LOT >", value, "lot");
            return (Criteria) this;
        }

        public Criteria andLotGreaterThanOrEqualTo(String value) {
            addCriterion("LOT >=", value, "lot");
            return (Criteria) this;
        }

        public Criteria andLotLessThan(String value) {
            addCriterion("LOT <", value, "lot");
            return (Criteria) this;
        }

        public Criteria andLotLessThanOrEqualTo(String value) {
            addCriterion("LOT <=", value, "lot");
            return (Criteria) this;
        }

        public Criteria andLotLike(String value) {
            addCriterion("LOT like", value, "lot");
            return (Criteria) this;
        }

        public Criteria andLotNotLike(String value) {
            addCriterion("LOT not like", value, "lot");
            return (Criteria) this;
        }

        public Criteria andLotIn(List<String> values) {
            addCriterion("LOT in", values, "lot");
            return (Criteria) this;
        }

        public Criteria andLotNotIn(List<String> values) {
            addCriterion("LOT not in", values, "lot");
            return (Criteria) this;
        }

        public Criteria andLotBetween(String value1, String value2) {
            addCriterion("LOT between", value1, value2, "lot");
            return (Criteria) this;
        }

        public Criteria andLotNotBetween(String value1, String value2) {
            addCriterion("LOT not between", value1, value2, "lot");
            return (Criteria) this;
        }

        public Criteria andDanRankIsNull() {
            addCriterion("DAN_RANK is null");
            return (Criteria) this;
        }

        public Criteria andDanRankIsNotNull() {
            addCriterion("DAN_RANK is not null");
            return (Criteria) this;
        }

        public Criteria andDanRankEqualTo(String value) {
            addCriterion("DAN_RANK =", value, "danRank");
            return (Criteria) this;
        }

        public Criteria andDanRankNotEqualTo(String value) {
            addCriterion("DAN_RANK <>", value, "danRank");
            return (Criteria) this;
        }

        public Criteria andDanRankGreaterThan(String value) {
            addCriterion("DAN_RANK >", value, "danRank");
            return (Criteria) this;
        }

        public Criteria andDanRankGreaterThanOrEqualTo(String value) {
            addCriterion("DAN_RANK >=", value, "danRank");
            return (Criteria) this;
        }

        public Criteria andDanRankLessThan(String value) {
            addCriterion("DAN_RANK <", value, "danRank");
            return (Criteria) this;
        }

        public Criteria andDanRankLessThanOrEqualTo(String value) {
            addCriterion("DAN_RANK <=", value, "danRank");
            return (Criteria) this;
        }

        public Criteria andDanRankLike(String value) {
            addCriterion("DAN_RANK like", value, "danRank");
            return (Criteria) this;
        }

        public Criteria andDanRankNotLike(String value) {
            addCriterion("DAN_RANK not like", value, "danRank");
            return (Criteria) this;
        }

        public Criteria andDanRankIn(List<String> values) {
            addCriterion("DAN_RANK in", values, "danRank");
            return (Criteria) this;
        }

        public Criteria andDanRankNotIn(List<String> values) {
            addCriterion("DAN_RANK not in", values, "danRank");
            return (Criteria) this;
        }

        public Criteria andDanRankBetween(String value1, String value2) {
            addCriterion("DAN_RANK between", value1, value2, "danRank");
            return (Criteria) this;
        }

        public Criteria andDanRankNotBetween(String value1, String value2) {
            addCriterion("DAN_RANK not between", value1, value2, "danRank");
            return (Criteria) this;
        }

        public Criteria andUnloadTonIsNull() {
            addCriterion("unload_ton is null");
            return (Criteria) this;
        }

        public Criteria andUnloadTonIsNotNull() {
            addCriterion("unload_ton is not null");
            return (Criteria) this;
        }

        public Criteria andUnloadTonEqualTo(String value) {
            addCriterion("unload_ton =", value, "unloadTon");
            return (Criteria) this;
        }

        public Criteria andUnloadTonNotEqualTo(String value) {
            addCriterion("unload_ton <>", value, "unloadTon");
            return (Criteria) this;
        }

        public Criteria andUnloadTonGreaterThan(String value) {
            addCriterion("unload_ton >", value, "unloadTon");
            return (Criteria) this;
        }

        public Criteria andUnloadTonGreaterThanOrEqualTo(String value) {
            addCriterion("unload_ton >=", value, "unloadTon");
            return (Criteria) this;
        }

        public Criteria andUnloadTonLessThan(String value) {
            addCriterion("unload_ton <", value, "unloadTon");
            return (Criteria) this;
        }

        public Criteria andUnloadTonLessThanOrEqualTo(String value) {
            addCriterion("unload_ton <=", value, "unloadTon");
            return (Criteria) this;
        }

        public Criteria andUnloadTonLike(String value) {
            addCriterion("unload_ton like", value, "unloadTon");
            return (Criteria) this;
        }

        public Criteria andUnloadTonNotLike(String value) {
            addCriterion("unload_ton not like", value, "unloadTon");
            return (Criteria) this;
        }

        public Criteria andUnloadTonIn(List<String> values) {
            addCriterion("unload_ton in", values, "unloadTon");
            return (Criteria) this;
        }

        public Criteria andUnloadTonNotIn(List<String> values) {
            addCriterion("unload_ton not in", values, "unloadTon");
            return (Criteria) this;
        }

        public Criteria andUnloadTonBetween(String value1, String value2) {
            addCriterion("unload_ton between", value1, value2, "unloadTon");
            return (Criteria) this;
        }

        public Criteria andUnloadTonNotBetween(String value1, String value2) {
            addCriterion("unload_ton not between", value1, value2, "unloadTon");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeIsNull() {
            addCriterion("unload_cube is null");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeIsNotNull() {
            addCriterion("unload_cube is not null");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeEqualTo(String value) {
            addCriterion("unload_cube =", value, "unloadCube");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeNotEqualTo(String value) {
            addCriterion("unload_cube <>", value, "unloadCube");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeGreaterThan(String value) {
            addCriterion("unload_cube >", value, "unloadCube");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeGreaterThanOrEqualTo(String value) {
            addCriterion("unload_cube >=", value, "unloadCube");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeLessThan(String value) {
            addCriterion("unload_cube <", value, "unloadCube");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeLessThanOrEqualTo(String value) {
            addCriterion("unload_cube <=", value, "unloadCube");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeLike(String value) {
            addCriterion("unload_cube like", value, "unloadCube");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeNotLike(String value) {
            addCriterion("unload_cube not like", value, "unloadCube");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeIn(List<String> values) {
            addCriterion("unload_cube in", values, "unloadCube");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeNotIn(List<String> values) {
            addCriterion("unload_cube not in", values, "unloadCube");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeBetween(String value1, String value2) {
            addCriterion("unload_cube between", value1, value2, "unloadCube");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeNotBetween(String value1, String value2) {
            addCriterion("unload_cube not between", value1, value2, "unloadCube");
            return (Criteria) this;
        }

        public Criteria andPriceTypeIsNull() {
            addCriterion("price_type is null");
            return (Criteria) this;
        }

        public Criteria andPriceTypeIsNotNull() {
            addCriterion("price_type is not null");
            return (Criteria) this;
        }

        public Criteria andPriceTypeEqualTo(String value) {
            addCriterion("price_type =", value, "priceType");
            return (Criteria) this;
        }

        public Criteria andPriceTypeNotEqualTo(String value) {
            addCriterion("price_type <>", value, "priceType");
            return (Criteria) this;
        }

        public Criteria andPriceTypeGreaterThan(String value) {
            addCriterion("price_type >", value, "priceType");
            return (Criteria) this;
        }

        public Criteria andPriceTypeGreaterThanOrEqualTo(String value) {
            addCriterion("price_type >=", value, "priceType");
            return (Criteria) this;
        }

        public Criteria andPriceTypeLessThan(String value) {
            addCriterion("price_type <", value, "priceType");
            return (Criteria) this;
        }

        public Criteria andPriceTypeLessThanOrEqualTo(String value) {
            addCriterion("price_type <=", value, "priceType");
            return (Criteria) this;
        }

        public Criteria andPriceTypeLike(String value) {
            addCriterion("price_type like", value, "priceType");
            return (Criteria) this;
        }

        public Criteria andPriceTypeNotLike(String value) {
            addCriterion("price_type not like", value, "priceType");
            return (Criteria) this;
        }

        public Criteria andPriceTypeIn(List<String> values) {
            addCriterion("price_type in", values, "priceType");
            return (Criteria) this;
        }

        public Criteria andPriceTypeNotIn(List<String> values) {
            addCriterion("price_type not in", values, "priceType");
            return (Criteria) this;
        }

        public Criteria andPriceTypeBetween(String value1, String value2) {
            addCriterion("price_type between", value1, value2, "priceType");
            return (Criteria) this;
        }

        public Criteria andPriceTypeNotBetween(String value1, String value2) {
            addCriterion("price_type not between", value1, value2, "priceType");
            return (Criteria) this;
        }

        public Criteria andFleetNameLikeInsensitive(String value) {
            addCriterion("upper(FLEET_NAME) like", value.toUpperCase(), "fleetName");
            return (Criteria) this;
        }

        public Criteria andVehicleNoLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_NO) like", value.toUpperCase(), "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andDriverNameLikeInsensitive(String value) {
            addCriterion("upper(DRIVER_NAME) like", value.toUpperCase(), "driverName");
            return (Criteria) this;
        }

        public Criteria andClientNameLikeInsensitive(String value) {
            addCriterion("upper(CLIENT_NAME) like", value.toUpperCase(), "clientName");
            return (Criteria) this;
        }

        public Criteria andClientEmailLikeInsensitive(String value) {
            addCriterion("upper(CLIENT_EMAIL) like", value.toUpperCase(), "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientTelLikeInsensitive(String value) {
            addCriterion("upper(CLIENT_TEL) like", value.toUpperCase(), "clientTel");
            return (Criteria) this;
        }

        public Criteria andBillNoLikeInsensitive(String value) {
            addCriterion("upper(BILL_NO) like", value.toUpperCase(), "billNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoLikeInsensitive(String value) {
            addCriterion("upper(BOX_NO) like", value.toUpperCase(), "boxNo");
            return (Criteria) this;
        }

        public Criteria andSealNoLikeInsensitive(String value) {
            addCriterion("upper(SEAL_NO) like", value.toUpperCase(), "sealNo");
            return (Criteria) this;
        }

        public Criteria andBoxTypeLikeInsensitive(String value) {
            addCriterion("upper(BOX_TYPE) like", value.toUpperCase(), "boxType");
            return (Criteria) this;
        }

        public Criteria andReachTimeLikeInsensitive(String value) {
            addCriterion("upper(REACH_TIME) like", value.toUpperCase(), "reachTime");
            return (Criteria) this;
        }

        public Criteria andLeaveTimeLikeInsensitive(String value) {
            addCriterion("upper(LEAVE_TIME) like", value.toUpperCase(), "leaveTime");
            return (Criteria) this;
        }

        public Criteria andEntryTimeLikeInsensitive(String value) {
            addCriterion("upper(ENTRY_TIME) like", value.toUpperCase(), "entryTime");
            return (Criteria) this;
        }

        public Criteria andCheckSignLikeInsensitive(String value) {
            addCriterion("upper(CHECK_SIGN) like", value.toUpperCase(), "checkSign");
            return (Criteria) this;
        }

        public Criteria andWhiteConLikeInsensitive(String value) {
            addCriterion("upper(WHITE_CON) like", value.toUpperCase(), "whiteCon");
            return (Criteria) this;
        }

        public Criteria andVoyLikeInsensitive(String value) {
            addCriterion("upper(VOY) like", value.toUpperCase(), "voy");
            return (Criteria) this;
        }

        public Criteria andVesselLikeInsensitive(String value) {
            addCriterion("upper(VESSEL) like", value.toUpperCase(), "vessel");
            return (Criteria) this;
        }

        public Criteria andEntryAddrLikeInsensitive(String value) {
            addCriterion("upper(ENTRY_ADDR) like", value.toUpperCase(), "entryAddr");
            return (Criteria) this;
        }

        public Criteria andWaybillStatusLikeInsensitive(String value) {
            addCriterion("upper(WAYBILL_STATUS) like", value.toUpperCase(), "waybillStatus");
            return (Criteria) this;
        }

        public Criteria andAmountLikeInsensitive(String value) {
            addCriterion("upper(AMOUNT) like", value.toUpperCase(), "amount");
            return (Criteria) this;
        }

        public Criteria andTonLikeInsensitive(String value) {
            addCriterion("upper(TON) like", value.toUpperCase(), "ton");
            return (Criteria) this;
        }

        public Criteria andCubeLikeInsensitive(String value) {
            addCriterion("upper(CUBE) like", value.toUpperCase(), "cube");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeLikeInsensitive(String value) {
            addCriterion("upper(BUSINESS_TYPE) like", value.toUpperCase(), "businessType");
            return (Criteria) this;
        }

        public Criteria andCarryTypeLikeInsensitive(String value) {
            addCriterion("upper(CARRY_TYPE) like", value.toUpperCase(), "carryType");
            return (Criteria) this;
        }

        public Criteria andProductLikeInsensitive(String value) {
            addCriterion("upper(PRODUCT) like", value.toUpperCase(), "product");
            return (Criteria) this;
        }

        public Criteria andInOrOutLikeInsensitive(String value) {
            addCriterion("upper(IN_OR_OUT) like", value.toUpperCase(), "inOrOut");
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

        public Criteria andEndTimeLikeInsensitive(String value) {
            addCriterion("upper(END_TIME) like", value.toUpperCase(), "endTime");
            return (Criteria) this;
        }

        public Criteria andPutTypeLikeInsensitive(String value) {
            addCriterion("upper(PUT_TYPE) like", value.toUpperCase(), "putType");
            return (Criteria) this;
        }

        public Criteria andMoneyLikeInsensitive(String value) {
            addCriterion("upper(MONEY) like", value.toUpperCase(), "money");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalLikeInsensitive(String value) {
            addCriterion("upper(MONEY_TOTAL) like", value.toUpperCase(), "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andCarryRateLikeInsensitive(String value) {
            addCriterion("upper(CARRY_RATE) like", value.toUpperCase(), "carryRate");
            return (Criteria) this;
        }

        public Criteria andMilesLikeInsensitive(String value) {
            addCriterion("upper(MILES) like", value.toUpperCase(), "miles");
            return (Criteria) this;
        }

        public Criteria andBackFlagLikeInsensitive(String value) {
            addCriterion("upper(BACK_FLAG) like", value.toUpperCase(), "backFlag");
            return (Criteria) this;
        }

        public Criteria andSelfCodeLikeInsensitive(String value) {
            addCriterion("upper(SELF_CODE) like", value.toUpperCase(), "selfCode");
            return (Criteria) this;
        }

        public Criteria andStartTimeLikeInsensitive(String value) {
            addCriterion("upper(START_TIME) like", value.toUpperCase(), "startTime");
            return (Criteria) this;
        }

        public Criteria andRemarkLikeInsensitive(String value) {
            addCriterion("upper(REMARK) like", value.toUpperCase(), "remark");
            return (Criteria) this;
        }

        public Criteria andOtherCostLikeInsensitive(String value) {
            addCriterion("upper(OTHER_COST) like", value.toUpperCase(), "otherCost");
            return (Criteria) this;
        }

        public Criteria andEditTimeLikeInsensitive(String value) {
            addCriterion("upper(EDIT_TIME) like", value.toUpperCase(), "editTime");
            return (Criteria) this;
        }

        public Criteria andEditNameLikeInsensitive(String value) {
            addCriterion("upper(EDIT_NAME) like", value.toUpperCase(), "editName");
            return (Criteria) this;
        }

        public Criteria andExternalVehicleLikeInsensitive(String value) {
            addCriterion("upper(EXTERNAL_VEHICLE) like", value.toUpperCase(), "externalVehicle");
            return (Criteria) this;
        }

        public Criteria andMoneyOutLikeInsensitive(String value) {
            addCriterion("upper(MONEY_OUT) like", value.toUpperCase(), "moneyOut");
            return (Criteria) this;
        }

        public Criteria andMilesOutLikeInsensitive(String value) {
            addCriterion("upper(MILES_OUT) like", value.toUpperCase(), "milesOut");
            return (Criteria) this;
        }

        public Criteria andCarryRateOutLikeInsensitive(String value) {
            addCriterion("upper(CARRY_RATE_OUT) like", value.toUpperCase(), "carryRateOut");
            return (Criteria) this;
        }

        public Criteria andPackLikeInsensitive(String value) {
            addCriterion("upper(PACK) like", value.toUpperCase(), "pack");
            return (Criteria) this;
        }

        public Criteria andStandardLikeInsensitive(String value) {
            addCriterion("upper(STANDARD) like", value.toUpperCase(), "standard");
            return (Criteria) this;
        }

        public Criteria andLotLikeInsensitive(String value) {
            addCriterion("upper(LOT) like", value.toUpperCase(), "lot");
            return (Criteria) this;
        }

        public Criteria andDanRankLikeInsensitive(String value) {
            addCriterion("upper(DAN_RANK) like", value.toUpperCase(), "danRank");
            return (Criteria) this;
        }

        public Criteria andUnloadTonLikeInsensitive(String value) {
            addCriterion("upper(unload_ton) like", value.toUpperCase(), "unloadTon");
            return (Criteria) this;
        }

        public Criteria andUnloadCubeLikeInsensitive(String value) {
            addCriterion("upper(unload_cube) like", value.toUpperCase(), "unloadCube");
            return (Criteria) this;
        }

        public Criteria andPriceTypeLikeInsensitive(String value) {
            addCriterion("upper(price_type) like", value.toUpperCase(), "priceType");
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