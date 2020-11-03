package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.util.ArrayList;
import java.util.List;

public class LogsExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public LogsExample() {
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

        public Criteria andLogLevelIsNull() {
            addCriterion("LOG_LEVEL is null");
            return (Criteria) this;
        }

        public Criteria andLogLevelIsNotNull() {
            addCriterion("LOG_LEVEL is not null");
            return (Criteria) this;
        }

        public Criteria andLogLevelEqualTo(String value) {
            addCriterion("LOG_LEVEL =", value, "logLevel");
            return (Criteria) this;
        }

        public Criteria andLogLevelNotEqualTo(String value) {
            addCriterion("LOG_LEVEL <>", value, "logLevel");
            return (Criteria) this;
        }

        public Criteria andLogLevelGreaterThan(String value) {
            addCriterion("LOG_LEVEL >", value, "logLevel");
            return (Criteria) this;
        }

        public Criteria andLogLevelGreaterThanOrEqualTo(String value) {
            addCriterion("LOG_LEVEL >=", value, "logLevel");
            return (Criteria) this;
        }

        public Criteria andLogLevelLessThan(String value) {
            addCriterion("LOG_LEVEL <", value, "logLevel");
            return (Criteria) this;
        }

        public Criteria andLogLevelLessThanOrEqualTo(String value) {
            addCriterion("LOG_LEVEL <=", value, "logLevel");
            return (Criteria) this;
        }

        public Criteria andLogLevelLike(String value) {
            addCriterion("LOG_LEVEL like", value, "logLevel");
            return (Criteria) this;
        }

        public Criteria andLogLevelNotLike(String value) {
            addCriterion("LOG_LEVEL not like", value, "logLevel");
            return (Criteria) this;
        }

        public Criteria andLogLevelIn(List<String> values) {
            addCriterion("LOG_LEVEL in", values, "logLevel");
            return (Criteria) this;
        }

        public Criteria andLogLevelNotIn(List<String> values) {
            addCriterion("LOG_LEVEL not in", values, "logLevel");
            return (Criteria) this;
        }

        public Criteria andLogLevelBetween(String value1, String value2) {
            addCriterion("LOG_LEVEL between", value1, value2, "logLevel");
            return (Criteria) this;
        }

        public Criteria andLogLevelNotBetween(String value1, String value2) {
            addCriterion("LOG_LEVEL not between", value1, value2, "logLevel");
            return (Criteria) this;
        }

