package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.util.ArrayList;
import java.util.List;

public class SmsSendExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public SmsSendExample() {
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

        public Criteria andSendNoIsNull() {
            addCriterion("SEND_NO is null");
            return (Criteria) this;
        }

        public Criteria andSendNoIsNotNull() {
            addCriterion("SEND_NO is not null");
            return (Criteria) this;
        }

        public Criteria andSendNoEqualTo(String value) {
            addCriterion("SEND_NO =", value, "sendNo");
            return (Criteria) this;
        }

        public Criteria andSendNoNotEqualTo(String value) {
            addCriterion("SEND_NO <>", value, "sendNo");
            return (Criteria) this;
        }

        public Criteria andSendNoGreaterThan(String value) {
            addCriterion("SEND_NO >", value, "sendNo");
            return (Criteria) this;
        }

        public Criteria andSendNoGreaterThanOrEqualTo(String value) {
            addCriterion("SEND_NO >=", value, "sendNo");
            return (Criteria) this;
        }

        public Criteria andSendNoLessThan(String value) {
            addCriterion("SEND_NO <", value, "sendNo");
            return (Criteria) this;
        }

        public Criteria andSendNoLessThanOrEqualTo(String value) {
            addCriterion("SEND_NO <=", value, "sendNo");
            return (Criteria) this;
        }

        public Criteria andSendNoLike(String value) {
            addCriterion("SEND_NO like", value, "sendNo");
            return (Criteria) this;
        }

        public Criteria andSendNoNotLike(String value) {
            addCriterion("SEND_NO not like", value, "sendNo");
            return (Criteria) this;
        }

        public Criteria andSendNoIn(List<String> values) {
            addCriterion("SEND_NO in", values, "sendNo");
            return (Criteria) this;
        }

        public Criteria andSendNoNotIn(List<String> values) {
            addCriterion("SEND_NO not in", values, "sendNo");
            return (Criteria) this;
        }

        public Criteria andSendNoBetween(String value1, String value2) {
            addCriterion("SEND_NO between", value1, value2, "sendNo");
            return (Criteria) this;
        }

        public Criteria andSendNoNotBetween(String value1, String value2) {
            addCriterion("SEND_NO not between", value1, value2, "sendNo");
            return (Criteria) this;
        }

        public Criteria andSendContentIsNull() {
            addCriterion("SEND_CONTENT is null");
            return (Criteria) this;
        }

        public Criteria andSendContentIsNotNull() {
            addCriterion("SEND_CONTENT is not null");
            return (Criteria) this;
        }

        public Criteria andSendContentEqualTo(String value) {
            addCriterion("SEND_CONTENT =", value, "sendContent");
            return (Criteria) this;
        }

        public Criteria andSendContentNotEqualTo(String value) {
            addCriterion("SEND_CONTENT <>", value, "sendContent");
            return (Criteria) this;
        }

        public Criteria andSendContentGreaterThan(String value) {
            addCriterion("SEND_CONTENT >", value, "sendContent");
            return (Criteria) this;
        }

        public Criteria andSendContentGreaterThanOrEqualTo(String value) {
            addCriterion("SEND_CONTENT >=", value, "sendContent");
            return (Criteria) this;
        }

        public Criteria andSendContentLessThan(String value) {
            addCriterion("SEND_CONTENT <", value, "sendContent");
            return (Criteria) this;
        }

        public Criteria andSendContentLessThanOrEqualTo(String value) {
            addCriterion("SEND_CONTENT <=", value, "sendContent");
            return (Criteria) this;
        }

        public Criteria andSendContentLike(String value) {
            addCriterion("SEND_CONTENT like", value, "sendContent");
            return (Criteria) this;
        }

        public Criteria andSendContentNotLike(String value) {
            addCriterion("SEND_CONTENT not like", value, "sendContent");
            return (Criteria) this;
        }

        public Criteria andSendContentIn(List<String> values) {
            addCriterion("SEND_CONTENT in", values, "sendContent");
            return (Criteria) this;
        }

