package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class GwmsTransportInvItemExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public GwmsTransportInvItemExample() {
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

        public Criteria andInvItemIdIsNull() {
            addCriterion("INV_ITEM_ID is null");
            return (Criteria) this;
        }

        public Criteria andInvItemIdIsNotNull() {
            addCriterion("INV_ITEM_ID is not null");
            return (Criteria) this;
        }

        public Criteria andInvItemIdEqualTo(BigDecimal value) {
            addCriterion("INV_ITEM_ID =", value, "invItemId");
            return (Criteria) this;
        }

        public Criteria andInvItemIdNotEqualTo(BigDecimal value) {
            addCriterion("INV_ITEM_ID <>", value, "invItemId");
            return (Criteria) this;
        }

        public Criteria andInvItemIdGreaterThan(BigDecimal value) {
            addCriterion("INV_ITEM_ID >", value, "invItemId");
            return (Criteria) this;
        }

        public Criteria andInvItemIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("INV_ITEM_ID >=", value, "invItemId");
            return (Criteria) this;
        }

        public Criteria andInvItemIdLessThan(BigDecimal value) {
            addCriterion("INV_ITEM_ID <", value, "invItemId");
            return (Criteria) this;
        }

        public Criteria andInvItemIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("INV_ITEM_ID <=", value, "invItemId");
            return (Criteria) this;
        }

        public Criteria andInvItemIdIn(List<BigDecimal> values) {
            addCriterion("INV_ITEM_ID in", values, "invItemId");
            return (Criteria) this;
        }

        public Criteria andInvItemIdNotIn(List<BigDecimal> values) {
            addCriterion("INV_ITEM_ID not in", values, "invItemId");
            return (Criteria) this;
        }

        public Criteria andInvItemIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("INV_ITEM_ID between", value1, value2, "invItemId");
            return (Criteria) this;
        }

        public Criteria andInvItemIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("INV_ITEM_ID not between", value1, value2, "invItemId");
            return (Criteria) this;
        }

        public Criteria andInvIdIsNull() {
            addCriterion("INV_ID is null");
            return (Criteria) this;
        }

        public Criteria andInvIdIsNotNull() {
            addCriterion("INV_ID is not null");
            return (Criteria) this;
        }

        public Criteria andInvIdEqualTo(BigDecimal value) {
            addCriterion("INV_ID =", value, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdNotEqualTo(BigDecimal value) {
            addCriterion("INV_ID <>", value, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdGreaterThan(BigDecimal value) {
            addCriterion("INV_ID >", value, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("INV_ID >=", value, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdLessThan(BigDecimal value) {
            addCriterion("INV_ID <", value, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("INV_ID <=", value, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdIn(List<BigDecimal> values) {
            addCriterion("INV_ID in", values, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdNotIn(List<BigDecimal> values) {
            addCriterion("INV_ID not in", values, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("INV_ID between", value1, value2, "invId");
            return (Criteria) this;
        }

        public Criteria andInvIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("INV_ID not between", value1, value2, "invId");
            return (Criteria) this;
        }

        public Criteria andTaskDetailIdIsNull() {
            addCriterion("TASK_DETAIL_ID is null");
            return (Criteria) this;
        }

        public Criteria andTaskDetailIdIsNotNull() {
            addCriterion("TASK_DETAIL_ID is not null");
            return (Criteria) this;
        }

        public Criteria andTaskDetailIdEqualTo(BigDecimal value) {
            addCriterion("TASK_DETAIL_ID =", value, "taskDetailId");
            return (Criteria) this;
        }

        public Criteria andTaskDetailIdNotEqualTo(BigDecimal value) {
            addCriterion("TASK_DETAIL_ID <>", value, "taskDetailId");
            return (Criteria) this;
        }

        public Criteria andTaskDetailIdGreaterThan(BigDecimal value) {
            addCriterion("TASK_DETAIL_ID >", value, "taskDetailId");
            return (Criteria) this;
        }

        public Criteria andTaskDetailIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("TASK_DETAIL_ID >=", value, "taskDetailId");
            return (Criteria) this;
        }

        public Criteria andTaskDetailIdLessThan(BigDecimal value) {
            addCriterion("TASK_DETAIL_ID <", value, "taskDetailId");
            return (Criteria) this;
        }

        public Criteria andTaskDetailIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("TASK_DETAIL_ID <=", value, "taskDetailId");
            return (Criteria) this;
        }

        public Criteria andTaskDetailIdIn(List<BigDecimal> values) {
            addCriterion("TASK_DETAIL_ID in", values, "taskDetailId");
            return (Criteria) this;
        }

        public Criteria andTaskDetailIdNotIn(List<BigDecimal> values) {
            addCriterion("TASK_DETAIL_ID not in", values, "taskDetailId");
            return (Criteria) this;
        }

        public Criteria andTaskDetailIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("TASK_DETAIL_ID between", value1, value2, "taskDetailId");
            return (Criteria) this;
        }

        public Criteria andTaskDetailIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("TASK_DETAIL_ID not between", value1, value2, "taskDetailId");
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

        public Criteria andTmsInvSidIsNull() {
            addCriterion("TMS_INV_SID is null");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidIsNotNull() {
            addCriterion("TMS_INV_SID is not null");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidEqualTo(String value) {
            addCriterion("TMS_INV_SID =", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidNotEqualTo(String value) {
            addCriterion("TMS_INV_SID <>", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidGreaterThan(String value) {
            addCriterion("TMS_INV_SID >", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidGreaterThanOrEqualTo(String value) {
            addCriterion("TMS_INV_SID >=", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidLessThan(String value) {
            addCriterion("TMS_INV_SID <", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidLessThanOrEqualTo(String value) {
            addCriterion("TMS_INV_SID <=", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidLike(String value) {
            addCriterion("TMS_INV_SID like", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidNotLike(String value) {
            addCriterion("TMS_INV_SID not like", value, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidIn(List<String> values) {
            addCriterion("TMS_INV_SID in", values, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidNotIn(List<String> values) {
            addCriterion("TMS_INV_SID not in", values, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidBetween(String value1, String value2) {
            addCriterion("TMS_INV_SID between", value1, value2, "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidNotBetween(String value1, String value2) {
            addCriterion("TMS_INV_SID not between", value1, value2, "tmsInvSid");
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

        public Criteria andFromStorSidIsNull() {
            addCriterion("FROM_STOR_SID is null");
            return (Criteria) this;
        }

        public Criteria andFromStorSidIsNotNull() {
            addCriterion("FROM_STOR_SID is not null");
            return (Criteria) this;
        }

        public Criteria andFromStorSidEqualTo(String value) {
            addCriterion("FROM_STOR_SID =", value, "fromStorSid");
            return (Criteria) this;
        }

        public Criteria andFromStorSidNotEqualTo(String value) {
            addCriterion("FROM_STOR_SID <>", value, "fromStorSid");
            return (Criteria) this;
        }

        public Criteria andFromStorSidGreaterThan(String value) {
            addCriterion("FROM_STOR_SID >", value, "fromStorSid");
            return (Criteria) this;
        }

        public Criteria andFromStorSidGreaterThanOrEqualTo(String value) {
            addCriterion("FROM_STOR_SID >=", value, "fromStorSid");
            return (Criteria) this;
        }

        public Criteria andFromStorSidLessThan(String value) {
            addCriterion("FROM_STOR_SID <", value, "fromStorSid");
            return (Criteria) this;
        }

        public Criteria andFromStorSidLessThanOrEqualTo(String value) {
            addCriterion("FROM_STOR_SID <=", value, "fromStorSid");
            return (Criteria) this;
        }

        public Criteria andFromStorSidLike(String value) {
            addCriterion("FROM_STOR_SID like", value, "fromStorSid");
            return (Criteria) this;
        }

        public Criteria andFromStorSidNotLike(String value) {
            addCriterion("FROM_STOR_SID not like", value, "fromStorSid");
            return (Criteria) this;
        }

        public Criteria andFromStorSidIn(List<String> values) {
            addCriterion("FROM_STOR_SID in", values, "fromStorSid");
            return (Criteria) this;
        }

        public Criteria andFromStorSidNotIn(List<String> values) {
            addCriterion("FROM_STOR_SID not in", values, "fromStorSid");
            return (Criteria) this;
        }

        public Criteria andFromStorSidBetween(String value1, String value2) {
            addCriterion("FROM_STOR_SID between", value1, value2, "fromStorSid");
            return (Criteria) this;
        }

        public Criteria andFromStorSidNotBetween(String value1, String value2) {
            addCriterion("FROM_STOR_SID not between", value1, value2, "fromStorSid");
            return (Criteria) this;
        }

        public Criteria andFromStorNameIsNull() {
            addCriterion("FROM_STOR_NAME is null");
            return (Criteria) this;
        }

        public Criteria andFromStorNameIsNotNull() {
            addCriterion("FROM_STOR_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andFromStorNameEqualTo(String value) {
            addCriterion("FROM_STOR_NAME =", value, "fromStorName");
            return (Criteria) this;
        }

        public Criteria andFromStorNameNotEqualTo(String value) {
            addCriterion("FROM_STOR_NAME <>", value, "fromStorName");
            return (Criteria) this;
        }

        public Criteria andFromStorNameGreaterThan(String value) {
            addCriterion("FROM_STOR_NAME >", value, "fromStorName");
            return (Criteria) this;
        }

        public Criteria andFromStorNameGreaterThanOrEqualTo(String value) {
            addCriterion("FROM_STOR_NAME >=", value, "fromStorName");
            return (Criteria) this;
        }

        public Criteria andFromStorNameLessThan(String value) {
            addCriterion("FROM_STOR_NAME <", value, "fromStorName");
            return (Criteria) this;
        }

        public Criteria andFromStorNameLessThanOrEqualTo(String value) {
            addCriterion("FROM_STOR_NAME <=", value, "fromStorName");
            return (Criteria) this;
        }

        public Criteria andFromStorNameLike(String value) {
            addCriterion("FROM_STOR_NAME like", value, "fromStorName");
            return (Criteria) this;
        }

        public Criteria andFromStorNameNotLike(String value) {
            addCriterion("FROM_STOR_NAME not like", value, "fromStorName");
            return (Criteria) this;
        }

        public Criteria andFromStorNameIn(List<String> values) {
            addCriterion("FROM_STOR_NAME in", values, "fromStorName");
            return (Criteria) this;
        }

        public Criteria andFromStorNameNotIn(List<String> values) {
            addCriterion("FROM_STOR_NAME not in", values, "fromStorName");
            return (Criteria) this;
        }

        public Criteria andFromStorNameBetween(String value1, String value2) {
            addCriterion("FROM_STOR_NAME between", value1, value2, "fromStorName");
            return (Criteria) this;
        }

        public Criteria andFromStorNameNotBetween(String value1, String value2) {
            addCriterion("FROM_STOR_NAME not between", value1, value2, "fromStorName");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidIsNull() {
            addCriterion("FROM_BUILDING_SID is null");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidIsNotNull() {
            addCriterion("FROM_BUILDING_SID is not null");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidEqualTo(String value) {
            addCriterion("FROM_BUILDING_SID =", value, "fromBuildingSid");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidNotEqualTo(String value) {
            addCriterion("FROM_BUILDING_SID <>", value, "fromBuildingSid");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidGreaterThan(String value) {
            addCriterion("FROM_BUILDING_SID >", value, "fromBuildingSid");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidGreaterThanOrEqualTo(String value) {
            addCriterion("FROM_BUILDING_SID >=", value, "fromBuildingSid");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidLessThan(String value) {
            addCriterion("FROM_BUILDING_SID <", value, "fromBuildingSid");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidLessThanOrEqualTo(String value) {
            addCriterion("FROM_BUILDING_SID <=", value, "fromBuildingSid");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidLike(String value) {
            addCriterion("FROM_BUILDING_SID like", value, "fromBuildingSid");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidNotLike(String value) {
            addCriterion("FROM_BUILDING_SID not like", value, "fromBuildingSid");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidIn(List<String> values) {
            addCriterion("FROM_BUILDING_SID in", values, "fromBuildingSid");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidNotIn(List<String> values) {
            addCriterion("FROM_BUILDING_SID not in", values, "fromBuildingSid");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidBetween(String value1, String value2) {
            addCriterion("FROM_BUILDING_SID between", value1, value2, "fromBuildingSid");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidNotBetween(String value1, String value2) {
            addCriterion("FROM_BUILDING_SID not between", value1, value2, "fromBuildingSid");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameIsNull() {
            addCriterion("FROM_BUILDING_NAME is null");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameIsNotNull() {
            addCriterion("FROM_BUILDING_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameEqualTo(String value) {
            addCriterion("FROM_BUILDING_NAME =", value, "fromBuildingName");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameNotEqualTo(String value) {
            addCriterion("FROM_BUILDING_NAME <>", value, "fromBuildingName");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameGreaterThan(String value) {
            addCriterion("FROM_BUILDING_NAME >", value, "fromBuildingName");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameGreaterThanOrEqualTo(String value) {
            addCriterion("FROM_BUILDING_NAME >=", value, "fromBuildingName");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameLessThan(String value) {
            addCriterion("FROM_BUILDING_NAME <", value, "fromBuildingName");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameLessThanOrEqualTo(String value) {
            addCriterion("FROM_BUILDING_NAME <=", value, "fromBuildingName");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameLike(String value) {
            addCriterion("FROM_BUILDING_NAME like", value, "fromBuildingName");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameNotLike(String value) {
            addCriterion("FROM_BUILDING_NAME not like", value, "fromBuildingName");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameIn(List<String> values) {
            addCriterion("FROM_BUILDING_NAME in", values, "fromBuildingName");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameNotIn(List<String> values) {
            addCriterion("FROM_BUILDING_NAME not in", values, "fromBuildingName");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameBetween(String value1, String value2) {
            addCriterion("FROM_BUILDING_NAME between", value1, value2, "fromBuildingName");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameNotBetween(String value1, String value2) {
            addCriterion("FROM_BUILDING_NAME not between", value1, value2, "fromBuildingName");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeIsNull() {
            addCriterion("MATERIAL_CODE is null");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeIsNotNull() {
            addCriterion("MATERIAL_CODE is not null");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeEqualTo(String value) {
            addCriterion("MATERIAL_CODE =", value, "materialCode");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeNotEqualTo(String value) {
            addCriterion("MATERIAL_CODE <>", value, "materialCode");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeGreaterThan(String value) {
            addCriterion("MATERIAL_CODE >", value, "materialCode");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeGreaterThanOrEqualTo(String value) {
            addCriterion("MATERIAL_CODE >=", value, "materialCode");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeLessThan(String value) {
            addCriterion("MATERIAL_CODE <", value, "materialCode");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeLessThanOrEqualTo(String value) {
            addCriterion("MATERIAL_CODE <=", value, "materialCode");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeLike(String value) {
            addCriterion("MATERIAL_CODE like", value, "materialCode");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeNotLike(String value) {
            addCriterion("MATERIAL_CODE not like", value, "materialCode");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeIn(List<String> values) {
            addCriterion("MATERIAL_CODE in", values, "materialCode");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeNotIn(List<String> values) {
            addCriterion("MATERIAL_CODE not in", values, "materialCode");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeBetween(String value1, String value2) {
            addCriterion("MATERIAL_CODE between", value1, value2, "materialCode");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeNotBetween(String value1, String value2) {
            addCriterion("MATERIAL_CODE not between", value1, value2, "materialCode");
            return (Criteria) this;
        }

        public Criteria andMaterialNameIsNull() {
            addCriterion("MATERIAL_NAME is null");
            return (Criteria) this;
        }

        public Criteria andMaterialNameIsNotNull() {
            addCriterion("MATERIAL_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andMaterialNameEqualTo(String value) {
            addCriterion("MATERIAL_NAME =", value, "materialName");
            return (Criteria) this;
        }

        public Criteria andMaterialNameNotEqualTo(String value) {
            addCriterion("MATERIAL_NAME <>", value, "materialName");
            return (Criteria) this;
        }

        public Criteria andMaterialNameGreaterThan(String value) {
            addCriterion("MATERIAL_NAME >", value, "materialName");
            return (Criteria) this;
        }

        public Criteria andMaterialNameGreaterThanOrEqualTo(String value) {
            addCriterion("MATERIAL_NAME >=", value, "materialName");
            return (Criteria) this;
        }

        public Criteria andMaterialNameLessThan(String value) {
            addCriterion("MATERIAL_NAME <", value, "materialName");
            return (Criteria) this;
        }

        public Criteria andMaterialNameLessThanOrEqualTo(String value) {
            addCriterion("MATERIAL_NAME <=", value, "materialName");
            return (Criteria) this;
        }

        public Criteria andMaterialNameLike(String value) {
            addCriterion("MATERIAL_NAME like", value, "materialName");
            return (Criteria) this;
        }

        public Criteria andMaterialNameNotLike(String value) {
            addCriterion("MATERIAL_NAME not like", value, "materialName");
            return (Criteria) this;
        }

        public Criteria andMaterialNameIn(List<String> values) {
            addCriterion("MATERIAL_NAME in", values, "materialName");
            return (Criteria) this;
        }

        public Criteria andMaterialNameNotIn(List<String> values) {
            addCriterion("MATERIAL_NAME not in", values, "materialName");
            return (Criteria) this;
        }

        public Criteria andMaterialNameBetween(String value1, String value2) {
            addCriterion("MATERIAL_NAME between", value1, value2, "materialName");
            return (Criteria) this;
        }

        public Criteria andMaterialNameNotBetween(String value1, String value2) {
            addCriterion("MATERIAL_NAME not between", value1, value2, "materialName");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchIsNull() {
            addCriterion("MATERIAL_BATCH is null");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchIsNotNull() {
            addCriterion("MATERIAL_BATCH is not null");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchEqualTo(String value) {
            addCriterion("MATERIAL_BATCH =", value, "materialBatch");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchNotEqualTo(String value) {
            addCriterion("MATERIAL_BATCH <>", value, "materialBatch");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchGreaterThan(String value) {
            addCriterion("MATERIAL_BATCH >", value, "materialBatch");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchGreaterThanOrEqualTo(String value) {
            addCriterion("MATERIAL_BATCH >=", value, "materialBatch");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchLessThan(String value) {
            addCriterion("MATERIAL_BATCH <", value, "materialBatch");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchLessThanOrEqualTo(String value) {
            addCriterion("MATERIAL_BATCH <=", value, "materialBatch");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchLike(String value) {
            addCriterion("MATERIAL_BATCH like", value, "materialBatch");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchNotLike(String value) {
            addCriterion("MATERIAL_BATCH not like", value, "materialBatch");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchIn(List<String> values) {
            addCriterion("MATERIAL_BATCH in", values, "materialBatch");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchNotIn(List<String> values) {
            addCriterion("MATERIAL_BATCH not in", values, "materialBatch");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchBetween(String value1, String value2) {
            addCriterion("MATERIAL_BATCH between", value1, value2, "materialBatch");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchNotBetween(String value1, String value2) {
            addCriterion("MATERIAL_BATCH not between", value1, value2, "materialBatch");
            return (Criteria) this;
        }

        public Criteria andSupplierSidIsNull() {
            addCriterion("SUPPLIER_SID is null");
            return (Criteria) this;
        }

        public Criteria andSupplierSidIsNotNull() {
            addCriterion("SUPPLIER_SID is not null");
            return (Criteria) this;
        }

        public Criteria andSupplierSidEqualTo(String value) {
            addCriterion("SUPPLIER_SID =", value, "supplierSid");
            return (Criteria) this;
        }

        public Criteria andSupplierSidNotEqualTo(String value) {
            addCriterion("SUPPLIER_SID <>", value, "supplierSid");
            return (Criteria) this;
        }

        public Criteria andSupplierSidGreaterThan(String value) {
            addCriterion("SUPPLIER_SID >", value, "supplierSid");
            return (Criteria) this;
        }

        public Criteria andSupplierSidGreaterThanOrEqualTo(String value) {
            addCriterion("SUPPLIER_SID >=", value, "supplierSid");
            return (Criteria) this;
        }

        public Criteria andSupplierSidLessThan(String value) {
            addCriterion("SUPPLIER_SID <", value, "supplierSid");
            return (Criteria) this;
        }

        public Criteria andSupplierSidLessThanOrEqualTo(String value) {
            addCriterion("SUPPLIER_SID <=", value, "supplierSid");
            return (Criteria) this;
        }

        public Criteria andSupplierSidLike(String value) {
            addCriterion("SUPPLIER_SID like", value, "supplierSid");
            return (Criteria) this;
        }

        public Criteria andSupplierSidNotLike(String value) {
            addCriterion("SUPPLIER_SID not like", value, "supplierSid");
            return (Criteria) this;
        }

        public Criteria andSupplierSidIn(List<String> values) {
            addCriterion("SUPPLIER_SID in", values, "supplierSid");
            return (Criteria) this;
        }

        public Criteria andSupplierSidNotIn(List<String> values) {
            addCriterion("SUPPLIER_SID not in", values, "supplierSid");
            return (Criteria) this;
        }

        public Criteria andSupplierSidBetween(String value1, String value2) {
            addCriterion("SUPPLIER_SID between", value1, value2, "supplierSid");
            return (Criteria) this;
        }

        public Criteria andSupplierSidNotBetween(String value1, String value2) {
            addCriterion("SUPPLIER_SID not between", value1, value2, "supplierSid");
            return (Criteria) this;
        }

        public Criteria andQuantityIsNull() {
            addCriterion("QUANTITY is null");
            return (Criteria) this;
        }

        public Criteria andQuantityIsNotNull() {
            addCriterion("QUANTITY is not null");
            return (Criteria) this;
        }

        public Criteria andQuantityEqualTo(Double value) {
            addCriterion("QUANTITY =", value, "quantity");
            return (Criteria) this;
        }

        public Criteria andQuantityNotEqualTo(Double value) {
            addCriterion("QUANTITY <>", value, "quantity");
            return (Criteria) this;
        }

        public Criteria andQuantityGreaterThan(Double value) {
            addCriterion("QUANTITY >", value, "quantity");
            return (Criteria) this;
        }

        public Criteria andQuantityGreaterThanOrEqualTo(Double value) {
            addCriterion("QUANTITY >=", value, "quantity");
            return (Criteria) this;
        }

        public Criteria andQuantityLessThan(Double value) {
            addCriterion("QUANTITY <", value, "quantity");
            return (Criteria) this;
        }

        public Criteria andQuantityLessThanOrEqualTo(Double value) {
            addCriterion("QUANTITY <=", value, "quantity");
            return (Criteria) this;
        }

        public Criteria andQuantityIn(List<Double> values) {
            addCriterion("QUANTITY in", values, "quantity");
            return (Criteria) this;
        }

        public Criteria andQuantityNotIn(List<Double> values) {
            addCriterion("QUANTITY not in", values, "quantity");
            return (Criteria) this;
        }

        public Criteria andQuantityBetween(Double value1, Double value2) {
            addCriterion("QUANTITY between", value1, value2, "quantity");
            return (Criteria) this;
        }

        public Criteria andQuantityNotBetween(Double value1, Double value2) {
            addCriterion("QUANTITY not between", value1, value2, "quantity");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitIsNull() {
            addCriterion("QUANTITY_UNIT is null");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitIsNotNull() {
            addCriterion("QUANTITY_UNIT is not null");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitEqualTo(String value) {
            addCriterion("QUANTITY_UNIT =", value, "quantityUnit");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitNotEqualTo(String value) {
            addCriterion("QUANTITY_UNIT <>", value, "quantityUnit");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitGreaterThan(String value) {
            addCriterion("QUANTITY_UNIT >", value, "quantityUnit");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitGreaterThanOrEqualTo(String value) {
            addCriterion("QUANTITY_UNIT >=", value, "quantityUnit");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitLessThan(String value) {
            addCriterion("QUANTITY_UNIT <", value, "quantityUnit");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitLessThanOrEqualTo(String value) {
            addCriterion("QUANTITY_UNIT <=", value, "quantityUnit");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitLike(String value) {
            addCriterion("QUANTITY_UNIT like", value, "quantityUnit");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitNotLike(String value) {
            addCriterion("QUANTITY_UNIT not like", value, "quantityUnit");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitIn(List<String> values) {
            addCriterion("QUANTITY_UNIT in", values, "quantityUnit");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitNotIn(List<String> values) {
            addCriterion("QUANTITY_UNIT not in", values, "quantityUnit");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitBetween(String value1, String value2) {
            addCriterion("QUANTITY_UNIT between", value1, value2, "quantityUnit");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitNotBetween(String value1, String value2) {
            addCriterion("QUANTITY_UNIT not between", value1, value2, "quantityUnit");
            return (Criteria) this;
        }

        public Criteria andQuantity2IsNull() {
            addCriterion("QUANTITY2 is null");
            return (Criteria) this;
        }

        public Criteria andQuantity2IsNotNull() {
            addCriterion("QUANTITY2 is not null");
            return (Criteria) this;
        }

        public Criteria andQuantity2EqualTo(Double value) {
            addCriterion("QUANTITY2 =", value, "quantity2");
            return (Criteria) this;
        }

        public Criteria andQuantity2NotEqualTo(Double value) {
            addCriterion("QUANTITY2 <>", value, "quantity2");
            return (Criteria) this;
        }

        public Criteria andQuantity2GreaterThan(Double value) {
            addCriterion("QUANTITY2 >", value, "quantity2");
            return (Criteria) this;
        }

        public Criteria andQuantity2GreaterThanOrEqualTo(Double value) {
            addCriterion("QUANTITY2 >=", value, "quantity2");
            return (Criteria) this;
        }

        public Criteria andQuantity2LessThan(Double value) {
            addCriterion("QUANTITY2 <", value, "quantity2");
            return (Criteria) this;
        }

        public Criteria andQuantity2LessThanOrEqualTo(Double value) {
            addCriterion("QUANTITY2 <=", value, "quantity2");
            return (Criteria) this;
        }

        public Criteria andQuantity2In(List<Double> values) {
            addCriterion("QUANTITY2 in", values, "quantity2");
            return (Criteria) this;
        }

        public Criteria andQuantity2NotIn(List<Double> values) {
            addCriterion("QUANTITY2 not in", values, "quantity2");
            return (Criteria) this;
        }

        public Criteria andQuantity2Between(Double value1, Double value2) {
            addCriterion("QUANTITY2 between", value1, value2, "quantity2");
            return (Criteria) this;
        }

        public Criteria andQuantity2NotBetween(Double value1, Double value2) {
            addCriterion("QUANTITY2 not between", value1, value2, "quantity2");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2IsNull() {
            addCriterion("QUANTITY_UNIT2 is null");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2IsNotNull() {
            addCriterion("QUANTITY_UNIT2 is not null");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2EqualTo(String value) {
            addCriterion("QUANTITY_UNIT2 =", value, "quantityUnit2");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2NotEqualTo(String value) {
            addCriterion("QUANTITY_UNIT2 <>", value, "quantityUnit2");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2GreaterThan(String value) {
            addCriterion("QUANTITY_UNIT2 >", value, "quantityUnit2");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2GreaterThanOrEqualTo(String value) {
            addCriterion("QUANTITY_UNIT2 >=", value, "quantityUnit2");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2LessThan(String value) {
            addCriterion("QUANTITY_UNIT2 <", value, "quantityUnit2");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2LessThanOrEqualTo(String value) {
            addCriterion("QUANTITY_UNIT2 <=", value, "quantityUnit2");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2Like(String value) {
            addCriterion("QUANTITY_UNIT2 like", value, "quantityUnit2");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2NotLike(String value) {
            addCriterion("QUANTITY_UNIT2 not like", value, "quantityUnit2");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2In(List<String> values) {
            addCriterion("QUANTITY_UNIT2 in", values, "quantityUnit2");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2NotIn(List<String> values) {
            addCriterion("QUANTITY_UNIT2 not in", values, "quantityUnit2");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2Between(String value1, String value2) {
            addCriterion("QUANTITY_UNIT2 between", value1, value2, "quantityUnit2");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2NotBetween(String value1, String value2) {
            addCriterion("QUANTITY_UNIT2 not between", value1, value2, "quantityUnit2");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeIsNull() {
            addCriterion("CONFIRM_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeIsNotNull() {
            addCriterion("CONFIRM_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeEqualTo(String value) {
            addCriterion("CONFIRM_TYPE =", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeNotEqualTo(String value) {
            addCriterion("CONFIRM_TYPE <>", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeGreaterThan(String value) {
            addCriterion("CONFIRM_TYPE >", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeGreaterThanOrEqualTo(String value) {
            addCriterion("CONFIRM_TYPE >=", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeLessThan(String value) {
            addCriterion("CONFIRM_TYPE <", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeLessThanOrEqualTo(String value) {
            addCriterion("CONFIRM_TYPE <=", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeLike(String value) {
            addCriterion("CONFIRM_TYPE like", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeNotLike(String value) {
            addCriterion("CONFIRM_TYPE not like", value, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeIn(List<String> values) {
            addCriterion("CONFIRM_TYPE in", values, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeNotIn(List<String> values) {
            addCriterion("CONFIRM_TYPE not in", values, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeBetween(String value1, String value2) {
            addCriterion("CONFIRM_TYPE between", value1, value2, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeNotBetween(String value1, String value2) {
            addCriterion("CONFIRM_TYPE not between", value1, value2, "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmDateIsNull() {
            addCriterion("CONFIRM_DATE is null");
            return (Criteria) this;
        }

        public Criteria andConfirmDateIsNotNull() {
            addCriterion("CONFIRM_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andConfirmDateEqualTo(String value) {
            addCriterion("CONFIRM_DATE =", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateNotEqualTo(String value) {
            addCriterion("CONFIRM_DATE <>", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateGreaterThan(String value) {
            addCriterion("CONFIRM_DATE >", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateGreaterThanOrEqualTo(String value) {
            addCriterion("CONFIRM_DATE >=", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateLessThan(String value) {
            addCriterion("CONFIRM_DATE <", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateLessThanOrEqualTo(String value) {
            addCriterion("CONFIRM_DATE <=", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateLike(String value) {
            addCriterion("CONFIRM_DATE like", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateNotLike(String value) {
            addCriterion("CONFIRM_DATE not like", value, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateIn(List<String> values) {
            addCriterion("CONFIRM_DATE in", values, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateNotIn(List<String> values) {
            addCriterion("CONFIRM_DATE not in", values, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateBetween(String value1, String value2) {
            addCriterion("CONFIRM_DATE between", value1, value2, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andConfirmDateNotBetween(String value1, String value2) {
            addCriterion("CONFIRM_DATE not between", value1, value2, "confirmDate");
            return (Criteria) this;
        }

        public Criteria andRemark11IsNull() {
            addCriterion("REMARK11 is null");
            return (Criteria) this;
        }

        public Criteria andRemark11IsNotNull() {
            addCriterion("REMARK11 is not null");
            return (Criteria) this;
        }

        public Criteria andRemark11EqualTo(String value) {
            addCriterion("REMARK11 =", value, "remark11");
            return (Criteria) this;
        }

        public Criteria andRemark11NotEqualTo(String value) {
            addCriterion("REMARK11 <>", value, "remark11");
            return (Criteria) this;
        }

        public Criteria andRemark11GreaterThan(String value) {
            addCriterion("REMARK11 >", value, "remark11");
            return (Criteria) this;
        }

        public Criteria andRemark11GreaterThanOrEqualTo(String value) {
            addCriterion("REMARK11 >=", value, "remark11");
            return (Criteria) this;
        }

        public Criteria andRemark11LessThan(String value) {
            addCriterion("REMARK11 <", value, "remark11");
            return (Criteria) this;
        }

        public Criteria andRemark11LessThanOrEqualTo(String value) {
            addCriterion("REMARK11 <=", value, "remark11");
            return (Criteria) this;
        }

        public Criteria andRemark11Like(String value) {
            addCriterion("REMARK11 like", value, "remark11");
            return (Criteria) this;
        }

        public Criteria andRemark11NotLike(String value) {
            addCriterion("REMARK11 not like", value, "remark11");
            return (Criteria) this;
        }

        public Criteria andRemark11In(List<String> values) {
            addCriterion("REMARK11 in", values, "remark11");
            return (Criteria) this;
        }

        public Criteria andRemark11NotIn(List<String> values) {
            addCriterion("REMARK11 not in", values, "remark11");
            return (Criteria) this;
        }

        public Criteria andRemark11Between(String value1, String value2) {
            addCriterion("REMARK11 between", value1, value2, "remark11");
            return (Criteria) this;
        }

        public Criteria andRemark11NotBetween(String value1, String value2) {
            addCriterion("REMARK11 not between", value1, value2, "remark11");
            return (Criteria) this;
        }

        public Criteria andRemark12IsNull() {
            addCriterion("REMARK12 is null");
            return (Criteria) this;
        }

        public Criteria andRemark12IsNotNull() {
            addCriterion("REMARK12 is not null");
            return (Criteria) this;
        }

        public Criteria andRemark12EqualTo(String value) {
            addCriterion("REMARK12 =", value, "remark12");
            return (Criteria) this;
        }

        public Criteria andRemark12NotEqualTo(String value) {
            addCriterion("REMARK12 <>", value, "remark12");
            return (Criteria) this;
        }

        public Criteria andRemark12GreaterThan(String value) {
            addCriterion("REMARK12 >", value, "remark12");
            return (Criteria) this;
        }

        public Criteria andRemark12GreaterThanOrEqualTo(String value) {
            addCriterion("REMARK12 >=", value, "remark12");
            return (Criteria) this;
        }

        public Criteria andRemark12LessThan(String value) {
            addCriterion("REMARK12 <", value, "remark12");
            return (Criteria) this;
        }

        public Criteria andRemark12LessThanOrEqualTo(String value) {
            addCriterion("REMARK12 <=", value, "remark12");
            return (Criteria) this;
        }

        public Criteria andRemark12Like(String value) {
            addCriterion("REMARK12 like", value, "remark12");
            return (Criteria) this;
        }

        public Criteria andRemark12NotLike(String value) {
            addCriterion("REMARK12 not like", value, "remark12");
            return (Criteria) this;
        }

        public Criteria andRemark12In(List<String> values) {
            addCriterion("REMARK12 in", values, "remark12");
            return (Criteria) this;
        }

        public Criteria andRemark12NotIn(List<String> values) {
            addCriterion("REMARK12 not in", values, "remark12");
            return (Criteria) this;
        }

        public Criteria andRemark12Between(String value1, String value2) {
            addCriterion("REMARK12 between", value1, value2, "remark12");
            return (Criteria) this;
        }

        public Criteria andRemark12NotBetween(String value1, String value2) {
            addCriterion("REMARK12 not between", value1, value2, "remark12");
            return (Criteria) this;
        }

        public Criteria andRemark13IsNull() {
            addCriterion("REMARK13 is null");
            return (Criteria) this;
        }

        public Criteria andRemark13IsNotNull() {
            addCriterion("REMARK13 is not null");
            return (Criteria) this;
        }

        public Criteria andRemark13EqualTo(String value) {
            addCriterion("REMARK13 =", value, "remark13");
            return (Criteria) this;
        }

        public Criteria andRemark13NotEqualTo(String value) {
            addCriterion("REMARK13 <>", value, "remark13");
            return (Criteria) this;
        }

        public Criteria andRemark13GreaterThan(String value) {
            addCriterion("REMARK13 >", value, "remark13");
            return (Criteria) this;
        }

        public Criteria andRemark13GreaterThanOrEqualTo(String value) {
            addCriterion("REMARK13 >=", value, "remark13");
            return (Criteria) this;
        }

        public Criteria andRemark13LessThan(String value) {
            addCriterion("REMARK13 <", value, "remark13");
            return (Criteria) this;
        }

        public Criteria andRemark13LessThanOrEqualTo(String value) {
            addCriterion("REMARK13 <=", value, "remark13");
            return (Criteria) this;
        }

        public Criteria andRemark13Like(String value) {
            addCriterion("REMARK13 like", value, "remark13");
            return (Criteria) this;
        }

        public Criteria andRemark13NotLike(String value) {
            addCriterion("REMARK13 not like", value, "remark13");
            return (Criteria) this;
        }

        public Criteria andRemark13In(List<String> values) {
            addCriterion("REMARK13 in", values, "remark13");
            return (Criteria) this;
        }

        public Criteria andRemark13NotIn(List<String> values) {
            addCriterion("REMARK13 not in", values, "remark13");
            return (Criteria) this;
        }

        public Criteria andRemark13Between(String value1, String value2) {
            addCriterion("REMARK13 between", value1, value2, "remark13");
            return (Criteria) this;
        }

        public Criteria andRemark13NotBetween(String value1, String value2) {
            addCriterion("REMARK13 not between", value1, value2, "remark13");
            return (Criteria) this;
        }

        public Criteria andInvDateIsNull() {
            addCriterion("INV_DATE is null");
            return (Criteria) this;
        }

        public Criteria andInvDateIsNotNull() {
            addCriterion("INV_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andInvDateEqualTo(Date value) {
            addCriterionForJDBCDate("INV_DATE =", value, "invDate");
            return (Criteria) this;
        }

        public Criteria andInvDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("INV_DATE <>", value, "invDate");
            return (Criteria) this;
        }

        public Criteria andInvDateGreaterThan(Date value) {
            addCriterionForJDBCDate("INV_DATE >", value, "invDate");
            return (Criteria) this;
        }

        public Criteria andInvDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("INV_DATE >=", value, "invDate");
            return (Criteria) this;
        }

        public Criteria andInvDateLessThan(Date value) {
            addCriterionForJDBCDate("INV_DATE <", value, "invDate");
            return (Criteria) this;
        }

        public Criteria andInvDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("INV_DATE <=", value, "invDate");
            return (Criteria) this;
        }

        public Criteria andInvDateIn(List<Date> values) {
            addCriterionForJDBCDate("INV_DATE in", values, "invDate");
            return (Criteria) this;
        }

        public Criteria andInvDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("INV_DATE not in", values, "invDate");
            return (Criteria) this;
        }

        public Criteria andInvDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("INV_DATE between", value1, value2, "invDate");
            return (Criteria) this;
        }

        public Criteria andInvDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("INV_DATE not between", value1, value2, "invDate");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameIsNull() {
            addCriterion("EMPLOYEE_NAME is null");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameIsNotNull() {
            addCriterion("EMPLOYEE_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameEqualTo(String value) {
            addCriterion("EMPLOYEE_NAME =", value, "employeeName");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameNotEqualTo(String value) {
            addCriterion("EMPLOYEE_NAME <>", value, "employeeName");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameGreaterThan(String value) {
            addCriterion("EMPLOYEE_NAME >", value, "employeeName");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameGreaterThanOrEqualTo(String value) {
            addCriterion("EMPLOYEE_NAME >=", value, "employeeName");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameLessThan(String value) {
            addCriterion("EMPLOYEE_NAME <", value, "employeeName");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameLessThanOrEqualTo(String value) {
            addCriterion("EMPLOYEE_NAME <=", value, "employeeName");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameLike(String value) {
            addCriterion("EMPLOYEE_NAME like", value, "employeeName");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameNotLike(String value) {
            addCriterion("EMPLOYEE_NAME not like", value, "employeeName");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameIn(List<String> values) {
            addCriterion("EMPLOYEE_NAME in", values, "employeeName");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameNotIn(List<String> values) {
            addCriterion("EMPLOYEE_NAME not in", values, "employeeName");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameBetween(String value1, String value2) {
            addCriterion("EMPLOYEE_NAME between", value1, value2, "employeeName");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameNotBetween(String value1, String value2) {
            addCriterion("EMPLOYEE_NAME not between", value1, value2, "employeeName");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidLikeInsensitive(String value) {
            addCriterion("upper(TASK_INV_SID) like", value.toUpperCase(), "taskInvSid");
            return (Criteria) this;
        }

        public Criteria andTmsInvSidLikeInsensitive(String value) {
            addCriterion("upper(TMS_INV_SID) like", value.toUpperCase(), "tmsInvSid");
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

        public Criteria andFromStorSidLikeInsensitive(String value) {
            addCriterion("upper(FROM_STOR_SID) like", value.toUpperCase(), "fromStorSid");
            return (Criteria) this;
        }

        public Criteria andFromStorNameLikeInsensitive(String value) {
            addCriterion("upper(FROM_STOR_NAME) like", value.toUpperCase(), "fromStorName");
            return (Criteria) this;
        }

        public Criteria andFromBuildingSidLikeInsensitive(String value) {
            addCriterion("upper(FROM_BUILDING_SID) like", value.toUpperCase(), "fromBuildingSid");
            return (Criteria) this;
        }

        public Criteria andFromBuildingNameLikeInsensitive(String value) {
            addCriterion("upper(FROM_BUILDING_NAME) like", value.toUpperCase(), "fromBuildingName");
            return (Criteria) this;
        }

        public Criteria andMaterialCodeLikeInsensitive(String value) {
            addCriterion("upper(MATERIAL_CODE) like", value.toUpperCase(), "materialCode");
            return (Criteria) this;
        }

        public Criteria andMaterialNameLikeInsensitive(String value) {
            addCriterion("upper(MATERIAL_NAME) like", value.toUpperCase(), "materialName");
            return (Criteria) this;
        }

        public Criteria andMaterialBatchLikeInsensitive(String value) {
            addCriterion("upper(MATERIAL_BATCH) like", value.toUpperCase(), "materialBatch");
            return (Criteria) this;
        }

        public Criteria andSupplierSidLikeInsensitive(String value) {
            addCriterion("upper(SUPPLIER_SID) like", value.toUpperCase(), "supplierSid");
            return (Criteria) this;
        }

        public Criteria andQuantityUnitLikeInsensitive(String value) {
            addCriterion("upper(QUANTITY_UNIT) like", value.toUpperCase(), "quantityUnit");
            return (Criteria) this;
        }

        public Criteria andQuantityUnit2LikeInsensitive(String value) {
            addCriterion("upper(QUANTITY_UNIT2) like", value.toUpperCase(), "quantityUnit2");
            return (Criteria) this;
        }

        public Criteria andConfirmTypeLikeInsensitive(String value) {
            addCriterion("upper(CONFIRM_TYPE) like", value.toUpperCase(), "confirmType");
            return (Criteria) this;
        }

        public Criteria andConfirmDateLikeInsensitive(String value) {
            addCriterion("upper(CONFIRM_DATE) like", value.toUpperCase(), "confirmDate");
            return (Criteria) this;
        }

        public Criteria andRemark11LikeInsensitive(String value) {
            addCriterion("upper(REMARK11) like", value.toUpperCase(), "remark11");
            return (Criteria) this;
        }

        public Criteria andRemark12LikeInsensitive(String value) {
            addCriterion("upper(REMARK12) like", value.toUpperCase(), "remark12");
            return (Criteria) this;
        }

        public Criteria andRemark13LikeInsensitive(String value) {
            addCriterion("upper(REMARK13) like", value.toUpperCase(), "remark13");
            return (Criteria) this;
        }

        public Criteria andEmployeeNameLikeInsensitive(String value) {
            addCriterion("upper(EMPLOYEE_NAME) like", value.toUpperCase(), "employeeName");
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