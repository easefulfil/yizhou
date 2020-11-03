package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ContainerCarryExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public ContainerCarryExample() {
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

        public Criteria andProductIsNull() {
            addCriterion("PRODUCT is null");
            return (Criteria) this;
        }

        public Criteria andProductIsNotNull() {
            addCriterion("PRODUCT is not null");
            return (Criteria) this;
        }

        public Criteria andProductEqualTo(String value) {
            addCriterion("PRODUCT =", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductNotEqualTo(String value) {
            addCriterion("PRODUCT <>", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductGreaterThan(String value) {
            addCriterion("PRODUCT >", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductGreaterThanOrEqualTo(String value) {
            addCriterion("PRODUCT >=", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductLessThan(String value) {
            addCriterion("PRODUCT <", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductLessThanOrEqualTo(String value) {
            addCriterion("PRODUCT <=", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductLike(String value) {
            addCriterion("PRODUCT like", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductNotLike(String value) {
            addCriterion("PRODUCT not like", value, "product");
            return (Criteria) this;
        }

        public Criteria andProductIn(List<String> values) {
            addCriterion("PRODUCT in", values, "product");
            return (Criteria) this;
        }

        public Criteria andProductNotIn(List<String> values) {
            addCriterion("PRODUCT not in", values, "product");
            return (Criteria) this;
        }

        public Criteria andProductBetween(String value1, String value2) {
            addCriterion("PRODUCT between", value1, value2, "product");
            return (Criteria) this;
        }

        public Criteria andProductNotBetween(String value1, String value2) {
            addCriterion("PRODUCT not between", value1, value2, "product");
            return (Criteria) this;
        }

        public Criteria andInOrOutIsNull() {
            addCriterion("IN_OR_OUT is null");
            return (Criteria) this;
        }

        public Criteria andInOrOutIsNotNull() {
            addCriterion("IN_OR_OUT is not null");
            return (Criteria) this;
        }

        public Criteria andInOrOutEqualTo(String value) {
            addCriterion("IN_OR_OUT =", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutNotEqualTo(String value) {
            addCriterion("IN_OR_OUT <>", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutGreaterThan(String value) {
            addCriterion("IN_OR_OUT >", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutGreaterThanOrEqualTo(String value) {
            addCriterion("IN_OR_OUT >=", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutLessThan(String value) {
            addCriterion("IN_OR_OUT <", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutLessThanOrEqualTo(String value) {
            addCriterion("IN_OR_OUT <=", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutLike(String value) {
            addCriterion("IN_OR_OUT like", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutNotLike(String value) {
            addCriterion("IN_OR_OUT not like", value, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutIn(List<String> values) {
            addCriterion("IN_OR_OUT in", values, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutNotIn(List<String> values) {
            addCriterion("IN_OR_OUT not in", values, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutBetween(String value1, String value2) {
            addCriterion("IN_OR_OUT between", value1, value2, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andInOrOutNotBetween(String value1, String value2) {
            addCriterion("IN_OR_OUT not between", value1, value2, "inOrOut");
            return (Criteria) this;
        }

        public Criteria andStartAddrIsNull() {
            addCriterion("START_ADDR is null");
            return (Criteria) this;
        }

        public Criteria andStartAddrIsNotNull() {
            addCriterion("START_ADDR is not null");
            return (Criteria) this;
        }

        public Criteria andStartAddrEqualTo(String value) {
            addCriterion("START_ADDR =", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrNotEqualTo(String value) {
            addCriterion("START_ADDR <>", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrGreaterThan(String value) {
            addCriterion("START_ADDR >", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrGreaterThanOrEqualTo(String value) {
            addCriterion("START_ADDR >=", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrLessThan(String value) {
            addCriterion("START_ADDR <", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrLessThanOrEqualTo(String value) {
            addCriterion("START_ADDR <=", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrLike(String value) {
            addCriterion("START_ADDR like", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrNotLike(String value) {
            addCriterion("START_ADDR not like", value, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrIn(List<String> values) {
            addCriterion("START_ADDR in", values, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrNotIn(List<String> values) {
            addCriterion("START_ADDR not in", values, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrBetween(String value1, String value2) {
            addCriterion("START_ADDR between", value1, value2, "startAddr");
            return (Criteria) this;
        }

        public Criteria andStartAddrNotBetween(String value1, String value2) {
            addCriterion("START_ADDR not between", value1, value2, "startAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrIsNull() {
            addCriterion("END_ADDR is null");
            return (Criteria) this;
        }

        public Criteria andEndAddrIsNotNull() {
            addCriterion("END_ADDR is not null");
            return (Criteria) this;
        }

        public Criteria andEndAddrEqualTo(String value) {
            addCriterion("END_ADDR =", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrNotEqualTo(String value) {
            addCriterion("END_ADDR <>", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrGreaterThan(String value) {
            addCriterion("END_ADDR >", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrGreaterThanOrEqualTo(String value) {
            addCriterion("END_ADDR >=", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrLessThan(String value) {
            addCriterion("END_ADDR <", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrLessThanOrEqualTo(String value) {
            addCriterion("END_ADDR <=", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrLike(String value) {
            addCriterion("END_ADDR like", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrNotLike(String value) {
            addCriterion("END_ADDR not like", value, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrIn(List<String> values) {
            addCriterion("END_ADDR in", values, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrNotIn(List<String> values) {
            addCriterion("END_ADDR not in", values, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrBetween(String value1, String value2) {
            addCriterion("END_ADDR between", value1, value2, "endAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrNotBetween(String value1, String value2) {
            addCriterion("END_ADDR not between", value1, value2, "endAddr");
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

        public Criteria andAmountIsNull() {
            addCriterion("AMOUNT is null");
            return (Criteria) this;
        }

        public Criteria andAmountIsNotNull() {
            addCriterion("AMOUNT is not null");
            return (Criteria) this;
        }

        public Criteria andAmountEqualTo(String value) {
            addCriterion("AMOUNT =", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountNotEqualTo(String value) {
            addCriterion("AMOUNT <>", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountGreaterThan(String value) {
            addCriterion("AMOUNT >", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountGreaterThanOrEqualTo(String value) {
            addCriterion("AMOUNT >=", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountLessThan(String value) {
            addCriterion("AMOUNT <", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountLessThanOrEqualTo(String value) {
            addCriterion("AMOUNT <=", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountLike(String value) {
            addCriterion("AMOUNT like", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountNotLike(String value) {
            addCriterion("AMOUNT not like", value, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountIn(List<String> values) {
            addCriterion("AMOUNT in", values, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountNotIn(List<String> values) {
            addCriterion("AMOUNT not in", values, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountBetween(String value1, String value2) {
            addCriterion("AMOUNT between", value1, value2, "amount");
            return (Criteria) this;
        }

        public Criteria andAmountNotBetween(String value1, String value2) {
            addCriterion("AMOUNT not between", value1, value2, "amount");
            return (Criteria) this;
        }

        public Criteria andPutTypeIsNull() {
            addCriterion("PUT_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andPutTypeIsNotNull() {
            addCriterion("PUT_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andPutTypeEqualTo(String value) {
            addCriterion("PUT_TYPE =", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeNotEqualTo(String value) {
            addCriterion("PUT_TYPE <>", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeGreaterThan(String value) {
            addCriterion("PUT_TYPE >", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeGreaterThanOrEqualTo(String value) {
            addCriterion("PUT_TYPE >=", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeLessThan(String value) {
            addCriterion("PUT_TYPE <", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeLessThanOrEqualTo(String value) {
            addCriterion("PUT_TYPE <=", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeLike(String value) {
            addCriterion("PUT_TYPE like", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeNotLike(String value) {
            addCriterion("PUT_TYPE not like", value, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeIn(List<String> values) {
            addCriterion("PUT_TYPE in", values, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeNotIn(List<String> values) {
            addCriterion("PUT_TYPE not in", values, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeBetween(String value1, String value2) {
            addCriterion("PUT_TYPE between", value1, value2, "putType");
            return (Criteria) this;
        }

        public Criteria andPutTypeNotBetween(String value1, String value2) {
            addCriterion("PUT_TYPE not between", value1, value2, "putType");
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

        public Criteria andMoneyIsNull() {
            addCriterion("MONEY is null");
            return (Criteria) this;
        }

        public Criteria andMoneyIsNotNull() {
            addCriterion("MONEY is not null");
            return (Criteria) this;
        }

        public Criteria andMoneyEqualTo(String value) {
            addCriterion("MONEY =", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyNotEqualTo(String value) {
            addCriterion("MONEY <>", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyGreaterThan(String value) {
            addCriterion("MONEY >", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyGreaterThanOrEqualTo(String value) {
            addCriterion("MONEY >=", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyLessThan(String value) {
            addCriterion("MONEY <", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyLessThanOrEqualTo(String value) {
            addCriterion("MONEY <=", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyLike(String value) {
            addCriterion("MONEY like", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyNotLike(String value) {
            addCriterion("MONEY not like", value, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyIn(List<String> values) {
            addCriterion("MONEY in", values, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyNotIn(List<String> values) {
            addCriterion("MONEY not in", values, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyBetween(String value1, String value2) {
            addCriterion("MONEY between", value1, value2, "money");
            return (Criteria) this;
        }

        public Criteria andMoneyNotBetween(String value1, String value2) {
            addCriterion("MONEY not between", value1, value2, "money");
            return (Criteria) this;
        }

        public Criteria andOtherCostIsNull() {
            addCriterion("OTHER_COST is null");
            return (Criteria) this;
        }

        public Criteria andOtherCostIsNotNull() {
            addCriterion("OTHER_COST is not null");
            return (Criteria) this;
        }

        public Criteria andOtherCostEqualTo(String value) {
            addCriterion("OTHER_COST =", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostNotEqualTo(String value) {
            addCriterion("OTHER_COST <>", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostGreaterThan(String value) {
            addCriterion("OTHER_COST >", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostGreaterThanOrEqualTo(String value) {
            addCriterion("OTHER_COST >=", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostLessThan(String value) {
            addCriterion("OTHER_COST <", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostLessThanOrEqualTo(String value) {
            addCriterion("OTHER_COST <=", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostLike(String value) {
            addCriterion("OTHER_COST like", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostNotLike(String value) {
            addCriterion("OTHER_COST not like", value, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostIn(List<String> values) {
            addCriterion("OTHER_COST in", values, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostNotIn(List<String> values) {
            addCriterion("OTHER_COST not in", values, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostBetween(String value1, String value2) {
            addCriterion("OTHER_COST between", value1, value2, "otherCost");
            return (Criteria) this;
        }

        public Criteria andOtherCostNotBetween(String value1, String value2) {
            addCriterion("OTHER_COST not between", value1, value2, "otherCost");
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

        public Criteria andEditTimeEqualTo(String value) {
            addCriterion("EDIT_TIME =", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeNotEqualTo(String value) {
            addCriterion("EDIT_TIME <>", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeGreaterThan(String value) {
            addCriterion("EDIT_TIME >", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeGreaterThanOrEqualTo(String value) {
            addCriterion("EDIT_TIME >=", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeLessThan(String value) {
            addCriterion("EDIT_TIME <", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeLessThanOrEqualTo(String value) {
            addCriterion("EDIT_TIME <=", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeLike(String value) {
            addCriterion("EDIT_TIME like", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeNotLike(String value) {
            addCriterion("EDIT_TIME not like", value, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeIn(List<String> values) {
            addCriterion("EDIT_TIME in", values, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeNotIn(List<String> values) {
            addCriterion("EDIT_TIME not in", values, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeBetween(String value1, String value2) {
            addCriterion("EDIT_TIME between", value1, value2, "editTime");
            return (Criteria) this;
        }

        public Criteria andEditTimeNotBetween(String value1, String value2) {
            addCriterion("EDIT_TIME not between", value1, value2, "editTime");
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

        public Criteria andClientIsNull() {
            addCriterion("CLIENT is null");
            return (Criteria) this;
        }

        public Criteria andClientIsNotNull() {
            addCriterion("CLIENT is not null");
            return (Criteria) this;
        }

        public Criteria andClientEqualTo(String value) {
            addCriterion("CLIENT =", value, "client");
            return (Criteria) this;
        }

        public Criteria andClientNotEqualTo(String value) {
            addCriterion("CLIENT <>", value, "client");
            return (Criteria) this;
        }

        public Criteria andClientGreaterThan(String value) {
            addCriterion("CLIENT >", value, "client");
            return (Criteria) this;
        }

        public Criteria andClientGreaterThanOrEqualTo(String value) {
            addCriterion("CLIENT >=", value, "client");
            return (Criteria) this;
        }

        public Criteria andClientLessThan(String value) {
            addCriterion("CLIENT <", value, "client");
            return (Criteria) this;
        }

        public Criteria andClientLessThanOrEqualTo(String value) {
            addCriterion("CLIENT <=", value, "client");
            return (Criteria) this;
        }

        public Criteria andClientLike(String value) {
            addCriterion("CLIENT like", value, "client");
            return (Criteria) this;
        }

        public Criteria andClientNotLike(String value) {
            addCriterion("CLIENT not like", value, "client");
            return (Criteria) this;
        }

        public Criteria andClientIn(List<String> values) {
            addCriterion("CLIENT in", values, "client");
            return (Criteria) this;
        }

        public Criteria andClientNotIn(List<String> values) {
            addCriterion("CLIENT not in", values, "client");
            return (Criteria) this;
        }

        public Criteria andClientBetween(String value1, String value2) {
            addCriterion("CLIENT between", value1, value2, "client");
            return (Criteria) this;
        }

        public Criteria andClientNotBetween(String value1, String value2) {
            addCriterion("CLIENT not between", value1, value2, "client");
            return (Criteria) this;
        }

        public Criteria andCarryTonIsNull() {
            addCriterion("CARRY_TON is null");
            return (Criteria) this;
        }

        public Criteria andCarryTonIsNotNull() {
            addCriterion("CARRY_TON is not null");
            return (Criteria) this;
        }

        public Criteria andCarryTonEqualTo(String value) {
            addCriterion("CARRY_TON =", value, "carryTon");
            return (Criteria) this;
        }

        public Criteria andCarryTonNotEqualTo(String value) {
            addCriterion("CARRY_TON <>", value, "carryTon");
            return (Criteria) this;
        }

        public Criteria andCarryTonGreaterThan(String value) {
            addCriterion("CARRY_TON >", value, "carryTon");
            return (Criteria) this;
        }

        public Criteria andCarryTonGreaterThanOrEqualTo(String value) {
            addCriterion("CARRY_TON >=", value, "carryTon");
            return (Criteria) this;
        }

        public Criteria andCarryTonLessThan(String value) {
            addCriterion("CARRY_TON <", value, "carryTon");
            return (Criteria) this;
        }

        public Criteria andCarryTonLessThanOrEqualTo(String value) {
            addCriterion("CARRY_TON <=", value, "carryTon");
            return (Criteria) this;
        }

        public Criteria andCarryTonLike(String value) {
            addCriterion("CARRY_TON like", value, "carryTon");
            return (Criteria) this;
        }

        public Criteria andCarryTonNotLike(String value) {
            addCriterion("CARRY_TON not like", value, "carryTon");
            return (Criteria) this;
        }

        public Criteria andCarryTonIn(List<String> values) {
            addCriterion("CARRY_TON in", values, "carryTon");
            return (Criteria) this;
        }

        public Criteria andCarryTonNotIn(List<String> values) {
            addCriterion("CARRY_TON not in", values, "carryTon");
            return (Criteria) this;
        }

        public Criteria andCarryTonBetween(String value1, String value2) {
            addCriterion("CARRY_TON between", value1, value2, "carryTon");
            return (Criteria) this;
        }

        public Criteria andCarryTonNotBetween(String value1, String value2) {
            addCriterion("CARRY_TON not between", value1, value2, "carryTon");
            return (Criteria) this;
        }

        public Criteria andCarryRateIsNull() {
            addCriterion("CARRY_RATE is null");
            return (Criteria) this;
        }

        public Criteria andCarryRateIsNotNull() {
            addCriterion("CARRY_RATE is not null");
            return (Criteria) this;
        }

        public Criteria andCarryRateEqualTo(String value) {
            addCriterion("CARRY_RATE =", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateNotEqualTo(String value) {
            addCriterion("CARRY_RATE <>", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateGreaterThan(String value) {
            addCriterion("CARRY_RATE >", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateGreaterThanOrEqualTo(String value) {
            addCriterion("CARRY_RATE >=", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateLessThan(String value) {
            addCriterion("CARRY_RATE <", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateLessThanOrEqualTo(String value) {
            addCriterion("CARRY_RATE <=", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateLike(String value) {
            addCriterion("CARRY_RATE like", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateNotLike(String value) {
            addCriterion("CARRY_RATE not like", value, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateIn(List<String> values) {
            addCriterion("CARRY_RATE in", values, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateNotIn(List<String> values) {
            addCriterion("CARRY_RATE not in", values, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateBetween(String value1, String value2) {
            addCriterion("CARRY_RATE between", value1, value2, "carryRate");
            return (Criteria) this;
        }

        public Criteria andCarryRateNotBetween(String value1, String value2) {
            addCriterion("CARRY_RATE not between", value1, value2, "carryRate");
            return (Criteria) this;
        }

        public Criteria andMilesIsNull() {
            addCriterion("MILES is null");
            return (Criteria) this;
        }

        public Criteria andMilesIsNotNull() {
            addCriterion("MILES is not null");
            return (Criteria) this;
        }

        public Criteria andMilesEqualTo(String value) {
            addCriterion("MILES =", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesNotEqualTo(String value) {
            addCriterion("MILES <>", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesGreaterThan(String value) {
            addCriterion("MILES >", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesGreaterThanOrEqualTo(String value) {
            addCriterion("MILES >=", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesLessThan(String value) {
            addCriterion("MILES <", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesLessThanOrEqualTo(String value) {
            addCriterion("MILES <=", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesLike(String value) {
            addCriterion("MILES like", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesNotLike(String value) {
            addCriterion("MILES not like", value, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesIn(List<String> values) {
            addCriterion("MILES in", values, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesNotIn(List<String> values) {
            addCriterion("MILES not in", values, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesBetween(String value1, String value2) {
            addCriterion("MILES between", value1, value2, "miles");
            return (Criteria) this;
        }

        public Criteria andMilesNotBetween(String value1, String value2) {
            addCriterion("MILES not between", value1, value2, "miles");
            return (Criteria) this;
        }

        public Criteria andBackFlagIsNull() {
            addCriterion("BACK_FLAG is null");
            return (Criteria) this;
        }

        public Criteria andBackFlagIsNotNull() {
            addCriterion("BACK_FLAG is not null");
            return (Criteria) this;
        }

        public Criteria andBackFlagEqualTo(String value) {
            addCriterion("BACK_FLAG =", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagNotEqualTo(String value) {
            addCriterion("BACK_FLAG <>", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagGreaterThan(String value) {
            addCriterion("BACK_FLAG >", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagGreaterThanOrEqualTo(String value) {
            addCriterion("BACK_FLAG >=", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagLessThan(String value) {
            addCriterion("BACK_FLAG <", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagLessThanOrEqualTo(String value) {
            addCriterion("BACK_FLAG <=", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagLike(String value) {
            addCriterion("BACK_FLAG like", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagNotLike(String value) {
            addCriterion("BACK_FLAG not like", value, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagIn(List<String> values) {
            addCriterion("BACK_FLAG in", values, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagNotIn(List<String> values) {
            addCriterion("BACK_FLAG not in", values, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagBetween(String value1, String value2) {
            addCriterion("BACK_FLAG between", value1, value2, "backFlag");
            return (Criteria) this;
        }

        public Criteria andBackFlagNotBetween(String value1, String value2) {
            addCriterion("BACK_FLAG not between", value1, value2, "backFlag");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalIsNull() {
            addCriterion("MONEY_TOTAL is null");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalIsNotNull() {
            addCriterion("MONEY_TOTAL is not null");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalEqualTo(String value) {
            addCriterion("MONEY_TOTAL =", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalNotEqualTo(String value) {
            addCriterion("MONEY_TOTAL <>", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalGreaterThan(String value) {
            addCriterion("MONEY_TOTAL >", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalGreaterThanOrEqualTo(String value) {
            addCriterion("MONEY_TOTAL >=", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalLessThan(String value) {
            addCriterion("MONEY_TOTAL <", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalLessThanOrEqualTo(String value) {
            addCriterion("MONEY_TOTAL <=", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalLike(String value) {
            addCriterion("MONEY_TOTAL like", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalNotLike(String value) {
            addCriterion("MONEY_TOTAL not like", value, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalIn(List<String> values) {
            addCriterion("MONEY_TOTAL in", values, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalNotIn(List<String> values) {
            addCriterion("MONEY_TOTAL not in", values, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalBetween(String value1, String value2) {
            addCriterion("MONEY_TOTAL between", value1, value2, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalNotBetween(String value1, String value2) {
            addCriterion("MONEY_TOTAL not between", value1, value2, "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andSelfCodeIsNull() {
            addCriterion("SELF_CODE is null");
            return (Criteria) this;
        }

        public Criteria andSelfCodeIsNotNull() {
            addCriterion("SELF_CODE is not null");
            return (Criteria) this;
        }

        public Criteria andSelfCodeEqualTo(String value) {
            addCriterion("SELF_CODE =", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeNotEqualTo(String value) {
            addCriterion("SELF_CODE <>", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeGreaterThan(String value) {
            addCriterion("SELF_CODE >", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeGreaterThanOrEqualTo(String value) {
            addCriterion("SELF_CODE >=", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeLessThan(String value) {
            addCriterion("SELF_CODE <", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeLessThanOrEqualTo(String value) {
            addCriterion("SELF_CODE <=", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeLike(String value) {
            addCriterion("SELF_CODE like", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeNotLike(String value) {
            addCriterion("SELF_CODE not like", value, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeIn(List<String> values) {
            addCriterion("SELF_CODE in", values, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeNotIn(List<String> values) {
            addCriterion("SELF_CODE not in", values, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeBetween(String value1, String value2) {
            addCriterion("SELF_CODE between", value1, value2, "selfCode");
            return (Criteria) this;
        }

        public Criteria andSelfCodeNotBetween(String value1, String value2) {
            addCriterion("SELF_CODE not between", value1, value2, "selfCode");
            return (Criteria) this;
        }

        public Criteria andVehicleNoIsNull() {
            addCriterion("VEHICLE_NO is null");
            return (Criteria) this;
        }

        public Criteria andVehicleNoIsNotNull() {
            addCriterion("VEHICLE_NO is not null");
            return (Criteria) this;
        }

        public Criteria andVehicleNoEqualTo(String value) {
            addCriterion("VEHICLE_NO =", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoNotEqualTo(String value) {
            addCriterion("VEHICLE_NO <>", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoGreaterThan(String value) {
            addCriterion("VEHICLE_NO >", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoGreaterThanOrEqualTo(String value) {
            addCriterion("VEHICLE_NO >=", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoLessThan(String value) {
            addCriterion("VEHICLE_NO <", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoLessThanOrEqualTo(String value) {
            addCriterion("VEHICLE_NO <=", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoLike(String value) {
            addCriterion("VEHICLE_NO like", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoNotLike(String value) {
            addCriterion("VEHICLE_NO not like", value, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoIn(List<String> values) {
            addCriterion("VEHICLE_NO in", values, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoNotIn(List<String> values) {
            addCriterion("VEHICLE_NO not in", values, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoBetween(String value1, String value2) {
            addCriterion("VEHICLE_NO between", value1, value2, "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andVehicleNoNotBetween(String value1, String value2) {
            addCriterion("VEHICLE_NO not between", value1, value2, "vehicleNo");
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

        public Criteria andBillNoIsNull() {
            addCriterion("BILL_NO is null");
            return (Criteria) this;
        }

        public Criteria andBillNoIsNotNull() {
            addCriterion("BILL_NO is not null");
            return (Criteria) this;
        }

        public Criteria andBillNoEqualTo(String value) {
            addCriterion("BILL_NO =", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoNotEqualTo(String value) {
            addCriterion("BILL_NO <>", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoGreaterThan(String value) {
            addCriterion("BILL_NO >", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoGreaterThanOrEqualTo(String value) {
            addCriterion("BILL_NO >=", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoLessThan(String value) {
            addCriterion("BILL_NO <", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoLessThanOrEqualTo(String value) {
            addCriterion("BILL_NO <=", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoLike(String value) {
            addCriterion("BILL_NO like", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoNotLike(String value) {
            addCriterion("BILL_NO not like", value, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoIn(List<String> values) {
            addCriterion("BILL_NO in", values, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoNotIn(List<String> values) {
            addCriterion("BILL_NO not in", values, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoBetween(String value1, String value2) {
            addCriterion("BILL_NO between", value1, value2, "billNo");
            return (Criteria) this;
        }

        public Criteria andBillNoNotBetween(String value1, String value2) {
            addCriterion("BILL_NO not between", value1, value2, "billNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoIsNull() {
            addCriterion("BOX_NO is null");
            return (Criteria) this;
        }

        public Criteria andBoxNoIsNotNull() {
            addCriterion("BOX_NO is not null");
            return (Criteria) this;
        }

        public Criteria andBoxNoEqualTo(String value) {
            addCriterion("BOX_NO =", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoNotEqualTo(String value) {
            addCriterion("BOX_NO <>", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoGreaterThan(String value) {
            addCriterion("BOX_NO >", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoGreaterThanOrEqualTo(String value) {
            addCriterion("BOX_NO >=", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoLessThan(String value) {
            addCriterion("BOX_NO <", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoLessThanOrEqualTo(String value) {
            addCriterion("BOX_NO <=", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoLike(String value) {
            addCriterion("BOX_NO like", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoNotLike(String value) {
            addCriterion("BOX_NO not like", value, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoIn(List<String> values) {
            addCriterion("BOX_NO in", values, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoNotIn(List<String> values) {
            addCriterion("BOX_NO not in", values, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoBetween(String value1, String value2) {
            addCriterion("BOX_NO between", value1, value2, "boxNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoNotBetween(String value1, String value2) {
            addCriterion("BOX_NO not between", value1, value2, "boxNo");
            return (Criteria) this;
        }

        public Criteria andDriverNameIsNull() {
            addCriterion("DRIVER_NAME is null");
            return (Criteria) this;
        }

        public Criteria andDriverNameIsNotNull() {
            addCriterion("DRIVER_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andDriverNameEqualTo(String value) {
            addCriterion("DRIVER_NAME =", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameNotEqualTo(String value) {
            addCriterion("DRIVER_NAME <>", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameGreaterThan(String value) {
            addCriterion("DRIVER_NAME >", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameGreaterThanOrEqualTo(String value) {
            addCriterion("DRIVER_NAME >=", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameLessThan(String value) {
            addCriterion("DRIVER_NAME <", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameLessThanOrEqualTo(String value) {
            addCriterion("DRIVER_NAME <=", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameLike(String value) {
            addCriterion("DRIVER_NAME like", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameNotLike(String value) {
            addCriterion("DRIVER_NAME not like", value, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameIn(List<String> values) {
            addCriterion("DRIVER_NAME in", values, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameNotIn(List<String> values) {
            addCriterion("DRIVER_NAME not in", values, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameBetween(String value1, String value2) {
            addCriterion("DRIVER_NAME between", value1, value2, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverNameNotBetween(String value1, String value2) {
            addCriterion("DRIVER_NAME not between", value1, value2, "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverTelIsNull() {
            addCriterion("DRIVER_TEL is null");
            return (Criteria) this;
        }

        public Criteria andDriverTelIsNotNull() {
            addCriterion("DRIVER_TEL is not null");
            return (Criteria) this;
        }

        public Criteria andDriverTelEqualTo(String value) {
            addCriterion("DRIVER_TEL =", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelNotEqualTo(String value) {
            addCriterion("DRIVER_TEL <>", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelGreaterThan(String value) {
            addCriterion("DRIVER_TEL >", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelGreaterThanOrEqualTo(String value) {
            addCriterion("DRIVER_TEL >=", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelLessThan(String value) {
            addCriterion("DRIVER_TEL <", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelLessThanOrEqualTo(String value) {
            addCriterion("DRIVER_TEL <=", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelLike(String value) {
            addCriterion("DRIVER_TEL like", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelNotLike(String value) {
            addCriterion("DRIVER_TEL not like", value, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelIn(List<String> values) {
            addCriterion("DRIVER_TEL in", values, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelNotIn(List<String> values) {
            addCriterion("DRIVER_TEL not in", values, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelBetween(String value1, String value2) {
            addCriterion("DRIVER_TEL between", value1, value2, "driverTel");
            return (Criteria) this;
        }

        public Criteria andDriverTelNotBetween(String value1, String value2) {
            addCriterion("DRIVER_TEL not between", value1, value2, "driverTel");
            return (Criteria) this;
        }

        public Criteria andClientTelIsNull() {
            addCriterion("CLIENT_TEL is null");
            return (Criteria) this;
        }

        public Criteria andClientTelIsNotNull() {
            addCriterion("CLIENT_TEL is not null");
            return (Criteria) this;
        }

        public Criteria andClientTelEqualTo(String value) {
            addCriterion("CLIENT_TEL =", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelNotEqualTo(String value) {
            addCriterion("CLIENT_TEL <>", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelGreaterThan(String value) {
            addCriterion("CLIENT_TEL >", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelGreaterThanOrEqualTo(String value) {
            addCriterion("CLIENT_TEL >=", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelLessThan(String value) {
            addCriterion("CLIENT_TEL <", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelLessThanOrEqualTo(String value) {
            addCriterion("CLIENT_TEL <=", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelLike(String value) {
            addCriterion("CLIENT_TEL like", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelNotLike(String value) {
            addCriterion("CLIENT_TEL not like", value, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelIn(List<String> values) {
            addCriterion("CLIENT_TEL in", values, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelNotIn(List<String> values) {
            addCriterion("CLIENT_TEL not in", values, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelBetween(String value1, String value2) {
            addCriterion("CLIENT_TEL between", value1, value2, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientTelNotBetween(String value1, String value2) {
            addCriterion("CLIENT_TEL not between", value1, value2, "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientEmailIsNull() {
            addCriterion("CLIENT_EMAIL is null");
            return (Criteria) this;
        }

        public Criteria andClientEmailIsNotNull() {
            addCriterion("CLIENT_EMAIL is not null");
            return (Criteria) this;
        }

        public Criteria andClientEmailEqualTo(String value) {
            addCriterion("CLIENT_EMAIL =", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailNotEqualTo(String value) {
            addCriterion("CLIENT_EMAIL <>", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailGreaterThan(String value) {
            addCriterion("CLIENT_EMAIL >", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailGreaterThanOrEqualTo(String value) {
            addCriterion("CLIENT_EMAIL >=", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailLessThan(String value) {
            addCriterion("CLIENT_EMAIL <", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailLessThanOrEqualTo(String value) {
            addCriterion("CLIENT_EMAIL <=", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailLike(String value) {
            addCriterion("CLIENT_EMAIL like", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailNotLike(String value) {
            addCriterion("CLIENT_EMAIL not like", value, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailIn(List<String> values) {
            addCriterion("CLIENT_EMAIL in", values, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailNotIn(List<String> values) {
            addCriterion("CLIENT_EMAIL not in", values, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailBetween(String value1, String value2) {
            addCriterion("CLIENT_EMAIL between", value1, value2, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andClientEmailNotBetween(String value1, String value2) {
            addCriterion("CLIENT_EMAIL not between", value1, value2, "clientEmail");
            return (Criteria) this;
        }

        public Criteria andCarryTypeLikeInsensitive(String value) {
            addCriterion("upper(CARRY_TYPE) like", value.toUpperCase(), "carryType");
            return (Criteria) this;
        }

        public Criteria andProductLikeInsensitive(String value) {
            addCriterion("upper(PRODUCT) like", value.toUpperCase(), "product");
            return (Criteria) this;
        }

        public Criteria andInOrOutLikeInsensitive(String value) {
            addCriterion("upper(IN_OR_OUT) like", value.toUpperCase(), "inOrOut");
            return (Criteria) this;
        }

        public Criteria andStartAddrLikeInsensitive(String value) {
            addCriterion("upper(START_ADDR) like", value.toUpperCase(), "startAddr");
            return (Criteria) this;
        }

        public Criteria andEndAddrLikeInsensitive(String value) {
            addCriterion("upper(END_ADDR) like", value.toUpperCase(), "endAddr");
            return (Criteria) this;
        }

        public Criteria andStartTimeLikeInsensitive(String value) {
            addCriterion("upper(START_TIME) like", value.toUpperCase(), "startTime");
            return (Criteria) this;
        }

        public Criteria andEndTimeLikeInsensitive(String value) {
            addCriterion("upper(END_TIME) like", value.toUpperCase(), "endTime");
            return (Criteria) this;
        }

        public Criteria andAmountLikeInsensitive(String value) {
            addCriterion("upper(AMOUNT) like", value.toUpperCase(), "amount");
            return (Criteria) this;
        }

        public Criteria andPutTypeLikeInsensitive(String value) {
            addCriterion("upper(PUT_TYPE) like", value.toUpperCase(), "putType");
            return (Criteria) this;
        }

        public Criteria andRemarkLikeInsensitive(String value) {
            addCriterion("upper(REMARK) like", value.toUpperCase(), "remark");
            return (Criteria) this;
        }

        public Criteria andMoneyLikeInsensitive(String value) {
            addCriterion("upper(MONEY) like", value.toUpperCase(), "money");
            return (Criteria) this;
        }

        public Criteria andOtherCostLikeInsensitive(String value) {
            addCriterion("upper(OTHER_COST) like", value.toUpperCase(), "otherCost");
            return (Criteria) this;
        }

        public Criteria andEditTimeLikeInsensitive(String value) {
            addCriterion("upper(EDIT_TIME) like", value.toUpperCase(), "editTime");
            return (Criteria) this;
        }

        public Criteria andClientLikeInsensitive(String value) {
            addCriterion("upper(CLIENT) like", value.toUpperCase(), "client");
            return (Criteria) this;
        }

        public Criteria andCarryTonLikeInsensitive(String value) {
            addCriterion("upper(CARRY_TON) like", value.toUpperCase(), "carryTon");
            return (Criteria) this;
        }

        public Criteria andCarryRateLikeInsensitive(String value) {
            addCriterion("upper(CARRY_RATE) like", value.toUpperCase(), "carryRate");
            return (Criteria) this;
        }

        public Criteria andMilesLikeInsensitive(String value) {
            addCriterion("upper(MILES) like", value.toUpperCase(), "miles");
            return (Criteria) this;
        }

        public Criteria andBackFlagLikeInsensitive(String value) {
            addCriterion("upper(BACK_FLAG) like", value.toUpperCase(), "backFlag");
            return (Criteria) this;
        }

        public Criteria andMoneyTotalLikeInsensitive(String value) {
            addCriterion("upper(MONEY_TOTAL) like", value.toUpperCase(), "moneyTotal");
            return (Criteria) this;
        }

        public Criteria andSelfCodeLikeInsensitive(String value) {
            addCriterion("upper(SELF_CODE) like", value.toUpperCase(), "selfCode");
            return (Criteria) this;
        }

        public Criteria andVehicleNoLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_NO) like", value.toUpperCase(), "vehicleNo");
            return (Criteria) this;
        }

        public Criteria andFleetNameLikeInsensitive(String value) {
            addCriterion("upper(FLEET_NAME) like", value.toUpperCase(), "fleetName");
            return (Criteria) this;
        }

        public Criteria andBillNoLikeInsensitive(String value) {
            addCriterion("upper(BILL_NO) like", value.toUpperCase(), "billNo");
            return (Criteria) this;
        }

        public Criteria andBoxNoLikeInsensitive(String value) {
            addCriterion("upper(BOX_NO) like", value.toUpperCase(), "boxNo");
            return (Criteria) this;
        }

        public Criteria andDriverNameLikeInsensitive(String value) {
            addCriterion("upper(DRIVER_NAME) like", value.toUpperCase(), "driverName");
            return (Criteria) this;
        }

        public Criteria andDriverTelLikeInsensitive(String value) {
            addCriterion("upper(DRIVER_TEL) like", value.toUpperCase(), "driverTel");
            return (Criteria) this;
        }

        public Criteria andClientTelLikeInsensitive(String value) {
            addCriterion("upper(CLIENT_TEL) like", value.toUpperCase(), "clientTel");
            return (Criteria) this;
        }

        public Criteria andClientEmailLikeInsensitive(String value) {
            addCriterion("upper(CLIENT_EMAIL) like", value.toUpperCase(), "clientEmail");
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