        public Criteria andSendContentNotIn(List<String> values) {
            addCriterion("SEND_CONTENT not in", values, "sendContent");
            return (Criteria) this;
        }

        public Criteria andSendContentBetween(String value1, String value2) {
            addCriterion("SEND_CONTENT between", value1, value2, "sendContent");
            return (Criteria) this;
        }

        public Criteria andSendContentNotBetween(String value1, String value2) {
            addCriterion("SEND_CONTENT not between", value1, value2, "sendContent");
            return (Criteria) this;
        }

        public Criteria andSendLevelIsNull() {
            addCriterion("SEND_LEVEL is null");
            return (Criteria) this;
        }

        public Criteria andSendLevelIsNotNull() {
            addCriterion("SEND_LEVEL is not null");
            return (Criteria) this;
        }

        public Criteria andSendLevelEqualTo(Short value) {
            addCriterion("SEND_LEVEL =", value, "sendLevel");
            return (Criteria) this;
        }

        public Criteria andSendLevelNotEqualTo(Short value) {
            addCriterion("SEND_LEVEL <>", value, "sendLevel");
            return (Criteria) this;
        }

        public Criteria andSendLevelGreaterThan(Short value) {
            addCriterion("SEND_LEVEL >", value, "sendLevel");
            return (Criteria) this;
        }

        public Criteria andSendLevelGreaterThanOrEqualTo(Short value) {
            addCriterion("SEND_LEVEL >=", value, "sendLevel");
            return (Criteria) this;
        }

        public Criteria andSendLevelLessThan(Short value) {
            addCriterion("SEND_LEVEL <", value, "sendLevel");
            return (Criteria) this;
        }

        public Criteria andSendLevelLessThanOrEqualTo(Short value) {
            addCriterion("SEND_LEVEL <=", value, "sendLevel");
            return (Criteria) this;
        }

        public Criteria andSendLevelIn(List<Short> values) {
            addCriterion("SEND_LEVEL in", values, "sendLevel");
            return (Criteria) this;
        }

        public Criteria andSendLevelNotIn(List<Short> values) {
            addCriterion("SEND_LEVEL not in", values, "sendLevel");
            return (Criteria) this;
        }

        public Criteria andSendLevelBetween(Short value1, Short value2) {
            addCriterion("SEND_LEVEL between", value1, value2, "sendLevel");
            return (Criteria) this;
        }

        public Criteria andSendLevelNotBetween(Short value1, Short value2) {
            addCriterion("SEND_LEVEL not between", value1, value2, "sendLevel");
            return (Criteria) this;
        }

        public Criteria andStartDayIsNull() {
            addCriterion("START_DAY is null");
            return (Criteria) this;
        }

        public Criteria andStartDayIsNotNull() {
            addCriterion("START_DAY is not null");
            return (Criteria) this;
        }

        public Criteria andStartDayEqualTo(String value) {
            addCriterion("START_DAY =", value, "startDay");
            return (Criteria) this;
        }

        public Criteria andStartDayNotEqualTo(String value) {
            addCriterion("START_DAY <>", value, "startDay");
            return (Criteria) this;
        }

        public Criteria andStartDayGreaterThan(String value) {
            addCriterion("START_DAY >", value, "startDay");
            return (Criteria) this;
        }

        public Criteria andStartDayGreaterThanOrEqualTo(String value) {
            addCriterion("START_DAY >=", value, "startDay");
            return (Criteria) this;
        }

        public Criteria andStartDayLessThan(String value) {
            addCriterion("START_DAY <", value, "startDay");
            return (Criteria) this;
        }

        public Criteria andStartDayLessThanOrEqualTo(String value) {
            addCriterion("START_DAY <=", value, "startDay");
            return (Criteria) this;
        }

        public Criteria andStartDayLike(String value) {
            addCriterion("START_DAY like", value, "startDay");
            return (Criteria) this;
        }

        public Criteria andStartDayNotLike(String value) {
            addCriterion("START_DAY not like", value, "startDay");
            return (Criteria) this;
        }

        public Criteria andStartDayIn(List<String> values) {
            addCriterion("START_DAY in", values, "startDay");
            return (Criteria) this;
        }

