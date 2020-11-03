package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class GwmsTransportTaskDetailExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public GwmsTransportTaskDetailExample() {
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

        public Criteria andDlvCorpSidIsNull() {
            addCriterion("DLV_CORP_SID is null");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidIsNotNull() {
            addCriterion("DLV_CORP_SID is not null");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidEqualTo(String value) {
            addCriterion("DLV_CORP_SID =", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidNotEqualTo(String value) {
            addCriterion("DLV_CORP_SID <>", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidGreaterThan(String value) {
            addCriterion("DLV_CORP_SID >", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidGreaterThanOrEqualTo(String value) {
            addCriterion("DLV_CORP_SID >=", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidLessThan(String value) {
            addCriterion("DLV_CORP_SID <", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidLessThanOrEqualTo(String value) {
            addCriterion("DLV_CORP_SID <=", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidLike(String value) {
            addCriterion("DLV_CORP_SID like", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidNotLike(String value) {
            addCriterion("DLV_CORP_SID not like", value, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidIn(List<String> values) {
            addCriterion("DLV_CORP_SID in", values, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidNotIn(List<String> values) {
            addCriterion("DLV_CORP_SID not in", values, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidBetween(String value1, String value2) {
            addCriterion("DLV_CORP_SID between", value1, value2, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidNotBetween(String value1, String value2) {
            addCriterion("DLV_CORP_SID not between", value1, value2, "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameIsNull() {
            addCriterion("DLV_CORP_NAME is null");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameIsNotNull() {
            addCriterion("DLV_CORP_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameEqualTo(String value) {
            addCriterion("DLV_CORP_NAME =", value, "dlvCorpName");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameNotEqualTo(String value) {
            addCriterion("DLV_CORP_NAME <>", value, "dlvCorpName");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameGreaterThan(String value) {
            addCriterion("DLV_CORP_NAME >", value, "dlvCorpName");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameGreaterThanOrEqualTo(String value) {
            addCriterion("DLV_CORP_NAME >=", value, "dlvCorpName");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameLessThan(String value) {
            addCriterion("DLV_CORP_NAME <", value, "dlvCorpName");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameLessThanOrEqualTo(String value) {
            addCriterion("DLV_CORP_NAME <=", value, "dlvCorpName");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameLike(String value) {
            addCriterion("DLV_CORP_NAME like", value, "dlvCorpName");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameNotLike(String value) {
            addCriterion("DLV_CORP_NAME not like", value, "dlvCorpName");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameIn(List<String> values) {
            addCriterion("DLV_CORP_NAME in", values, "dlvCorpName");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameNotIn(List<String> values) {
            addCriterion("DLV_CORP_NAME not in", values, "dlvCorpName");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameBetween(String value1, String value2) {
            addCriterion("DLV_CORP_NAME between", value1, value2, "dlvCorpName");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameNotBetween(String value1, String value2) {
            addCriterion("DLV_CORP_NAME not between", value1, value2, "dlvCorpName");
            return (Criteria) this;
        }

        public Criteria andCreateDateIsNull() {
            addCriterion("CREATE_DATE is null");
            return (Criteria) this;
        }

        public Criteria andCreateDateIsNotNull() {
            addCriterion("CREATE_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andCreateDateEqualTo(Date value) {
            addCriterionForJDBCDate("CREATE_DATE =", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("CREATE_DATE <>", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateGreaterThan(Date value) {
            addCriterionForJDBCDate("CREATE_DATE >", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("CREATE_DATE >=", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateLessThan(Date value) {
            addCriterionForJDBCDate("CREATE_DATE <", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("CREATE_DATE <=", value, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateIn(List<Date> values) {
            addCriterionForJDBCDate("CREATE_DATE in", values, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("CREATE_DATE not in", values, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("CREATE_DATE between", value1, value2, "createDate");
            return (Criteria) this;
        }

        public Criteria andCreateDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("CREATE_DATE not between", value1, value2, "createDate");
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

        public Criteria andDeliverDateIsNull() {
            addCriterion("DELIVER_DATE is null");
            return (Criteria) this;
        }

        public Criteria andDeliverDateIsNotNull() {
            addCriterion("DELIVER_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andDeliverDateEqualTo(String value) {
            addCriterion("DELIVER_DATE =", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateNotEqualTo(String value) {
            addCriterion("DELIVER_DATE <>", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateGreaterThan(String value) {
            addCriterion("DELIVER_DATE >", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateGreaterThanOrEqualTo(String value) {
            addCriterion("DELIVER_DATE >=", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateLessThan(String value) {
            addCriterion("DELIVER_DATE <", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateLessThanOrEqualTo(String value) {
            addCriterion("DELIVER_DATE <=", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateLike(String value) {
            addCriterion("DELIVER_DATE like", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateNotLike(String value) {
            addCriterion("DELIVER_DATE not like", value, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateIn(List<String> values) {
            addCriterion("DELIVER_DATE in", values, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateNotIn(List<String> values) {
            addCriterion("DELIVER_DATE not in", values, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateBetween(String value1, String value2) {
            addCriterion("DELIVER_DATE between", value1, value2, "deliverDate");
            return (Criteria) this;
        }

        public Criteria andDeliverDateNotBetween(String value1, String value2) {
            addCriterion("DELIVER_DATE not between", value1, value2, "deliverDate");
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

        public Criteria andInvQuantityIsNull() {
            addCriterion("INV_QUANTITY is null");
            return (Criteria) this;
        }

        public Criteria andInvQuantityIsNotNull() {
            addCriterion("INV_QUANTITY is not null");
            return (Criteria) this;
        }

        public Criteria andInvQuantityEqualTo(Double value) {
            addCriterion("INV_QUANTITY =", value, "invQuantity");
            return (Criteria) this;
        }

        public Criteria andInvQuantityNotEqualTo(Double value) {
            addCriterion("INV_QUANTITY <>", value, "invQuantity");
            return (Criteria) this;
        }

        public Criteria andInvQuantityGreaterThan(Double value) {
            addCriterion("INV_QUANTITY >", value, "invQuantity");
            return (Criteria) this;
        }

        public Criteria andInvQuantityGreaterThanOrEqualTo(Double value) {
            addCriterion("INV_QUANTITY >=", value, "invQuantity");
            return (Criteria) this;
        }

        public Criteria andInvQuantityLessThan(Double value) {
            addCriterion("INV_QUANTITY <", value, "invQuantity");
            return (Criteria) this;
        }

        public Criteria andInvQuantityLessThanOrEqualTo(Double value) {
            addCriterion("INV_QUANTITY <=", value, "invQuantity");
            return (Criteria) this;
        }

        public Criteria andInvQuantityIn(List<Double> values) {
            addCriterion("INV_QUANTITY in", values, "invQuantity");
            return (Criteria) this;
        }

        public Criteria andInvQuantityNotIn(List<Double> values) {
            addCriterion("INV_QUANTITY not in", values, "invQuantity");
            return (Criteria) this;
        }

        public Criteria andInvQuantityBetween(Double value1, Double value2) {
            addCriterion("INV_QUANTITY between", value1, value2, "invQuantity");
            return (Criteria) this;
        }

        public Criteria andInvQuantityNotBetween(Double value1, Double value2) {
            addCriterion("INV_QUANTITY not between", value1, value2, "invQuantity");
            return (Criteria) this;
        }

        public Criteria andInvQuantity2IsNull() {
            addCriterion("INV_QUANTITY2 is null");
            return (Criteria) this;
        }

        public Criteria andInvQuantity2IsNotNull() {
            addCriterion("INV_QUANTITY2 is not null");
            return (Criteria) this;
        }

        public Criteria andInvQuantity2EqualTo(Double value) {
            addCriterion("INV_QUANTITY2 =", value, "invQuantity2");
            return (Criteria) this;
        }

        public Criteria andInvQuantity2NotEqualTo(Double value) {
            addCriterion("INV_QUANTITY2 <>", value, "invQuantity2");
            return (Criteria) this;
        }

        public Criteria andInvQuantity2GreaterThan(Double value) {
            addCriterion("INV_QUANTITY2 >", value, "invQuantity2");
            return (Criteria) this;
        }

        public Criteria andInvQuantity2GreaterThanOrEqualTo(Double value) {
            addCriterion("INV_QUANTITY2 >=", value, "invQuantity2");
            return (Criteria) this;
        }

        public Criteria andInvQuantity2LessThan(Double value) {
            addCriterion("INV_QUANTITY2 <", value, "invQuantity2");
            return (Criteria) this;
        }

        public Criteria andInvQuantity2LessThanOrEqualTo(Double value) {
            addCriterion("INV_QUANTITY2 <=", value, "invQuantity2");
            return (Criteria) this;
        }

        public Criteria andInvQuantity2In(List<Double> values) {
            addCriterion("INV_QUANTITY2 in", values, "invQuantity2");
            return (Criteria) this;
        }

        public Criteria andInvQuantity2NotIn(List<Double> values) {
            addCriterion("INV_QUANTITY2 not in", values, "invQuantity2");
            return (Criteria) this;
        }

        public Criteria andInvQuantity2Between(Double value1, Double value2) {
            addCriterion("INV_QUANTITY2 between", value1, value2, "invQuantity2");
            return (Criteria) this;
        }

        public Criteria andInvQuantity2NotBetween(Double value1, Double value2) {
            addCriterion("INV_QUANTITY2 not between", value1, value2, "invQuantity2");
            return (Criteria) this;
        }

        public Criteria andTaskInvSidLikeInsensitive(String value) {
            addCriterion("upper(TASK_INV_SID) like", value.toUpperCase(), "taskInvSid");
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

        public Criteria andDlvCorpSidLikeInsensitive(String value) {
            addCriterion("upper(DLV_CORP_SID) like", value.toUpperCase(), "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpNameLikeInsensitive(String value) {
            addCriterion("upper(DLV_CORP_NAME) like", value.toUpperCase(), "dlvCorpName");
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

        public Criteria andDeliverDateLikeInsensitive(String value) {
            addCriterion("upper(DELIVER_DATE) like", value.toUpperCase(), "deliverDate");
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