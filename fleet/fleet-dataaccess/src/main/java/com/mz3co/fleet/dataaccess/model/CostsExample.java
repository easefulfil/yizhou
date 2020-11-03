package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class CostsExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public CostsExample() {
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

        public Criteria andChargeNameIsNull() {
            addCriterion("CHARGE_NAME is null");
            return (Criteria) this;
        }

        public Criteria andChargeNameIsNotNull() {
            addCriterion("CHARGE_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andChargeNameEqualTo(String value) {
            addCriterion("CHARGE_NAME =", value, "chargeName");
            return (Criteria) this;
        }

        public Criteria andChargeNameNotEqualTo(String value) {
            addCriterion("CHARGE_NAME <>", value, "chargeName");
            return (Criteria) this;
        }

        public Criteria andChargeNameGreaterThan(String value) {
            addCriterion("CHARGE_NAME >", value, "chargeName");
            return (Criteria) this;
        }

        public Criteria andChargeNameGreaterThanOrEqualTo(String value) {
            addCriterion("CHARGE_NAME >=", value, "chargeName");
            return (Criteria) this;
        }

        public Criteria andChargeNameLessThan(String value) {
            addCriterion("CHARGE_NAME <", value, "chargeName");
            return (Criteria) this;
        }

        public Criteria andChargeNameLessThanOrEqualTo(String value) {
            addCriterion("CHARGE_NAME <=", value, "chargeName");
            return (Criteria) this;
        }

        public Criteria andChargeNameLike(String value) {
            addCriterion("CHARGE_NAME like", value, "chargeName");
            return (Criteria) this;
        }

        public Criteria andChargeNameNotLike(String value) {
            addCriterion("CHARGE_NAME not like", value, "chargeName");
            return (Criteria) this;
        }

        public Criteria andChargeNameIn(List<String> values) {
            addCriterion("CHARGE_NAME in", values, "chargeName");
            return (Criteria) this;
        }

        public Criteria andChargeNameNotIn(List<String> values) {
            addCriterion("CHARGE_NAME not in", values, "chargeName");
            return (Criteria) this;
        }

        public Criteria andChargeNameBetween(String value1, String value2) {
            addCriterion("CHARGE_NAME between", value1, value2, "chargeName");
            return (Criteria) this;
        }

        public Criteria andChargeNameNotBetween(String value1, String value2) {
            addCriterion("CHARGE_NAME not between", value1, value2, "chargeName");
            return (Criteria) this;
        }

        public Criteria andInExpIsNull() {
            addCriterion("IN_EXP is null");
            return (Criteria) this;
        }

        public Criteria andInExpIsNotNull() {
            addCriterion("IN_EXP is not null");
            return (Criteria) this;
        }

        public Criteria andInExpEqualTo(String value) {
            addCriterion("IN_EXP =", value, "inExp");
            return (Criteria) this;
        }

        public Criteria andInExpNotEqualTo(String value) {
            addCriterion("IN_EXP <>", value, "inExp");
            return (Criteria) this;
        }

        public Criteria andInExpGreaterThan(String value) {
            addCriterion("IN_EXP >", value, "inExp");
            return (Criteria) this;
        }

        public Criteria andInExpGreaterThanOrEqualTo(String value) {
            addCriterion("IN_EXP >=", value, "inExp");
            return (Criteria) this;
        }

        public Criteria andInExpLessThan(String value) {
            addCriterion("IN_EXP <", value, "inExp");
            return (Criteria) this;
        }

        public Criteria andInExpLessThanOrEqualTo(String value) {
            addCriterion("IN_EXP <=", value, "inExp");
            return (Criteria) this;
        }

        public Criteria andInExpLike(String value) {
            addCriterion("IN_EXP like", value, "inExp");
            return (Criteria) this;
        }

        public Criteria andInExpNotLike(String value) {
            addCriterion("IN_EXP not like", value, "inExp");
            return (Criteria) this;
        }

        public Criteria andInExpIn(List<String> values) {
            addCriterion("IN_EXP in", values, "inExp");
            return (Criteria) this;
        }

        public Criteria andInExpNotIn(List<String> values) {
            addCriterion("IN_EXP not in", values, "inExp");
            return (Criteria) this;
        }

        public Criteria andInExpBetween(String value1, String value2) {
            addCriterion("IN_EXP between", value1, value2, "inExp");
            return (Criteria) this;
        }

        public Criteria andInExpNotBetween(String value1, String value2) {
            addCriterion("IN_EXP not between", value1, value2, "inExp");
            return (Criteria) this;
        }

        public Criteria andCostNameIsNull() {
            addCriterion("COST_NAME is null");
            return (Criteria) this;
        }

        public Criteria andCostNameIsNotNull() {
            addCriterion("COST_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andCostNameEqualTo(String value) {
            addCriterion("COST_NAME =", value, "costName");
            return (Criteria) this;
        }

        public Criteria andCostNameNotEqualTo(String value) {
            addCriterion("COST_NAME <>", value, "costName");
            return (Criteria) this;
        }

        public Criteria andCostNameGreaterThan(String value) {
            addCriterion("COST_NAME >", value, "costName");
            return (Criteria) this;
        }

        public Criteria andCostNameGreaterThanOrEqualTo(String value) {
            addCriterion("COST_NAME >=", value, "costName");
            return (Criteria) this;
        }

        public Criteria andCostNameLessThan(String value) {
            addCriterion("COST_NAME <", value, "costName");
            return (Criteria) this;
        }

        public Criteria andCostNameLessThanOrEqualTo(String value) {
            addCriterion("COST_NAME <=", value, "costName");
            return (Criteria) this;
        }

        public Criteria andCostNameLike(String value) {
            addCriterion("COST_NAME like", value, "costName");
            return (Criteria) this;
        }

        public Criteria andCostNameNotLike(String value) {
            addCriterion("COST_NAME not like", value, "costName");
            return (Criteria) this;
        }

        public Criteria andCostNameIn(List<String> values) {
            addCriterion("COST_NAME in", values, "costName");
            return (Criteria) this;
        }

        public Criteria andCostNameNotIn(List<String> values) {
            addCriterion("COST_NAME not in", values, "costName");
            return (Criteria) this;
        }

        public Criteria andCostNameBetween(String value1, String value2) {
            addCriterion("COST_NAME between", value1, value2, "costName");
            return (Criteria) this;
        }

        public Criteria andCostNameNotBetween(String value1, String value2) {
            addCriterion("COST_NAME not between", value1, value2, "costName");
            return (Criteria) this;
        }

        public Criteria andCostMoneyIsNull() {
            addCriterion("COST_MONEY is null");
            return (Criteria) this;
        }

        public Criteria andCostMoneyIsNotNull() {
            addCriterion("COST_MONEY is not null");
            return (Criteria) this;
        }

        public Criteria andCostMoneyEqualTo(String value) {
            addCriterion("COST_MONEY =", value, "costMoney");
            return (Criteria) this;
        }

        public Criteria andCostMoneyNotEqualTo(String value) {
            addCriterion("COST_MONEY <>", value, "costMoney");
            return (Criteria) this;
        }

        public Criteria andCostMoneyGreaterThan(String value) {
            addCriterion("COST_MONEY >", value, "costMoney");
            return (Criteria) this;
        }

        public Criteria andCostMoneyGreaterThanOrEqualTo(String value) {
            addCriterion("COST_MONEY >=", value, "costMoney");
            return (Criteria) this;
        }

        public Criteria andCostMoneyLessThan(String value) {
            addCriterion("COST_MONEY <", value, "costMoney");
            return (Criteria) this;
        }

        public Criteria andCostMoneyLessThanOrEqualTo(String value) {
            addCriterion("COST_MONEY <=", value, "costMoney");
            return (Criteria) this;
        }

        public Criteria andCostMoneyLike(String value) {
            addCriterion("COST_MONEY like", value, "costMoney");
            return (Criteria) this;
        }

        public Criteria andCostMoneyNotLike(String value) {
            addCriterion("COST_MONEY not like", value, "costMoney");
            return (Criteria) this;
        }

        public Criteria andCostMoneyIn(List<String> values) {
            addCriterion("COST_MONEY in", values, "costMoney");
            return (Criteria) this;
        }

        public Criteria andCostMoneyNotIn(List<String> values) {
            addCriterion("COST_MONEY not in", values, "costMoney");
            return (Criteria) this;
        }

        public Criteria andCostMoneyBetween(String value1, String value2) {
            addCriterion("COST_MONEY between", value1, value2, "costMoney");
            return (Criteria) this;
        }

        public Criteria andCostMoneyNotBetween(String value1, String value2) {
            addCriterion("COST_MONEY not between", value1, value2, "costMoney");
            return (Criteria) this;
        }

        public Criteria andHappenDateIsNull() {
            addCriterion("HAPPEN_DATE is null");
            return (Criteria) this;
        }

        public Criteria andHappenDateIsNotNull() {
            addCriterion("HAPPEN_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andHappenDateEqualTo(Date value) {
            addCriterionForJDBCDate("HAPPEN_DATE =", value, "happenDate");
            return (Criteria) this;
        }

        public Criteria andHappenDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("HAPPEN_DATE <>", value, "happenDate");
            return (Criteria) this;
        }

        public Criteria andHappenDateGreaterThan(Date value) {
            addCriterionForJDBCDate("HAPPEN_DATE >", value, "happenDate");
            return (Criteria) this;
        }

        public Criteria andHappenDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("HAPPEN_DATE >=", value, "happenDate");
            return (Criteria) this;
        }

        public Criteria andHappenDateLessThan(Date value) {
            addCriterionForJDBCDate("HAPPEN_DATE <", value, "happenDate");
            return (Criteria) this;
        }

        public Criteria andHappenDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("HAPPEN_DATE <=", value, "happenDate");
            return (Criteria) this;
        }

        public Criteria andHappenDateIn(List<Date> values) {
            addCriterionForJDBCDate("HAPPEN_DATE in", values, "happenDate");
            return (Criteria) this;
        }

        public Criteria andHappenDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("HAPPEN_DATE not in", values, "happenDate");
            return (Criteria) this;
        }

        public Criteria andHappenDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("HAPPEN_DATE between", value1, value2, "happenDate");
            return (Criteria) this;
        }

        public Criteria andHappenDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("HAPPEN_DATE not between", value1, value2, "happenDate");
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

        public Criteria andCheckFlagIsNull() {
            addCriterion("CHECK_FLAG is null");
            return (Criteria) this;
        }

        public Criteria andCheckFlagIsNotNull() {
            addCriterion("CHECK_FLAG is not null");
            return (Criteria) this;
        }

        public Criteria andCheckFlagEqualTo(String value) {
            addCriterion("CHECK_FLAG =", value, "checkFlag");
            return (Criteria) this;
        }

        public Criteria andCheckFlagNotEqualTo(String value) {
            addCriterion("CHECK_FLAG <>", value, "checkFlag");
            return (Criteria) this;
        }

        public Criteria andCheckFlagGreaterThan(String value) {
            addCriterion("CHECK_FLAG >", value, "checkFlag");
            return (Criteria) this;
        }

        public Criteria andCheckFlagGreaterThanOrEqualTo(String value) {
            addCriterion("CHECK_FLAG >=", value, "checkFlag");
            return (Criteria) this;
        }

        public Criteria andCheckFlagLessThan(String value) {
            addCriterion("CHECK_FLAG <", value, "checkFlag");
            return (Criteria) this;
        }

        public Criteria andCheckFlagLessThanOrEqualTo(String value) {
            addCriterion("CHECK_FLAG <=", value, "checkFlag");
            return (Criteria) this;
        }

        public Criteria andCheckFlagLike(String value) {
            addCriterion("CHECK_FLAG like", value, "checkFlag");
            return (Criteria) this;
        }

        public Criteria andCheckFlagNotLike(String value) {
            addCriterion("CHECK_FLAG not like", value, "checkFlag");
            return (Criteria) this;
        }

        public Criteria andCheckFlagIn(List<String> values) {
            addCriterion("CHECK_FLAG in", values, "checkFlag");
            return (Criteria) this;
        }

        public Criteria andCheckFlagNotIn(List<String> values) {
            addCriterion("CHECK_FLAG not in", values, "checkFlag");
            return (Criteria) this;
        }

        public Criteria andCheckFlagBetween(String value1, String value2) {
            addCriterion("CHECK_FLAG between", value1, value2, "checkFlag");
            return (Criteria) this;
        }

        public Criteria andCheckFlagNotBetween(String value1, String value2) {
            addCriterion("CHECK_FLAG not between", value1, value2, "checkFlag");
            return (Criteria) this;
        }

        public Criteria andVerificatIsNull() {
            addCriterion("VERIFICAT is null");
            return (Criteria) this;
        }

        public Criteria andVerificatIsNotNull() {
            addCriterion("VERIFICAT is not null");
            return (Criteria) this;
        }

        public Criteria andVerificatEqualTo(String value) {
            addCriterion("VERIFICAT =", value, "verificat");
            return (Criteria) this;
        }

        public Criteria andVerificatNotEqualTo(String value) {
            addCriterion("VERIFICAT <>", value, "verificat");
            return (Criteria) this;
        }

        public Criteria andVerificatGreaterThan(String value) {
            addCriterion("VERIFICAT >", value, "verificat");
            return (Criteria) this;
        }

        public Criteria andVerificatGreaterThanOrEqualTo(String value) {
            addCriterion("VERIFICAT >=", value, "verificat");
            return (Criteria) this;
        }

        public Criteria andVerificatLessThan(String value) {
            addCriterion("VERIFICAT <", value, "verificat");
            return (Criteria) this;
        }

        public Criteria andVerificatLessThanOrEqualTo(String value) {
            addCriterion("VERIFICAT <=", value, "verificat");
            return (Criteria) this;
        }

        public Criteria andVerificatLike(String value) {
            addCriterion("VERIFICAT like", value, "verificat");
            return (Criteria) this;
        }

        public Criteria andVerificatNotLike(String value) {
            addCriterion("VERIFICAT not like", value, "verificat");
            return (Criteria) this;
        }

        public Criteria andVerificatIn(List<String> values) {
            addCriterion("VERIFICAT in", values, "verificat");
            return (Criteria) this;
        }

        public Criteria andVerificatNotIn(List<String> values) {
            addCriterion("VERIFICAT not in", values, "verificat");
            return (Criteria) this;
        }

        public Criteria andVerificatBetween(String value1, String value2) {
            addCriterion("VERIFICAT between", value1, value2, "verificat");
            return (Criteria) this;
        }

        public Criteria andVerificatNotBetween(String value1, String value2) {
            addCriterion("VERIFICAT not between", value1, value2, "verificat");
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

        public Criteria andIsCarryIsNull() {
            addCriterion("IS_CARRY is null");
            return (Criteria) this;
        }

        public Criteria andIsCarryIsNotNull() {
            addCriterion("IS_CARRY is not null");
            return (Criteria) this;
        }

        public Criteria andIsCarryEqualTo(Short value) {
            addCriterion("IS_CARRY =", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryNotEqualTo(Short value) {
            addCriterion("IS_CARRY <>", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryGreaterThan(Short value) {
            addCriterion("IS_CARRY >", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryGreaterThanOrEqualTo(Short value) {
            addCriterion("IS_CARRY >=", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryLessThan(Short value) {
            addCriterion("IS_CARRY <", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryLessThanOrEqualTo(Short value) {
            addCriterion("IS_CARRY <=", value, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryIn(List<Short> values) {
            addCriterion("IS_CARRY in", values, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryNotIn(List<Short> values) {
            addCriterion("IS_CARRY not in", values, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryBetween(Short value1, Short value2) {
            addCriterion("IS_CARRY between", value1, value2, "isCarry");
            return (Criteria) this;
        }

        public Criteria andIsCarryNotBetween(Short value1, Short value2) {
            addCriterion("IS_CARRY not between", value1, value2, "isCarry");
            return (Criteria) this;
        }

        public Criteria andCarryIdIsNull() {
            addCriterion("CARRY_ID is null");
            return (Criteria) this;
        }

        public Criteria andCarryIdIsNotNull() {
            addCriterion("CARRY_ID is not null");
            return (Criteria) this;
        }

        public Criteria andCarryIdEqualTo(BigDecimal value) {
            addCriterion("CARRY_ID =", value, "carryId");
            return (Criteria) this;
        }

        public Criteria andCarryIdNotEqualTo(BigDecimal value) {
            addCriterion("CARRY_ID <>", value, "carryId");
            return (Criteria) this;
        }

        public Criteria andCarryIdGreaterThan(BigDecimal value) {
            addCriterion("CARRY_ID >", value, "carryId");
            return (Criteria) this;
        }

        public Criteria andCarryIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("CARRY_ID >=", value, "carryId");
            return (Criteria) this;
        }

        public Criteria andCarryIdLessThan(BigDecimal value) {
            addCriterion("CARRY_ID <", value, "carryId");
            return (Criteria) this;
        }

        public Criteria andCarryIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("CARRY_ID <=", value, "carryId");
            return (Criteria) this;
        }

        public Criteria andCarryIdIn(List<BigDecimal> values) {
            addCriterion("CARRY_ID in", values, "carryId");
            return (Criteria) this;
        }

        public Criteria andCarryIdNotIn(List<BigDecimal> values) {
            addCriterion("CARRY_ID not in", values, "carryId");
            return (Criteria) this;
        }

        public Criteria andCarryIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("CARRY_ID between", value1, value2, "carryId");
            return (Criteria) this;
        }

        public Criteria andCarryIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("CARRY_ID not between", value1, value2, "carryId");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoIsNull() {
            addCriterion("INVOICE_NO is null");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoIsNotNull() {
            addCriterion("INVOICE_NO is not null");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoEqualTo(String value) {
            addCriterion("INVOICE_NO =", value, "invoiceNo");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoNotEqualTo(String value) {
            addCriterion("INVOICE_NO <>", value, "invoiceNo");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoGreaterThan(String value) {
            addCriterion("INVOICE_NO >", value, "invoiceNo");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoGreaterThanOrEqualTo(String value) {
            addCriterion("INVOICE_NO >=", value, "invoiceNo");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoLessThan(String value) {
            addCriterion("INVOICE_NO <", value, "invoiceNo");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoLessThanOrEqualTo(String value) {
            addCriterion("INVOICE_NO <=", value, "invoiceNo");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoLike(String value) {
            addCriterion("INVOICE_NO like", value, "invoiceNo");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoNotLike(String value) {
            addCriterion("INVOICE_NO not like", value, "invoiceNo");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoIn(List<String> values) {
            addCriterion("INVOICE_NO in", values, "invoiceNo");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoNotIn(List<String> values) {
            addCriterion("INVOICE_NO not in", values, "invoiceNo");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoBetween(String value1, String value2) {
            addCriterion("INVOICE_NO between", value1, value2, "invoiceNo");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoNotBetween(String value1, String value2) {
            addCriterion("INVOICE_NO not between", value1, value2, "invoiceNo");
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

        public Criteria andMonthAccountIdIsNull() {
            addCriterion("MONTH_ACCOUNT_ID is null");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdIsNotNull() {
            addCriterion("MONTH_ACCOUNT_ID is not null");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdEqualTo(String value) {
            addCriterion("MONTH_ACCOUNT_ID =", value, "monthAccountId");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdNotEqualTo(String value) {
            addCriterion("MONTH_ACCOUNT_ID <>", value, "monthAccountId");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdGreaterThan(String value) {
            addCriterion("MONTH_ACCOUNT_ID >", value, "monthAccountId");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdGreaterThanOrEqualTo(String value) {
            addCriterion("MONTH_ACCOUNT_ID >=", value, "monthAccountId");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdLessThan(String value) {
            addCriterion("MONTH_ACCOUNT_ID <", value, "monthAccountId");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdLessThanOrEqualTo(String value) {
            addCriterion("MONTH_ACCOUNT_ID <=", value, "monthAccountId");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdLike(String value) {
            addCriterion("MONTH_ACCOUNT_ID like", value, "monthAccountId");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdNotLike(String value) {
            addCriterion("MONTH_ACCOUNT_ID not like", value, "monthAccountId");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdIn(List<String> values) {
            addCriterion("MONTH_ACCOUNT_ID in", values, "monthAccountId");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdNotIn(List<String> values) {
            addCriterion("MONTH_ACCOUNT_ID not in", values, "monthAccountId");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdBetween(String value1, String value2) {
            addCriterion("MONTH_ACCOUNT_ID between", value1, value2, "monthAccountId");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdNotBetween(String value1, String value2) {
            addCriterion("MONTH_ACCOUNT_ID not between", value1, value2, "monthAccountId");
            return (Criteria) this;
        }

        public Criteria andVehicleIdIsNull() {
            addCriterion("VEHICLE_ID is null");
            return (Criteria) this;
        }

        public Criteria andVehicleIdIsNotNull() {
            addCriterion("VEHICLE_ID is not null");
            return (Criteria) this;
        }

        public Criteria andVehicleIdEqualTo(BigDecimal value) {
            addCriterion("VEHICLE_ID =", value, "vehicleId");
            return (Criteria) this;
        }

        public Criteria andVehicleIdNotEqualTo(BigDecimal value) {
            addCriterion("VEHICLE_ID <>", value, "vehicleId");
            return (Criteria) this;
        }

        public Criteria andVehicleIdGreaterThan(BigDecimal value) {
            addCriterion("VEHICLE_ID >", value, "vehicleId");
            return (Criteria) this;
        }

        public Criteria andVehicleIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("VEHICLE_ID >=", value, "vehicleId");
            return (Criteria) this;
        }

        public Criteria andVehicleIdLessThan(BigDecimal value) {
            addCriterion("VEHICLE_ID <", value, "vehicleId");
            return (Criteria) this;
        }

        public Criteria andVehicleIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("VEHICLE_ID <=", value, "vehicleId");
            return (Criteria) this;
        }

        public Criteria andVehicleIdIn(List<BigDecimal> values) {
            addCriterion("VEHICLE_ID in", values, "vehicleId");
            return (Criteria) this;
        }

        public Criteria andVehicleIdNotIn(List<BigDecimal> values) {
            addCriterion("VEHICLE_ID not in", values, "vehicleId");
            return (Criteria) this;
        }

        public Criteria andVehicleIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("VEHICLE_ID between", value1, value2, "vehicleId");
            return (Criteria) this;
        }

        public Criteria andVehicleIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("VEHICLE_ID not between", value1, value2, "vehicleId");
            return (Criteria) this;
        }

        public Criteria andIsFormalIsNull() {
            addCriterion("IS_FORMAL is null");
            return (Criteria) this;
        }

        public Criteria andIsFormalIsNotNull() {
            addCriterion("IS_FORMAL is not null");
            return (Criteria) this;
        }

        public Criteria andIsFormalEqualTo(Short value) {
            addCriterion("IS_FORMAL =", value, "isFormal");
            return (Criteria) this;
        }

        public Criteria andIsFormalNotEqualTo(Short value) {
            addCriterion("IS_FORMAL <>", value, "isFormal");
            return (Criteria) this;
        }

        public Criteria andIsFormalGreaterThan(Short value) {
            addCriterion("IS_FORMAL >", value, "isFormal");
            return (Criteria) this;
        }

        public Criteria andIsFormalGreaterThanOrEqualTo(Short value) {
            addCriterion("IS_FORMAL >=", value, "isFormal");
            return (Criteria) this;
        }

        public Criteria andIsFormalLessThan(Short value) {
            addCriterion("IS_FORMAL <", value, "isFormal");
            return (Criteria) this;
        }

        public Criteria andIsFormalLessThanOrEqualTo(Short value) {
            addCriterion("IS_FORMAL <=", value, "isFormal");
            return (Criteria) this;
        }

        public Criteria andIsFormalIn(List<Short> values) {
            addCriterion("IS_FORMAL in", values, "isFormal");
            return (Criteria) this;
        }

        public Criteria andIsFormalNotIn(List<Short> values) {
            addCriterion("IS_FORMAL not in", values, "isFormal");
            return (Criteria) this;
        }

        public Criteria andIsFormalBetween(Short value1, Short value2) {
            addCriterion("IS_FORMAL between", value1, value2, "isFormal");
            return (Criteria) this;
        }

        public Criteria andIsFormalNotBetween(Short value1, Short value2) {
            addCriterion("IS_FORMAL not between", value1, value2, "isFormal");
            return (Criteria) this;
        }

        public Criteria andFormalIdIsNull() {
            addCriterion("FORMAL_ID is null");
            return (Criteria) this;
        }

        public Criteria andFormalIdIsNotNull() {
            addCriterion("FORMAL_ID is not null");
            return (Criteria) this;
        }

        public Criteria andFormalIdEqualTo(BigDecimal value) {
            addCriterion("FORMAL_ID =", value, "formalId");
            return (Criteria) this;
        }

        public Criteria andFormalIdNotEqualTo(BigDecimal value) {
            addCriterion("FORMAL_ID <>", value, "formalId");
            return (Criteria) this;
        }

        public Criteria andFormalIdGreaterThan(BigDecimal value) {
            addCriterion("FORMAL_ID >", value, "formalId");
            return (Criteria) this;
        }

        public Criteria andFormalIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("FORMAL_ID >=", value, "formalId");
            return (Criteria) this;
        }

        public Criteria andFormalIdLessThan(BigDecimal value) {
            addCriterion("FORMAL_ID <", value, "formalId");
            return (Criteria) this;
        }

        public Criteria andFormalIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("FORMAL_ID <=", value, "formalId");
            return (Criteria) this;
        }

        public Criteria andFormalIdIn(List<BigDecimal> values) {
            addCriterion("FORMAL_ID in", values, "formalId");
            return (Criteria) this;
        }

        public Criteria andFormalIdNotIn(List<BigDecimal> values) {
            addCriterion("FORMAL_ID not in", values, "formalId");
            return (Criteria) this;
        }

        public Criteria andFormalIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("FORMAL_ID between", value1, value2, "formalId");
            return (Criteria) this;
        }

        public Criteria andFormalIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("FORMAL_ID not between", value1, value2, "formalId");
            return (Criteria) this;
        }

        public Criteria andCaculateCostIdIsNull() {
            addCriterion("CACULATE_COST_ID is null");
            return (Criteria) this;
        }

        public Criteria andCaculateCostIdIsNotNull() {
            addCriterion("CACULATE_COST_ID is not null");
            return (Criteria) this;
        }

        public Criteria andCaculateCostIdEqualTo(BigDecimal value) {
            addCriterion("CACULATE_COST_ID =", value, "caculateCostId");
            return (Criteria) this;
        }

        public Criteria andCaculateCostIdNotEqualTo(BigDecimal value) {
            addCriterion("CACULATE_COST_ID <>", value, "caculateCostId");
            return (Criteria) this;
        }

        public Criteria andCaculateCostIdGreaterThan(BigDecimal value) {
            addCriterion("CACULATE_COST_ID >", value, "caculateCostId");
            return (Criteria) this;
        }

        public Criteria andCaculateCostIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("CACULATE_COST_ID >=", value, "caculateCostId");
            return (Criteria) this;
        }

        public Criteria andCaculateCostIdLessThan(BigDecimal value) {
            addCriterion("CACULATE_COST_ID <", value, "caculateCostId");
            return (Criteria) this;
        }

        public Criteria andCaculateCostIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("CACULATE_COST_ID <=", value, "caculateCostId");
            return (Criteria) this;
        }

        public Criteria andCaculateCostIdIn(List<BigDecimal> values) {
            addCriterion("CACULATE_COST_ID in", values, "caculateCostId");
            return (Criteria) this;
        }

        public Criteria andCaculateCostIdNotIn(List<BigDecimal> values) {
            addCriterion("CACULATE_COST_ID not in", values, "caculateCostId");
            return (Criteria) this;
        }

        public Criteria andCaculateCostIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("CACULATE_COST_ID between", value1, value2, "caculateCostId");
            return (Criteria) this;
        }

        public Criteria andCaculateCostIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("CACULATE_COST_ID not between", value1, value2, "caculateCostId");
            return (Criteria) this;
        }

        public Criteria andFeeRateIsNull() {
            addCriterion("FEE_RATE is null");
            return (Criteria) this;
        }

        public Criteria andFeeRateIsNotNull() {
            addCriterion("FEE_RATE is not null");
            return (Criteria) this;
        }

        public Criteria andFeeRateEqualTo(String value) {
            addCriterion("FEE_RATE =", value, "feeRate");
            return (Criteria) this;
        }

        public Criteria andFeeRateNotEqualTo(String value) {
            addCriterion("FEE_RATE <>", value, "feeRate");
            return (Criteria) this;
        }

        public Criteria andFeeRateGreaterThan(String value) {
            addCriterion("FEE_RATE >", value, "feeRate");
            return (Criteria) this;
        }

        public Criteria andFeeRateGreaterThanOrEqualTo(String value) {
            addCriterion("FEE_RATE >=", value, "feeRate");
            return (Criteria) this;
        }

        public Criteria andFeeRateLessThan(String value) {
            addCriterion("FEE_RATE <", value, "feeRate");
            return (Criteria) this;
        }

        public Criteria andFeeRateLessThanOrEqualTo(String value) {
            addCriterion("FEE_RATE <=", value, "feeRate");
            return (Criteria) this;
        }

        public Criteria andFeeRateLike(String value) {
            addCriterion("FEE_RATE like", value, "feeRate");
            return (Criteria) this;
        }

        public Criteria andFeeRateNotLike(String value) {
            addCriterion("FEE_RATE not like", value, "feeRate");
            return (Criteria) this;
        }

        public Criteria andFeeRateIn(List<String> values) {
            addCriterion("FEE_RATE in", values, "feeRate");
            return (Criteria) this;
        }

        public Criteria andFeeRateNotIn(List<String> values) {
            addCriterion("FEE_RATE not in", values, "feeRate");
            return (Criteria) this;
        }

        public Criteria andFeeRateBetween(String value1, String value2) {
            addCriterion("FEE_RATE between", value1, value2, "feeRate");
            return (Criteria) this;
        }

        public Criteria andFeeRateNotBetween(String value1, String value2) {
            addCriterion("FEE_RATE not between", value1, value2, "feeRate");
            return (Criteria) this;
        }

        public Criteria andFleetNameLikeInsensitive(String value) {
            addCriterion("upper(FLEET_NAME) like", value.toUpperCase(), "fleetName");
            return (Criteria) this;
        }

        public Criteria andChargeNameLikeInsensitive(String value) {
            addCriterion("upper(CHARGE_NAME) like", value.toUpperCase(), "chargeName");
            return (Criteria) this;
        }

        public Criteria andInExpLikeInsensitive(String value) {
            addCriterion("upper(IN_EXP) like", value.toUpperCase(), "inExp");
            return (Criteria) this;
        }

        public Criteria andCostNameLikeInsensitive(String value) {
            addCriterion("upper(COST_NAME) like", value.toUpperCase(), "costName");
            return (Criteria) this;
        }

        public Criteria andCostMoneyLikeInsensitive(String value) {
            addCriterion("upper(COST_MONEY) like", value.toUpperCase(), "costMoney");
            return (Criteria) this;
        }

        public Criteria andRemarkLikeInsensitive(String value) {
            addCriterion("upper(REMARK) like", value.toUpperCase(), "remark");
            return (Criteria) this;
        }

        public Criteria andCheckFlagLikeInsensitive(String value) {
            addCriterion("upper(CHECK_FLAG) like", value.toUpperCase(), "checkFlag");
            return (Criteria) this;
        }

        public Criteria andVerificatLikeInsensitive(String value) {
            addCriterion("upper(VERIFICAT) like", value.toUpperCase(), "verificat");
            return (Criteria) this;
        }

        public Criteria andInvoiceNoLikeInsensitive(String value) {
            addCriterion("upper(INVOICE_NO) like", value.toUpperCase(), "invoiceNo");
            return (Criteria) this;
        }

        public Criteria andCarryTypeLikeInsensitive(String value) {
            addCriterion("upper(CARRY_TYPE) like", value.toUpperCase(), "carryType");
            return (Criteria) this;
        }

        public Criteria andBusinessTypeLikeInsensitive(String value) {
            addCriterion("upper(BUSINESS_TYPE) like", value.toUpperCase(), "businessType");
            return (Criteria) this;
        }

        public Criteria andMonthAccountIdLikeInsensitive(String value) {
            addCriterion("upper(MONTH_ACCOUNT_ID) like", value.toUpperCase(), "monthAccountId");
            return (Criteria) this;
        }

        public Criteria andFeeRateLikeInsensitive(String value) {
            addCriterion("upper(FEE_RATE) like", value.toUpperCase(), "feeRate");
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