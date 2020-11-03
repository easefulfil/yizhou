package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.util.ArrayList;
import java.util.List;

public class SmsReceiveExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public SmsReceiveExample() {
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

        public Criteria andIdEqualTo(Integer value) {
            addCriterion("ID =", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotEqualTo(Integer value) {
            addCriterion("ID <>", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThan(Integer value) {
            addCriterion("ID >", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("ID >=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThan(Integer value) {
            addCriterion("ID <", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThanOrEqualTo(Integer value) {
            addCriterion("ID <=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdIn(List<Integer> values) {
            addCriterion("ID in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotIn(List<Integer> values) {
            addCriterion("ID not in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdBetween(Integer value1, Integer value2) {
            addCriterion("ID between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotBetween(Integer value1, Integer value2) {
            addCriterion("ID not between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andEventNameIsNull() {
            addCriterion("EVENT_NAME is null");
            return (Criteria) this;
        }

        public Criteria andEventNameIsNotNull() {
            addCriterion("EVENT_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andEventNameEqualTo(String value) {
            addCriterion("EVENT_NAME =", value, "eventName");
            return (Criteria) this;
        }

        public Criteria andEventNameNotEqualTo(String value) {
            addCriterion("EVENT_NAME <>", value, "eventName");
            return (Criteria) this;
        }

        public Criteria andEventNameGreaterThan(String value) {
            addCriterion("EVENT_NAME >", value, "eventName");
            return (Criteria) this;
        }

        public Criteria andEventNameGreaterThanOrEqualTo(String value) {
            addCriterion("EVENT_NAME >=", value, "eventName");
            return (Criteria) this;
        }

        public Criteria andEventNameLessThan(String value) {
            addCriterion("EVENT_NAME <", value, "eventName");
            return (Criteria) this;
        }

        public Criteria andEventNameLessThanOrEqualTo(String value) {
            addCriterion("EVENT_NAME <=", value, "eventName");
            return (Criteria) this;
        }

        public Criteria andEventNameLike(String value) {
            addCriterion("EVENT_NAME like", value, "eventName");
            return (Criteria) this;
        }

        public Criteria andEventNameNotLike(String value) {
            addCriterion("EVENT_NAME not like", value, "eventName");
            return (Criteria) this;
        }

        public Criteria andEventNameIn(List<String> values) {
            addCriterion("EVENT_NAME in", values, "eventName");
            return (Criteria) this;
        }

        public Criteria andEventNameNotIn(List<String> values) {
            addCriterion("EVENT_NAME not in", values, "eventName");
            return (Criteria) this;
        }

        public Criteria andEventNameBetween(String value1, String value2) {
            addCriterion("EVENT_NAME between", value1, value2, "eventName");
            return (Criteria) this;
        }

        public Criteria andEventNameNotBetween(String value1, String value2) {
            addCriterion("EVENT_NAME not between", value1, value2, "eventName");
            return (Criteria) this;
        }

        public Criteria andReceiveDayIsNull() {
            addCriterion("RECEIVE_DAY is null");
            return (Criteria) this;
        }

        public Criteria andReceiveDayIsNotNull() {
            addCriterion("RECEIVE_DAY is not null");
            return (Criteria) this;
        }

        public Criteria andReceiveDayEqualTo(String value) {
            addCriterion("RECEIVE_DAY =", value, "receiveDay");
            return (Criteria) this;
        }

        public Criteria andReceiveDayNotEqualTo(String value) {
            addCriterion("RECEIVE_DAY <>", value, "receiveDay");
            return (Criteria) this;
        }

        public Criteria andReceiveDayGreaterThan(String value) {
            addCriterion("RECEIVE_DAY >", value, "receiveDay");
            return (Criteria) this;
        }

        public Criteria andReceiveDayGreaterThanOrEqualTo(String value) {
            addCriterion("RECEIVE_DAY >=", value, "receiveDay");
            return (Criteria) this;
        }

        public Criteria andReceiveDayLessThan(String value) {
            addCriterion("RECEIVE_DAY <", value, "receiveDay");
            return (Criteria) this;
        }

        public Criteria andReceiveDayLessThanOrEqualTo(String value) {
            addCriterion("RECEIVE_DAY <=", value, "receiveDay");
            return (Criteria) this;
        }

        public Criteria andReceiveDayLike(String value) {
            addCriterion("RECEIVE_DAY like", value, "receiveDay");
            return (Criteria) this;
        }

        public Criteria andReceiveDayNotLike(String value) {
            addCriterion("RECEIVE_DAY not like", value, "receiveDay");
            return (Criteria) this;
        }

        public Criteria andReceiveDayIn(List<String> values) {
            addCriterion("RECEIVE_DAY in", values, "receiveDay");
            return (Criteria) this;
        }

        public Criteria andReceiveDayNotIn(List<String> values) {
            addCriterion("RECEIVE_DAY not in", values, "receiveDay");
            return (Criteria) this;
        }

        public Criteria andReceiveDayBetween(String value1, String value2) {
            addCriterion("RECEIVE_DAY between", value1, value2, "receiveDay");
            return (Criteria) this;
        }

        public Criteria andReceiveDayNotBetween(String value1, String value2) {
            addCriterion("RECEIVE_DAY not between", value1, value2, "receiveDay");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeIsNull() {
            addCriterion("RECEIVE_TIME is null");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeIsNotNull() {
            addCriterion("RECEIVE_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeEqualTo(String value) {
            addCriterion("RECEIVE_TIME =", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeNotEqualTo(String value) {
            addCriterion("RECEIVE_TIME <>", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeGreaterThan(String value) {
            addCriterion("RECEIVE_TIME >", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeGreaterThanOrEqualTo(String value) {
            addCriterion("RECEIVE_TIME >=", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeLessThan(String value) {
            addCriterion("RECEIVE_TIME <", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeLessThanOrEqualTo(String value) {
            addCriterion("RECEIVE_TIME <=", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeLike(String value) {
            addCriterion("RECEIVE_TIME like", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeNotLike(String value) {
            addCriterion("RECEIVE_TIME not like", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeIn(List<String> values) {
            addCriterion("RECEIVE_TIME in", values, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeNotIn(List<String> values) {
            addCriterion("RECEIVE_TIME not in", values, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeBetween(String value1, String value2) {
            addCriterion("RECEIVE_TIME between", value1, value2, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeNotBetween(String value1, String value2) {
            addCriterion("RECEIVE_TIME not between", value1, value2, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andIncomingNumIsNull() {
            addCriterion("INCOMING_NUM is null");
            return (Criteria) this;
        }

        public Criteria andIncomingNumIsNotNull() {
            addCriterion("INCOMING_NUM is not null");
            return (Criteria) this;
        }

        public Criteria andIncomingNumEqualTo(String value) {
            addCriterion("INCOMING_NUM =", value, "incomingNum");
            return (Criteria) this;
        }

        public Criteria andIncomingNumNotEqualTo(String value) {
            addCriterion("INCOMING_NUM <>", value, "incomingNum");
            return (Criteria) this;
        }

        public Criteria andIncomingNumGreaterThan(String value) {
            addCriterion("INCOMING_NUM >", value, "incomingNum");
            return (Criteria) this;
        }

        public Criteria andIncomingNumGreaterThanOrEqualTo(String value) {
            addCriterion("INCOMING_NUM >=", value, "incomingNum");
            return (Criteria) this;
        }

        public Criteria andIncomingNumLessThan(String value) {
            addCriterion("INCOMING_NUM <", value, "incomingNum");
            return (Criteria) this;
        }

        public Criteria andIncomingNumLessThanOrEqualTo(String value) {
            addCriterion("INCOMING_NUM <=", value, "incomingNum");
            return (Criteria) this;
        }

        public Criteria andIncomingNumLike(String value) {
            addCriterion("INCOMING_NUM like", value, "incomingNum");
            return (Criteria) this;
        }

        public Criteria andIncomingNumNotLike(String value) {
            addCriterion("INCOMING_NUM not like", value, "incomingNum");
            return (Criteria) this;
        }

        public Criteria andIncomingNumIn(List<String> values) {
            addCriterion("INCOMING_NUM in", values, "incomingNum");
            return (Criteria) this;
        }

        public Criteria andIncomingNumNotIn(List<String> values) {
            addCriterion("INCOMING_NUM not in", values, "incomingNum");
            return (Criteria) this;
        }

        public Criteria andIncomingNumBetween(String value1, String value2) {
            addCriterion("INCOMING_NUM between", value1, value2, "incomingNum");
            return (Criteria) this;
        }

        public Criteria andIncomingNumNotBetween(String value1, String value2) {
            addCriterion("INCOMING_NUM not between", value1, value2, "incomingNum");
            return (Criteria) this;
        }

        public Criteria andReceiveContentIsNull() {
            addCriterion("RECEIVE_CONTENT is null");
            return (Criteria) this;
        }

        public Criteria andReceiveContentIsNotNull() {
            addCriterion("RECEIVE_CONTENT is not null");
            return (Criteria) this;
        }

        public Criteria andReceiveContentEqualTo(String value) {
            addCriterion("RECEIVE_CONTENT =", value, "receiveContent");
            return (Criteria) this;
        }

        public Criteria andReceiveContentNotEqualTo(String value) {
            addCriterion("RECEIVE_CONTENT <>", value, "receiveContent");
            return (Criteria) this;
        }

        public Criteria andReceiveContentGreaterThan(String value) {
            addCriterion("RECEIVE_CONTENT >", value, "receiveContent");
            return (Criteria) this;
        }

        public Criteria andReceiveContentGreaterThanOrEqualTo(String value) {
            addCriterion("RECEIVE_CONTENT >=", value, "receiveContent");
            return (Criteria) this;
        }

        public Criteria andReceiveContentLessThan(String value) {
            addCriterion("RECEIVE_CONTENT <", value, "receiveContent");
            return (Criteria) this;
        }

        public Criteria andReceiveContentLessThanOrEqualTo(String value) {
            addCriterion("RECEIVE_CONTENT <=", value, "receiveContent");
            return (Criteria) this;
        }

        public Criteria andReceiveContentLike(String value) {
            addCriterion("RECEIVE_CONTENT like", value, "receiveContent");
            return (Criteria) this;
        }

        public Criteria andReceiveContentNotLike(String value) {
            addCriterion("RECEIVE_CONTENT not like", value, "receiveContent");
            return (Criteria) this;
        }

        public Criteria andReceiveContentIn(List<String> values) {
            addCriterion("RECEIVE_CONTENT in", values, "receiveContent");
            return (Criteria) this;
        }

        public Criteria andReceiveContentNotIn(List<String> values) {
            addCriterion("RECEIVE_CONTENT not in", values, "receiveContent");
            return (Criteria) this;
        }

        public Criteria andReceiveContentBetween(String value1, String value2) {
            addCriterion("RECEIVE_CONTENT between", value1, value2, "receiveContent");
            return (Criteria) this;
        }

        public Criteria andReceiveContentNotBetween(String value1, String value2) {
            addCriterion("RECEIVE_CONTENT not between", value1, value2, "receiveContent");
            return (Criteria) this;
        }

        public Criteria andCheckStatusIsNull() {
            addCriterion("CHECK_STATUS is null");
            return (Criteria) this;
        }

        public Criteria andCheckStatusIsNotNull() {
            addCriterion("CHECK_STATUS is not null");
            return (Criteria) this;
        }

        public Criteria andCheckStatusEqualTo(Short value) {
            addCriterion("CHECK_STATUS =", value, "checkStatus");
            return (Criteria) this;
        }

        public Criteria andCheckStatusNotEqualTo(Short value) {
            addCriterion("CHECK_STATUS <>", value, "checkStatus");
            return (Criteria) this;
        }

        public Criteria andCheckStatusGreaterThan(Short value) {
            addCriterion("CHECK_STATUS >", value, "checkStatus");
            return (Criteria) this;
        }

        public Criteria andCheckStatusGreaterThanOrEqualTo(Short value) {
            addCriterion("CHECK_STATUS >=", value, "checkStatus");
            return (Criteria) this;
        }

        public Criteria andCheckStatusLessThan(Short value) {
            addCriterion("CHECK_STATUS <", value, "checkStatus");
            return (Criteria) this;
        }

        public Criteria andCheckStatusLessThanOrEqualTo(Short value) {
            addCriterion("CHECK_STATUS <=", value, "checkStatus");
            return (Criteria) this;
        }

        public Criteria andCheckStatusIn(List<Short> values) {
            addCriterion("CHECK_STATUS in", values, "checkStatus");
            return (Criteria) this;
        }

        public Criteria andCheckStatusNotIn(List<Short> values) {
            addCriterion("CHECK_STATUS not in", values, "checkStatus");
            return (Criteria) this;
        }

        public Criteria andCheckStatusBetween(Short value1, Short value2) {
            addCriterion("CHECK_STATUS between", value1, value2, "checkStatus");
            return (Criteria) this;
        }

        public Criteria andCheckStatusNotBetween(Short value1, Short value2) {
            addCriterion("CHECK_STATUS not between", value1, value2, "checkStatus");
            return (Criteria) this;
        }

        public Criteria andEventNameLikeInsensitive(String value) {
            addCriterion("upper(EVENT_NAME) like", value.toUpperCase(), "eventName");
            return (Criteria) this;
        }

        public Criteria andReceiveDayLikeInsensitive(String value) {
            addCriterion("upper(RECEIVE_DAY) like", value.toUpperCase(), "receiveDay");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeLikeInsensitive(String value) {
            addCriterion("upper(RECEIVE_TIME) like", value.toUpperCase(), "receiveTime");
            return (Criteria) this;
        }

        public Criteria andIncomingNumLikeInsensitive(String value) {
            addCriterion("upper(INCOMING_NUM) like", value.toUpperCase(), "incomingNum");
            return (Criteria) this;
        }

        public Criteria andReceiveContentLikeInsensitive(String value) {
            addCriterion("upper(RECEIVE_CONTENT) like", value.toUpperCase(), "receiveContent");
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