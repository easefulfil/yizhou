package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class DepartmentExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public DepartmentExample() {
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

        public Criteria andDptIdIsNull() {
            addCriterion("DPT_ID is null");
            return (Criteria) this;
        }

        public Criteria andDptIdIsNotNull() {
            addCriterion("DPT_ID is not null");
            return (Criteria) this;
        }

        public Criteria andDptIdEqualTo(Long value) {
            addCriterion("DPT_ID =", value, "dptId");
            return (Criteria) this;
        }

        public Criteria andDptIdNotEqualTo(Long value) {
            addCriterion("DPT_ID <>", value, "dptId");
            return (Criteria) this;
        }

        public Criteria andDptIdGreaterThan(Long value) {
            addCriterion("DPT_ID >", value, "dptId");
            return (Criteria) this;
        }

        public Criteria andDptIdGreaterThanOrEqualTo(Long value) {
            addCriterion("DPT_ID >=", value, "dptId");
            return (Criteria) this;
        }

        public Criteria andDptIdLessThan(Long value) {
            addCriterion("DPT_ID <", value, "dptId");
            return (Criteria) this;
        }

        public Criteria andDptIdLessThanOrEqualTo(Long value) {
            addCriterion("DPT_ID <=", value, "dptId");
            return (Criteria) this;
        }

        public Criteria andDptIdIn(List<Long> values) {
            addCriterion("DPT_ID in", values, "dptId");
            return (Criteria) this;
        }

        public Criteria andDptIdNotIn(List<Long> values) {
            addCriterion("DPT_ID not in", values, "dptId");
            return (Criteria) this;
        }

        public Criteria andDptIdBetween(Long value1, Long value2) {
            addCriterion("DPT_ID between", value1, value2, "dptId");
            return (Criteria) this;
        }

        public Criteria andDptIdNotBetween(Long value1, Long value2) {
            addCriterion("DPT_ID not between", value1, value2, "dptId");
            return (Criteria) this;
        }

        public Criteria andDptCodeIsNull() {
            addCriterion("DPT_CODE is null");
            return (Criteria) this;
        }

        public Criteria andDptCodeIsNotNull() {
            addCriterion("DPT_CODE is not null");
            return (Criteria) this;
        }

        public Criteria andDptCodeEqualTo(String value) {
            addCriterion("DPT_CODE =", value, "dptCode");
            return (Criteria) this;
        }

        public Criteria andDptCodeNotEqualTo(String value) {
            addCriterion("DPT_CODE <>", value, "dptCode");
            return (Criteria) this;
        }

        public Criteria andDptCodeGreaterThan(String value) {
            addCriterion("DPT_CODE >", value, "dptCode");
            return (Criteria) this;
        }

        public Criteria andDptCodeGreaterThanOrEqualTo(String value) {
            addCriterion("DPT_CODE >=", value, "dptCode");
            return (Criteria) this;
        }

        public Criteria andDptCodeLessThan(String value) {
            addCriterion("DPT_CODE <", value, "dptCode");
            return (Criteria) this;
        }

        public Criteria andDptCodeLessThanOrEqualTo(String value) {
            addCriterion("DPT_CODE <=", value, "dptCode");
            return (Criteria) this;
        }

        public Criteria andDptCodeLike(String value) {
            addCriterion("DPT_CODE like", value, "dptCode");
            return (Criteria) this;
        }

        public Criteria andDptCodeNotLike(String value) {
            addCriterion("DPT_CODE not like", value, "dptCode");
            return (Criteria) this;
        }

        public Criteria andDptCodeIn(List<String> values) {
            addCriterion("DPT_CODE in", values, "dptCode");
            return (Criteria) this;
        }

        public Criteria andDptCodeNotIn(List<String> values) {
            addCriterion("DPT_CODE not in", values, "dptCode");
            return (Criteria) this;
        }

        public Criteria andDptCodeBetween(String value1, String value2) {
            addCriterion("DPT_CODE between", value1, value2, "dptCode");
            return (Criteria) this;
        }

        public Criteria andDptCodeNotBetween(String value1, String value2) {
            addCriterion("DPT_CODE not between", value1, value2, "dptCode");
            return (Criteria) this;
        }

        public Criteria andDptNameIsNull() {
            addCriterion("DPT_NAME is null");
            return (Criteria) this;
        }

        public Criteria andDptNameIsNotNull() {
            addCriterion("DPT_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andDptNameEqualTo(String value) {
            addCriterion("DPT_NAME =", value, "dptName");
            return (Criteria) this;
        }

        public Criteria andDptNameNotEqualTo(String value) {
            addCriterion("DPT_NAME <>", value, "dptName");
            return (Criteria) this;
        }

        public Criteria andDptNameGreaterThan(String value) {
            addCriterion("DPT_NAME >", value, "dptName");
            return (Criteria) this;
        }

        public Criteria andDptNameGreaterThanOrEqualTo(String value) {
            addCriterion("DPT_NAME >=", value, "dptName");
            return (Criteria) this;
        }

        public Criteria andDptNameLessThan(String value) {
            addCriterion("DPT_NAME <", value, "dptName");
            return (Criteria) this;
        }

        public Criteria andDptNameLessThanOrEqualTo(String value) {
            addCriterion("DPT_NAME <=", value, "dptName");
            return (Criteria) this;
        }

        public Criteria andDptNameLike(String value) {
            addCriterion("DPT_NAME like", value, "dptName");
            return (Criteria) this;
        }

        public Criteria andDptNameNotLike(String value) {
            addCriterion("DPT_NAME not like", value, "dptName");
            return (Criteria) this;
        }

        public Criteria andDptNameIn(List<String> values) {
            addCriterion("DPT_NAME in", values, "dptName");
            return (Criteria) this;
        }

        public Criteria andDptNameNotIn(List<String> values) {
            addCriterion("DPT_NAME not in", values, "dptName");
            return (Criteria) this;
        }

        public Criteria andDptNameBetween(String value1, String value2) {
            addCriterion("DPT_NAME between", value1, value2, "dptName");
            return (Criteria) this;
        }

        public Criteria andDptNameNotBetween(String value1, String value2) {
            addCriterion("DPT_NAME not between", value1, value2, "dptName");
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

        public Criteria andEditTimeIsNull() {
            addCriterion("EDIT_TIME is null");
            return (Criteria) this;
        }

        public Criteria andEditTimeIsNotNull() {
            addCriterion("EDIT_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andEditTimeEqualTo(Date value) {
            addCriterionForJDBCDate("EDIT_TIME =", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeNotEqualTo(Date value) {
            addCriterionForJDBCDate("EDIT_TIME <>", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeGreaterThan(Date value) {
            addCriterionForJDBCDate("EDIT_TIME >", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("EDIT_TIME >=", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeLessThan(Date value) {
            addCriterionForJDBCDate("EDIT_TIME <", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("EDIT_TIME <=", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeIn(List<Date> values) {
            addCriterionForJDBCDate("EDIT_TIME in", values, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeNotIn(List<Date> values) {
            addCriterionForJDBCDate("EDIT_TIME not in", values, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("EDIT_TIME between", value1, value2, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("EDIT_TIME not between", value1, value2, "editTime");
            return (Criteria) this;
        }

        public Criteria andDptFunctionIsNull() {
            addCriterion("DPT_FUNCTION is null");
            return (Criteria) this;
        }

        public Criteria andDptFunctionIsNotNull() {
            addCriterion("DPT_FUNCTION is not null");
            return (Criteria) this;
        }

        public Criteria andDptFunctionEqualTo(String value) {
            addCriterion("DPT_FUNCTION =", value, "dptFunction");
            return (Criteria) this;
        }

        public Criteria andDptFunctionNotEqualTo(String value) {
            addCriterion("DPT_FUNCTION <>", value, "dptFunction");
            return (Criteria) this;
        }

        public Criteria andDptFunctionGreaterThan(String value) {
            addCriterion("DPT_FUNCTION >", value, "dptFunction");
            return (Criteria) this;
        }

        public Criteria andDptFunctionGreaterThanOrEqualTo(String value) {
            addCriterion("DPT_FUNCTION >=", value, "dptFunction");
            return (Criteria) this;
        }

        public Criteria andDptFunctionLessThan(String value) {
            addCriterion("DPT_FUNCTION <", value, "dptFunction");
            return (Criteria) this;
        }

        public Criteria andDptFunctionLessThanOrEqualTo(String value) {
            addCriterion("DPT_FUNCTION <=", value, "dptFunction");
            return (Criteria) this;
        }

        public Criteria andDptFunctionLike(String value) {
            addCriterion("DPT_FUNCTION like", value, "dptFunction");
            return (Criteria) this;
        }

        public Criteria andDptFunctionNotLike(String value) {
            addCriterion("DPT_FUNCTION not like", value, "dptFunction");
            return (Criteria) this;
        }

        public Criteria andDptFunctionIn(List<String> values) {
            addCriterion("DPT_FUNCTION in", values, "dptFunction");
            return (Criteria) this;
        }

        public Criteria andDptFunctionNotIn(List<String> values) {
            addCriterion("DPT_FUNCTION not in", values, "dptFunction");
            return (Criteria) this;
        }

        public Criteria andDptFunctionBetween(String value1, String value2) {
            addCriterion("DPT_FUNCTION between", value1, value2, "dptFunction");
            return (Criteria) this;
        }

        public Criteria andDptFunctionNotBetween(String value1, String value2) {
            addCriterion("DPT_FUNCTION not between", value1, value2, "dptFunction");
            return (Criteria) this;
        }

        public Criteria andDptCodeLikeInsensitive(String value) {
            addCriterion("upper(DPT_CODE) like", value.toUpperCase(), "dptCode");
            return (Criteria) this;
        }

        public Criteria andDptNameLikeInsensitive(String value) {
            addCriterion("upper(DPT_NAME) like", value.toUpperCase(), "dptName");
            return (Criteria) this;
        }

        public Criteria andDptFunctionLikeInsensitive(String value) {
            addCriterion("upper(DPT_FUNCTION) like", value.toUpperCase(), "dptFunction");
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