        public Criteria andStartDayNotIn(List<String> values) {
            addCriterion("START_DAY not in", values, "startDay");
            return (Criteria) this;
        }

        public Criteria andStartDayBetween(String value1, String value2) {
            addCriterion("START_DAY between", value1, value2, "startDay");
            return (Criteria) this;
        }

        public Criteria andStartDayNotBetween(String value1, String value2) {
            addCriterion("START_DAY not between", value1, value2, "startDay");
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

        public Criteria andEndDayIsNull() {
            addCriterion("END_DAY is null");
            return (Criteria) this;
        }

        public Criteria andEndDayIsNotNull() {
            addCriterion("END_DAY is not null");
            return (Criteria) this;
        }

        public Criteria andEndDayEqualTo(String value) {
            addCriterion("END_DAY =", value, "endDay");
            return (Criteria) this;
        }

        public Criteria andEndDayNotEqualTo(String value) {
            addCriterion("END_DAY <>", value, "endDay");
            return (Criteria) this;
        }

        public Criteria andEndDayGreaterThan(String value) {
            addCriterion("END_DAY >", value, "endDay");
            return (Criteria) this;
        }

        public Criteria andEndDayGreaterThanOrEqualTo(String value) {
            addCriterion("END_DAY >=", value, "endDay");
            return (Criteria) this;
        }

        public Criteria andEndDayLessThan(String value) {
            addCriterion("END_DAY <", value, "endDay");
            return (Criteria) this;
        }

        public Criteria andEndDayLessThanOrEqualTo(String value) {
            addCriterion("END_DAY <=", value, "endDay");
            return (Criteria) this;
        }

        public Criteria andEndDayLike(String value) {
            addCriterion("END_DAY like", value, "endDay");
            return (Criteria) this;
        }

        public Criteria andEndDayNotLike(String value) {
            addCriterion("END_DAY not like", value, "endDay");
            return (Criteria) this;
        }

        public Criteria andEndDayIn(List<String> values) {
            addCriterion("END_DAY in", values, "endDay");
            return (Criteria) this;
        }

        public Criteria andEndDayNotIn(List<String> values) {
            addCriterion("END_DAY not in", values, "endDay");
            return (Criteria) this;
        }

        public Criteria andEndDayBetween(String value1, String value2) {
            addCriterion("END_DAY between", value1, value2, "endDay");
            return (Criteria) this;
        }

        public Criteria andEndDayNotBetween(String value1, String value2) {
            addCriterion("END_DAY not between", value1, value2, "endDay");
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

        public Criteria andTestTimesIsNull() {
            addCriterion("TEST_TIMES is null");
            return (Criteria) this;
        }

        public Criteria andTestTimesIsNotNull() {
            addCriterion("TEST_TIMES is not null");
            return (Criteria) this;
        }

        public Criteria andTestTimesEqualTo(Short value) {
            addCriterion("TEST_TIMES =", value, "testTimes");
            return (Criteria) this;
        }

        public Criteria andTestTimesNotEqualTo(Short value) {
            addCriterion("TEST_TIMES <>", value, "testTimes");
            return (Criteria) this;
        }

        public Criteria andTestTimesGreaterThan(Short value) {
            addCriterion("TEST_TIMES >", value, "testTimes");
            return (Criteria) this;
        }

        public Criteria andTestTimesGreaterThanOrEqualTo(Short value) {
            addCriterion("TEST_TIMES >=", value, "testTimes");
            return (Criteria) this;
        }

        public Criteria andTestTimesLessThan(Short value) {
            addCriterion("TEST_TIMES <", value, "testTimes");
            return (Criteria) this;
        }

        public Criteria andTestTimesLessThanOrEqualTo(Short value) {
            addCriterion("TEST_TIMES <=", value, "testTimes");
            return (Criteria) this;
        }

        public Criteria andTestTimesIn(List<Short> values) {
            addCriterion("TEST_TIMES in", values, "testTimes");
            return (Criteria) this;
        }

        public Criteria andTestTimesNotIn(List<Short> values) {
            addCriterion("TEST_TIMES not in", values, "testTimes");
            return (Criteria) this;
        }

        public Criteria andTestTimesBetween(Short value1, Short value2) {
            addCriterion("TEST_TIMES between", value1, value2, "testTimes");
            return (Criteria) this;
        }

        public Criteria andTestTimesNotBetween(Short value1, Short value2) {
            addCriterion("TEST_TIMES not between", value1, value2, "testTimes");
            return (Criteria) this;
        }

        public Criteria andSendStatusIsNull() {
            addCriterion("SEND_STATUS is null");
            return (Criteria) this;
        }

        public Criteria andSendStatusIsNotNull() {
            addCriterion("SEND_STATUS is not null");
            return (Criteria) this;
        }

        public Criteria andSendStatusEqualTo(Short value) {
            addCriterion("SEND_STATUS =", value, "sendStatus");
            return (Criteria) this;
        }

        public Criteria andSendStatusNotEqualTo(Short value) {
            addCriterion("SEND_STATUS <>", value, "sendStatus");
            return (Criteria) this;
        }

        public Criteria andSendStatusGreaterThan(Short value) {
            addCriterion("SEND_STATUS >", value, "sendStatus");
            return (Criteria) this;
        }

        public Criteria andSendStatusGreaterThanOrEqualTo(Short value) {
            addCriterion("SEND_STATUS >=", value, "sendStatus");
            return (Criteria) this;
        }

        public Criteria andSendStatusLessThan(Short value) {
            addCriterion("SEND_STATUS <", value, "sendStatus");
            return (Criteria) this;
        }

        public Criteria andSendStatusLessThanOrEqualTo(Short value) {
            addCriterion("SEND_STATUS <=", value, "sendStatus");
            return (Criteria) this;
        }

        public Criteria andSendStatusIn(List<Short> values) {
            addCriterion("SEND_STATUS in", values, "sendStatus");
            return (Criteria) this;
        }

        public Criteria andSendStatusNotIn(List<Short> values) {
            addCriterion("SEND_STATUS not in", values, "sendStatus");
            return (Criteria) this;
        }

        public Criteria andSendStatusBetween(Short value1, Short value2) {
            addCriterion("SEND_STATUS between", value1, value2, "sendStatus");
            return (Criteria) this;
        }

        public Criteria andSendStatusNotBetween(Short value1, Short value2) {
            addCriterion("SEND_STATUS not between", value1, value2, "sendStatus");
            return (Criteria) this;
        }

        public Criteria andSendDayIsNull() {
            addCriterion("SEND_DAY is null");
            return (Criteria) this;
        }

        public Criteria andSendDayIsNotNull() {
            addCriterion("SEND_DAY is not null");
            return (Criteria) this;
        }

        public Criteria andSendDayEqualTo(String value) {
            addCriterion("SEND_DAY =", value, "sendDay");
            return (Criteria) this;
        }

        public Criteria andSendDayNotEqualTo(String value) {
            addCriterion("SEND_DAY <>", value, "sendDay");
            return (Criteria) this;
        }

        public Criteria andSendDayGreaterThan(String value) {
            addCriterion("SEND_DAY >", value, "sendDay");
            return (Criteria) this;
        }

        public Criteria andSendDayGreaterThanOrEqualTo(String value) {
            addCriterion("SEND_DAY >=", value, "sendDay");
            return (Criteria) this;
        }

        public Criteria andSendDayLessThan(String value) {
            addCriterion("SEND_DAY <", value, "sendDay");
            return (Criteria) this;
        }

        public Criteria andSendDayLessThanOrEqualTo(String value) {
            addCriterion("SEND_DAY <=", value, "sendDay");
            return (Criteria) this;
        }

        public Criteria andSendDayLike(String value) {
            addCriterion("SEND_DAY like", value, "sendDay");
            return (Criteria) this;
        }

        public Criteria andSendDayNotLike(String value) {
            addCriterion("SEND_DAY not like", value, "sendDay");
            return (Criteria) this;
        }

        public Criteria andSendDayIn(List<String> values) {
            addCriterion("SEND_DAY in", values, "sendDay");
            return (Criteria) this;
        }

        public Criteria andSendDayNotIn(List<String> values) {
            addCriterion("SEND_DAY not in", values, "sendDay");
            return (Criteria) this;
        }

        public Criteria andSendDayBetween(String value1, String value2) {
            addCriterion("SEND_DAY between", value1, value2, "sendDay");
            return (Criteria) this;
        }

        public Criteria andSendDayNotBetween(String value1, String value2) {
            addCriterion("SEND_DAY not between", value1, value2, "sendDay");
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

        public Criteria andAgreeSendIsNull() {
            addCriterion("AGREE_SEND is null");
            return (Criteria) this;
        }

        public Criteria andAgreeSendIsNotNull() {
            addCriterion("AGREE_SEND is not null");
            return (Criteria) this;
        }

        public Criteria andAgreeSendEqualTo(Short value) {
            addCriterion("AGREE_SEND =", value, "agreeSend");
            return (Criteria) this;
        }

        public Criteria andAgreeSendNotEqualTo(Short value) {
            addCriterion("AGREE_SEND <>", value, "agreeSend");
            return (Criteria) this;
        }

        public Criteria andAgreeSendGreaterThan(Short value) {
            addCriterion("AGREE_SEND >", value, "agreeSend");
            return (Criteria) this;
        }

        public Criteria andAgreeSendGreaterThanOrEqualTo(Short value) {
            addCriterion("AGREE_SEND >=", value, "agreeSend");
            return (Criteria) this;
        }

        public Criteria andAgreeSendLessThan(Short value) {
            addCriterion("AGREE_SEND <", value, "agreeSend");
            return (Criteria) this;
        }

        public Criteria andAgreeSendLessThanOrEqualTo(Short value) {
            addCriterion("AGREE_SEND <=", value, "agreeSend");
            return (Criteria) this;
        }

        public Criteria andAgreeSendIn(List<Short> values) {
            addCriterion("AGREE_SEND in", values, "agreeSend");
            return (Criteria) this;
        }

        public Criteria andAgreeSendNotIn(List<Short> values) {
            addCriterion("AGREE_SEND not in", values, "agreeSend");
            return (Criteria) this;
        }

        public Criteria andAgreeSendBetween(Short value1, Short value2) {
            addCriterion("AGREE_SEND between", value1, value2, "agreeSend");
            return (Criteria) this;
        }

        public Criteria andAgreeSendNotBetween(Short value1, Short value2) {
            addCriterion("AGREE_SEND not between", value1, value2, "agreeSend");
            return (Criteria) this;
        }

        public Criteria andSendNoLikeInsensitive(String value) {
            addCriterion("upper(SEND_NO) like", value.toUpperCase(), "sendNo");
            return (Criteria) this;
        }

        public Criteria andSendContentLikeInsensitive(String value) {
            addCriterion("upper(SEND_CONTENT) like", value.toUpperCase(), "sendContent");
            return (Criteria) this;
        }

        public Criteria andStartDayLikeInsensitive(String value) {
            addCriterion("upper(START_DAY) like", value.toUpperCase(), "startDay");
            return (Criteria) this;
        }

        public Criteria andStartTimeLikeInsensitive(String value) {
            addCriterion("upper(START_TIME) like", value.toUpperCase(), "startTime");
            return (Criteria) this;
        }

        public Criteria andEndDayLikeInsensitive(String value) {
            addCriterion("upper(END_DAY) like", value.toUpperCase(), "endDay");
            return (Criteria) this;
        }

        public Criteria andEndTimeLikeInsensitive(String value) {
            addCriterion("upper(END_TIME) like", value.toUpperCase(), "endTime");
            return (Criteria) this;
        }

        public Criteria andSendDayLikeInsensitive(String value) {
            addCriterion("upper(SEND_DAY) like", value.toUpperCase(), "sendDay");
            return (Criteria) this;
        }

        public Criteria andSendTimeLikeInsensitive(String value) {
            addCriterion("upper(SEND_TIME) like", value.toUpperCase(), "sendTime");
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