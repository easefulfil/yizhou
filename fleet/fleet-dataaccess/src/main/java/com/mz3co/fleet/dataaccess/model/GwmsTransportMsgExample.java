package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class GwmsTransportMsgExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public GwmsTransportMsgExample() {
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

        public Criteria andMsgIdIsNull() {
            addCriterion("MSG_ID is null");
            return (Criteria) this;
        }

        public Criteria andMsgIdIsNotNull() {
            addCriterion("MSG_ID is not null");
            return (Criteria) this;
        }

        public Criteria andMsgIdEqualTo(BigDecimal value) {
            addCriterion("MSG_ID =", value, "msgId");
            return (Criteria) this;
        }

        public Criteria andMsgIdNotEqualTo(BigDecimal value) {
            addCriterion("MSG_ID <>", value, "msgId");
            return (Criteria) this;
        }

        public Criteria andMsgIdGreaterThan(BigDecimal value) {
            addCriterion("MSG_ID >", value, "msgId");
            return (Criteria) this;
        }

        public Criteria andMsgIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("MSG_ID >=", value, "msgId");
            return (Criteria) this;
        }

        public Criteria andMsgIdLessThan(BigDecimal value) {
            addCriterion("MSG_ID <", value, "msgId");
            return (Criteria) this;
        }

        public Criteria andMsgIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("MSG_ID <=", value, "msgId");
            return (Criteria) this;
        }

        public Criteria andMsgIdIn(List<BigDecimal> values) {
            addCriterion("MSG_ID in", values, "msgId");
            return (Criteria) this;
        }

        public Criteria andMsgIdNotIn(List<BigDecimal> values) {
            addCriterion("MSG_ID not in", values, "msgId");
            return (Criteria) this;
        }

        public Criteria andMsgIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("MSG_ID between", value1, value2, "msgId");
            return (Criteria) this;
        }

        public Criteria andMsgIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("MSG_ID not between", value1, value2, "msgId");
            return (Criteria) this;
        }

        public Criteria andBbTypeIsNull() {
            addCriterion("BB_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andBbTypeIsNotNull() {
            addCriterion("BB_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andBbTypeEqualTo(String value) {
            addCriterion("BB_TYPE =", value, "bbType");
            return (Criteria) this;
        }

        public Criteria andBbTypeNotEqualTo(String value) {
            addCriterion("BB_TYPE <>", value, "bbType");
            return (Criteria) this;
        }

        public Criteria andBbTypeGreaterThan(String value) {
            addCriterion("BB_TYPE >", value, "bbType");
            return (Criteria) this;
        }

        public Criteria andBbTypeGreaterThanOrEqualTo(String value) {
            addCriterion("BB_TYPE >=", value, "bbType");
            return (Criteria) this;
        }

        public Criteria andBbTypeLessThan(String value) {
            addCriterion("BB_TYPE <", value, "bbType");
            return (Criteria) this;
        }

        public Criteria andBbTypeLessThanOrEqualTo(String value) {
            addCriterion("BB_TYPE <=", value, "bbType");
            return (Criteria) this;
        }

        public Criteria andBbTypeLike(String value) {
            addCriterion("BB_TYPE like", value, "bbType");
            return (Criteria) this;
        }

        public Criteria andBbTypeNotLike(String value) {
            addCriterion("BB_TYPE not like", value, "bbType");
            return (Criteria) this;
        }

        public Criteria andBbTypeIn(List<String> values) {
            addCriterion("BB_TYPE in", values, "bbType");
            return (Criteria) this;
        }

        public Criteria andBbTypeNotIn(List<String> values) {
            addCriterion("BB_TYPE not in", values, "bbType");
            return (Criteria) this;
        }

        public Criteria andBbTypeBetween(String value1, String value2) {
            addCriterion("BB_TYPE between", value1, value2, "bbType");
            return (Criteria) this;
        }

        public Criteria andBbTypeNotBetween(String value1, String value2) {
            addCriterion("BB_TYPE not between", value1, value2, "bbType");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdIsNull() {
            addCriterion("GWMS_MSG_ID is null");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdIsNotNull() {
            addCriterion("GWMS_MSG_ID is not null");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdEqualTo(String value) {
            addCriterion("GWMS_MSG_ID =", value, "gwmsMsgId");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdNotEqualTo(String value) {
            addCriterion("GWMS_MSG_ID <>", value, "gwmsMsgId");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdGreaterThan(String value) {
            addCriterion("GWMS_MSG_ID >", value, "gwmsMsgId");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdGreaterThanOrEqualTo(String value) {
            addCriterion("GWMS_MSG_ID >=", value, "gwmsMsgId");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdLessThan(String value) {
            addCriterion("GWMS_MSG_ID <", value, "gwmsMsgId");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdLessThanOrEqualTo(String value) {
            addCriterion("GWMS_MSG_ID <=", value, "gwmsMsgId");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdLike(String value) {
            addCriterion("GWMS_MSG_ID like", value, "gwmsMsgId");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdNotLike(String value) {
            addCriterion("GWMS_MSG_ID not like", value, "gwmsMsgId");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdIn(List<String> values) {
            addCriterion("GWMS_MSG_ID in", values, "gwmsMsgId");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdNotIn(List<String> values) {
            addCriterion("GWMS_MSG_ID not in", values, "gwmsMsgId");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdBetween(String value1, String value2) {
            addCriterion("GWMS_MSG_ID between", value1, value2, "gwmsMsgId");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdNotBetween(String value1, String value2) {
            addCriterion("GWMS_MSG_ID not between", value1, value2, "gwmsMsgId");
            return (Criteria) this;
        }

        public Criteria andSendTimeIsNull() {
            addCriterion("SEND_TIME is null");
            return (Criteria) this;
        }

        public Criteria andSendTimeIsNotNull() {
            addCriterion("SEND_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andSendTimeEqualTo(String value) {
            addCriterion("SEND_TIME =", value, "sendTime");
            return (Criteria) this;
        }

        public Criteria andSendTimeNotEqualTo(String value) {
            addCriterion("SEND_TIME <>", value, "sendTime");
            return (Criteria) this;
        }

        public Criteria andSendTimeGreaterThan(String value) {
            addCriterion("SEND_TIME >", value, "sendTime");
            return (Criteria) this;
        }

        public Criteria andSendTimeGreaterThanOrEqualTo(String value) {
            addCriterion("SEND_TIME >=", value, "sendTime");
            return (Criteria) this;
        }

        public Criteria andSendTimeLessThan(String value) {
            addCriterion("SEND_TIME <", value, "sendTime");
            return (Criteria) this;
        }

        public Criteria andSendTimeLessThanOrEqualTo(String value) {
            addCriterion("SEND_TIME <=", value, "sendTime");
            return (Criteria) this;
        }

        public Criteria andSendTimeLike(String value) {
            addCriterion("SEND_TIME like", value, "sendTime");
            return (Criteria) this;
        }

        public Criteria andSendTimeNotLike(String value) {
            addCriterion("SEND_TIME not like", value, "sendTime");
            return (Criteria) this;
        }

        public Criteria andSendTimeIn(List<String> values) {
            addCriterion("SEND_TIME in", values, "sendTime");
            return (Criteria) this;
        }

        public Criteria andSendTimeNotIn(List<String> values) {
            addCriterion("SEND_TIME not in", values, "sendTime");
            return (Criteria) this;
        }

        public Criteria andSendTimeBetween(String value1, String value2) {
            addCriterion("SEND_TIME between", value1, value2, "sendTime");
            return (Criteria) this;
        }

        public Criteria andSendTimeNotBetween(String value1, String value2) {
            addCriterion("SEND_TIME not between", value1, value2, "sendTime");
            return (Criteria) this;
        }

        public Criteria andSenderSysIsNull() {
            addCriterion("SENDER_SYS is null");
            return (Criteria) this;
        }

        public Criteria andSenderSysIsNotNull() {
            addCriterion("SENDER_SYS is not null");
            return (Criteria) this;
        }

        public Criteria andSenderSysEqualTo(String value) {
            addCriterion("SENDER_SYS =", value, "senderSys");
            return (Criteria) this;
        }

        public Criteria andSenderSysNotEqualTo(String value) {
            addCriterion("SENDER_SYS <>", value, "senderSys");
            return (Criteria) this;
        }

        public Criteria andSenderSysGreaterThan(String value) {
            addCriterion("SENDER_SYS >", value, "senderSys");
            return (Criteria) this;
        }

        public Criteria andSenderSysGreaterThanOrEqualTo(String value) {
            addCriterion("SENDER_SYS >=", value, "senderSys");
            return (Criteria) this;
        }

        public Criteria andSenderSysLessThan(String value) {
            addCriterion("SENDER_SYS <", value, "senderSys");
            return (Criteria) this;
        }

        public Criteria andSenderSysLessThanOrEqualTo(String value) {
            addCriterion("SENDER_SYS <=", value, "senderSys");
            return (Criteria) this;
        }

        public Criteria andSenderSysLike(String value) {
            addCriterion("SENDER_SYS like", value, "senderSys");
            return (Criteria) this;
        }

        public Criteria andSenderSysNotLike(String value) {
            addCriterion("SENDER_SYS not like", value, "senderSys");
            return (Criteria) this;
        }

        public Criteria andSenderSysIn(List<String> values) {
            addCriterion("SENDER_SYS in", values, "senderSys");
            return (Criteria) this;
        }

        public Criteria andSenderSysNotIn(List<String> values) {
            addCriterion("SENDER_SYS not in", values, "senderSys");
            return (Criteria) this;
        }

        public Criteria andSenderSysBetween(String value1, String value2) {
            addCriterion("SENDER_SYS between", value1, value2, "senderSys");
            return (Criteria) this;
        }

        public Criteria andSenderSysNotBetween(String value1, String value2) {
            addCriterion("SENDER_SYS not between", value1, value2, "senderSys");
            return (Criteria) this;
        }

        public Criteria andReceiverSysIsNull() {
            addCriterion("RECEIVER_SYS is null");
            return (Criteria) this;
        }

        public Criteria andReceiverSysIsNotNull() {
            addCriterion("RECEIVER_SYS is not null");
            return (Criteria) this;
        }

        public Criteria andReceiverSysEqualTo(String value) {
            addCriterion("RECEIVER_SYS =", value, "receiverSys");
            return (Criteria) this;
        }

        public Criteria andReceiverSysNotEqualTo(String value) {
            addCriterion("RECEIVER_SYS <>", value, "receiverSys");
            return (Criteria) this;
        }

        public Criteria andReceiverSysGreaterThan(String value) {
            addCriterion("RECEIVER_SYS >", value, "receiverSys");
            return (Criteria) this;
        }

        public Criteria andReceiverSysGreaterThanOrEqualTo(String value) {
            addCriterion("RECEIVER_SYS >=", value, "receiverSys");
            return (Criteria) this;
        }

        public Criteria andReceiverSysLessThan(String value) {
            addCriterion("RECEIVER_SYS <", value, "receiverSys");
            return (Criteria) this;
        }

        public Criteria andReceiverSysLessThanOrEqualTo(String value) {
            addCriterion("RECEIVER_SYS <=", value, "receiverSys");
            return (Criteria) this;
        }

        public Criteria andReceiverSysLike(String value) {
            addCriterion("RECEIVER_SYS like", value, "receiverSys");
            return (Criteria) this;
        }

        public Criteria andReceiverSysNotLike(String value) {
            addCriterion("RECEIVER_SYS not like", value, "receiverSys");
            return (Criteria) this;
        }

        public Criteria andReceiverSysIn(List<String> values) {
            addCriterion("RECEIVER_SYS in", values, "receiverSys");
            return (Criteria) this;
        }

        public Criteria andReceiverSysNotIn(List<String> values) {
            addCriterion("RECEIVER_SYS not in", values, "receiverSys");
            return (Criteria) this;
        }

        public Criteria andReceiverSysBetween(String value1, String value2) {
            addCriterion("RECEIVER_SYS between", value1, value2, "receiverSys");
            return (Criteria) this;
        }

        public Criteria andReceiverSysNotBetween(String value1, String value2) {
            addCriterion("RECEIVER_SYS not between", value1, value2, "receiverSys");
            return (Criteria) this;
        }

        public Criteria andReceiverTimeIsNull() {
            addCriterion("RECEIVER_TIME is null");
            return (Criteria) this;
        }

        public Criteria andReceiverTimeIsNotNull() {
            addCriterion("RECEIVER_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andReceiverTimeEqualTo(Date value) {
            addCriterionForJDBCDate("RECEIVER_TIME =", value, "receiverTime");
            return (Criteria) this;
        }

        public Criteria andReceiverTimeNotEqualTo(Date value) {
            addCriterionForJDBCDate("RECEIVER_TIME <>", value, "receiverTime");
            return (Criteria) this;
        }

        public Criteria andReceiverTimeGreaterThan(Date value) {
            addCriterionForJDBCDate("RECEIVER_TIME >", value, "receiverTime");
            return (Criteria) this;
        }

        public Criteria andReceiverTimeGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("RECEIVER_TIME >=", value, "receiverTime");
            return (Criteria) this;
        }

        public Criteria andReceiverTimeLessThan(Date value) {
            addCriterionForJDBCDate("RECEIVER_TIME <", value, "receiverTime");
            return (Criteria) this;
        }

        public Criteria andReceiverTimeLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("RECEIVER_TIME <=", value, "receiverTime");
            return (Criteria) this;
        }

        public Criteria andReceiverTimeIn(List<Date> values) {
            addCriterionForJDBCDate("RECEIVER_TIME in", values, "receiverTime");
            return (Criteria) this;
        }

        public Criteria andReceiverTimeNotIn(List<Date> values) {
            addCriterionForJDBCDate("RECEIVER_TIME not in", values, "receiverTime");
            return (Criteria) this;
        }

        public Criteria andReceiverTimeBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("RECEIVER_TIME between", value1, value2, "receiverTime");
            return (Criteria) this;
        }

        public Criteria andReceiverTimeNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("RECEIVER_TIME not between", value1, value2, "receiverTime");
            return (Criteria) this;
        }

        public Criteria andIsSuccessIsNull() {
            addCriterion("IS_SUCCESS is null");
            return (Criteria) this;
        }

        public Criteria andIsSuccessIsNotNull() {
            addCriterion("IS_SUCCESS is not null");
            return (Criteria) this;
        }

        public Criteria andIsSuccessEqualTo(String value) {
            addCriterion("IS_SUCCESS =", value, "isSuccess");
            return (Criteria) this;
        }

        public Criteria andIsSuccessNotEqualTo(String value) {
            addCriterion("IS_SUCCESS <>", value, "isSuccess");
            return (Criteria) this;
        }

        public Criteria andIsSuccessGreaterThan(String value) {
            addCriterion("IS_SUCCESS >", value, "isSuccess");
            return (Criteria) this;
        }

        public Criteria andIsSuccessGreaterThanOrEqualTo(String value) {
            addCriterion("IS_SUCCESS >=", value, "isSuccess");
            return (Criteria) this;
        }

        public Criteria andIsSuccessLessThan(String value) {
            addCriterion("IS_SUCCESS <", value, "isSuccess");
            return (Criteria) this;
        }

        public Criteria andIsSuccessLessThanOrEqualTo(String value) {
            addCriterion("IS_SUCCESS <=", value, "isSuccess");
            return (Criteria) this;
        }

        public Criteria andIsSuccessLike(String value) {
            addCriterion("IS_SUCCESS like", value, "isSuccess");
            return (Criteria) this;
        }

        public Criteria andIsSuccessNotLike(String value) {
            addCriterion("IS_SUCCESS not like", value, "isSuccess");
            return (Criteria) this;
        }

        public Criteria andIsSuccessIn(List<String> values) {
            addCriterion("IS_SUCCESS in", values, "isSuccess");
            return (Criteria) this;
        }

        public Criteria andIsSuccessNotIn(List<String> values) {
            addCriterion("IS_SUCCESS not in", values, "isSuccess");
            return (Criteria) this;
        }

        public Criteria andIsSuccessBetween(String value1, String value2) {
            addCriterion("IS_SUCCESS between", value1, value2, "isSuccess");
            return (Criteria) this;
        }

        public Criteria andIsSuccessNotBetween(String value1, String value2) {
            addCriterion("IS_SUCCESS not between", value1, value2, "isSuccess");
            return (Criteria) this;
        }

        public Criteria andMessageIsNull() {
            addCriterion("MESSAGE is null");
            return (Criteria) this;
        }

        public Criteria andMessageIsNotNull() {
            addCriterion("MESSAGE is not null");
            return (Criteria) this;
        }

        public Criteria andMessageEqualTo(String value) {
            addCriterion("MESSAGE =", value, "message");
            return (Criteria) this;
        }

        public Criteria andMessageNotEqualTo(String value) {
            addCriterion("MESSAGE <>", value, "message");
            return (Criteria) this;
        }

        public Criteria andMessageGreaterThan(String value) {
            addCriterion("MESSAGE >", value, "message");
            return (Criteria) this;
        }

        public Criteria andMessageGreaterThanOrEqualTo(String value) {
            addCriterion("MESSAGE >=", value, "message");
            return (Criteria) this;
        }

        public Criteria andMessageLessThan(String value) {
            addCriterion("MESSAGE <", value, "message");
            return (Criteria) this;
        }

        public Criteria andMessageLessThanOrEqualTo(String value) {
            addCriterion("MESSAGE <=", value, "message");
            return (Criteria) this;
        }

        public Criteria andMessageLike(String value) {
            addCriterion("MESSAGE like", value, "message");
            return (Criteria) this;
        }

        public Criteria andMessageNotLike(String value) {
            addCriterion("MESSAGE not like", value, "message");
            return (Criteria) this;
        }

        public Criteria andMessageIn(List<String> values) {
            addCriterion("MESSAGE in", values, "message");
            return (Criteria) this;
        }

        public Criteria andMessageNotIn(List<String> values) {
            addCriterion("MESSAGE not in", values, "message");
            return (Criteria) this;
        }

        public Criteria andMessageBetween(String value1, String value2) {
            addCriterion("MESSAGE between", value1, value2, "message");
            return (Criteria) this;
        }

        public Criteria andMessageNotBetween(String value1, String value2) {
            addCriterion("MESSAGE not between", value1, value2, "message");
            return (Criteria) this;
        }

        public Criteria andBbTypeLikeInsensitive(String value) {
            addCriterion("upper(BB_TYPE) like", value.toUpperCase(), "bbType");
            return (Criteria) this;
        }

        public Criteria andGwmsMsgIdLikeInsensitive(String value) {
            addCriterion("upper(GWMS_MSG_ID) like", value.toUpperCase(), "gwmsMsgId");
            return (Criteria) this;
        }

        public Criteria andSendTimeLikeInsensitive(String value) {
            addCriterion("upper(SEND_TIME) like", value.toUpperCase(), "sendTime");
            return (Criteria) this;
        }

        public Criteria andSenderSysLikeInsensitive(String value) {
            addCriterion("upper(SENDER_SYS) like", value.toUpperCase(), "senderSys");
            return (Criteria) this;
        }

        public Criteria andReceiverSysLikeInsensitive(String value) {
            addCriterion("upper(RECEIVER_SYS) like", value.toUpperCase(), "receiverSys");
            return (Criteria) this;
        }

        public Criteria andIsSuccessLikeInsensitive(String value) {
            addCriterion("upper(IS_SUCCESS) like", value.toUpperCase(), "isSuccess");
            return (Criteria) this;
        }

        public Criteria andMessageLikeInsensitive(String value) {
            addCriterion("upper(MESSAGE) like", value.toUpperCase(), "message");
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