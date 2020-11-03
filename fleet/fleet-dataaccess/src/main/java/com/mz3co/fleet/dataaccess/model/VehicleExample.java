package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class VehicleExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public VehicleExample() {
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

        public Criteria andInsurerIsNull() {
            addCriterion("INSURER is null");
            return (Criteria) this;
        }

        public Criteria andInsurerIsNotNull() {
            addCriterion("INSURER is not null");
            return (Criteria) this;
        }

        public Criteria andInsurerEqualTo(String value) {
            addCriterion("INSURER =", value, "insurer");
            return (Criteria) this;
        }

        public Criteria andInsurerNotEqualTo(String value) {
            addCriterion("INSURER <>", value, "insurer");
            return (Criteria) this;
        }

        public Criteria andInsurerGreaterThan(String value) {
            addCriterion("INSURER >", value, "insurer");
            return (Criteria) this;
        }

        public Criteria andInsurerGreaterThanOrEqualTo(String value) {
            addCriterion("INSURER >=", value, "insurer");
            return (Criteria) this;
        }

        public Criteria andInsurerLessThan(String value) {
            addCriterion("INSURER <", value, "insurer");
            return (Criteria) this;
        }

        public Criteria andInsurerLessThanOrEqualTo(String value) {
            addCriterion("INSURER <=", value, "insurer");
            return (Criteria) this;
        }

        public Criteria andInsurerLike(String value) {
            addCriterion("INSURER like", value, "insurer");
            return (Criteria) this;
        }

        public Criteria andInsurerNotLike(String value) {
            addCriterion("INSURER not like", value, "insurer");
            return (Criteria) this;
        }

        public Criteria andInsurerIn(List<String> values) {
            addCriterion("INSURER in", values, "insurer");
            return (Criteria) this;
        }

        public Criteria andInsurerNotIn(List<String> values) {
            addCriterion("INSURER not in", values, "insurer");
            return (Criteria) this;
        }

        public Criteria andInsurerBetween(String value1, String value2) {
            addCriterion("INSURER between", value1, value2, "insurer");
            return (Criteria) this;
        }

        public Criteria andInsurerNotBetween(String value1, String value2) {
            addCriterion("INSURER not between", value1, value2, "insurer");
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

        public Criteria andOwnCompanyIsNull() {
            addCriterion("OWN_COMPANY is null");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyIsNotNull() {
            addCriterion("OWN_COMPANY is not null");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyEqualTo(String value) {
            addCriterion("OWN_COMPANY =", value, "ownCompany");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyNotEqualTo(String value) {
            addCriterion("OWN_COMPANY <>", value, "ownCompany");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyGreaterThan(String value) {
            addCriterion("OWN_COMPANY >", value, "ownCompany");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyGreaterThanOrEqualTo(String value) {
            addCriterion("OWN_COMPANY >=", value, "ownCompany");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyLessThan(String value) {
            addCriterion("OWN_COMPANY <", value, "ownCompany");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyLessThanOrEqualTo(String value) {
            addCriterion("OWN_COMPANY <=", value, "ownCompany");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyLike(String value) {
            addCriterion("OWN_COMPANY like", value, "ownCompany");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyNotLike(String value) {
            addCriterion("OWN_COMPANY not like", value, "ownCompany");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyIn(List<String> values) {
            addCriterion("OWN_COMPANY in", values, "ownCompany");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyNotIn(List<String> values) {
            addCriterion("OWN_COMPANY not in", values, "ownCompany");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyBetween(String value1, String value2) {
            addCriterion("OWN_COMPANY between", value1, value2, "ownCompany");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyNotBetween(String value1, String value2) {
            addCriterion("OWN_COMPANY not between", value1, value2, "ownCompany");
            return (Criteria) this;
        }

        public Criteria andOwenDateIsNull() {
            addCriterion("OWEN_DATE is null");
            return (Criteria) this;
        }

        public Criteria andOwenDateIsNotNull() {
            addCriterion("OWEN_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andOwenDateEqualTo(String value) {
            addCriterion("OWEN_DATE =", value, "owenDate");
            return (Criteria) this;
        }

        public Criteria andOwenDateNotEqualTo(String value) {
            addCriterion("OWEN_DATE <>", value, "owenDate");
            return (Criteria) this;
        }

        public Criteria andOwenDateGreaterThan(String value) {
            addCriterion("OWEN_DATE >", value, "owenDate");
            return (Criteria) this;
        }

        public Criteria andOwenDateGreaterThanOrEqualTo(String value) {
            addCriterion("OWEN_DATE >=", value, "owenDate");
            return (Criteria) this;
        }

        public Criteria andOwenDateLessThan(String value) {
            addCriterion("OWEN_DATE <", value, "owenDate");
            return (Criteria) this;
        }

        public Criteria andOwenDateLessThanOrEqualTo(String value) {
            addCriterion("OWEN_DATE <=", value, "owenDate");
            return (Criteria) this;
        }

        public Criteria andOwenDateLike(String value) {
            addCriterion("OWEN_DATE like", value, "owenDate");
            return (Criteria) this;
        }

        public Criteria andOwenDateNotLike(String value) {
            addCriterion("OWEN_DATE not like", value, "owenDate");
            return (Criteria) this;
        }

        public Criteria andOwenDateIn(List<String> values) {
            addCriterion("OWEN_DATE in", values, "owenDate");
            return (Criteria) this;
        }

        public Criteria andOwenDateNotIn(List<String> values) {
            addCriterion("OWEN_DATE not in", values, "owenDate");
            return (Criteria) this;
        }

        public Criteria andOwenDateBetween(String value1, String value2) {
            addCriterion("OWEN_DATE between", value1, value2, "owenDate");
            return (Criteria) this;
        }

        public Criteria andOwenDateNotBetween(String value1, String value2) {
            addCriterion("OWEN_DATE not between", value1, value2, "owenDate");
            return (Criteria) this;
        }

        public Criteria andEngineNoIsNull() {
            addCriterion("ENGINE_NO is null");
            return (Criteria) this;
        }

        public Criteria andEngineNoIsNotNull() {
            addCriterion("ENGINE_NO is not null");
            return (Criteria) this;
        }

        public Criteria andEngineNoEqualTo(String value) {
            addCriterion("ENGINE_NO =", value, "engineNo");
            return (Criteria) this;
        }

        public Criteria andEngineNoNotEqualTo(String value) {
            addCriterion("ENGINE_NO <>", value, "engineNo");
            return (Criteria) this;
        }

        public Criteria andEngineNoGreaterThan(String value) {
            addCriterion("ENGINE_NO >", value, "engineNo");
            return (Criteria) this;
        }

        public Criteria andEngineNoGreaterThanOrEqualTo(String value) {
            addCriterion("ENGINE_NO >=", value, "engineNo");
            return (Criteria) this;
        }

        public Criteria andEngineNoLessThan(String value) {
            addCriterion("ENGINE_NO <", value, "engineNo");
            return (Criteria) this;
        }

        public Criteria andEngineNoLessThanOrEqualTo(String value) {
            addCriterion("ENGINE_NO <=", value, "engineNo");
            return (Criteria) this;
        }

        public Criteria andEngineNoLike(String value) {
            addCriterion("ENGINE_NO like", value, "engineNo");
            return (Criteria) this;
        }

        public Criteria andEngineNoNotLike(String value) {
            addCriterion("ENGINE_NO not like", value, "engineNo");
            return (Criteria) this;
        }

        public Criteria andEngineNoIn(List<String> values) {
            addCriterion("ENGINE_NO in", values, "engineNo");
            return (Criteria) this;
        }

        public Criteria andEngineNoNotIn(List<String> values) {
            addCriterion("ENGINE_NO not in", values, "engineNo");
            return (Criteria) this;
        }

        public Criteria andEngineNoBetween(String value1, String value2) {
            addCriterion("ENGINE_NO between", value1, value2, "engineNo");
            return (Criteria) this;
        }

        public Criteria andEngineNoNotBetween(String value1, String value2) {
            addCriterion("ENGINE_NO not between", value1, value2, "engineNo");
            return (Criteria) this;
        }

        public Criteria andServiceNoIsNull() {
            addCriterion("SERVICE_NO is null");
            return (Criteria) this;
        }

        public Criteria andServiceNoIsNotNull() {
            addCriterion("SERVICE_NO is not null");
            return (Criteria) this;
        }

        public Criteria andServiceNoEqualTo(String value) {
            addCriterion("SERVICE_NO =", value, "serviceNo");
            return (Criteria) this;
        }

        public Criteria andServiceNoNotEqualTo(String value) {
            addCriterion("SERVICE_NO <>", value, "serviceNo");
            return (Criteria) this;
        }

        public Criteria andServiceNoGreaterThan(String value) {
            addCriterion("SERVICE_NO >", value, "serviceNo");
            return (Criteria) this;
        }

        public Criteria andServiceNoGreaterThanOrEqualTo(String value) {
            addCriterion("SERVICE_NO >=", value, "serviceNo");
            return (Criteria) this;
        }

        public Criteria andServiceNoLessThan(String value) {
            addCriterion("SERVICE_NO <", value, "serviceNo");
            return (Criteria) this;
        }

        public Criteria andServiceNoLessThanOrEqualTo(String value) {
            addCriterion("SERVICE_NO <=", value, "serviceNo");
            return (Criteria) this;
        }

        public Criteria andServiceNoLike(String value) {
            addCriterion("SERVICE_NO like", value, "serviceNo");
            return (Criteria) this;
        }

        public Criteria andServiceNoNotLike(String value) {
            addCriterion("SERVICE_NO not like", value, "serviceNo");
            return (Criteria) this;
        }

        public Criteria andServiceNoIn(List<String> values) {
            addCriterion("SERVICE_NO in", values, "serviceNo");
            return (Criteria) this;
        }

        public Criteria andServiceNoNotIn(List<String> values) {
            addCriterion("SERVICE_NO not in", values, "serviceNo");
            return (Criteria) this;
        }

        public Criteria andServiceNoBetween(String value1, String value2) {
            addCriterion("SERVICE_NO between", value1, value2, "serviceNo");
            return (Criteria) this;
        }

        public Criteria andServiceNoNotBetween(String value1, String value2) {
            addCriterion("SERVICE_NO not between", value1, value2, "serviceNo");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1IsNull() {
            addCriterion("EXAMINE_SEASON_DATE1 is null");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1IsNotNull() {
            addCriterion("EXAMINE_SEASON_DATE1 is not null");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1EqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE1 =", value, "examineSeasonDate1");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1NotEqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE1 <>", value, "examineSeasonDate1");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1GreaterThan(String value) {
            addCriterion("EXAMINE_SEASON_DATE1 >", value, "examineSeasonDate1");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1GreaterThanOrEqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE1 >=", value, "examineSeasonDate1");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1LessThan(String value) {
            addCriterion("EXAMINE_SEASON_DATE1 <", value, "examineSeasonDate1");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1LessThanOrEqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE1 <=", value, "examineSeasonDate1");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1Like(String value) {
            addCriterion("EXAMINE_SEASON_DATE1 like", value, "examineSeasonDate1");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1NotLike(String value) {
            addCriterion("EXAMINE_SEASON_DATE1 not like", value, "examineSeasonDate1");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1In(List<String> values) {
            addCriterion("EXAMINE_SEASON_DATE1 in", values, "examineSeasonDate1");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1NotIn(List<String> values) {
            addCriterion("EXAMINE_SEASON_DATE1 not in", values, "examineSeasonDate1");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1Between(String value1, String value2) {
            addCriterion("EXAMINE_SEASON_DATE1 between", value1, value2, "examineSeasonDate1");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1NotBetween(String value1, String value2) {
            addCriterion("EXAMINE_SEASON_DATE1 not between", value1, value2, "examineSeasonDate1");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2IsNull() {
            addCriterion("EXAMINE_SEASON_DATE2 is null");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2IsNotNull() {
            addCriterion("EXAMINE_SEASON_DATE2 is not null");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2EqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE2 =", value, "examineSeasonDate2");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2NotEqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE2 <>", value, "examineSeasonDate2");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2GreaterThan(String value) {
            addCriterion("EXAMINE_SEASON_DATE2 >", value, "examineSeasonDate2");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2GreaterThanOrEqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE2 >=", value, "examineSeasonDate2");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2LessThan(String value) {
            addCriterion("EXAMINE_SEASON_DATE2 <", value, "examineSeasonDate2");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2LessThanOrEqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE2 <=", value, "examineSeasonDate2");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2Like(String value) {
            addCriterion("EXAMINE_SEASON_DATE2 like", value, "examineSeasonDate2");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2NotLike(String value) {
            addCriterion("EXAMINE_SEASON_DATE2 not like", value, "examineSeasonDate2");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2In(List<String> values) {
            addCriterion("EXAMINE_SEASON_DATE2 in", values, "examineSeasonDate2");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2NotIn(List<String> values) {
            addCriterion("EXAMINE_SEASON_DATE2 not in", values, "examineSeasonDate2");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2Between(String value1, String value2) {
            addCriterion("EXAMINE_SEASON_DATE2 between", value1, value2, "examineSeasonDate2");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2NotBetween(String value1, String value2) {
            addCriterion("EXAMINE_SEASON_DATE2 not between", value1, value2, "examineSeasonDate2");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3IsNull() {
            addCriterion("EXAMINE_SEASON_DATE3 is null");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3IsNotNull() {
            addCriterion("EXAMINE_SEASON_DATE3 is not null");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3EqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE3 =", value, "examineSeasonDate3");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3NotEqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE3 <>", value, "examineSeasonDate3");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3GreaterThan(String value) {
            addCriterion("EXAMINE_SEASON_DATE3 >", value, "examineSeasonDate3");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3GreaterThanOrEqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE3 >=", value, "examineSeasonDate3");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3LessThan(String value) {
            addCriterion("EXAMINE_SEASON_DATE3 <", value, "examineSeasonDate3");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3LessThanOrEqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE3 <=", value, "examineSeasonDate3");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3Like(String value) {
            addCriterion("EXAMINE_SEASON_DATE3 like", value, "examineSeasonDate3");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3NotLike(String value) {
            addCriterion("EXAMINE_SEASON_DATE3 not like", value, "examineSeasonDate3");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3In(List<String> values) {
            addCriterion("EXAMINE_SEASON_DATE3 in", values, "examineSeasonDate3");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3NotIn(List<String> values) {
            addCriterion("EXAMINE_SEASON_DATE3 not in", values, "examineSeasonDate3");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3Between(String value1, String value2) {
            addCriterion("EXAMINE_SEASON_DATE3 between", value1, value2, "examineSeasonDate3");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3NotBetween(String value1, String value2) {
            addCriterion("EXAMINE_SEASON_DATE3 not between", value1, value2, "examineSeasonDate3");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4IsNull() {
            addCriterion("EXAMINE_SEASON_DATE4 is null");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4IsNotNull() {
            addCriterion("EXAMINE_SEASON_DATE4 is not null");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4EqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE4 =", value, "examineSeasonDate4");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4NotEqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE4 <>", value, "examineSeasonDate4");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4GreaterThan(String value) {
            addCriterion("EXAMINE_SEASON_DATE4 >", value, "examineSeasonDate4");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4GreaterThanOrEqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE4 >=", value, "examineSeasonDate4");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4LessThan(String value) {
            addCriterion("EXAMINE_SEASON_DATE4 <", value, "examineSeasonDate4");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4LessThanOrEqualTo(String value) {
            addCriterion("EXAMINE_SEASON_DATE4 <=", value, "examineSeasonDate4");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4Like(String value) {
            addCriterion("EXAMINE_SEASON_DATE4 like", value, "examineSeasonDate4");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4NotLike(String value) {
            addCriterion("EXAMINE_SEASON_DATE4 not like", value, "examineSeasonDate4");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4In(List<String> values) {
            addCriterion("EXAMINE_SEASON_DATE4 in", values, "examineSeasonDate4");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4NotIn(List<String> values) {
            addCriterion("EXAMINE_SEASON_DATE4 not in", values, "examineSeasonDate4");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4Between(String value1, String value2) {
            addCriterion("EXAMINE_SEASON_DATE4 between", value1, value2, "examineSeasonDate4");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4NotBetween(String value1, String value2) {
            addCriterion("EXAMINE_SEASON_DATE4 not between", value1, value2, "examineSeasonDate4");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1IsNull() {
            addCriterion("SERVICE_EXAMINE_DATE1 is null");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1IsNotNull() {
            addCriterion("SERVICE_EXAMINE_DATE1 is not null");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1EqualTo(String value) {
            addCriterion("SERVICE_EXAMINE_DATE1 =", value, "serviceExamineDate1");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1NotEqualTo(String value) {
            addCriterion("SERVICE_EXAMINE_DATE1 <>", value, "serviceExamineDate1");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1GreaterThan(String value) {
            addCriterion("SERVICE_EXAMINE_DATE1 >", value, "serviceExamineDate1");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1GreaterThanOrEqualTo(String value) {
            addCriterion("SERVICE_EXAMINE_DATE1 >=", value, "serviceExamineDate1");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1LessThan(String value) {
            addCriterion("SERVICE_EXAMINE_DATE1 <", value, "serviceExamineDate1");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1LessThanOrEqualTo(String value) {
            addCriterion("SERVICE_EXAMINE_DATE1 <=", value, "serviceExamineDate1");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1Like(String value) {
            addCriterion("SERVICE_EXAMINE_DATE1 like", value, "serviceExamineDate1");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1NotLike(String value) {
            addCriterion("SERVICE_EXAMINE_DATE1 not like", value, "serviceExamineDate1");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1In(List<String> values) {
            addCriterion("SERVICE_EXAMINE_DATE1 in", values, "serviceExamineDate1");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1NotIn(List<String> values) {
            addCriterion("SERVICE_EXAMINE_DATE1 not in", values, "serviceExamineDate1");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1Between(String value1, String value2) {
            addCriterion("SERVICE_EXAMINE_DATE1 between", value1, value2, "serviceExamineDate1");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1NotBetween(String value1, String value2) {
            addCriterion("SERVICE_EXAMINE_DATE1 not between", value1, value2, "serviceExamineDate1");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2IsNull() {
            addCriterion("SERVICE_EXAMINE_DATE2 is null");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2IsNotNull() {
            addCriterion("SERVICE_EXAMINE_DATE2 is not null");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2EqualTo(String value) {
            addCriterion("SERVICE_EXAMINE_DATE2 =", value, "serviceExamineDate2");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2NotEqualTo(String value) {
            addCriterion("SERVICE_EXAMINE_DATE2 <>", value, "serviceExamineDate2");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2GreaterThan(String value) {
            addCriterion("SERVICE_EXAMINE_DATE2 >", value, "serviceExamineDate2");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2GreaterThanOrEqualTo(String value) {
            addCriterion("SERVICE_EXAMINE_DATE2 >=", value, "serviceExamineDate2");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2LessThan(String value) {
            addCriterion("SERVICE_EXAMINE_DATE2 <", value, "serviceExamineDate2");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2LessThanOrEqualTo(String value) {
            addCriterion("SERVICE_EXAMINE_DATE2 <=", value, "serviceExamineDate2");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2Like(String value) {
            addCriterion("SERVICE_EXAMINE_DATE2 like", value, "serviceExamineDate2");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2NotLike(String value) {
            addCriterion("SERVICE_EXAMINE_DATE2 not like", value, "serviceExamineDate2");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2In(List<String> values) {
            addCriterion("SERVICE_EXAMINE_DATE2 in", values, "serviceExamineDate2");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2NotIn(List<String> values) {
            addCriterion("SERVICE_EXAMINE_DATE2 not in", values, "serviceExamineDate2");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2Between(String value1, String value2) {
            addCriterion("SERVICE_EXAMINE_DATE2 between", value1, value2, "serviceExamineDate2");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2NotBetween(String value1, String value2) {
            addCriterion("SERVICE_EXAMINE_DATE2 not between", value1, value2, "serviceExamineDate2");
            return (Criteria) this;
        }

        public Criteria andExamineResultIsNull() {
            addCriterion("EXAMINE_RESULT is null");
            return (Criteria) this;
        }

        public Criteria andExamineResultIsNotNull() {
            addCriterion("EXAMINE_RESULT is not null");
            return (Criteria) this;
        }

        public Criteria andExamineResultEqualTo(String value) {
            addCriterion("EXAMINE_RESULT =", value, "examineResult");
            return (Criteria) this;
        }

        public Criteria andExamineResultNotEqualTo(String value) {
            addCriterion("EXAMINE_RESULT <>", value, "examineResult");
            return (Criteria) this;
        }

        public Criteria andExamineResultGreaterThan(String value) {
            addCriterion("EXAMINE_RESULT >", value, "examineResult");
            return (Criteria) this;
        }

        public Criteria andExamineResultGreaterThanOrEqualTo(String value) {
            addCriterion("EXAMINE_RESULT >=", value, "examineResult");
            return (Criteria) this;
        }

        public Criteria andExamineResultLessThan(String value) {
            addCriterion("EXAMINE_RESULT <", value, "examineResult");
            return (Criteria) this;
        }

        public Criteria andExamineResultLessThanOrEqualTo(String value) {
            addCriterion("EXAMINE_RESULT <=", value, "examineResult");
            return (Criteria) this;
        }

        public Criteria andExamineResultLike(String value) {
            addCriterion("EXAMINE_RESULT like", value, "examineResult");
            return (Criteria) this;
        }

        public Criteria andExamineResultNotLike(String value) {
            addCriterion("EXAMINE_RESULT not like", value, "examineResult");
            return (Criteria) this;
        }

        public Criteria andExamineResultIn(List<String> values) {
            addCriterion("EXAMINE_RESULT in", values, "examineResult");
            return (Criteria) this;
        }

        public Criteria andExamineResultNotIn(List<String> values) {
            addCriterion("EXAMINE_RESULT not in", values, "examineResult");
            return (Criteria) this;
        }

        public Criteria andExamineResultBetween(String value1, String value2) {
            addCriterion("EXAMINE_RESULT between", value1, value2, "examineResult");
            return (Criteria) this;
        }

        public Criteria andExamineResultNotBetween(String value1, String value2) {
            addCriterion("EXAMINE_RESULT not between", value1, value2, "examineResult");
            return (Criteria) this;
        }

        public Criteria andVehicleTonIsNull() {
            addCriterion("VEHICLE_TON is null");
            return (Criteria) this;
        }

        public Criteria andVehicleTonIsNotNull() {
            addCriterion("VEHICLE_TON is not null");
            return (Criteria) this;
        }

        public Criteria andVehicleTonEqualTo(String value) {
            addCriterion("VEHICLE_TON =", value, "vehicleTon");
            return (Criteria) this;
        }

        public Criteria andVehicleTonNotEqualTo(String value) {
            addCriterion("VEHICLE_TON <>", value, "vehicleTon");
            return (Criteria) this;
        }

        public Criteria andVehicleTonGreaterThan(String value) {
            addCriterion("VEHICLE_TON >", value, "vehicleTon");
            return (Criteria) this;
        }

        public Criteria andVehicleTonGreaterThanOrEqualTo(String value) {
            addCriterion("VEHICLE_TON >=", value, "vehicleTon");
            return (Criteria) this;
        }

        public Criteria andVehicleTonLessThan(String value) {
            addCriterion("VEHICLE_TON <", value, "vehicleTon");
            return (Criteria) this;
        }

        public Criteria andVehicleTonLessThanOrEqualTo(String value) {
            addCriterion("VEHICLE_TON <=", value, "vehicleTon");
            return (Criteria) this;
        }

        public Criteria andVehicleTonLike(String value) {
            addCriterion("VEHICLE_TON like", value, "vehicleTon");
            return (Criteria) this;
        }

        public Criteria andVehicleTonNotLike(String value) {
            addCriterion("VEHICLE_TON not like", value, "vehicleTon");
            return (Criteria) this;
        }

        public Criteria andVehicleTonIn(List<String> values) {
            addCriterion("VEHICLE_TON in", values, "vehicleTon");
            return (Criteria) this;
        }

        public Criteria andVehicleTonNotIn(List<String> values) {
            addCriterion("VEHICLE_TON not in", values, "vehicleTon");
            return (Criteria) this;
        }

        public Criteria andVehicleTonBetween(String value1, String value2) {
            addCriterion("VEHICLE_TON between", value1, value2, "vehicleTon");
            return (Criteria) this;
        }

        public Criteria andVehicleTonNotBetween(String value1, String value2) {
            addCriterion("VEHICLE_TON not between", value1, value2, "vehicleTon");
            return (Criteria) this;
        }

        public Criteria andIsDhyIsNull() {
            addCriterion("IS_DHY is null");
            return (Criteria) this;
        }

        public Criteria andIsDhyIsNotNull() {
            addCriterion("IS_DHY is not null");
            return (Criteria) this;
        }

        public Criteria andIsDhyEqualTo(String value) {
            addCriterion("IS_DHY =", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyNotEqualTo(String value) {
            addCriterion("IS_DHY <>", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyGreaterThan(String value) {
            addCriterion("IS_DHY >", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyGreaterThanOrEqualTo(String value) {
            addCriterion("IS_DHY >=", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyLessThan(String value) {
            addCriterion("IS_DHY <", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyLessThanOrEqualTo(String value) {
            addCriterion("IS_DHY <=", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyLike(String value) {
            addCriterion("IS_DHY like", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyNotLike(String value) {
            addCriterion("IS_DHY not like", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyIn(List<String> values) {
            addCriterion("IS_DHY in", values, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyNotIn(List<String> values) {
            addCriterion("IS_DHY not in", values, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyBetween(String value1, String value2) {
            addCriterion("IS_DHY between", value1, value2, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyNotBetween(String value1, String value2) {
            addCriterion("IS_DHY not between", value1, value2, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsJkIsNull() {
            addCriterion("IS_JK is null");
            return (Criteria) this;
        }

        public Criteria andIsJkIsNotNull() {
            addCriterion("IS_JK is not null");
            return (Criteria) this;
        }

        public Criteria andIsJkEqualTo(String value) {
            addCriterion("IS_JK =", value, "isJk");
            return (Criteria) this;
        }

        public Criteria andIsJkNotEqualTo(String value) {
            addCriterion("IS_JK <>", value, "isJk");
            return (Criteria) this;
        }

        public Criteria andIsJkGreaterThan(String value) {
            addCriterion("IS_JK >", value, "isJk");
            return (Criteria) this;
        }

        public Criteria andIsJkGreaterThanOrEqualTo(String value) {
            addCriterion("IS_JK >=", value, "isJk");
            return (Criteria) this;
        }

        public Criteria andIsJkLessThan(String value) {
            addCriterion("IS_JK <", value, "isJk");
            return (Criteria) this;
        }

        public Criteria andIsJkLessThanOrEqualTo(String value) {
            addCriterion("IS_JK <=", value, "isJk");
            return (Criteria) this;
        }

        public Criteria andIsJkLike(String value) {
            addCriterion("IS_JK like", value, "isJk");
            return (Criteria) this;
        }

        public Criteria andIsJkNotLike(String value) {
            addCriterion("IS_JK not like", value, "isJk");
            return (Criteria) this;
        }

        public Criteria andIsJkIn(List<String> values) {
            addCriterion("IS_JK in", values, "isJk");
            return (Criteria) this;
        }

        public Criteria andIsJkNotIn(List<String> values) {
            addCriterion("IS_JK not in", values, "isJk");
            return (Criteria) this;
        }

        public Criteria andIsJkBetween(String value1, String value2) {
            addCriterion("IS_JK between", value1, value2, "isJk");
            return (Criteria) this;
        }

        public Criteria andIsJkNotBetween(String value1, String value2) {
            addCriterion("IS_JK not between", value1, value2, "isJk");
            return (Criteria) this;
        }

        public Criteria andTrayNumIsNull() {
            addCriterion("TRAY_NUM is null");
            return (Criteria) this;
        }

        public Criteria andTrayNumIsNotNull() {
            addCriterion("TRAY_NUM is not null");
            return (Criteria) this;
        }

        public Criteria andTrayNumEqualTo(String value) {
            addCriterion("TRAY_NUM =", value, "trayNum");
            return (Criteria) this;
        }

        public Criteria andTrayNumNotEqualTo(String value) {
            addCriterion("TRAY_NUM <>", value, "trayNum");
            return (Criteria) this;
        }

        public Criteria andTrayNumGreaterThan(String value) {
            addCriterion("TRAY_NUM >", value, "trayNum");
            return (Criteria) this;
        }

        public Criteria andTrayNumGreaterThanOrEqualTo(String value) {
            addCriterion("TRAY_NUM >=", value, "trayNum");
            return (Criteria) this;
        }

        public Criteria andTrayNumLessThan(String value) {
            addCriterion("TRAY_NUM <", value, "trayNum");
            return (Criteria) this;
        }

        public Criteria andTrayNumLessThanOrEqualTo(String value) {
            addCriterion("TRAY_NUM <=", value, "trayNum");
            return (Criteria) this;
        }

        public Criteria andTrayNumLike(String value) {
            addCriterion("TRAY_NUM like", value, "trayNum");
            return (Criteria) this;
        }

        public Criteria andTrayNumNotLike(String value) {
            addCriterion("TRAY_NUM not like", value, "trayNum");
            return (Criteria) this;
        }

        public Criteria andTrayNumIn(List<String> values) {
            addCriterion("TRAY_NUM in", values, "trayNum");
            return (Criteria) this;
        }

        public Criteria andTrayNumNotIn(List<String> values) {
            addCriterion("TRAY_NUM not in", values, "trayNum");
            return (Criteria) this;
        }

        public Criteria andTrayNumBetween(String value1, String value2) {
            addCriterion("TRAY_NUM between", value1, value2, "trayNum");
            return (Criteria) this;
        }

        public Criteria andTrayNumNotBetween(String value1, String value2) {
            addCriterion("TRAY_NUM not between", value1, value2, "trayNum");
            return (Criteria) this;
        }

        public Criteria andGpsSimIsNull() {
            addCriterion("GPS_SIM is null");
            return (Criteria) this;
        }

        public Criteria andGpsSimIsNotNull() {
            addCriterion("GPS_SIM is not null");
            return (Criteria) this;
        }

        public Criteria andGpsSimEqualTo(String value) {
            addCriterion("GPS_SIM =", value, "gpsSim");
            return (Criteria) this;
        }

        public Criteria andGpsSimNotEqualTo(String value) {
            addCriterion("GPS_SIM <>", value, "gpsSim");
            return (Criteria) this;
        }

        public Criteria andGpsSimGreaterThan(String value) {
            addCriterion("GPS_SIM >", value, "gpsSim");
            return (Criteria) this;
        }

        public Criteria andGpsSimGreaterThanOrEqualTo(String value) {
            addCriterion("GPS_SIM >=", value, "gpsSim");
            return (Criteria) this;
        }

        public Criteria andGpsSimLessThan(String value) {
            addCriterion("GPS_SIM <", value, "gpsSim");
            return (Criteria) this;
        }

        public Criteria andGpsSimLessThanOrEqualTo(String value) {
            addCriterion("GPS_SIM <=", value, "gpsSim");
            return (Criteria) this;
        }

        public Criteria andGpsSimLike(String value) {
            addCriterion("GPS_SIM like", value, "gpsSim");
            return (Criteria) this;
        }

        public Criteria andGpsSimNotLike(String value) {
            addCriterion("GPS_SIM not like", value, "gpsSim");
            return (Criteria) this;
        }

        public Criteria andGpsSimIn(List<String> values) {
            addCriterion("GPS_SIM in", values, "gpsSim");
            return (Criteria) this;
        }

        public Criteria andGpsSimNotIn(List<String> values) {
            addCriterion("GPS_SIM not in", values, "gpsSim");
            return (Criteria) this;
        }

        public Criteria andGpsSimBetween(String value1, String value2) {
            addCriterion("GPS_SIM between", value1, value2, "gpsSim");
            return (Criteria) this;
        }

        public Criteria andGpsSimNotBetween(String value1, String value2) {
            addCriterion("GPS_SIM not between", value1, value2, "gpsSim");
            return (Criteria) this;
        }

        public Criteria andTrailerNoIsNull() {
            addCriterion("TRAILER_NO is null");
            return (Criteria) this;
        }

        public Criteria andTrailerNoIsNotNull() {
            addCriterion("TRAILER_NO is not null");
            return (Criteria) this;
        }

        public Criteria andTrailerNoEqualTo(String value) {
            addCriterion("TRAILER_NO =", value, "trailerNo");
            return (Criteria) this;
        }

        public Criteria andTrailerNoNotEqualTo(String value) {
            addCriterion("TRAILER_NO <>", value, "trailerNo");
            return (Criteria) this;
        }

        public Criteria andTrailerNoGreaterThan(String value) {
            addCriterion("TRAILER_NO >", value, "trailerNo");
            return (Criteria) this;
        }

        public Criteria andTrailerNoGreaterThanOrEqualTo(String value) {
            addCriterion("TRAILER_NO >=", value, "trailerNo");
            return (Criteria) this;
        }

        public Criteria andTrailerNoLessThan(String value) {
            addCriterion("TRAILER_NO <", value, "trailerNo");
            return (Criteria) this;
        }

        public Criteria andTrailerNoLessThanOrEqualTo(String value) {
            addCriterion("TRAILER_NO <=", value, "trailerNo");
            return (Criteria) this;
        }

        public Criteria andTrailerNoLike(String value) {
            addCriterion("TRAILER_NO like", value, "trailerNo");
            return (Criteria) this;
        }

        public Criteria andTrailerNoNotLike(String value) {
            addCriterion("TRAILER_NO not like", value, "trailerNo");
            return (Criteria) this;
        }

        public Criteria andTrailerNoIn(List<String> values) {
            addCriterion("TRAILER_NO in", values, "trailerNo");
            return (Criteria) this;
        }

        public Criteria andTrailerNoNotIn(List<String> values) {
            addCriterion("TRAILER_NO not in", values, "trailerNo");
            return (Criteria) this;
        }

        public Criteria andTrailerNoBetween(String value1, String value2) {
            addCriterion("TRAILER_NO between", value1, value2, "trailerNo");
            return (Criteria) this;
        }

        public Criteria andTrailerNoNotBetween(String value1, String value2) {
            addCriterion("TRAILER_NO not between", value1, value2, "trailerNo");
            return (Criteria) this;
        }

        public Criteria andDriverIsNull() {
            addCriterion("DRIVER is null");
            return (Criteria) this;
        }

        public Criteria andDriverIsNotNull() {
            addCriterion("DRIVER is not null");
            return (Criteria) this;
        }

        public Criteria andDriverEqualTo(String value) {
            addCriterion("DRIVER =", value, "driver");
            return (Criteria) this;
        }

        public Criteria andDriverNotEqualTo(String value) {
            addCriterion("DRIVER <>", value, "driver");
            return (Criteria) this;
        }

        public Criteria andDriverGreaterThan(String value) {
            addCriterion("DRIVER >", value, "driver");
            return (Criteria) this;
        }

        public Criteria andDriverGreaterThanOrEqualTo(String value) {
            addCriterion("DRIVER >=", value, "driver");
            return (Criteria) this;
        }

        public Criteria andDriverLessThan(String value) {
            addCriterion("DRIVER <", value, "driver");
            return (Criteria) this;
        }

        public Criteria andDriverLessThanOrEqualTo(String value) {
            addCriterion("DRIVER <=", value, "driver");
            return (Criteria) this;
        }

        public Criteria andDriverLike(String value) {
            addCriterion("DRIVER like", value, "driver");
            return (Criteria) this;
        }

        public Criteria andDriverNotLike(String value) {
            addCriterion("DRIVER not like", value, "driver");
            return (Criteria) this;
        }

        public Criteria andDriverIn(List<String> values) {
            addCriterion("DRIVER in", values, "driver");
            return (Criteria) this;
        }

        public Criteria andDriverNotIn(List<String> values) {
            addCriterion("DRIVER not in", values, "driver");
            return (Criteria) this;
        }

        public Criteria andDriverBetween(String value1, String value2) {
            addCriterion("DRIVER between", value1, value2, "driver");
            return (Criteria) this;
        }

        public Criteria andDriverNotBetween(String value1, String value2) {
            addCriterion("DRIVER not between", value1, value2, "driver");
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

        public Criteria andReplaceDriverIsNull() {
            addCriterion("REPLACE_DRIVER is null");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverIsNotNull() {
            addCriterion("REPLACE_DRIVER is not null");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverEqualTo(String value) {
            addCriterion("REPLACE_DRIVER =", value, "replaceDriver");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverNotEqualTo(String value) {
            addCriterion("REPLACE_DRIVER <>", value, "replaceDriver");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverGreaterThan(String value) {
            addCriterion("REPLACE_DRIVER >", value, "replaceDriver");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverGreaterThanOrEqualTo(String value) {
            addCriterion("REPLACE_DRIVER >=", value, "replaceDriver");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverLessThan(String value) {
            addCriterion("REPLACE_DRIVER <", value, "replaceDriver");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverLessThanOrEqualTo(String value) {
            addCriterion("REPLACE_DRIVER <=", value, "replaceDriver");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverLike(String value) {
            addCriterion("REPLACE_DRIVER like", value, "replaceDriver");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverNotLike(String value) {
            addCriterion("REPLACE_DRIVER not like", value, "replaceDriver");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverIn(List<String> values) {
            addCriterion("REPLACE_DRIVER in", values, "replaceDriver");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverNotIn(List<String> values) {
            addCriterion("REPLACE_DRIVER not in", values, "replaceDriver");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverBetween(String value1, String value2) {
            addCriterion("REPLACE_DRIVER between", value1, value2, "replaceDriver");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverNotBetween(String value1, String value2) {
            addCriterion("REPLACE_DRIVER not between", value1, value2, "replaceDriver");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverIsNull() {
            addCriterion("DEPUTY_DRIVER is null");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverIsNotNull() {
            addCriterion("DEPUTY_DRIVER is not null");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverEqualTo(String value) {
            addCriterion("DEPUTY_DRIVER =", value, "deputyDriver");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverNotEqualTo(String value) {
            addCriterion("DEPUTY_DRIVER <>", value, "deputyDriver");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverGreaterThan(String value) {
            addCriterion("DEPUTY_DRIVER >", value, "deputyDriver");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverGreaterThanOrEqualTo(String value) {
            addCriterion("DEPUTY_DRIVER >=", value, "deputyDriver");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverLessThan(String value) {
            addCriterion("DEPUTY_DRIVER <", value, "deputyDriver");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverLessThanOrEqualTo(String value) {
            addCriterion("DEPUTY_DRIVER <=", value, "deputyDriver");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverLike(String value) {
            addCriterion("DEPUTY_DRIVER like", value, "deputyDriver");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverNotLike(String value) {
            addCriterion("DEPUTY_DRIVER not like", value, "deputyDriver");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverIn(List<String> values) {
            addCriterion("DEPUTY_DRIVER in", values, "deputyDriver");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverNotIn(List<String> values) {
            addCriterion("DEPUTY_DRIVER not in", values, "deputyDriver");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverBetween(String value1, String value2) {
            addCriterion("DEPUTY_DRIVER between", value1, value2, "deputyDriver");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverNotBetween(String value1, String value2) {
            addCriterion("DEPUTY_DRIVER not between", value1, value2, "deputyDriver");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelIsNull() {
            addCriterion("REPLACE_DRIVER_TEL is null");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelIsNotNull() {
            addCriterion("REPLACE_DRIVER_TEL is not null");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelEqualTo(String value) {
            addCriterion("REPLACE_DRIVER_TEL =", value, "replaceDriverTel");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelNotEqualTo(String value) {
            addCriterion("REPLACE_DRIVER_TEL <>", value, "replaceDriverTel");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelGreaterThan(String value) {
            addCriterion("REPLACE_DRIVER_TEL >", value, "replaceDriverTel");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelGreaterThanOrEqualTo(String value) {
            addCriterion("REPLACE_DRIVER_TEL >=", value, "replaceDriverTel");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelLessThan(String value) {
            addCriterion("REPLACE_DRIVER_TEL <", value, "replaceDriverTel");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelLessThanOrEqualTo(String value) {
            addCriterion("REPLACE_DRIVER_TEL <=", value, "replaceDriverTel");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelLike(String value) {
            addCriterion("REPLACE_DRIVER_TEL like", value, "replaceDriverTel");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelNotLike(String value) {
            addCriterion("REPLACE_DRIVER_TEL not like", value, "replaceDriverTel");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelIn(List<String> values) {
            addCriterion("REPLACE_DRIVER_TEL in", values, "replaceDriverTel");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelNotIn(List<String> values) {
            addCriterion("REPLACE_DRIVER_TEL not in", values, "replaceDriverTel");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelBetween(String value1, String value2) {
            addCriterion("REPLACE_DRIVER_TEL between", value1, value2, "replaceDriverTel");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelNotBetween(String value1, String value2) {
            addCriterion("REPLACE_DRIVER_TEL not between", value1, value2, "replaceDriverTel");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelIsNull() {
            addCriterion("DEPUTY_DRIVER_TEL is null");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelIsNotNull() {
            addCriterion("DEPUTY_DRIVER_TEL is not null");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelEqualTo(String value) {
            addCriterion("DEPUTY_DRIVER_TEL =", value, "deputyDriverTel");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelNotEqualTo(String value) {
            addCriterion("DEPUTY_DRIVER_TEL <>", value, "deputyDriverTel");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelGreaterThan(String value) {
            addCriterion("DEPUTY_DRIVER_TEL >", value, "deputyDriverTel");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelGreaterThanOrEqualTo(String value) {
            addCriterion("DEPUTY_DRIVER_TEL >=", value, "deputyDriverTel");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelLessThan(String value) {
            addCriterion("DEPUTY_DRIVER_TEL <", value, "deputyDriverTel");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelLessThanOrEqualTo(String value) {
            addCriterion("DEPUTY_DRIVER_TEL <=", value, "deputyDriverTel");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelLike(String value) {
            addCriterion("DEPUTY_DRIVER_TEL like", value, "deputyDriverTel");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelNotLike(String value) {
            addCriterion("DEPUTY_DRIVER_TEL not like", value, "deputyDriverTel");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelIn(List<String> values) {
            addCriterion("DEPUTY_DRIVER_TEL in", values, "deputyDriverTel");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelNotIn(List<String> values) {
            addCriterion("DEPUTY_DRIVER_TEL not in", values, "deputyDriverTel");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelBetween(String value1, String value2) {
            addCriterion("DEPUTY_DRIVER_TEL between", value1, value2, "deputyDriverTel");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelNotBetween(String value1, String value2) {
            addCriterion("DEPUTY_DRIVER_TEL not between", value1, value2, "deputyDriverTel");
            return (Criteria) this;
        }

        public Criteria andSupercargoIsNull() {
            addCriterion("SUPERCARGO is null");
            return (Criteria) this;
        }

        public Criteria andSupercargoIsNotNull() {
            addCriterion("SUPERCARGO is not null");
            return (Criteria) this;
        }

        public Criteria andSupercargoEqualTo(String value) {
            addCriterion("SUPERCARGO =", value, "supercargo");
            return (Criteria) this;
        }

        public Criteria andSupercargoNotEqualTo(String value) {
            addCriterion("SUPERCARGO <>", value, "supercargo");
            return (Criteria) this;
        }

        public Criteria andSupercargoGreaterThan(String value) {
            addCriterion("SUPERCARGO >", value, "supercargo");
            return (Criteria) this;
        }

        public Criteria andSupercargoGreaterThanOrEqualTo(String value) {
            addCriterion("SUPERCARGO >=", value, "supercargo");
            return (Criteria) this;
        }

        public Criteria andSupercargoLessThan(String value) {
            addCriterion("SUPERCARGO <", value, "supercargo");
            return (Criteria) this;
        }

        public Criteria andSupercargoLessThanOrEqualTo(String value) {
            addCriterion("SUPERCARGO <=", value, "supercargo");
            return (Criteria) this;
        }

        public Criteria andSupercargoLike(String value) {
            addCriterion("SUPERCARGO like", value, "supercargo");
            return (Criteria) this;
        }

        public Criteria andSupercargoNotLike(String value) {
            addCriterion("SUPERCARGO not like", value, "supercargo");
            return (Criteria) this;
        }

        public Criteria andSupercargoIn(List<String> values) {
            addCriterion("SUPERCARGO in", values, "supercargo");
            return (Criteria) this;
        }

        public Criteria andSupercargoNotIn(List<String> values) {
            addCriterion("SUPERCARGO not in", values, "supercargo");
            return (Criteria) this;
        }

        public Criteria andSupercargoBetween(String value1, String value2) {
            addCriterion("SUPERCARGO between", value1, value2, "supercargo");
            return (Criteria) this;
        }

        public Criteria andSupercargoNotBetween(String value1, String value2) {
            addCriterion("SUPERCARGO not between", value1, value2, "supercargo");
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

        public Criteria andInsuranceDateStartIsNull() {
            addCriterion("INSURANCE_DATE_START is null");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartIsNotNull() {
            addCriterion("INSURANCE_DATE_START is not null");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartEqualTo(String value) {
            addCriterion("INSURANCE_DATE_START =", value, "insuranceDateStart");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartNotEqualTo(String value) {
            addCriterion("INSURANCE_DATE_START <>", value, "insuranceDateStart");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartGreaterThan(String value) {
            addCriterion("INSURANCE_DATE_START >", value, "insuranceDateStart");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartGreaterThanOrEqualTo(String value) {
            addCriterion("INSURANCE_DATE_START >=", value, "insuranceDateStart");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartLessThan(String value) {
            addCriterion("INSURANCE_DATE_START <", value, "insuranceDateStart");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartLessThanOrEqualTo(String value) {
            addCriterion("INSURANCE_DATE_START <=", value, "insuranceDateStart");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartLike(String value) {
            addCriterion("INSURANCE_DATE_START like", value, "insuranceDateStart");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartNotLike(String value) {
            addCriterion("INSURANCE_DATE_START not like", value, "insuranceDateStart");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartIn(List<String> values) {
            addCriterion("INSURANCE_DATE_START in", values, "insuranceDateStart");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartNotIn(List<String> values) {
            addCriterion("INSURANCE_DATE_START not in", values, "insuranceDateStart");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartBetween(String value1, String value2) {
            addCriterion("INSURANCE_DATE_START between", value1, value2, "insuranceDateStart");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartNotBetween(String value1, String value2) {
            addCriterion("INSURANCE_DATE_START not between", value1, value2, "insuranceDateStart");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumIsNull() {
            addCriterion("MAX_CIGARETTE_NUM is null");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumIsNotNull() {
            addCriterion("MAX_CIGARETTE_NUM is not null");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumEqualTo(String value) {
            addCriterion("MAX_CIGARETTE_NUM =", value, "maxCigaretteNum");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumNotEqualTo(String value) {
            addCriterion("MAX_CIGARETTE_NUM <>", value, "maxCigaretteNum");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumGreaterThan(String value) {
            addCriterion("MAX_CIGARETTE_NUM >", value, "maxCigaretteNum");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumGreaterThanOrEqualTo(String value) {
            addCriterion("MAX_CIGARETTE_NUM >=", value, "maxCigaretteNum");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumLessThan(String value) {
            addCriterion("MAX_CIGARETTE_NUM <", value, "maxCigaretteNum");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumLessThanOrEqualTo(String value) {
            addCriterion("MAX_CIGARETTE_NUM <=", value, "maxCigaretteNum");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumLike(String value) {
            addCriterion("MAX_CIGARETTE_NUM like", value, "maxCigaretteNum");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumNotLike(String value) {
            addCriterion("MAX_CIGARETTE_NUM not like", value, "maxCigaretteNum");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumIn(List<String> values) {
            addCriterion("MAX_CIGARETTE_NUM in", values, "maxCigaretteNum");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumNotIn(List<String> values) {
            addCriterion("MAX_CIGARETTE_NUM not in", values, "maxCigaretteNum");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumBetween(String value1, String value2) {
            addCriterion("MAX_CIGARETTE_NUM between", value1, value2, "maxCigaretteNum");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumNotBetween(String value1, String value2) {
            addCriterion("MAX_CIGARETTE_NUM not between", value1, value2, "maxCigaretteNum");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoIsNull() {
            addCriterion("SERVICE_FILE_NO is null");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoIsNotNull() {
            addCriterion("SERVICE_FILE_NO is not null");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoEqualTo(String value) {
            addCriterion("SERVICE_FILE_NO =", value, "serviceFileNo");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoNotEqualTo(String value) {
            addCriterion("SERVICE_FILE_NO <>", value, "serviceFileNo");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoGreaterThan(String value) {
            addCriterion("SERVICE_FILE_NO >", value, "serviceFileNo");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoGreaterThanOrEqualTo(String value) {
            addCriterion("SERVICE_FILE_NO >=", value, "serviceFileNo");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoLessThan(String value) {
            addCriterion("SERVICE_FILE_NO <", value, "serviceFileNo");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoLessThanOrEqualTo(String value) {
            addCriterion("SERVICE_FILE_NO <=", value, "serviceFileNo");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoLike(String value) {
            addCriterion("SERVICE_FILE_NO like", value, "serviceFileNo");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoNotLike(String value) {
            addCriterion("SERVICE_FILE_NO not like", value, "serviceFileNo");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoIn(List<String> values) {
            addCriterion("SERVICE_FILE_NO in", values, "serviceFileNo");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoNotIn(List<String> values) {
            addCriterion("SERVICE_FILE_NO not in", values, "serviceFileNo");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoBetween(String value1, String value2) {
            addCriterion("SERVICE_FILE_NO between", value1, value2, "serviceFileNo");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoNotBetween(String value1, String value2) {
            addCriterion("SERVICE_FILE_NO not between", value1, value2, "serviceFileNo");
            return (Criteria) this;
        }

        public Criteria andFrameNoIsNull() {
            addCriterion("FRAME_NO is null");
            return (Criteria) this;
        }

        public Criteria andFrameNoIsNotNull() {
            addCriterion("FRAME_NO is not null");
            return (Criteria) this;
        }

        public Criteria andFrameNoEqualTo(String value) {
            addCriterion("FRAME_NO =", value, "frameNo");
            return (Criteria) this;
        }

        public Criteria andFrameNoNotEqualTo(String value) {
            addCriterion("FRAME_NO <>", value, "frameNo");
            return (Criteria) this;
        }

        public Criteria andFrameNoGreaterThan(String value) {
            addCriterion("FRAME_NO >", value, "frameNo");
            return (Criteria) this;
        }

        public Criteria andFrameNoGreaterThanOrEqualTo(String value) {
            addCriterion("FRAME_NO >=", value, "frameNo");
            return (Criteria) this;
        }

        public Criteria andFrameNoLessThan(String value) {
            addCriterion("FRAME_NO <", value, "frameNo");
            return (Criteria) this;
        }

        public Criteria andFrameNoLessThanOrEqualTo(String value) {
            addCriterion("FRAME_NO <=", value, "frameNo");
            return (Criteria) this;
        }

        public Criteria andFrameNoLike(String value) {
            addCriterion("FRAME_NO like", value, "frameNo");
            return (Criteria) this;
        }

        public Criteria andFrameNoNotLike(String value) {
            addCriterion("FRAME_NO not like", value, "frameNo");
            return (Criteria) this;
        }

        public Criteria andFrameNoIn(List<String> values) {
            addCriterion("FRAME_NO in", values, "frameNo");
            return (Criteria) this;
        }

        public Criteria andFrameNoNotIn(List<String> values) {
            addCriterion("FRAME_NO not in", values, "frameNo");
            return (Criteria) this;
        }

        public Criteria andFrameNoBetween(String value1, String value2) {
            addCriterion("FRAME_NO between", value1, value2, "frameNo");
            return (Criteria) this;
        }

        public Criteria andFrameNoNotBetween(String value1, String value2) {
            addCriterion("FRAME_NO not between", value1, value2, "frameNo");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoIsNull() {
            addCriterion("PURCHASE_NO is null");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoIsNotNull() {
            addCriterion("PURCHASE_NO is not null");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoEqualTo(String value) {
            addCriterion("PURCHASE_NO =", value, "purchaseNo");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoNotEqualTo(String value) {
            addCriterion("PURCHASE_NO <>", value, "purchaseNo");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoGreaterThan(String value) {
            addCriterion("PURCHASE_NO >", value, "purchaseNo");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoGreaterThanOrEqualTo(String value) {
            addCriterion("PURCHASE_NO >=", value, "purchaseNo");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoLessThan(String value) {
            addCriterion("PURCHASE_NO <", value, "purchaseNo");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoLessThanOrEqualTo(String value) {
            addCriterion("PURCHASE_NO <=", value, "purchaseNo");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoLike(String value) {
            addCriterion("PURCHASE_NO like", value, "purchaseNo");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoNotLike(String value) {
            addCriterion("PURCHASE_NO not like", value, "purchaseNo");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoIn(List<String> values) {
            addCriterion("PURCHASE_NO in", values, "purchaseNo");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoNotIn(List<String> values) {
            addCriterion("PURCHASE_NO not in", values, "purchaseNo");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoBetween(String value1, String value2) {
            addCriterion("PURCHASE_NO between", value1, value2, "purchaseNo");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoNotBetween(String value1, String value2) {
            addCriterion("PURCHASE_NO not between", value1, value2, "purchaseNo");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoIsNull() {
            addCriterion("HAND_FRAME_NO is null");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoIsNotNull() {
            addCriterion("HAND_FRAME_NO is not null");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoEqualTo(String value) {
            addCriterion("HAND_FRAME_NO =", value, "handFrameNo");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoNotEqualTo(String value) {
            addCriterion("HAND_FRAME_NO <>", value, "handFrameNo");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoGreaterThan(String value) {
            addCriterion("HAND_FRAME_NO >", value, "handFrameNo");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoGreaterThanOrEqualTo(String value) {
            addCriterion("HAND_FRAME_NO >=", value, "handFrameNo");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoLessThan(String value) {
            addCriterion("HAND_FRAME_NO <", value, "handFrameNo");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoLessThanOrEqualTo(String value) {
            addCriterion("HAND_FRAME_NO <=", value, "handFrameNo");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoLike(String value) {
            addCriterion("HAND_FRAME_NO like", value, "handFrameNo");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoNotLike(String value) {
            addCriterion("HAND_FRAME_NO not like", value, "handFrameNo");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoIn(List<String> values) {
            addCriterion("HAND_FRAME_NO in", values, "handFrameNo");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoNotIn(List<String> values) {
            addCriterion("HAND_FRAME_NO not in", values, "handFrameNo");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoBetween(String value1, String value2) {
            addCriterion("HAND_FRAME_NO between", value1, value2, "handFrameNo");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoNotBetween(String value1, String value2) {
            addCriterion("HAND_FRAME_NO not between", value1, value2, "handFrameNo");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationIsNull() {
            addCriterion("GRADE_EVALUATION is null");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationIsNotNull() {
            addCriterion("GRADE_EVALUATION is not null");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationEqualTo(String value) {
            addCriterion("GRADE_EVALUATION =", value, "gradeEvaluation");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationNotEqualTo(String value) {
            addCriterion("GRADE_EVALUATION <>", value, "gradeEvaluation");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationGreaterThan(String value) {
            addCriterion("GRADE_EVALUATION >", value, "gradeEvaluation");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationGreaterThanOrEqualTo(String value) {
            addCriterion("GRADE_EVALUATION >=", value, "gradeEvaluation");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationLessThan(String value) {
            addCriterion("GRADE_EVALUATION <", value, "gradeEvaluation");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationLessThanOrEqualTo(String value) {
            addCriterion("GRADE_EVALUATION <=", value, "gradeEvaluation");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationLike(String value) {
            addCriterion("GRADE_EVALUATION like", value, "gradeEvaluation");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationNotLike(String value) {
            addCriterion("GRADE_EVALUATION not like", value, "gradeEvaluation");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationIn(List<String> values) {
            addCriterion("GRADE_EVALUATION in", values, "gradeEvaluation");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationNotIn(List<String> values) {
            addCriterion("GRADE_EVALUATION not in", values, "gradeEvaluation");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationBetween(String value1, String value2) {
            addCriterion("GRADE_EVALUATION between", value1, value2, "gradeEvaluation");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationNotBetween(String value1, String value2) {
            addCriterion("GRADE_EVALUATION not between", value1, value2, "gradeEvaluation");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandIsNull() {
            addCriterion("LICENSE_NUMBER_HAND is null");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandIsNotNull() {
            addCriterion("LICENSE_NUMBER_HAND is not null");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandEqualTo(String value) {
            addCriterion("LICENSE_NUMBER_HAND =", value, "licenseNumberHand");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandNotEqualTo(String value) {
            addCriterion("LICENSE_NUMBER_HAND <>", value, "licenseNumberHand");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandGreaterThan(String value) {
            addCriterion("LICENSE_NUMBER_HAND >", value, "licenseNumberHand");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandGreaterThanOrEqualTo(String value) {
            addCriterion("LICENSE_NUMBER_HAND >=", value, "licenseNumberHand");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandLessThan(String value) {
            addCriterion("LICENSE_NUMBER_HAND <", value, "licenseNumberHand");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandLessThanOrEqualTo(String value) {
            addCriterion("LICENSE_NUMBER_HAND <=", value, "licenseNumberHand");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandLike(String value) {
            addCriterion("LICENSE_NUMBER_HAND like", value, "licenseNumberHand");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandNotLike(String value) {
            addCriterion("LICENSE_NUMBER_HAND not like", value, "licenseNumberHand");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandIn(List<String> values) {
            addCriterion("LICENSE_NUMBER_HAND in", values, "licenseNumberHand");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandNotIn(List<String> values) {
            addCriterion("LICENSE_NUMBER_HAND not in", values, "licenseNumberHand");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandBetween(String value1, String value2) {
            addCriterion("LICENSE_NUMBER_HAND between", value1, value2, "licenseNumberHand");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandNotBetween(String value1, String value2) {
            addCriterion("LICENSE_NUMBER_HAND not between", value1, value2, "licenseNumberHand");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsIsNull() {
            addCriterion("PROFILE_DIMENSIONS is null");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsIsNotNull() {
            addCriterion("PROFILE_DIMENSIONS is not null");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsEqualTo(String value) {
            addCriterion("PROFILE_DIMENSIONS =", value, "profileDimensions");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsNotEqualTo(String value) {
            addCriterion("PROFILE_DIMENSIONS <>", value, "profileDimensions");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsGreaterThan(String value) {
            addCriterion("PROFILE_DIMENSIONS >", value, "profileDimensions");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsGreaterThanOrEqualTo(String value) {
            addCriterion("PROFILE_DIMENSIONS >=", value, "profileDimensions");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsLessThan(String value) {
            addCriterion("PROFILE_DIMENSIONS <", value, "profileDimensions");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsLessThanOrEqualTo(String value) {
            addCriterion("PROFILE_DIMENSIONS <=", value, "profileDimensions");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsLike(String value) {
            addCriterion("PROFILE_DIMENSIONS like", value, "profileDimensions");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsNotLike(String value) {
            addCriterion("PROFILE_DIMENSIONS not like", value, "profileDimensions");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsIn(List<String> values) {
            addCriterion("PROFILE_DIMENSIONS in", values, "profileDimensions");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsNotIn(List<String> values) {
            addCriterion("PROFILE_DIMENSIONS not in", values, "profileDimensions");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsBetween(String value1, String value2) {
            addCriterion("PROFILE_DIMENSIONS between", value1, value2, "profileDimensions");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsNotBetween(String value1, String value2) {
            addCriterion("PROFILE_DIMENSIONS not between", value1, value2, "profileDimensions");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsIsNull() {
            addCriterion("CAR_DEMENSIONS is null");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsIsNotNull() {
            addCriterion("CAR_DEMENSIONS is not null");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsEqualTo(String value) {
            addCriterion("CAR_DEMENSIONS =", value, "carDemensions");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsNotEqualTo(String value) {
            addCriterion("CAR_DEMENSIONS <>", value, "carDemensions");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsGreaterThan(String value) {
            addCriterion("CAR_DEMENSIONS >", value, "carDemensions");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsGreaterThanOrEqualTo(String value) {
            addCriterion("CAR_DEMENSIONS >=", value, "carDemensions");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsLessThan(String value) {
            addCriterion("CAR_DEMENSIONS <", value, "carDemensions");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsLessThanOrEqualTo(String value) {
            addCriterion("CAR_DEMENSIONS <=", value, "carDemensions");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsLike(String value) {
            addCriterion("CAR_DEMENSIONS like", value, "carDemensions");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsNotLike(String value) {
            addCriterion("CAR_DEMENSIONS not like", value, "carDemensions");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsIn(List<String> values) {
            addCriterion("CAR_DEMENSIONS in", values, "carDemensions");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsNotIn(List<String> values) {
            addCriterion("CAR_DEMENSIONS not in", values, "carDemensions");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsBetween(String value1, String value2) {
            addCriterion("CAR_DEMENSIONS between", value1, value2, "carDemensions");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsNotBetween(String value1, String value2) {
            addCriterion("CAR_DEMENSIONS not between", value1, value2, "carDemensions");
            return (Criteria) this;
        }

        public Criteria andTankTestIsNull() {
            addCriterion("TANK_TEST is null");
            return (Criteria) this;
        }

        public Criteria andTankTestIsNotNull() {
            addCriterion("TANK_TEST is not null");
            return (Criteria) this;
        }

        public Criteria andTankTestEqualTo(String value) {
            addCriterion("TANK_TEST =", value, "tankTest");
            return (Criteria) this;
        }

        public Criteria andTankTestNotEqualTo(String value) {
            addCriterion("TANK_TEST <>", value, "tankTest");
            return (Criteria) this;
        }

        public Criteria andTankTestGreaterThan(String value) {
            addCriterion("TANK_TEST >", value, "tankTest");
            return (Criteria) this;
        }

        public Criteria andTankTestGreaterThanOrEqualTo(String value) {
            addCriterion("TANK_TEST >=", value, "tankTest");
            return (Criteria) this;
        }

        public Criteria andTankTestLessThan(String value) {
            addCriterion("TANK_TEST <", value, "tankTest");
            return (Criteria) this;
        }

        public Criteria andTankTestLessThanOrEqualTo(String value) {
            addCriterion("TANK_TEST <=", value, "tankTest");
            return (Criteria) this;
        }

        public Criteria andTankTestLike(String value) {
            addCriterion("TANK_TEST like", value, "tankTest");
            return (Criteria) this;
        }

        public Criteria andTankTestNotLike(String value) {
            addCriterion("TANK_TEST not like", value, "tankTest");
            return (Criteria) this;
        }

        public Criteria andTankTestIn(List<String> values) {
            addCriterion("TANK_TEST in", values, "tankTest");
            return (Criteria) this;
        }

        public Criteria andTankTestNotIn(List<String> values) {
            addCriterion("TANK_TEST not in", values, "tankTest");
            return (Criteria) this;
        }

        public Criteria andTankTestBetween(String value1, String value2) {
            addCriterion("TANK_TEST between", value1, value2, "tankTest");
            return (Criteria) this;
        }

        public Criteria andTankTestNotBetween(String value1, String value2) {
            addCriterion("TANK_TEST not between", value1, value2, "tankTest");
            return (Criteria) this;
        }

        public Criteria andBuyDateIsNull() {
            addCriterion("BUY_DATE is null");
            return (Criteria) this;
        }

        public Criteria andBuyDateIsNotNull() {
            addCriterion("BUY_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andBuyDateEqualTo(String value) {
            addCriterion("BUY_DATE =", value, "buyDate");
            return (Criteria) this;
        }

        public Criteria andBuyDateNotEqualTo(String value) {
            addCriterion("BUY_DATE <>", value, "buyDate");
            return (Criteria) this;
        }

        public Criteria andBuyDateGreaterThan(String value) {
            addCriterion("BUY_DATE >", value, "buyDate");
            return (Criteria) this;
        }

        public Criteria andBuyDateGreaterThanOrEqualTo(String value) {
            addCriterion("BUY_DATE >=", value, "buyDate");
            return (Criteria) this;
        }

        public Criteria andBuyDateLessThan(String value) {
            addCriterion("BUY_DATE <", value, "buyDate");
            return (Criteria) this;
        }

        public Criteria andBuyDateLessThanOrEqualTo(String value) {
            addCriterion("BUY_DATE <=", value, "buyDate");
            return (Criteria) this;
        }

        public Criteria andBuyDateLike(String value) {
            addCriterion("BUY_DATE like", value, "buyDate");
            return (Criteria) this;
        }

        public Criteria andBuyDateNotLike(String value) {
            addCriterion("BUY_DATE not like", value, "buyDate");
            return (Criteria) this;
        }

        public Criteria andBuyDateIn(List<String> values) {
            addCriterion("BUY_DATE in", values, "buyDate");
            return (Criteria) this;
        }

        public Criteria andBuyDateNotIn(List<String> values) {
            addCriterion("BUY_DATE not in", values, "buyDate");
            return (Criteria) this;
        }

        public Criteria andBuyDateBetween(String value1, String value2) {
            addCriterion("BUY_DATE between", value1, value2, "buyDate");
            return (Criteria) this;
        }

        public Criteria andBuyDateNotBetween(String value1, String value2) {
            addCriterion("BUY_DATE not between", value1, value2, "buyDate");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberIsNull() {
            addCriterion("VEHICLE_NUMBER is null");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberIsNotNull() {
            addCriterion("VEHICLE_NUMBER is not null");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberEqualTo(String value) {
            addCriterion("VEHICLE_NUMBER =", value, "vehicleNumber");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberNotEqualTo(String value) {
            addCriterion("VEHICLE_NUMBER <>", value, "vehicleNumber");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberGreaterThan(String value) {
            addCriterion("VEHICLE_NUMBER >", value, "vehicleNumber");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberGreaterThanOrEqualTo(String value) {
            addCriterion("VEHICLE_NUMBER >=", value, "vehicleNumber");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberLessThan(String value) {
            addCriterion("VEHICLE_NUMBER <", value, "vehicleNumber");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberLessThanOrEqualTo(String value) {
            addCriterion("VEHICLE_NUMBER <=", value, "vehicleNumber");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberLike(String value) {
            addCriterion("VEHICLE_NUMBER like", value, "vehicleNumber");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberNotLike(String value) {
            addCriterion("VEHICLE_NUMBER not like", value, "vehicleNumber");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberIn(List<String> values) {
            addCriterion("VEHICLE_NUMBER in", values, "vehicleNumber");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberNotIn(List<String> values) {
            addCriterion("VEHICLE_NUMBER not in", values, "vehicleNumber");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberBetween(String value1, String value2) {
            addCriterion("VEHICLE_NUMBER between", value1, value2, "vehicleNumber");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberNotBetween(String value1, String value2) {
            addCriterion("VEHICLE_NUMBER not between", value1, value2, "vehicleNumber");
            return (Criteria) this;
        }

        public Criteria andVehicleLableIsNull() {
            addCriterion("VEHICLE_LABLE is null");
            return (Criteria) this;
        }

        public Criteria andVehicleLableIsNotNull() {
            addCriterion("VEHICLE_LABLE is not null");
            return (Criteria) this;
        }

        public Criteria andVehicleLableEqualTo(String value) {
            addCriterion("VEHICLE_LABLE =", value, "vehicleLable");
            return (Criteria) this;
        }

        public Criteria andVehicleLableNotEqualTo(String value) {
            addCriterion("VEHICLE_LABLE <>", value, "vehicleLable");
            return (Criteria) this;
        }

        public Criteria andVehicleLableGreaterThan(String value) {
            addCriterion("VEHICLE_LABLE >", value, "vehicleLable");
            return (Criteria) this;
        }

        public Criteria andVehicleLableGreaterThanOrEqualTo(String value) {
            addCriterion("VEHICLE_LABLE >=", value, "vehicleLable");
            return (Criteria) this;
        }

        public Criteria andVehicleLableLessThan(String value) {
            addCriterion("VEHICLE_LABLE <", value, "vehicleLable");
            return (Criteria) this;
        }

        public Criteria andVehicleLableLessThanOrEqualTo(String value) {
            addCriterion("VEHICLE_LABLE <=", value, "vehicleLable");
            return (Criteria) this;
        }

        public Criteria andVehicleLableLike(String value) {
            addCriterion("VEHICLE_LABLE like", value, "vehicleLable");
            return (Criteria) this;
        }

        public Criteria andVehicleLableNotLike(String value) {
            addCriterion("VEHICLE_LABLE not like", value, "vehicleLable");
            return (Criteria) this;
        }

        public Criteria andVehicleLableIn(List<String> values) {
            addCriterion("VEHICLE_LABLE in", values, "vehicleLable");
            return (Criteria) this;
        }

        public Criteria andVehicleLableNotIn(List<String> values) {
            addCriterion("VEHICLE_LABLE not in", values, "vehicleLable");
            return (Criteria) this;
        }

        public Criteria andVehicleLableBetween(String value1, String value2) {
            addCriterion("VEHICLE_LABLE between", value1, value2, "vehicleLable");
            return (Criteria) this;
        }

        public Criteria andVehicleLableNotBetween(String value1, String value2) {
            addCriterion("VEHICLE_LABLE not between", value1, value2, "vehicleLable");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeIsNull() {
            addCriterion("VEHICLE_IN_SIZE is null");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeIsNotNull() {
            addCriterion("VEHICLE_IN_SIZE is not null");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeEqualTo(String value) {
            addCriterion("VEHICLE_IN_SIZE =", value, "vehicleInSize");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeNotEqualTo(String value) {
            addCriterion("VEHICLE_IN_SIZE <>", value, "vehicleInSize");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeGreaterThan(String value) {
            addCriterion("VEHICLE_IN_SIZE >", value, "vehicleInSize");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeGreaterThanOrEqualTo(String value) {
            addCriterion("VEHICLE_IN_SIZE >=", value, "vehicleInSize");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeLessThan(String value) {
            addCriterion("VEHICLE_IN_SIZE <", value, "vehicleInSize");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeLessThanOrEqualTo(String value) {
            addCriterion("VEHICLE_IN_SIZE <=", value, "vehicleInSize");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeLike(String value) {
            addCriterion("VEHICLE_IN_SIZE like", value, "vehicleInSize");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeNotLike(String value) {
            addCriterion("VEHICLE_IN_SIZE not like", value, "vehicleInSize");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeIn(List<String> values) {
            addCriterion("VEHICLE_IN_SIZE in", values, "vehicleInSize");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeNotIn(List<String> values) {
            addCriterion("VEHICLE_IN_SIZE not in", values, "vehicleInSize");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeBetween(String value1, String value2) {
            addCriterion("VEHICLE_IN_SIZE between", value1, value2, "vehicleInSize");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeNotBetween(String value1, String value2) {
            addCriterion("VEHICLE_IN_SIZE not between", value1, value2, "vehicleInSize");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeIsNull() {
            addCriterion("VEHICLE_OUT_SIZE is null");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeIsNotNull() {
            addCriterion("VEHICLE_OUT_SIZE is not null");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeEqualTo(String value) {
            addCriterion("VEHICLE_OUT_SIZE =", value, "vehicleOutSize");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeNotEqualTo(String value) {
            addCriterion("VEHICLE_OUT_SIZE <>", value, "vehicleOutSize");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeGreaterThan(String value) {
            addCriterion("VEHICLE_OUT_SIZE >", value, "vehicleOutSize");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeGreaterThanOrEqualTo(String value) {
            addCriterion("VEHICLE_OUT_SIZE >=", value, "vehicleOutSize");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeLessThan(String value) {
            addCriterion("VEHICLE_OUT_SIZE <", value, "vehicleOutSize");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeLessThanOrEqualTo(String value) {
            addCriterion("VEHICLE_OUT_SIZE <=", value, "vehicleOutSize");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeLike(String value) {
            addCriterion("VEHICLE_OUT_SIZE like", value, "vehicleOutSize");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeNotLike(String value) {
            addCriterion("VEHICLE_OUT_SIZE not like", value, "vehicleOutSize");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeIn(List<String> values) {
            addCriterion("VEHICLE_OUT_SIZE in", values, "vehicleOutSize");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeNotIn(List<String> values) {
            addCriterion("VEHICLE_OUT_SIZE not in", values, "vehicleOutSize");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeBetween(String value1, String value2) {
            addCriterion("VEHICLE_OUT_SIZE between", value1, value2, "vehicleOutSize");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeNotBetween(String value1, String value2) {
            addCriterion("VEHICLE_OUT_SIZE not between", value1, value2, "vehicleOutSize");
            return (Criteria) this;
        }

        public Criteria andBoxSizeIsNull() {
            addCriterion("BOX_SIZE is null");
            return (Criteria) this;
        }

        public Criteria andBoxSizeIsNotNull() {
            addCriterion("BOX_SIZE is not null");
            return (Criteria) this;
        }

        public Criteria andBoxSizeEqualTo(String value) {
            addCriterion("BOX_SIZE =", value, "boxSize");
            return (Criteria) this;
        }

        public Criteria andBoxSizeNotEqualTo(String value) {
            addCriterion("BOX_SIZE <>", value, "boxSize");
            return (Criteria) this;
        }

        public Criteria andBoxSizeGreaterThan(String value) {
            addCriterion("BOX_SIZE >", value, "boxSize");
            return (Criteria) this;
        }

        public Criteria andBoxSizeGreaterThanOrEqualTo(String value) {
            addCriterion("BOX_SIZE >=", value, "boxSize");
            return (Criteria) this;
        }

        public Criteria andBoxSizeLessThan(String value) {
            addCriterion("BOX_SIZE <", value, "boxSize");
            return (Criteria) this;
        }

        public Criteria andBoxSizeLessThanOrEqualTo(String value) {
            addCriterion("BOX_SIZE <=", value, "boxSize");
            return (Criteria) this;
        }

        public Criteria andBoxSizeLike(String value) {
            addCriterion("BOX_SIZE like", value, "boxSize");
            return (Criteria) this;
        }

        public Criteria andBoxSizeNotLike(String value) {
            addCriterion("BOX_SIZE not like", value, "boxSize");
            return (Criteria) this;
        }

        public Criteria andBoxSizeIn(List<String> values) {
            addCriterion("BOX_SIZE in", values, "boxSize");
            return (Criteria) this;
        }

        public Criteria andBoxSizeNotIn(List<String> values) {
            addCriterion("BOX_SIZE not in", values, "boxSize");
            return (Criteria) this;
        }

        public Criteria andBoxSizeBetween(String value1, String value2) {
            addCriterion("BOX_SIZE between", value1, value2, "boxSize");
            return (Criteria) this;
        }

        public Criteria andBoxSizeNotBetween(String value1, String value2) {
            addCriterion("BOX_SIZE not between", value1, value2, "boxSize");
            return (Criteria) this;
        }

        public Criteria andRenewalDateIsNull() {
            addCriterion("RENEWAL_DATE is null");
            return (Criteria) this;
        }

        public Criteria andRenewalDateIsNotNull() {
            addCriterion("RENEWAL_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andRenewalDateEqualTo(String value) {
            addCriterion("RENEWAL_DATE =", value, "renewalDate");
            return (Criteria) this;
        }

        public Criteria andRenewalDateNotEqualTo(String value) {
            addCriterion("RENEWAL_DATE <>", value, "renewalDate");
            return (Criteria) this;
        }

        public Criteria andRenewalDateGreaterThan(String value) {
            addCriterion("RENEWAL_DATE >", value, "renewalDate");
            return (Criteria) this;
        }

        public Criteria andRenewalDateGreaterThanOrEqualTo(String value) {
            addCriterion("RENEWAL_DATE >=", value, "renewalDate");
            return (Criteria) this;
        }

        public Criteria andRenewalDateLessThan(String value) {
            addCriterion("RENEWAL_DATE <", value, "renewalDate");
            return (Criteria) this;
        }

        public Criteria andRenewalDateLessThanOrEqualTo(String value) {
            addCriterion("RENEWAL_DATE <=", value, "renewalDate");
            return (Criteria) this;
        }

        public Criteria andRenewalDateLike(String value) {
            addCriterion("RENEWAL_DATE like", value, "renewalDate");
            return (Criteria) this;
        }

        public Criteria andRenewalDateNotLike(String value) {
            addCriterion("RENEWAL_DATE not like", value, "renewalDate");
            return (Criteria) this;
        }

        public Criteria andRenewalDateIn(List<String> values) {
            addCriterion("RENEWAL_DATE in", values, "renewalDate");
            return (Criteria) this;
        }

        public Criteria andRenewalDateNotIn(List<String> values) {
            addCriterion("RENEWAL_DATE not in", values, "renewalDate");
            return (Criteria) this;
        }

        public Criteria andRenewalDateBetween(String value1, String value2) {
            addCriterion("RENEWAL_DATE between", value1, value2, "renewalDate");
            return (Criteria) this;
        }

        public Criteria andRenewalDateNotBetween(String value1, String value2) {
            addCriterion("RENEWAL_DATE not between", value1, value2, "renewalDate");
            return (Criteria) this;
        }

        public Criteria andHubRemindIsNull() {
            addCriterion("HUB_REMIND is null");
            return (Criteria) this;
        }

        public Criteria andHubRemindIsNotNull() {
            addCriterion("HUB_REMIND is not null");
            return (Criteria) this;
        }

        public Criteria andHubRemindEqualTo(String value) {
            addCriterion("HUB_REMIND =", value, "hubRemind");
            return (Criteria) this;
        }

        public Criteria andHubRemindNotEqualTo(String value) {
            addCriterion("HUB_REMIND <>", value, "hubRemind");
            return (Criteria) this;
        }

        public Criteria andHubRemindGreaterThan(String value) {
            addCriterion("HUB_REMIND >", value, "hubRemind");
            return (Criteria) this;
        }

        public Criteria andHubRemindGreaterThanOrEqualTo(String value) {
            addCriterion("HUB_REMIND >=", value, "hubRemind");
            return (Criteria) this;
        }

        public Criteria andHubRemindLessThan(String value) {
            addCriterion("HUB_REMIND <", value, "hubRemind");
            return (Criteria) this;
        }

        public Criteria andHubRemindLessThanOrEqualTo(String value) {
            addCriterion("HUB_REMIND <=", value, "hubRemind");
            return (Criteria) this;
        }

        public Criteria andHubRemindLike(String value) {
            addCriterion("HUB_REMIND like", value, "hubRemind");
            return (Criteria) this;
        }

        public Criteria andHubRemindNotLike(String value) {
            addCriterion("HUB_REMIND not like", value, "hubRemind");
            return (Criteria) this;
        }

        public Criteria andHubRemindIn(List<String> values) {
            addCriterion("HUB_REMIND in", values, "hubRemind");
            return (Criteria) this;
        }

        public Criteria andHubRemindNotIn(List<String> values) {
            addCriterion("HUB_REMIND not in", values, "hubRemind");
            return (Criteria) this;
        }

        public Criteria andHubRemindBetween(String value1, String value2) {
            addCriterion("HUB_REMIND between", value1, value2, "hubRemind");
            return (Criteria) this;
        }

        public Criteria andHubRemindNotBetween(String value1, String value2) {
            addCriterion("HUB_REMIND not between", value1, value2, "hubRemind");
            return (Criteria) this;
        }

        public Criteria andOilRemindIsNull() {
            addCriterion("OIL_REMIND is null");
            return (Criteria) this;
        }

        public Criteria andOilRemindIsNotNull() {
            addCriterion("OIL_REMIND is not null");
            return (Criteria) this;
        }

        public Criteria andOilRemindEqualTo(String value) {
            addCriterion("OIL_REMIND =", value, "oilRemind");
            return (Criteria) this;
        }

        public Criteria andOilRemindNotEqualTo(String value) {
            addCriterion("OIL_REMIND <>", value, "oilRemind");
            return (Criteria) this;
        }

        public Criteria andOilRemindGreaterThan(String value) {
            addCriterion("OIL_REMIND >", value, "oilRemind");
            return (Criteria) this;
        }

        public Criteria andOilRemindGreaterThanOrEqualTo(String value) {
            addCriterion("OIL_REMIND >=", value, "oilRemind");
            return (Criteria) this;
        }

        public Criteria andOilRemindLessThan(String value) {
            addCriterion("OIL_REMIND <", value, "oilRemind");
            return (Criteria) this;
        }

        public Criteria andOilRemindLessThanOrEqualTo(String value) {
            addCriterion("OIL_REMIND <=", value, "oilRemind");
            return (Criteria) this;
        }

        public Criteria andOilRemindLike(String value) {
            addCriterion("OIL_REMIND like", value, "oilRemind");
            return (Criteria) this;
        }

        public Criteria andOilRemindNotLike(String value) {
            addCriterion("OIL_REMIND not like", value, "oilRemind");
            return (Criteria) this;
        }

        public Criteria andOilRemindIn(List<String> values) {
            addCriterion("OIL_REMIND in", values, "oilRemind");
            return (Criteria) this;
        }

        public Criteria andOilRemindNotIn(List<String> values) {
            addCriterion("OIL_REMIND not in", values, "oilRemind");
            return (Criteria) this;
        }

        public Criteria andOilRemindBetween(String value1, String value2) {
            addCriterion("OIL_REMIND between", value1, value2, "oilRemind");
            return (Criteria) this;
        }

        public Criteria andOilRemindNotBetween(String value1, String value2) {
            addCriterion("OIL_REMIND not between", value1, value2, "oilRemind");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceIsNull() {
            addCriterion("COMPULSORY_INSURANCE is null");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceIsNotNull() {
            addCriterion("COMPULSORY_INSURANCE is not null");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceEqualTo(String value) {
            addCriterion("COMPULSORY_INSURANCE =", value, "compulsoryInsurance");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceNotEqualTo(String value) {
            addCriterion("COMPULSORY_INSURANCE <>", value, "compulsoryInsurance");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceGreaterThan(String value) {
            addCriterion("COMPULSORY_INSURANCE >", value, "compulsoryInsurance");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceGreaterThanOrEqualTo(String value) {
            addCriterion("COMPULSORY_INSURANCE >=", value, "compulsoryInsurance");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceLessThan(String value) {
            addCriterion("COMPULSORY_INSURANCE <", value, "compulsoryInsurance");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceLessThanOrEqualTo(String value) {
            addCriterion("COMPULSORY_INSURANCE <=", value, "compulsoryInsurance");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceLike(String value) {
            addCriterion("COMPULSORY_INSURANCE like", value, "compulsoryInsurance");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceNotLike(String value) {
            addCriterion("COMPULSORY_INSURANCE not like", value, "compulsoryInsurance");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceIn(List<String> values) {
            addCriterion("COMPULSORY_INSURANCE in", values, "compulsoryInsurance");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceNotIn(List<String> values) {
            addCriterion("COMPULSORY_INSURANCE not in", values, "compulsoryInsurance");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceBetween(String value1, String value2) {
            addCriterion("COMPULSORY_INSURANCE between", value1, value2, "compulsoryInsurance");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceNotBetween(String value1, String value2) {
            addCriterion("COMPULSORY_INSURANCE not between", value1, value2, "compulsoryInsurance");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeIsNull() {
            addCriterion("COMPULSORY_INSURANCE_TIME is null");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeIsNotNull() {
            addCriterion("COMPULSORY_INSURANCE_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeEqualTo(String value) {
            addCriterion("COMPULSORY_INSURANCE_TIME =", value, "compulsoryInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeNotEqualTo(String value) {
            addCriterion("COMPULSORY_INSURANCE_TIME <>", value, "compulsoryInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeGreaterThan(String value) {
            addCriterion("COMPULSORY_INSURANCE_TIME >", value, "compulsoryInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeGreaterThanOrEqualTo(String value) {
            addCriterion("COMPULSORY_INSURANCE_TIME >=", value, "compulsoryInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeLessThan(String value) {
            addCriterion("COMPULSORY_INSURANCE_TIME <", value, "compulsoryInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeLessThanOrEqualTo(String value) {
            addCriterion("COMPULSORY_INSURANCE_TIME <=", value, "compulsoryInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeLike(String value) {
            addCriterion("COMPULSORY_INSURANCE_TIME like", value, "compulsoryInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeNotLike(String value) {
            addCriterion("COMPULSORY_INSURANCE_TIME not like", value, "compulsoryInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeIn(List<String> values) {
            addCriterion("COMPULSORY_INSURANCE_TIME in", values, "compulsoryInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeNotIn(List<String> values) {
            addCriterion("COMPULSORY_INSURANCE_TIME not in", values, "compulsoryInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeBetween(String value1, String value2) {
            addCriterion("COMPULSORY_INSURANCE_TIME between", value1, value2, "compulsoryInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeNotBetween(String value1, String value2) {
            addCriterion("COMPULSORY_INSURANCE_TIME not between", value1, value2, "compulsoryInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComIsNull() {
            addCriterion("COMPULSORY_INSURANCE_COM is null");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComIsNotNull() {
            addCriterion("COMPULSORY_INSURANCE_COM is not null");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComEqualTo(String value) {
            addCriterion("COMPULSORY_INSURANCE_COM =", value, "compulsoryInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComNotEqualTo(String value) {
            addCriterion("COMPULSORY_INSURANCE_COM <>", value, "compulsoryInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComGreaterThan(String value) {
            addCriterion("COMPULSORY_INSURANCE_COM >", value, "compulsoryInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComGreaterThanOrEqualTo(String value) {
            addCriterion("COMPULSORY_INSURANCE_COM >=", value, "compulsoryInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComLessThan(String value) {
            addCriterion("COMPULSORY_INSURANCE_COM <", value, "compulsoryInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComLessThanOrEqualTo(String value) {
            addCriterion("COMPULSORY_INSURANCE_COM <=", value, "compulsoryInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComLike(String value) {
            addCriterion("COMPULSORY_INSURANCE_COM like", value, "compulsoryInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComNotLike(String value) {
            addCriterion("COMPULSORY_INSURANCE_COM not like", value, "compulsoryInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComIn(List<String> values) {
            addCriterion("COMPULSORY_INSURANCE_COM in", values, "compulsoryInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComNotIn(List<String> values) {
            addCriterion("COMPULSORY_INSURANCE_COM not in", values, "compulsoryInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComBetween(String value1, String value2) {
            addCriterion("COMPULSORY_INSURANCE_COM between", value1, value2, "compulsoryInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComNotBetween(String value1, String value2) {
            addCriterion("COMPULSORY_INSURANCE_COM not between", value1, value2, "compulsoryInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceIsNull() {
            addCriterion("BUSINESS_INSURANCE is null");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceIsNotNull() {
            addCriterion("BUSINESS_INSURANCE is not null");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceEqualTo(String value) {
            addCriterion("BUSINESS_INSURANCE =", value, "businessInsurance");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceNotEqualTo(String value) {
            addCriterion("BUSINESS_INSURANCE <>", value, "businessInsurance");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceGreaterThan(String value) {
            addCriterion("BUSINESS_INSURANCE >", value, "businessInsurance");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceGreaterThanOrEqualTo(String value) {
            addCriterion("BUSINESS_INSURANCE >=", value, "businessInsurance");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceLessThan(String value) {
            addCriterion("BUSINESS_INSURANCE <", value, "businessInsurance");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceLessThanOrEqualTo(String value) {
            addCriterion("BUSINESS_INSURANCE <=", value, "businessInsurance");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceLike(String value) {
            addCriterion("BUSINESS_INSURANCE like", value, "businessInsurance");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceNotLike(String value) {
            addCriterion("BUSINESS_INSURANCE not like", value, "businessInsurance");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceIn(List<String> values) {
            addCriterion("BUSINESS_INSURANCE in", values, "businessInsurance");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceNotIn(List<String> values) {
            addCriterion("BUSINESS_INSURANCE not in", values, "businessInsurance");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceBetween(String value1, String value2) {
            addCriterion("BUSINESS_INSURANCE between", value1, value2, "businessInsurance");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceNotBetween(String value1, String value2) {
            addCriterion("BUSINESS_INSURANCE not between", value1, value2, "businessInsurance");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeIsNull() {
            addCriterion("BUSINESS_INSURANCE_TIME is null");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeIsNotNull() {
            addCriterion("BUSINESS_INSURANCE_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeEqualTo(String value) {
            addCriterion("BUSINESS_INSURANCE_TIME =", value, "businessInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeNotEqualTo(String value) {
            addCriterion("BUSINESS_INSURANCE_TIME <>", value, "businessInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeGreaterThan(String value) {
            addCriterion("BUSINESS_INSURANCE_TIME >", value, "businessInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeGreaterThanOrEqualTo(String value) {
            addCriterion("BUSINESS_INSURANCE_TIME >=", value, "businessInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeLessThan(String value) {
            addCriterion("BUSINESS_INSURANCE_TIME <", value, "businessInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeLessThanOrEqualTo(String value) {
            addCriterion("BUSINESS_INSURANCE_TIME <=", value, "businessInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeLike(String value) {
            addCriterion("BUSINESS_INSURANCE_TIME like", value, "businessInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeNotLike(String value) {
            addCriterion("BUSINESS_INSURANCE_TIME not like", value, "businessInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeIn(List<String> values) {
            addCriterion("BUSINESS_INSURANCE_TIME in", values, "businessInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeNotIn(List<String> values) {
            addCriterion("BUSINESS_INSURANCE_TIME not in", values, "businessInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeBetween(String value1, String value2) {
            addCriterion("BUSINESS_INSURANCE_TIME between", value1, value2, "businessInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeNotBetween(String value1, String value2) {
            addCriterion("BUSINESS_INSURANCE_TIME not between", value1, value2, "businessInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComIsNull() {
            addCriterion("BUSINESS_INSURANCE_COM is null");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComIsNotNull() {
            addCriterion("BUSINESS_INSURANCE_COM is not null");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComEqualTo(String value) {
            addCriterion("BUSINESS_INSURANCE_COM =", value, "businessInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComNotEqualTo(String value) {
            addCriterion("BUSINESS_INSURANCE_COM <>", value, "businessInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComGreaterThan(String value) {
            addCriterion("BUSINESS_INSURANCE_COM >", value, "businessInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComGreaterThanOrEqualTo(String value) {
            addCriterion("BUSINESS_INSURANCE_COM >=", value, "businessInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComLessThan(String value) {
            addCriterion("BUSINESS_INSURANCE_COM <", value, "businessInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComLessThanOrEqualTo(String value) {
            addCriterion("BUSINESS_INSURANCE_COM <=", value, "businessInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComLike(String value) {
            addCriterion("BUSINESS_INSURANCE_COM like", value, "businessInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComNotLike(String value) {
            addCriterion("BUSINESS_INSURANCE_COM not like", value, "businessInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComIn(List<String> values) {
            addCriterion("BUSINESS_INSURANCE_COM in", values, "businessInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComNotIn(List<String> values) {
            addCriterion("BUSINESS_INSURANCE_COM not in", values, "businessInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComBetween(String value1, String value2) {
            addCriterion("BUSINESS_INSURANCE_COM between", value1, value2, "businessInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComNotBetween(String value1, String value2) {
            addCriterion("BUSINESS_INSURANCE_COM not between", value1, value2, "businessInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceIsNull() {
            addCriterion("CARRIER_INSURANCE is null");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceIsNotNull() {
            addCriterion("CARRIER_INSURANCE is not null");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceEqualTo(String value) {
            addCriterion("CARRIER_INSURANCE =", value, "carrierInsurance");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceNotEqualTo(String value) {
            addCriterion("CARRIER_INSURANCE <>", value, "carrierInsurance");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceGreaterThan(String value) {
            addCriterion("CARRIER_INSURANCE >", value, "carrierInsurance");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceGreaterThanOrEqualTo(String value) {
            addCriterion("CARRIER_INSURANCE >=", value, "carrierInsurance");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceLessThan(String value) {
            addCriterion("CARRIER_INSURANCE <", value, "carrierInsurance");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceLessThanOrEqualTo(String value) {
            addCriterion("CARRIER_INSURANCE <=", value, "carrierInsurance");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceLike(String value) {
            addCriterion("CARRIER_INSURANCE like", value, "carrierInsurance");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceNotLike(String value) {
            addCriterion("CARRIER_INSURANCE not like", value, "carrierInsurance");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceIn(List<String> values) {
            addCriterion("CARRIER_INSURANCE in", values, "carrierInsurance");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceNotIn(List<String> values) {
            addCriterion("CARRIER_INSURANCE not in", values, "carrierInsurance");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceBetween(String value1, String value2) {
            addCriterion("CARRIER_INSURANCE between", value1, value2, "carrierInsurance");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceNotBetween(String value1, String value2) {
            addCriterion("CARRIER_INSURANCE not between", value1, value2, "carrierInsurance");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeIsNull() {
            addCriterion("CARRIER_INSURANCE_TIME is null");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeIsNotNull() {
            addCriterion("CARRIER_INSURANCE_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeEqualTo(String value) {
            addCriterion("CARRIER_INSURANCE_TIME =", value, "carrierInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeNotEqualTo(String value) {
            addCriterion("CARRIER_INSURANCE_TIME <>", value, "carrierInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeGreaterThan(String value) {
            addCriterion("CARRIER_INSURANCE_TIME >", value, "carrierInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeGreaterThanOrEqualTo(String value) {
            addCriterion("CARRIER_INSURANCE_TIME >=", value, "carrierInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeLessThan(String value) {
            addCriterion("CARRIER_INSURANCE_TIME <", value, "carrierInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeLessThanOrEqualTo(String value) {
            addCriterion("CARRIER_INSURANCE_TIME <=", value, "carrierInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeLike(String value) {
            addCriterion("CARRIER_INSURANCE_TIME like", value, "carrierInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeNotLike(String value) {
            addCriterion("CARRIER_INSURANCE_TIME not like", value, "carrierInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeIn(List<String> values) {
            addCriterion("CARRIER_INSURANCE_TIME in", values, "carrierInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeNotIn(List<String> values) {
            addCriterion("CARRIER_INSURANCE_TIME not in", values, "carrierInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeBetween(String value1, String value2) {
            addCriterion("CARRIER_INSURANCE_TIME between", value1, value2, "carrierInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeNotBetween(String value1, String value2) {
            addCriterion("CARRIER_INSURANCE_TIME not between", value1, value2, "carrierInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComIsNull() {
            addCriterion("CARRIER_INSURANCE_COM is null");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComIsNotNull() {
            addCriterion("CARRIER_INSURANCE_COM is not null");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComEqualTo(String value) {
            addCriterion("CARRIER_INSURANCE_COM =", value, "carrierInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComNotEqualTo(String value) {
            addCriterion("CARRIER_INSURANCE_COM <>", value, "carrierInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComGreaterThan(String value) {
            addCriterion("CARRIER_INSURANCE_COM >", value, "carrierInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComGreaterThanOrEqualTo(String value) {
            addCriterion("CARRIER_INSURANCE_COM >=", value, "carrierInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComLessThan(String value) {
            addCriterion("CARRIER_INSURANCE_COM <", value, "carrierInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComLessThanOrEqualTo(String value) {
            addCriterion("CARRIER_INSURANCE_COM <=", value, "carrierInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComLike(String value) {
            addCriterion("CARRIER_INSURANCE_COM like", value, "carrierInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComNotLike(String value) {
            addCriterion("CARRIER_INSURANCE_COM not like", value, "carrierInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComIn(List<String> values) {
            addCriterion("CARRIER_INSURANCE_COM in", values, "carrierInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComNotIn(List<String> values) {
            addCriterion("CARRIER_INSURANCE_COM not in", values, "carrierInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComBetween(String value1, String value2) {
            addCriterion("CARRIER_INSURANCE_COM between", value1, value2, "carrierInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComNotBetween(String value1, String value2) {
            addCriterion("CARRIER_INSURANCE_COM not between", value1, value2, "carrierInsuranceCom");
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

        public Criteria andExternalIsNull() {
            addCriterion("EXTERNAL is null");
            return (Criteria) this;
        }

        public Criteria andExternalIsNotNull() {
            addCriterion("EXTERNAL is not null");
            return (Criteria) this;
        }

        public Criteria andExternalEqualTo(Short value) {
            addCriterion("EXTERNAL =", value, "external");
            return (Criteria) this;
        }

        public Criteria andExternalNotEqualTo(Short value) {
            addCriterion("EXTERNAL <>", value, "external");
            return (Criteria) this;
        }

        public Criteria andExternalGreaterThan(Short value) {
            addCriterion("EXTERNAL >", value, "external");
            return (Criteria) this;
        }

        public Criteria andExternalGreaterThanOrEqualTo(Short value) {
            addCriterion("EXTERNAL >=", value, "external");
            return (Criteria) this;
        }

        public Criteria andExternalLessThan(Short value) {
            addCriterion("EXTERNAL <", value, "external");
            return (Criteria) this;
        }

        public Criteria andExternalLessThanOrEqualTo(Short value) {
            addCriterion("EXTERNAL <=", value, "external");
            return (Criteria) this;
        }

        public Criteria andExternalIn(List<Short> values) {
            addCriterion("EXTERNAL in", values, "external");
            return (Criteria) this;
        }

        public Criteria andExternalNotIn(List<Short> values) {
            addCriterion("EXTERNAL not in", values, "external");
            return (Criteria) this;
        }

        public Criteria andExternalBetween(Short value1, Short value2) {
            addCriterion("EXTERNAL between", value1, value2, "external");
            return (Criteria) this;
        }

        public Criteria andExternalNotBetween(Short value1, Short value2) {
            addCriterion("EXTERNAL not between", value1, value2, "external");
            return (Criteria) this;
        }

        public Criteria andRemindMarkIsNull() {
            addCriterion("REMIND_MARK is null");
            return (Criteria) this;
        }

        public Criteria andRemindMarkIsNotNull() {
            addCriterion("REMIND_MARK is not null");
            return (Criteria) this;
        }

        public Criteria andRemindMarkEqualTo(String value) {
            addCriterion("REMIND_MARK =", value, "remindMark");
            return (Criteria) this;
        }

        public Criteria andRemindMarkNotEqualTo(String value) {
            addCriterion("REMIND_MARK <>", value, "remindMark");
            return (Criteria) this;
        }

        public Criteria andRemindMarkGreaterThan(String value) {
            addCriterion("REMIND_MARK >", value, "remindMark");
            return (Criteria) this;
        }

        public Criteria andRemindMarkGreaterThanOrEqualTo(String value) {
            addCriterion("REMIND_MARK >=", value, "remindMark");
            return (Criteria) this;
        }

        public Criteria andRemindMarkLessThan(String value) {
            addCriterion("REMIND_MARK <", value, "remindMark");
            return (Criteria) this;
        }

        public Criteria andRemindMarkLessThanOrEqualTo(String value) {
            addCriterion("REMIND_MARK <=", value, "remindMark");
            return (Criteria) this;
        }

        public Criteria andRemindMarkLike(String value) {
            addCriterion("REMIND_MARK like", value, "remindMark");
            return (Criteria) this;
        }

        public Criteria andRemindMarkNotLike(String value) {
            addCriterion("REMIND_MARK not like", value, "remindMark");
            return (Criteria) this;
        }

        public Criteria andRemindMarkIn(List<String> values) {
            addCriterion("REMIND_MARK in", values, "remindMark");
            return (Criteria) this;
        }

        public Criteria andRemindMarkNotIn(List<String> values) {
            addCriterion("REMIND_MARK not in", values, "remindMark");
            return (Criteria) this;
        }

        public Criteria andRemindMarkBetween(String value1, String value2) {
            addCriterion("REMIND_MARK between", value1, value2, "remindMark");
            return (Criteria) this;
        }

        public Criteria andRemindMarkNotBetween(String value1, String value2) {
            addCriterion("REMIND_MARK not between", value1, value2, "remindMark");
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

        public Criteria andStatusIsNull() {
            addCriterion("STATUS is null");
            return (Criteria) this;
        }

        public Criteria andStatusIsNotNull() {
            addCriterion("STATUS is not null");
            return (Criteria) this;
        }

        public Criteria andStatusEqualTo(String value) {
            addCriterion("STATUS =", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusNotEqualTo(String value) {
            addCriterion("STATUS <>", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusGreaterThan(String value) {
            addCriterion("STATUS >", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusGreaterThanOrEqualTo(String value) {
            addCriterion("STATUS >=", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusLessThan(String value) {
            addCriterion("STATUS <", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusLessThanOrEqualTo(String value) {
            addCriterion("STATUS <=", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusLike(String value) {
            addCriterion("STATUS like", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusNotLike(String value) {
            addCriterion("STATUS not like", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusIn(List<String> values) {
            addCriterion("STATUS in", values, "status");
            return (Criteria) this;
        }

        public Criteria andStatusNotIn(List<String> values) {
            addCriterion("STATUS not in", values, "status");
            return (Criteria) this;
        }

        public Criteria andStatusBetween(String value1, String value2) {
            addCriterion("STATUS between", value1, value2, "status");
            return (Criteria) this;
        }

        public Criteria andStatusNotBetween(String value1, String value2) {
            addCriterion("STATUS not between", value1, value2, "status");
            return (Criteria) this;
        }

        public Criteria andIsjkIsNull() {
            addCriterion("ISJK is null");
            return (Criteria) this;
        }

        public Criteria andIsjkIsNotNull() {
            addCriterion("ISJK is not null");
            return (Criteria) this;
        }

        public Criteria andIsjkEqualTo(String value) {
            addCriterion("ISJK =", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkNotEqualTo(String value) {
            addCriterion("ISJK <>", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkGreaterThan(String value) {
            addCriterion("ISJK >", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkGreaterThanOrEqualTo(String value) {
            addCriterion("ISJK >=", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkLessThan(String value) {
            addCriterion("ISJK <", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkLessThanOrEqualTo(String value) {
            addCriterion("ISJK <=", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkLike(String value) {
            addCriterion("ISJK like", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkNotLike(String value) {
            addCriterion("ISJK not like", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkIn(List<String> values) {
            addCriterion("ISJK in", values, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkNotIn(List<String> values) {
            addCriterion("ISJK not in", values, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkBetween(String value1, String value2) {
            addCriterion("ISJK between", value1, value2, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkNotBetween(String value1, String value2) {
            addCriterion("ISJK not between", value1, value2, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsxcIsNull() {
            addCriterion("ISXC is null");
            return (Criteria) this;
        }

        public Criteria andIsxcIsNotNull() {
            addCriterion("ISXC is not null");
            return (Criteria) this;
        }

        public Criteria andIsxcEqualTo(String value) {
            addCriterion("ISXC =", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcNotEqualTo(String value) {
            addCriterion("ISXC <>", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcGreaterThan(String value) {
            addCriterion("ISXC >", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcGreaterThanOrEqualTo(String value) {
            addCriterion("ISXC >=", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcLessThan(String value) {
            addCriterion("ISXC <", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcLessThanOrEqualTo(String value) {
            addCriterion("ISXC <=", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcLike(String value) {
            addCriterion("ISXC like", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcNotLike(String value) {
            addCriterion("ISXC not like", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcIn(List<String> values) {
            addCriterion("ISXC in", values, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcNotIn(List<String> values) {
            addCriterion("ISXC not in", values, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcBetween(String value1, String value2) {
            addCriterion("ISXC between", value1, value2, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcNotBetween(String value1, String value2) {
            addCriterion("ISXC not between", value1, value2, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsshIsNull() {
            addCriterion("ISSH is null");
            return (Criteria) this;
        }

        public Criteria andIsshIsNotNull() {
            addCriterion("ISSH is not null");
            return (Criteria) this;
        }

        public Criteria andIsshEqualTo(String value) {
            addCriterion("ISSH =", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshNotEqualTo(String value) {
            addCriterion("ISSH <>", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshGreaterThan(String value) {
            addCriterion("ISSH >", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshGreaterThanOrEqualTo(String value) {
            addCriterion("ISSH >=", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshLessThan(String value) {
            addCriterion("ISSH <", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshLessThanOrEqualTo(String value) {
            addCriterion("ISSH <=", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshLike(String value) {
            addCriterion("ISSH like", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshNotLike(String value) {
            addCriterion("ISSH not like", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshIn(List<String> values) {
            addCriterion("ISSH in", values, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshNotIn(List<String> values) {
            addCriterion("ISSH not in", values, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshBetween(String value1, String value2) {
            addCriterion("ISSH between", value1, value2, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshNotBetween(String value1, String value2) {
            addCriterion("ISSH not between", value1, value2, "issh");
            return (Criteria) this;
        }

        public Criteria andIslcIsNull() {
            addCriterion("ISLC is null");
            return (Criteria) this;
        }

        public Criteria andIslcIsNotNull() {
            addCriterion("ISLC is not null");
            return (Criteria) this;
        }

        public Criteria andIslcEqualTo(String value) {
            addCriterion("ISLC =", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcNotEqualTo(String value) {
            addCriterion("ISLC <>", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcGreaterThan(String value) {
            addCriterion("ISLC >", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcGreaterThanOrEqualTo(String value) {
            addCriterion("ISLC >=", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcLessThan(String value) {
            addCriterion("ISLC <", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcLessThanOrEqualTo(String value) {
            addCriterion("ISLC <=", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcLike(String value) {
            addCriterion("ISLC like", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcNotLike(String value) {
            addCriterion("ISLC not like", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcIn(List<String> values) {
            addCriterion("ISLC in", values, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcNotIn(List<String> values) {
            addCriterion("ISLC not in", values, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcBetween(String value1, String value2) {
            addCriterion("ISLC between", value1, value2, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcNotBetween(String value1, String value2) {
            addCriterion("ISLC not between", value1, value2, "islc");
            return (Criteria) this;
        }

        public Criteria andIswhpIsNull() {
            addCriterion("ISWHP is null");
            return (Criteria) this;
        }

        public Criteria andIswhpIsNotNull() {
            addCriterion("ISWHP is not null");
            return (Criteria) this;
        }

        public Criteria andIswhpEqualTo(String value) {
            addCriterion("ISWHP =", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpNotEqualTo(String value) {
            addCriterion("ISWHP <>", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpGreaterThan(String value) {
            addCriterion("ISWHP >", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpGreaterThanOrEqualTo(String value) {
            addCriterion("ISWHP >=", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpLessThan(String value) {
            addCriterion("ISWHP <", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpLessThanOrEqualTo(String value) {
            addCriterion("ISWHP <=", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpLike(String value) {
            addCriterion("ISWHP like", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpNotLike(String value) {
            addCriterion("ISWHP not like", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpIn(List<String> values) {
            addCriterion("ISWHP in", values, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpNotIn(List<String> values) {
            addCriterion("ISWHP not in", values, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpBetween(String value1, String value2) {
            addCriterion("ISWHP between", value1, value2, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpNotBetween(String value1, String value2) {
            addCriterion("ISWHP not between", value1, value2, "iswhp");
            return (Criteria) this;
        }

        public Criteria andStatusEdittimeIsNull() {
            addCriterion("STATUS_EDITTIME is null");
            return (Criteria) this;
        }

        public Criteria andStatusEdittimeIsNotNull() {
            addCriterion("STATUS_EDITTIME is not null");
            return (Criteria) this;
        }

        public Criteria andStatusEdittimeEqualTo(Date value) {
            addCriterionForJDBCDate("STATUS_EDITTIME =", value, "statusEdittime");
            return (Criteria) this;
        }

        public Criteria andStatusEdittimeNotEqualTo(Date value) {
            addCriterionForJDBCDate("STATUS_EDITTIME <>", value, "statusEdittime");
            return (Criteria) this;
        }

        public Criteria andStatusEdittimeGreaterThan(Date value) {
            addCriterionForJDBCDate("STATUS_EDITTIME >", value, "statusEdittime");
            return (Criteria) this;
        }

        public Criteria andStatusEdittimeGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("STATUS_EDITTIME >=", value, "statusEdittime");
            return (Criteria) this;
        }

        public Criteria andStatusEdittimeLessThan(Date value) {
            addCriterionForJDBCDate("STATUS_EDITTIME <", value, "statusEdittime");
            return (Criteria) this;
        }

        public Criteria andStatusEdittimeLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("STATUS_EDITTIME <=", value, "statusEdittime");
            return (Criteria) this;
        }

        public Criteria andStatusEdittimeIn(List<Date> values) {
            addCriterionForJDBCDate("STATUS_EDITTIME in", values, "statusEdittime");
            return (Criteria) this;
        }

        public Criteria andStatusEdittimeNotIn(List<Date> values) {
            addCriterionForJDBCDate("STATUS_EDITTIME not in", values, "statusEdittime");
            return (Criteria) this;
        }

        public Criteria andStatusEdittimeBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("STATUS_EDITTIME between", value1, value2, "statusEdittime");
            return (Criteria) this;
        }

        public Criteria andStatusEdittimeNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("STATUS_EDITTIME not between", value1, value2, "statusEdittime");
            return (Criteria) this;
        }

        public Criteria andLngIsNull() {
            addCriterion("LNG is null");
            return (Criteria) this;
        }

        public Criteria andLngIsNotNull() {
            addCriterion("LNG is not null");
            return (Criteria) this;
        }

        public Criteria andLngEqualTo(BigDecimal value) {
            addCriterion("LNG =", value, "lng");
            return (Criteria) this;
        }

        public Criteria andLngNotEqualTo(BigDecimal value) {
            addCriterion("LNG <>", value, "lng");
            return (Criteria) this;
        }

        public Criteria andLngGreaterThan(BigDecimal value) {
            addCriterion("LNG >", value, "lng");
            return (Criteria) this;
        }

        public Criteria andLngGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("LNG >=", value, "lng");
            return (Criteria) this;
        }

        public Criteria andLngLessThan(BigDecimal value) {
            addCriterion("LNG <", value, "lng");
            return (Criteria) this;
        }

        public Criteria andLngLessThanOrEqualTo(BigDecimal value) {
            addCriterion("LNG <=", value, "lng");
            return (Criteria) this;
        }

        public Criteria andLngIn(List<BigDecimal> values) {
            addCriterion("LNG in", values, "lng");
            return (Criteria) this;
        }

        public Criteria andLngNotIn(List<BigDecimal> values) {
            addCriterion("LNG not in", values, "lng");
            return (Criteria) this;
        }

        public Criteria andLngBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("LNG between", value1, value2, "lng");
            return (Criteria) this;
        }

        public Criteria andLngNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("LNG not between", value1, value2, "lng");
            return (Criteria) this;
        }

        public Criteria andLatIsNull() {
            addCriterion("LAT is null");
            return (Criteria) this;
        }

        public Criteria andLatIsNotNull() {
            addCriterion("LAT is not null");
            return (Criteria) this;
        }

        public Criteria andLatEqualTo(BigDecimal value) {
            addCriterion("LAT =", value, "lat");
            return (Criteria) this;
        }

        public Criteria andLatNotEqualTo(BigDecimal value) {
            addCriterion("LAT <>", value, "lat");
            return (Criteria) this;
        }

        public Criteria andLatGreaterThan(BigDecimal value) {
            addCriterion("LAT >", value, "lat");
            return (Criteria) this;
        }

        public Criteria andLatGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("LAT >=", value, "lat");
            return (Criteria) this;
        }

        public Criteria andLatLessThan(BigDecimal value) {
            addCriterion("LAT <", value, "lat");
            return (Criteria) this;
        }

        public Criteria andLatLessThanOrEqualTo(BigDecimal value) {
            addCriterion("LAT <=", value, "lat");
            return (Criteria) this;
        }

        public Criteria andLatIn(List<BigDecimal> values) {
            addCriterion("LAT in", values, "lat");
            return (Criteria) this;
        }

        public Criteria andLatNotIn(List<BigDecimal> values) {
            addCriterion("LAT not in", values, "lat");
            return (Criteria) this;
        }

        public Criteria andLatBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("LAT between", value1, value2, "lat");
            return (Criteria) this;
        }

        public Criteria andLatNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("LAT not between", value1, value2, "lat");
            return (Criteria) this;
        }

        public Criteria andGpsTimeIsNull() {
            addCriterion("GPS_TIME is null");
            return (Criteria) this;
        }

        public Criteria andGpsTimeIsNotNull() {
            addCriterion("GPS_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andGpsTimeEqualTo(Date value) {
            addCriterionForJDBCDate("GPS_TIME =", value, "gpsTime");
            return (Criteria) this;
        }

        public Criteria andGpsTimeNotEqualTo(Date value) {
            addCriterionForJDBCDate("GPS_TIME <>", value, "gpsTime");
            return (Criteria) this;
        }

        public Criteria andGpsTimeGreaterThan(Date value) {
            addCriterionForJDBCDate("GPS_TIME >", value, "gpsTime");
            return (Criteria) this;
        }

        public Criteria andGpsTimeGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("GPS_TIME >=", value, "gpsTime");
            return (Criteria) this;
        }

        public Criteria andGpsTimeLessThan(Date value) {
            addCriterionForJDBCDate("GPS_TIME <", value, "gpsTime");
            return (Criteria) this;
        }

        public Criteria andGpsTimeLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("GPS_TIME <=", value, "gpsTime");
            return (Criteria) this;
        }

        public Criteria andGpsTimeIn(List<Date> values) {
            addCriterionForJDBCDate("GPS_TIME in", values, "gpsTime");
            return (Criteria) this;
        }

        public Criteria andGpsTimeNotIn(List<Date> values) {
            addCriterionForJDBCDate("GPS_TIME not in", values, "gpsTime");
            return (Criteria) this;
        }

        public Criteria andGpsTimeBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("GPS_TIME between", value1, value2, "gpsTime");
            return (Criteria) this;
        }

        public Criteria andGpsTimeNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("GPS_TIME not between", value1, value2, "gpsTime");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongIsNull() {
            addCriterion("VEHICLE_BELONG is null");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongIsNotNull() {
            addCriterion("VEHICLE_BELONG is not null");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongEqualTo(String value) {
            addCriterion("VEHICLE_BELONG =", value, "vehicleBelong");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongNotEqualTo(String value) {
            addCriterion("VEHICLE_BELONG <>", value, "vehicleBelong");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongGreaterThan(String value) {
            addCriterion("VEHICLE_BELONG >", value, "vehicleBelong");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongGreaterThanOrEqualTo(String value) {
            addCriterion("VEHICLE_BELONG >=", value, "vehicleBelong");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongLessThan(String value) {
            addCriterion("VEHICLE_BELONG <", value, "vehicleBelong");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongLessThanOrEqualTo(String value) {
            addCriterion("VEHICLE_BELONG <=", value, "vehicleBelong");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongLike(String value) {
            addCriterion("VEHICLE_BELONG like", value, "vehicleBelong");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongNotLike(String value) {
            addCriterion("VEHICLE_BELONG not like", value, "vehicleBelong");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongIn(List<String> values) {
            addCriterion("VEHICLE_BELONG in", values, "vehicleBelong");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongNotIn(List<String> values) {
            addCriterion("VEHICLE_BELONG not in", values, "vehicleBelong");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongBetween(String value1, String value2) {
            addCriterion("VEHICLE_BELONG between", value1, value2, "vehicleBelong");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongNotBetween(String value1, String value2) {
            addCriterion("VEHICLE_BELONG not between", value1, value2, "vehicleBelong");
            return (Criteria) this;
        }

        public Criteria andPositionIsNull() {
            addCriterion("POSITION is null");
            return (Criteria) this;
        }

        public Criteria andPositionIsNotNull() {
            addCriterion("POSITION is not null");
            return (Criteria) this;
        }

        public Criteria andPositionEqualTo(String value) {
            addCriterion("POSITION =", value, "position");
            return (Criteria) this;
        }

        public Criteria andPositionNotEqualTo(String value) {
            addCriterion("POSITION <>", value, "position");
            return (Criteria) this;
        }

        public Criteria andPositionGreaterThan(String value) {
            addCriterion("POSITION >", value, "position");
            return (Criteria) this;
        }

        public Criteria andPositionGreaterThanOrEqualTo(String value) {
            addCriterion("POSITION >=", value, "position");
            return (Criteria) this;
        }

        public Criteria andPositionLessThan(String value) {
            addCriterion("POSITION <", value, "position");
            return (Criteria) this;
        }

        public Criteria andPositionLessThanOrEqualTo(String value) {
            addCriterion("POSITION <=", value, "position");
            return (Criteria) this;
        }

        public Criteria andPositionLike(String value) {
            addCriterion("POSITION like", value, "position");
            return (Criteria) this;
        }

        public Criteria andPositionNotLike(String value) {
            addCriterion("POSITION not like", value, "position");
            return (Criteria) this;
        }

        public Criteria andPositionIn(List<String> values) {
            addCriterion("POSITION in", values, "position");
            return (Criteria) this;
        }

        public Criteria andPositionNotIn(List<String> values) {
            addCriterion("POSITION not in", values, "position");
            return (Criteria) this;
        }

        public Criteria andPositionBetween(String value1, String value2) {
            addCriterion("POSITION between", value1, value2, "position");
            return (Criteria) this;
        }

        public Criteria andPositionNotBetween(String value1, String value2) {
            addCriterion("POSITION not between", value1, value2, "position");
            return (Criteria) this;
        }

        public Criteria andVehicleNoLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_NO) like", value.toUpperCase(), "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andInsurerLikeInsensitive(String value) {
            addCriterion("upper(INSURER) like", value.toUpperCase(), "insurer");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_TYPE) like", value.toUpperCase(), "vehicleType");
            return (Criteria) this;
        }

        public Criteria andOwnCompanyLikeInsensitive(String value) {
            addCriterion("upper(OWN_COMPANY) like", value.toUpperCase(), "ownCompany");
            return (Criteria) this;
        }

        public Criteria andOwenDateLikeInsensitive(String value) {
            addCriterion("upper(OWEN_DATE) like", value.toUpperCase(), "owenDate");
            return (Criteria) this;
        }

        public Criteria andEngineNoLikeInsensitive(String value) {
            addCriterion("upper(ENGINE_NO) like", value.toUpperCase(), "engineNo");
            return (Criteria) this;
        }

        public Criteria andServiceNoLikeInsensitive(String value) {
            addCriterion("upper(SERVICE_NO) like", value.toUpperCase(), "serviceNo");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate1LikeInsensitive(String value) {
            addCriterion("upper(EXAMINE_SEASON_DATE1) like", value.toUpperCase(), "examineSeasonDate1");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate2LikeInsensitive(String value) {
            addCriterion("upper(EXAMINE_SEASON_DATE2) like", value.toUpperCase(), "examineSeasonDate2");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate3LikeInsensitive(String value) {
            addCriterion("upper(EXAMINE_SEASON_DATE3) like", value.toUpperCase(), "examineSeasonDate3");
            return (Criteria) this;
        }

        public Criteria andExamineSeasonDate4LikeInsensitive(String value) {
            addCriterion("upper(EXAMINE_SEASON_DATE4) like", value.toUpperCase(), "examineSeasonDate4");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate1LikeInsensitive(String value) {
            addCriterion("upper(SERVICE_EXAMINE_DATE1) like", value.toUpperCase(), "serviceExamineDate1");
            return (Criteria) this;
        }

        public Criteria andServiceExamineDate2LikeInsensitive(String value) {
            addCriterion("upper(SERVICE_EXAMINE_DATE2) like", value.toUpperCase(), "serviceExamineDate2");
            return (Criteria) this;
        }

        public Criteria andExamineResultLikeInsensitive(String value) {
            addCriterion("upper(EXAMINE_RESULT) like", value.toUpperCase(), "examineResult");
            return (Criteria) this;
        }

        public Criteria andVehicleTonLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_TON) like", value.toUpperCase(), "vehicleTon");
            return (Criteria) this;
        }

        public Criteria andIsDhyLikeInsensitive(String value) {
            addCriterion("upper(IS_DHY) like", value.toUpperCase(), "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsJkLikeInsensitive(String value) {
            addCriterion("upper(IS_JK) like", value.toUpperCase(), "isJk");
            return (Criteria) this;
        }

        public Criteria andTrayNumLikeInsensitive(String value) {
            addCriterion("upper(TRAY_NUM) like", value.toUpperCase(), "trayNum");
            return (Criteria) this;
        }

        public Criteria andGpsSimLikeInsensitive(String value) {
            addCriterion("upper(GPS_SIM) like", value.toUpperCase(), "gpsSim");
            return (Criteria) this;
        }

        public Criteria andTrailerNoLikeInsensitive(String value) {
            addCriterion("upper(TRAILER_NO) like", value.toUpperCase(), "trailerNo");
            return (Criteria) this;
        }

        public Criteria andDriverLikeInsensitive(String value) {
            addCriterion("upper(DRIVER) like", value.toUpperCase(), "driver");
            return (Criteria) this;
        }

        public Criteria andDriverTelLikeInsensitive(String value) {
            addCriterion("upper(DRIVER_TEL) like", value.toUpperCase(), "driverTel");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverLikeInsensitive(String value) {
            addCriterion("upper(REPLACE_DRIVER) like", value.toUpperCase(), "replaceDriver");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverLikeInsensitive(String value) {
            addCriterion("upper(DEPUTY_DRIVER) like", value.toUpperCase(), "deputyDriver");
            return (Criteria) this;
        }

        public Criteria andReplaceDriverTelLikeInsensitive(String value) {
            addCriterion("upper(REPLACE_DRIVER_TEL) like", value.toUpperCase(), "replaceDriverTel");
            return (Criteria) this;
        }

        public Criteria andDeputyDriverTelLikeInsensitive(String value) {
            addCriterion("upper(DEPUTY_DRIVER_TEL) like", value.toUpperCase(), "deputyDriverTel");
            return (Criteria) this;
        }

        public Criteria andSupercargoLikeInsensitive(String value) {
            addCriterion("upper(SUPERCARGO) like", value.toUpperCase(), "supercargo");
            return (Criteria) this;
        }

        public Criteria andSelfCodeLikeInsensitive(String value) {
            addCriterion("upper(SELF_CODE) like", value.toUpperCase(), "selfCode");
            return (Criteria) this;
        }

        public Criteria andInsuranceDateStartLikeInsensitive(String value) {
            addCriterion("upper(INSURANCE_DATE_START) like", value.toUpperCase(), "insuranceDateStart");
            return (Criteria) this;
        }

        public Criteria andMaxCigaretteNumLikeInsensitive(String value) {
            addCriterion("upper(MAX_CIGARETTE_NUM) like", value.toUpperCase(), "maxCigaretteNum");
            return (Criteria) this;
        }

        public Criteria andServiceFileNoLikeInsensitive(String value) {
            addCriterion("upper(SERVICE_FILE_NO) like", value.toUpperCase(), "serviceFileNo");
            return (Criteria) this;
        }

        public Criteria andFrameNoLikeInsensitive(String value) {
            addCriterion("upper(FRAME_NO) like", value.toUpperCase(), "frameNo");
            return (Criteria) this;
        }

        public Criteria andPurchaseNoLikeInsensitive(String value) {
            addCriterion("upper(PURCHASE_NO) like", value.toUpperCase(), "purchaseNo");
            return (Criteria) this;
        }

        public Criteria andHandFrameNoLikeInsensitive(String value) {
            addCriterion("upper(HAND_FRAME_NO) like", value.toUpperCase(), "handFrameNo");
            return (Criteria) this;
        }

        public Criteria andGradeEvaluationLikeInsensitive(String value) {
            addCriterion("upper(GRADE_EVALUATION) like", value.toUpperCase(), "gradeEvaluation");
            return (Criteria) this;
        }

        public Criteria andLicenseNumberHandLikeInsensitive(String value) {
            addCriterion("upper(LICENSE_NUMBER_HAND) like", value.toUpperCase(), "licenseNumberHand");
            return (Criteria) this;
        }

        public Criteria andProfileDimensionsLikeInsensitive(String value) {
            addCriterion("upper(PROFILE_DIMENSIONS) like", value.toUpperCase(), "profileDimensions");
            return (Criteria) this;
        }

        public Criteria andCarDemensionsLikeInsensitive(String value) {
            addCriterion("upper(CAR_DEMENSIONS) like", value.toUpperCase(), "carDemensions");
            return (Criteria) this;
        }

        public Criteria andTankTestLikeInsensitive(String value) {
            addCriterion("upper(TANK_TEST) like", value.toUpperCase(), "tankTest");
            return (Criteria) this;
        }

        public Criteria andBuyDateLikeInsensitive(String value) {
            addCriterion("upper(BUY_DATE) like", value.toUpperCase(), "buyDate");
            return (Criteria) this;
        }

        public Criteria andVehicleNumberLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_NUMBER) like", value.toUpperCase(), "vehicleNumber");
            return (Criteria) this;
        }

        public Criteria andVehicleLableLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_LABLE) like", value.toUpperCase(), "vehicleLable");
            return (Criteria) this;
        }

        public Criteria andVehicleInSizeLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_IN_SIZE) like", value.toUpperCase(), "vehicleInSize");
            return (Criteria) this;
        }

        public Criteria andVehicleOutSizeLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_OUT_SIZE) like", value.toUpperCase(), "vehicleOutSize");
            return (Criteria) this;
        }

        public Criteria andBoxSizeLikeInsensitive(String value) {
            addCriterion("upper(BOX_SIZE) like", value.toUpperCase(), "boxSize");
            return (Criteria) this;
        }

        public Criteria andRenewalDateLikeInsensitive(String value) {
            addCriterion("upper(RENEWAL_DATE) like", value.toUpperCase(), "renewalDate");
            return (Criteria) this;
        }

        public Criteria andHubRemindLikeInsensitive(String value) {
            addCriterion("upper(HUB_REMIND) like", value.toUpperCase(), "hubRemind");
            return (Criteria) this;
        }

        public Criteria andOilRemindLikeInsensitive(String value) {
            addCriterion("upper(OIL_REMIND) like", value.toUpperCase(), "oilRemind");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceLikeInsensitive(String value) {
            addCriterion("upper(COMPULSORY_INSURANCE) like", value.toUpperCase(), "compulsoryInsurance");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceTimeLikeInsensitive(String value) {
            addCriterion("upper(COMPULSORY_INSURANCE_TIME) like", value.toUpperCase(), "compulsoryInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCompulsoryInsuranceComLikeInsensitive(String value) {
            addCriterion("upper(COMPULSORY_INSURANCE_COM) like", value.toUpperCase(), "compulsoryInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceLikeInsensitive(String value) {
            addCriterion("upper(BUSINESS_INSURANCE) like", value.toUpperCase(), "businessInsurance");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceTimeLikeInsensitive(String value) {
            addCriterion("upper(BUSINESS_INSURANCE_TIME) like", value.toUpperCase(), "businessInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andBusinessInsuranceComLikeInsensitive(String value) {
            addCriterion("upper(BUSINESS_INSURANCE_COM) like", value.toUpperCase(), "businessInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceLikeInsensitive(String value) {
            addCriterion("upper(CARRIER_INSURANCE) like", value.toUpperCase(), "carrierInsurance");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceTimeLikeInsensitive(String value) {
            addCriterion("upper(CARRIER_INSURANCE_TIME) like", value.toUpperCase(), "carrierInsuranceTime");
            return (Criteria) this;
        }

        public Criteria andCarrierInsuranceComLikeInsensitive(String value) {
            addCriterion("upper(CARRIER_INSURANCE_COM) like", value.toUpperCase(), "carrierInsuranceCom");
            return (Criteria) this;
        }

        public Criteria andRemarkLikeInsensitive(String value) {
            addCriterion("upper(REMARK) like", value.toUpperCase(), "remark");
            return (Criteria) this;
        }

        public Criteria andRemindMarkLikeInsensitive(String value) {
            addCriterion("upper(REMIND_MARK) like", value.toUpperCase(), "remindMark");
            return (Criteria) this;
        }

        public Criteria andStatusLikeInsensitive(String value) {
            addCriterion("upper(STATUS) like", value.toUpperCase(), "status");
            return (Criteria) this;
        }

        public Criteria andIsjkLikeInsensitive(String value) {
            addCriterion("upper(ISJK) like", value.toUpperCase(), "isjk");
            return (Criteria) this;
        }

        public Criteria andIsxcLikeInsensitive(String value) {
            addCriterion("upper(ISXC) like", value.toUpperCase(), "isxc");
            return (Criteria) this;
        }

        public Criteria andIsshLikeInsensitive(String value) {
            addCriterion("upper(ISSH) like", value.toUpperCase(), "issh");
            return (Criteria) this;
        }

        public Criteria andIslcLikeInsensitive(String value) {
            addCriterion("upper(ISLC) like", value.toUpperCase(), "islc");
            return (Criteria) this;
        }

        public Criteria andIswhpLikeInsensitive(String value) {
            addCriterion("upper(ISWHP) like", value.toUpperCase(), "iswhp");
            return (Criteria) this;
        }

        public Criteria andVehicleBelongLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_BELONG) like", value.toUpperCase(), "vehicleBelong");
            return (Criteria) this;
        }

        public Criteria andPositionLikeInsensitive(String value) {
            addCriterion("upper(POSITION) like", value.toUpperCase(), "position");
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