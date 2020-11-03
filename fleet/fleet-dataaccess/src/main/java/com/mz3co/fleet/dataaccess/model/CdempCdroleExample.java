package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class CdempCdroleExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public CdempCdroleExample() {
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

        public Criteria andCdroleIdIsNull() {
            addCriterion("CDROLE_ID is null");
            return (Criteria) this;
        }

        public Criteria andCdroleIdIsNotNull() {
            addCriterion("CDROLE_ID is not null");
            return (Criteria) this;
        }

        public Criteria andCdroleIdEqualTo(BigDecimal value) {
            addCriterion("CDROLE_ID =", value, "cdroleId");
            return (Criteria) this;
        }

        public Criteria andCdroleIdNotEqualTo(BigDecimal value) {
            addCriterion("CDROLE_ID <>", value, "cdroleId");
            return (Criteria) this;
        }

        public Criteria andCdroleIdGreaterThan(BigDecimal value) {
            addCriterion("CDROLE_ID >", value, "cdroleId");
            return (Criteria) this;
        }

        public Criteria andCdroleIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("CDROLE_ID >=", value, "cdroleId");
            return (Criteria) this;
        }

        public Criteria andCdroleIdLessThan(BigDecimal value) {
            addCriterion("CDROLE_ID <", value, "cdroleId");
            return (Criteria) this;
        }

        public Criteria andCdroleIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("CDROLE_ID <=", value, "cdroleId");
            return (Criteria) this;
        }

        public Criteria andCdroleIdIn(List<BigDecimal> values) {
            addCriterion("CDROLE_ID in", values, "cdroleId");
            return (Criteria) this;
        }

        public Criteria andCdroleIdNotIn(List<BigDecimal> values) {
            addCriterion("CDROLE_ID not in", values, "cdroleId");
            return (Criteria) this;
        }

        public Criteria andCdroleIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("CDROLE_ID between", value1, value2, "cdroleId");
            return (Criteria) this;
        }

        public Criteria andCdroleIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("CDROLE_ID not between", value1, value2, "cdroleId");
            return (Criteria) this;
        }

        public Criteria andCduserIdIsNull() {
            addCriterion("CDUSER_ID is null");
            return (Criteria) this;
        }

        public Criteria andCduserIdIsNotNull() {
            addCriterion("CDUSER_ID is not null");
            return (Criteria) this;
        }

        public Criteria andCduserIdEqualTo(Long value) {
            addCriterion("CDUSER_ID =", value, "cduserId");
            return (Criteria) this;
        }

        public Criteria andCduserIdNotEqualTo(Long value) {
            addCriterion("CDUSER_ID <>", value, "cduserId");
            return (Criteria) this;
        }

        public Criteria andCduserIdGreaterThan(Long value) {
            addCriterion("CDUSER_ID >", value, "cduserId");
            return (Criteria) this;
        }

        public Criteria andCduserIdGreaterThanOrEqualTo(Long value) {
            addCriterion("CDUSER_ID >=", value, "cduserId");
            return (Criteria) this;
        }

        public Criteria andCduserIdLessThan(Long value) {
            addCriterion("CDUSER_ID <", value, "cduserId");
            return (Criteria) this;
        }

        public Criteria andCduserIdLessThanOrEqualTo(Long value) {
            addCriterion("CDUSER_ID <=", value, "cduserId");
            return (Criteria) this;
        }

        public Criteria andCduserIdIn(List<Long> values) {
            addCriterion("CDUSER_ID in", values, "cduserId");
            return (Criteria) this;
        }

        public Criteria andCduserIdNotIn(List<Long> values) {
            addCriterion("CDUSER_ID not in", values, "cduserId");
            return (Criteria) this;
        }

        public Criteria andCduserIdBetween(Long value1, Long value2) {
            addCriterion("CDUSER_ID between", value1, value2, "cduserId");
            return (Criteria) this;
        }

        public Criteria andCduserIdNotBetween(Long value1, Long value2) {
            addCriterion("CDUSER_ID not between", value1, value2, "cduserId");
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