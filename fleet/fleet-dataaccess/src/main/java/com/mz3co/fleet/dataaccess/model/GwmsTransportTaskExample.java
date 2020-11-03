package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class GwmsTransportTaskExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public GwmsTransportTaskExample() {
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

        public Criteria andTaskIdIsNull() {
            addCriterion("TASK_ID is null");
            return (Criteria) this;
        }

        public Criteria andTaskIdIsNotNull() {
            addCriterion("TASK_ID is not null");
            return (Criteria) this;
        }

        public Criteria andTaskIdEqualTo(BigDecimal value) {
            addCriterion("TASK_ID =", value, "taskId");
            return (Criteria) this;
        }

        public Criteria andTaskIdNotEqualTo(BigDecimal value) {
            addCriterion("TASK_ID <>", value, "taskId");
            return (Criteria) this;
        }

        public Criteria andTaskIdGreaterThan(BigDecimal value) {
            addCriterion("TASK_ID >", value, "taskId");
            return (Criteria) this;
        }

        public Criteria andTaskIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("TASK_ID >=", value, "taskId");
            return (Criteria) this;
        }

        public Criteria andTaskIdLessThan(BigDecimal value) {
            addCriterion("TASK_ID <", value, "taskId");
            return (Criteria) this;
        }

        public Criteria andTaskIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("TASK_ID <=", value, "taskId");
            return (Criteria) this;
        }

        public Criteria andTaskIdIn(List<BigDecimal> values) {
            addCriterion("TASK_ID in", values, "taskId");
            return (Criteria) this;
        }

        public Criteria andTaskIdNotIn(List<BigDecimal> values) {
            addCriterion("TASK_ID not in", values, "taskId");
            return (Criteria) this;
        }

        public Criteria andTaskIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("TASK_ID between", value1, value2, "taskId");
            return (Criteria) this;
        }

        public Criteria andTaskIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("TASK_ID not between", value1, value2, "taskId");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidIsNull() {
            addCriterion("TASK_INV_SID is null");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidIsNotNull() {
            addCriterion("TASK_INV_SID is not null");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidEqualTo(String value) {
            addCriterion("TASK_INV_SID =", value, "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidNotEqualTo(String value) {
            addCriterion("TASK_INV_SID <>", value, "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidGreaterThan(String value) {
            addCriterion("TASK_INV_SID >", value, "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidGreaterThanOrEqualTo(String value) {
            addCriterion("TASK_INV_SID >=", value, "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidLessThan(String value) {
            addCriterion("TASK_INV_SID <", value, "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidLessThanOrEqualTo(String value) {
            addCriterion("TASK_INV_SID <=", value, "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidLike(String value) {
            addCriterion("TASK_INV_SID like", value, "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidNotLike(String value) {
            addCriterion("TASK_INV_SID not like", value, "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidIn(List<String> values) {
            addCriterion("TASK_INV_SID in", values, "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidNotIn(List<String> values) {
            addCriterion("TASK_INV_SID not in", values, "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidBetween(String value1, String value2) {
            addCriterion("TASK_INV_SID between", value1, value2, "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidNotBetween(String value1, String value2) {
            addCriterion("TASK_INV_SID not between", value1, value2, "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andIsCancelIsNull() {
            addCriterion("IS_CANCEL is null");
            return (Criteria) this;
        }

        public Criteria andIsCancelIsNotNull() {
            addCriterion("IS_CANCEL is not null");
            return (Criteria) this;
        }

        public Criteria andIsCancelEqualTo(String value) {
            addCriterion("IS_CANCEL =", value, "isCancel");
            return (Criteria) this;
        }

        public Criteria andIsCancelNotEqualTo(String value) {
            addCriterion("IS_CANCEL <>", value, "isCancel");
            return (Criteria) this;
        }

        public Criteria andIsCancelGreaterThan(String value) {
            addCriterion("IS_CANCEL >", value, "isCancel");
            return (Criteria) this;
        }

        public Criteria andIsCancelGreaterThanOrEqualTo(String value) {
            addCriterion("IS_CANCEL >=", value, "isCancel");
            return (Criteria) this;
        }

        public Criteria andIsCancelLessThan(String value) {
            addCriterion("IS_CANCEL <", value, "isCancel");
            return (Criteria) this;
        }

        public Criteria andIsCancelLessThanOrEqualTo(String value) {
            addCriterion("IS_CANCEL <=", value, "isCancel");
            return (Criteria) this;
        }

        public Criteria andIsCancelLike(String value) {
            addCriterion("IS_CANCEL like", value, "isCancel");
            return (Criteria) this;
        }

        public Criteria andIsCancelNotLike(String value) {
            addCriterion("IS_CANCEL not like", value, "isCancel");
            return (Criteria) this;
        }

        public Criteria andIsCancelIn(List<String> values) {
            addCriterion("IS_CANCEL in", values, "isCancel");
            return (Criteria) this;
        }

        public Criteria andIsCancelNotIn(List<String> values) {
            addCriterion("IS_CANCEL not in", values, "isCancel");
            return (Criteria) this;
        }

        public Criteria andIsCancelBetween(String value1, String value2) {
            addCriterion("IS_CANCEL between", value1, value2, "isCancel");
            return (Criteria) this;
        }

        public Criteria andIsCancelNotBetween(String value1, String value2) {
            addCriterion("IS_CANCEL not between", value1, value2, "isCancel");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidIsNull() {
            addCriterion("FROM_CORP_SID is null");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidIsNotNull() {
            addCriterion("FROM_CORP_SID is not null");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidEqualTo(String value) {
            addCriterion("FROM_CORP_SID =", value, "fromCorpSid");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidNotEqualTo(String value) {
            addCriterion("FROM_CORP_SID <>", value, "fromCorpSid");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidGreaterThan(String value) {
            addCriterion("FROM_CORP_SID >", value, "fromCorpSid");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidGreaterThanOrEqualTo(String value) {
            addCriterion("FROM_CORP_SID >=", value, "fromCorpSid");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidLessThan(String value) {
            addCriterion("FROM_CORP_SID <", value, "fromCorpSid");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidLessThanOrEqualTo(String value) {
            addCriterion("FROM_CORP_SID <=", value, "fromCorpSid");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidLike(String value) {
            addCriterion("FROM_CORP_SID like", value, "fromCorpSid");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidNotLike(String value) {
            addCriterion("FROM_CORP_SID not like", value, "fromCorpSid");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidIn(List<String> values) {
            addCriterion("FROM_CORP_SID in", values, "fromCorpSid");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidNotIn(List<String> values) {
            addCriterion("FROM_CORP_SID not in", values, "fromCorpSid");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidBetween(String value1, String value2) {
            addCriterion("FROM_CORP_SID between", value1, value2, "fromCorpSid");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidNotBetween(String value1, String value2) {
            addCriterion("FROM_CORP_SID not between", value1, value2, "fromCorpSid");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameIsNull() {
            addCriterion("FROM_CORP_NAME is null");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameIsNotNull() {
            addCriterion("FROM_CORP_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameEqualTo(String value) {
            addCriterion("FROM_CORP_NAME =", value, "fromCorpName");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameNotEqualTo(String value) {
            addCriterion("FROM_CORP_NAME <>", value, "fromCorpName");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameGreaterThan(String value) {
            addCriterion("FROM_CORP_NAME >", value, "fromCorpName");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameGreaterThanOrEqualTo(String value) {
            addCriterion("FROM_CORP_NAME >=", value, "fromCorpName");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameLessThan(String value) {
            addCriterion("FROM_CORP_NAME <", value, "fromCorpName");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameLessThanOrEqualTo(String value) {
            addCriterion("FROM_CORP_NAME <=", value, "fromCorpName");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameLike(String value) {
            addCriterion("FROM_CORP_NAME like", value, "fromCorpName");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameNotLike(String value) {
            addCriterion("FROM_CORP_NAME not like", value, "fromCorpName");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameIn(List<String> values) {
            addCriterion("FROM_CORP_NAME in", values, "fromCorpName");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameNotIn(List<String> values) {
            addCriterion("FROM_CORP_NAME not in", values, "fromCorpName");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameBetween(String value1, String value2) {
            addCriterion("FROM_CORP_NAME between", value1, value2, "fromCorpName");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameNotBetween(String value1, String value2) {
            addCriterion("FROM_CORP_NAME not between", value1, value2, "fromCorpName");
            return (Criteria) this;
        }

        public Criteria andToCorpSidIsNull() {
            addCriterion("TO_CORP_SID is null");
            return (Criteria) this;
        }

        public Criteria andToCorpSidIsNotNull() {
            addCriterion("TO_CORP_SID is not null");
            return (Criteria) this;
        }

        public Criteria andToCorpSidEqualTo(String value) {
            addCriterion("TO_CORP_SID =", value, "toCorpSid");
            return (Criteria) this;
        }

        public Criteria andToCorpSidNotEqualTo(String value) {
            addCriterion("TO_CORP_SID <>", value, "toCorpSid");
            return (Criteria) this;
        }

        public Criteria andToCorpSidGreaterThan(String value) {
            addCriterion("TO_CORP_SID >", value, "toCorpSid");
            return (Criteria) this;
        }

        public Criteria andToCorpSidGreaterThanOrEqualTo(String value) {
            addCriterion("TO_CORP_SID >=", value, "toCorpSid");
            return (Criteria) this;
        }

        public Criteria andToCorpSidLessThan(String value) {
            addCriterion("TO_CORP_SID <", value, "toCorpSid");
            return (Criteria) this;
        }

        public Criteria andToCorpSidLessThanOrEqualTo(String value) {
            addCriterion("TO_CORP_SID <=", value, "toCorpSid");
            return (Criteria) this;
        }

        public Criteria andToCorpSidLike(String value) {
            addCriterion("TO_CORP_SID like", value, "toCorpSid");
            return (Criteria) this;
        }

        public Criteria andToCorpSidNotLike(String value) {
            addCriterion("TO_CORP_SID not like", value, "toCorpSid");
            return (Criteria) this;
        }

        public Criteria andToCorpSidIn(List<String> values) {
            addCriterion("TO_CORP_SID in", values, "toCorpSid");
            return (Criteria) this;
        }

        public Criteria andToCorpSidNotIn(List<String> values) {
            addCriterion("TO_CORP_SID not in", values, "toCorpSid");
            return (Criteria) this;
        }

        public Criteria andToCorpSidBetween(String value1, String value2) {
            addCriterion("TO_CORP_SID between", value1, value2, "toCorpSid");
            return (Criteria) this;
        }

        public Criteria andToCorpSidNotBetween(String value1, String value2) {
            addCriterion("TO_CORP_SID not between", value1, value2, "toCorpSid");
            return (Criteria) this;
        }

        public Criteria andToCorpNameIsNull() {
            addCriterion("TO_CORP_NAME is null");
            return (Criteria) this;
        }

        public Criteria andToCorpNameIsNotNull() {
            addCriterion("TO_CORP_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andToCorpNameEqualTo(String value) {
            addCriterion("TO_CORP_NAME =", value, "toCorpName");
            return (Criteria) this;
        }

        public Criteria andToCorpNameNotEqualTo(String value) {
            addCriterion("TO_CORP_NAME <>", value, "toCorpName");
            return (Criteria) this;
        }

        public Criteria andToCorpNameGreaterThan(String value) {
            addCriterion("TO_CORP_NAME >", value, "toCorpName");
            return (Criteria) this;
        }

        public Criteria andToCorpNameGreaterThanOrEqualTo(String value) {
            addCriterion("TO_CORP_NAME >=", value, "toCorpName");
            return (Criteria) this;
        }

        public Criteria andToCorpNameLessThan(String value) {
            addCriterion("TO_CORP_NAME <", value, "toCorpName");
            return (Criteria) this;
        }

        public Criteria andToCorpNameLessThanOrEqualTo(String value) {
            addCriterion("TO_CORP_NAME <=", value, "toCorpName");
            return (Criteria) this;
        }

        public Criteria andToCorpNameLike(String value) {
            addCriterion("TO_CORP_NAME like", value, "toCorpName");
            return (Criteria) this;
        }

        public Criteria andToCorpNameNotLike(String value) {
            addCriterion("TO_CORP_NAME not like", value, "toCorpName");
            return (Criteria) this;
        }

        public Criteria andToCorpNameIn(List<String> values) {
            addCriterion("TO_CORP_NAME in", values, "toCorpName");
            return (Criteria) this;
        }

        public Criteria andToCorpNameNotIn(List<String> values) {
            addCriterion("TO_CORP_NAME not in", values, "toCorpName");
            return (Criteria) this;
        }

        public Criteria andToCorpNameBetween(String value1, String value2) {
            addCriterion("TO_CORP_NAME between", value1, value2, "toCorpName");
            return (Criteria) this;
        }

        public Criteria andToCorpNameNotBetween(String value1, String value2) {
            addCriterion("TO_CORP_NAME not between", value1, value2, "toCorpName");
            return (Criteria) this;
        }

        public Criteria andRemark1IsNull() {
            addCriterion("REMARK1 is null");
            return (Criteria) this;
        }

        public Criteria andRemark1IsNotNull() {
            addCriterion("REMARK1 is not null");
            return (Criteria) this;
        }

        public Criteria andRemark1EqualTo(String value) {
            addCriterion("REMARK1 =", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1NotEqualTo(String value) {
            addCriterion("REMARK1 <>", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1GreaterThan(String value) {
            addCriterion("REMARK1 >", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1GreaterThanOrEqualTo(String value) {
            addCriterion("REMARK1 >=", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1LessThan(String value) {
            addCriterion("REMARK1 <", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1LessThanOrEqualTo(String value) {
            addCriterion("REMARK1 <=", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1Like(String value) {
            addCriterion("REMARK1 like", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1NotLike(String value) {
            addCriterion("REMARK1 not like", value, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1In(List<String> values) {
            addCriterion("REMARK1 in", values, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1NotIn(List<String> values) {
            addCriterion("REMARK1 not in", values, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1Between(String value1, String value2) {
            addCriterion("REMARK1 between", value1, value2, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark1NotBetween(String value1, String value2) {
            addCriterion("REMARK1 not between", value1, value2, "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark2IsNull() {
            addCriterion("REMARK2 is null");
            return (Criteria) this;
        }

        public Criteria andRemark2IsNotNull() {
            addCriterion("REMARK2 is not null");
            return (Criteria) this;
        }

        public Criteria andRemark2EqualTo(String value) {
            addCriterion("REMARK2 =", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2NotEqualTo(String value) {
            addCriterion("REMARK2 <>", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2GreaterThan(String value) {
            addCriterion("REMARK2 >", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2GreaterThanOrEqualTo(String value) {
            addCriterion("REMARK2 >=", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2LessThan(String value) {
            addCriterion("REMARK2 <", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2LessThanOrEqualTo(String value) {
            addCriterion("REMARK2 <=", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2Like(String value) {
            addCriterion("REMARK2 like", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2NotLike(String value) {
            addCriterion("REMARK2 not like", value, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2In(List<String> values) {
            addCriterion("REMARK2 in", values, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2NotIn(List<String> values) {
            addCriterion("REMARK2 not in", values, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2Between(String value1, String value2) {
            addCriterion("REMARK2 between", value1, value2, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark2NotBetween(String value1, String value2) {
            addCriterion("REMARK2 not between", value1, value2, "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark3IsNull() {
            addCriterion("REMARK3 is null");
            return (Criteria) this;
        }

        public Criteria andRemark3IsNotNull() {
            addCriterion("REMARK3 is not null");
            return (Criteria) this;
        }

        public Criteria andRemark3EqualTo(String value) {
            addCriterion("REMARK3 =", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3NotEqualTo(String value) {
            addCriterion("REMARK3 <>", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3GreaterThan(String value) {
            addCriterion("REMARK3 >", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3GreaterThanOrEqualTo(String value) {
            addCriterion("REMARK3 >=", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3LessThan(String value) {
            addCriterion("REMARK3 <", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3LessThanOrEqualTo(String value) {
            addCriterion("REMARK3 <=", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3Like(String value) {
            addCriterion("REMARK3 like", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3NotLike(String value) {
            addCriterion("REMARK3 not like", value, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3In(List<String> values) {
            addCriterion("REMARK3 in", values, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3NotIn(List<String> values) {
            addCriterion("REMARK3 not in", values, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3Between(String value1, String value2) {
            addCriterion("REMARK3 between", value1, value2, "remark3");
            return (Criteria) this;
        }

        public Criteria andRemark3NotBetween(String value1, String value2) {
            addCriterion("REMARK3 not between", value1, value2, "remark3");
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

        public Criteria andReceiveTimeEqualTo(Date value) {
            addCriterionForJDBCDate("RECEIVE_TIME =", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeNotEqualTo(Date value) {
            addCriterionForJDBCDate("RECEIVE_TIME <>", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeGreaterThan(Date value) {
            addCriterionForJDBCDate("RECEIVE_TIME >", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("RECEIVE_TIME >=", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeLessThan(Date value) {
            addCriterionForJDBCDate("RECEIVE_TIME <", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("RECEIVE_TIME <=", value, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeIn(List<Date> values) {
            addCriterionForJDBCDate("RECEIVE_TIME in", values, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeNotIn(List<Date> values) {
            addCriterionForJDBCDate("RECEIVE_TIME not in", values, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("RECEIVE_TIME between", value1, value2, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andReceiveTimeNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("RECEIVE_TIME not between", value1, value2, "receiveTime");
            return (Criteria) this;
        }

        public Criteria andInvStatusIsNull() {
            addCriterion("INV_STATUS is null");
            return (Criteria) this;
        }

        public Criteria andInvStatusIsNotNull() {
            addCriterion("INV_STATUS is not null");
            return (Criteria) this;
        }

        public Criteria andInvStatusEqualTo(String value) {
            addCriterion("INV_STATUS =", value, "invStatus");
            return (Criteria) this;
        }

        public Criteria andInvStatusNotEqualTo(String value) {
            addCriterion("INV_STATUS <>", value, "invStatus");
            return (Criteria) this;
        }

        public Criteria andInvStatusGreaterThan(String value) {
            addCriterion("INV_STATUS >", value, "invStatus");
            return (Criteria) this;
        }

        public Criteria andInvStatusGreaterThanOrEqualTo(String value) {
            addCriterion("INV_STATUS >=", value, "invStatus");
            return (Criteria) this;
        }

        public Criteria andInvStatusLessThan(String value) {
            addCriterion("INV_STATUS <", value, "invStatus");
            return (Criteria) this;
        }

        public Criteria andInvStatusLessThanOrEqualTo(String value) {
            addCriterion("INV_STATUS <=", value, "invStatus");
            return (Criteria) this;
        }

        public Criteria andInvStatusLike(String value) {
            addCriterion("INV_STATUS like", value, "invStatus");
            return (Criteria) this;
        }

        public Criteria andInvStatusNotLike(String value) {
            addCriterion("INV_STATUS not like", value, "invStatus");
            return (Criteria) this;
        }

        public Criteria andInvStatusIn(List<String> values) {
            addCriterion("INV_STATUS in", values, "invStatus");
            return (Criteria) this;
        }

        public Criteria andInvStatusNotIn(List<String> values) {
            addCriterion("INV_STATUS not in", values, "invStatus");
            return (Criteria) this;
        }

        public Criteria andInvStatusBetween(String value1, String value2) {
            addCriterion("INV_STATUS between", value1, value2, "invStatus");
            return (Criteria) this;
        }

        public Criteria andInvStatusNotBetween(String value1, String value2) {
            addCriterion("INV_STATUS not between", value1, value2, "invStatus");
            return (Criteria) this;
        }

        public Criteria andInvTimeIsNull() {
            addCriterion("INV_TIME is null");
            return (Criteria) this;
        }

        public Criteria andInvTimeIsNotNull() {
            addCriterion("INV_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andInvTimeEqualTo(Date value) {
            addCriterionForJDBCDate("INV_TIME =", value, "invTime");
            return (Criteria) this;
        }

        public Criteria andInvTimeNotEqualTo(Date value) {
            addCriterionForJDBCDate("INV_TIME <>", value, "invTime");
            return (Criteria) this;
        }

        public Criteria andInvTimeGreaterThan(Date value) {
            addCriterionForJDBCDate("INV_TIME >", value, "invTime");
            return (Criteria) this;
        }

        public Criteria andInvTimeGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("INV_TIME >=", value, "invTime");
            return (Criteria) this;
        }

        public Criteria andInvTimeLessThan(Date value) {
            addCriterionForJDBCDate("INV_TIME <", value, "invTime");
            return (Criteria) this;
        }

        public Criteria andInvTimeLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("INV_TIME <=", value, "invTime");
            return (Criteria) this;
        }

        public Criteria andInvTimeIn(List<Date> values) {
            addCriterionForJDBCDate("INV_TIME in", values, "invTime");
            return (Criteria) this;
        }

        public Criteria andInvTimeNotIn(List<Date> values) {
            addCriterionForJDBCDate("INV_TIME not in", values, "invTime");
            return (Criteria) this;
        }

        public Criteria andInvTimeBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("INV_TIME between", value1, value2, "invTime");
            return (Criteria) this;
        }

        public Criteria andInvTimeNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("INV_TIME not between", value1, value2, "invTime");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidLikeInsensitive(String value) {
            addCriterion("upper(TASK_INV_SID) like", value.toUpperCase(), "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andIsCancelLikeInsensitive(String value) {
            addCriterion("upper(IS_CANCEL) like", value.toUpperCase(), "isCancel");
            return (Criteria) this;
        }

        public Criteria andFromCorpSidLikeInsensitive(String value) {
            addCriterion("upper(FROM_CORP_SID) like", value.toUpperCase(), "fromCorpSid");
            return (Criteria) this;
        }

        public Criteria andFromCorpNameLikeInsensitive(String value) {
            addCriterion("upper(FROM_CORP_NAME) like", value.toUpperCase(), "fromCorpName");
            return (Criteria) this;
        }

        public Criteria andToCorpSidLikeInsensitive(String value) {
            addCriterion("upper(TO_CORP_SID) like", value.toUpperCase(), "toCorpSid");
            return (Criteria) this;
        }

        public Criteria andToCorpNameLikeInsensitive(String value) {
            addCriterion("upper(TO_CORP_NAME) like", value.toUpperCase(), "toCorpName");
            return (Criteria) this;
        }

        public Criteria andRemark1LikeInsensitive(String value) {
            addCriterion("upper(REMARK1) like", value.toUpperCase(), "remark1");
            return (Criteria) this;
        }

        public Criteria andRemark2LikeInsensitive(String value) {
            addCriterion("upper(REMARK2) like", value.toUpperCase(), "remark2");
            return (Criteria) this;
        }

        public Criteria andRemark3LikeInsensitive(String value) {
            addCriterion("upper(REMARK3) like", value.toUpperCase(), "remark3");
            return (Criteria) this;
        }

        public Criteria andInvStatusLikeInsensitive(String value) {
            addCriterion("upper(INV_STATUS) like", value.toUpperCase(), "invStatus");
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