        public Criteria andLogTypeIsNull() {
            addCriterion("LOG_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andLogTypeIsNotNull() {
            addCriterion("LOG_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andLogTypeEqualTo(String value) {
            addCriterion("LOG_TYPE =", value, "logType");
            return (Criteria) this;
        }

        public Criteria andLogTypeNotEqualTo(String value) {
            addCriterion("LOG_TYPE <>", value, "logType");
            return (Criteria) this;
        }

        public Criteria andLogTypeGreaterThan(String value) {
            addCriterion("LOG_TYPE >", value, "logType");
            return (Criteria) this;
        }

        public Criteria andLogTypeGreaterThanOrEqualTo(String value) {
            addCriterion("LOG_TYPE >=", value, "logType");
            return (Criteria) this;
        }

        public Criteria andLogTypeLessThan(String value) {
            addCriterion("LOG_TYPE <", value, "logType");
            return (Criteria) this;
        }

        public Criteria andLogTypeLessThanOrEqualTo(String value) {
            addCriterion("LOG_TYPE <=", value, "logType");
            return (Criteria) this;
        }

        public Criteria andLogTypeLike(String value) {
            addCriterion("LOG_TYPE like", value, "logType");
            return (Criteria) this;
        }

        public Criteria andLogTypeNotLike(String value) {
            addCriterion("LOG_TYPE not like", value, "logType");
            return (Criteria) this;
        }

        public Criteria andLogTypeIn(List<String> values) {
            addCriterion("LOG_TYPE in", values, "logType");
            return (Criteria) this;
        }

        public Criteria andLogTypeNotIn(List<String> values) {
            addCriterion("LOG_TYPE not in", values, "logType");
            return (Criteria) this;
        }

        public Criteria andLogTypeBetween(String value1, String value2) {
            addCriterion("LOG_TYPE between", value1, value2, "logType");
            return (Criteria) this;
        }

        public Criteria andLogTypeNotBetween(String value1, String value2) {
            addCriterion("LOG_TYPE not between", value1, value2, "logType");
            return (Criteria) this;
        }

        public Criteria andEmpCnameIsNull() {
            addCriterion("EMP_CNAME is null");
            return (Criteria) this;
        }

        public Criteria andEmpCnameIsNotNull() {
            addCriterion("EMP_CNAME is not null");
            return (Criteria) this;
        }

        public Criteria andEmpCnameEqualTo(String value) {
            addCriterion("EMP_CNAME =", value, "empCname");
            return (Criteria) this;
        }

        public Criteria andEmpCnameNotEqualTo(String value) {
            addCriterion("EMP_CNAME <>", value, "empCname");
            return (Criteria) this;
        }

        public Criteria andEmpCnameGreaterThan(String value) {
            addCriterion("EMP_CNAME >", value, "empCname");
            return (Criteria) this;
        }

        public Criteria andEmpCnameGreaterThanOrEqualTo(String value) {
            addCriterion("EMP_CNAME >=", value, "empCname");
            return (Criteria) this;
        }

        public Criteria andEmpCnameLessThan(String value) {
            addCriterion("EMP_CNAME <", value, "empCname");
            return (Criteria) this;
        }

        public Criteria andEmpCnameLessThanOrEqualTo(String value) {
            addCriterion("EMP_CNAME <=", value, "empCname");
            return (Criteria) this;
        }

        public Criteria andEmpCnameLike(String value) {
            addCriterion("EMP_CNAME like", value, "empCname");
            return (Criteria) this;
        }

        public Criteria andEmpCnameNotLike(String value) {
            addCriterion("EMP_CNAME not like", value, "empCname");
            return (Criteria) this;
        }

        public Criteria andEmpCnameIn(List<String> values) {
            addCriterion("EMP_CNAME in", values, "empCname");
            return (Criteria) this;
        }

        public Criteria andEmpCnameNotIn(List<String> values) {
            addCriterion("EMP_CNAME not in", values, "empCname");
            return (Criteria) this;
        }

        public Criteria andEmpCnameBetween(String value1, String value2) {
            addCriterion("EMP_CNAME between", value1, value2, "empCname");
            return (Criteria) this;
        }

        public Criteria andEmpCnameNotBetween(String value1, String value2) {
            addCriterion("EMP_CNAME not between", value1, value2, "empCname");
            return (Criteria) this;
        }

        public Criteria andPcIpIsNull() {
            addCriterion("PC_IP is null");
            return (Criteria) this;
        }

        public Criteria andPcIpIsNotNull() {
            addCriterion("PC_IP is not null");
            return (Criteria) this;
        }

        public Criteria andPcIpEqualTo(String value) {
            addCriterion("PC_IP =", value, "pcIp");
            return (Criteria) this;
        }

        public Criteria andPcIpNotEqualTo(String value) {
            addCriterion("PC_IP <>", value, "pcIp");
            return (Criteria) this;
        }

        public Criteria andPcIpGreaterThan(String value) {
            addCriterion("PC_IP >", value, "pcIp");
            return (Criteria) this;
        }

        public Criteria andPcIpGreaterThanOrEqualTo(String value) {
            addCriterion("PC_IP >=", value, "pcIp");
            return (Criteria) this;
        }

        public Criteria andPcIpLessThan(String value) {
            addCriterion("PC_IP <", value, "pcIp");
            return (Criteria) this;
        }

        public Criteria andPcIpLessThanOrEqualTo(String value) {
            addCriterion("PC_IP <=", value, "pcIp");
            return (Criteria) this;
        }

        public Criteria andPcIpLike(String value) {
            addCriterion("PC_IP like", value, "pcIp");
            return (Criteria) this;
        }

        public Criteria andPcIpNotLike(String value) {
            addCriterion("PC_IP not like", value, "pcIp");
            return (Criteria) this;
        }

        public Criteria andPcIpIn(List<String> values) {
            addCriterion("PC_IP in", values, "pcIp");
            return (Criteria) this;
        }

        public Criteria andPcIpNotIn(List<String> values) {
            addCriterion("PC_IP not in", values, "pcIp");
            return (Criteria) this;
        }

        public Criteria andPcIpBetween(String value1, String value2) {
            addCriterion("PC_IP between", value1, value2, "pcIp");
            return (Criteria) this;
        }

        public Criteria andPcIpNotBetween(String value1, String value2) {
            addCriterion("PC_IP not between", value1, value2, "pcIp");
            return (Criteria) this;
        }

        public Criteria andLogTimeIsNull() {
            addCriterion("LOG_TIME is null");
            return (Criteria) this;
        }

        public Criteria andLogTimeIsNotNull() {
            addCriterion("LOG_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andLogTimeEqualTo(Object value) {
            addCriterion("LOG_TIME =", value, "logTime");
            return (Criteria) this;
        }

        public Criteria andLogTimeNotEqualTo(Object value) {
            addCriterion("LOG_TIME <>", value, "logTime");
            return (Criteria) this;
        }

        public Criteria andLogTimeGreaterThan(Object value) {
            addCriterion("LOG_TIME >", value, "logTime");
            return (Criteria) this;
        }

        public Criteria andLogTimeGreaterThanOrEqualTo(Object value) {
            addCriterion("LOG_TIME >=", value, "logTime");
            return (Criteria) this;
        }

        public Criteria andLogTimeLessThan(Object value) {
            addCriterion("LOG_TIME <", value, "logTime");
            return (Criteria) this;
        }

        public Criteria andLogTimeLessThanOrEqualTo(Object value) {
            addCriterion("LOG_TIME <=", value, "logTime");
            return (Criteria) this;
        }

        public Criteria andLogTimeIn(List<Object> values) {
            addCriterion("LOG_TIME in", values, "logTime");
            return (Criteria) this;
        }

        public Criteria andLogTimeNotIn(List<Object> values) {
            addCriterion("LOG_TIME not in", values, "logTime");
            return (Criteria) this;
        }

        public Criteria andLogTimeBetween(Object value1, Object value2) {
            addCriterion("LOG_TIME between", value1, value2, "logTime");
            return (Criteria) this;
        }

        public Criteria andLogTimeNotBetween(Object value1, Object value2) {
            addCriterion("LOG_TIME not between", value1, value2, "logTime");
            return (Criteria) this;
        }

        public Criteria andLogMsgIsNull() {
            addCriterion("LOG_MSG is null");
            return (Criteria) this;
        }

        public Criteria andLogMsgIsNotNull() {
            addCriterion("LOG_MSG is not null");
            return (Criteria) this;
        }

        public Criteria andLogMsgEqualTo(String value) {
            addCriterion("LOG_MSG =", value, "logMsg");
            return (Criteria) this;
        }

        public Criteria andLogMsgNotEqualTo(String value) {
            addCriterion("LOG_MSG <>", value, "logMsg");
            return (Criteria) this;
        }

        public Criteria andLogMsgGreaterThan(String value) {
            addCriterion("LOG_MSG >", value, "logMsg");
            return (Criteria) this;
        }

        public Criteria andLogMsgGreaterThanOrEqualTo(String value) {
            addCriterion("LOG_MSG >=", value, "logMsg");
            return (Criteria) this;
        }

        public Criteria andLogMsgLessThan(String value) {
            addCriterion("LOG_MSG <", value, "logMsg");
            return (Criteria) this;
        }

        public Criteria andLogMsgLessThanOrEqualTo(String value) {
            addCriterion("LOG_MSG <=", value, "logMsg");
            return (Criteria) this;
        }

        public Criteria andLogMsgLike(String value) {
            addCriterion("LOG_MSG like", value, "logMsg");
            return (Criteria) this;
        }

        public Criteria andLogMsgNotLike(String value) {
            addCriterion("LOG_MSG not like", value, "logMsg");
            return (Criteria) this;
        }

        public Criteria andLogMsgIn(List<String> values) {
            addCriterion("LOG_MSG in", values, "logMsg");
            return (Criteria) this;
        }

        public Criteria andLogMsgNotIn(List<String> values) {
            addCriterion("LOG_MSG not in", values, "logMsg");
            return (Criteria) this;
        }

        public Criteria andLogMsgBetween(String value1, String value2) {
            addCriterion("LOG_MSG between", value1, value2, "logMsg");
            return (Criteria) this;
        }

        public Criteria andLogMsgNotBetween(String value1, String value2) {
            addCriterion("LOG_MSG not between", value1, value2, "logMsg");
            return (Criteria) this;
        }

        public Criteria andLogLevelLikeInsensitive(String value) {
            addCriterion("upper(LOG_LEVEL) like", value.toUpperCase(), "logLevel");
            return (Criteria) this;
        }

        public Criteria andLogTypeLikeInsensitive(String value) {
            addCriterion("upper(LOG_TYPE) like", value.toUpperCase(), "logType");
            return (Criteria) this;
        }

        public Criteria andEmpCnameLikeInsensitive(String value) {
            addCriterion("upper(EMP_CNAME) like", value.toUpperCase(), "empCname");
            return (Criteria) this;
        }

        public Criteria andPcIpLikeInsensitive(String value) {
            addCriterion("upper(PC_IP) like", value.toUpperCase(), "pcIp");
            return (Criteria) this;
        }

        public Criteria andLogMsgLikeInsensitive(String value) {
            addCriterion("upper(LOG_MSG) like", value.toUpperCase(), "logMsg");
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