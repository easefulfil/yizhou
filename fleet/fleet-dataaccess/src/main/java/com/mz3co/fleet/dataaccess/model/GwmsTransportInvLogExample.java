package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class GwmsTransportInvLogExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public GwmsTransportInvLogExample() {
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

        public Criteria andInvLogIdIsNull() {
            addCriterion("INV_LOG_ID is null");
            return (Criteria) this;
        }

        public Criteria andInvLogIdIsNotNull() {
            addCriterion("INV_LOG_ID is not null");
            return (Criteria) this;
        }

        public Criteria andInvLogIdEqualTo(BigDecimal value) {
            addCriterion("INV_LOG_ID =", value, "invLogId");
            return (Criteria) this;
        }

        public Criteria andInvLogIdNotEqualTo(BigDecimal value) {
            addCriterion("INV_LOG_ID <>", value, "invLogId");
            return (Criteria) this;
        }

        public Criteria andInvLogIdGreaterThan(BigDecimal value) {
            addCriterion("INV_LOG_ID >", value, "invLogId");
            return (Criteria) this;
        }

        public Criteria andInvLogIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("INV_LOG_ID >=", value, "invLogId");
            return (Criteria) this;
        }

        public Criteria andInvLogIdLessThan(BigDecimal value) {
            addCriterion("INV_LOG_ID <", value, "invLogId");
            return (Criteria) this;
        }

        public Criteria andInvLogIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("INV_LOG_ID <=", value, "invLogId");
            return (Criteria) this;
        }

        public Criteria andInvLogIdIn(List<BigDecimal> values) {
            addCriterion("INV_LOG_ID in", values, "invLogId");
            return (Criteria) this;
        }

        public Criteria andInvLogIdNotIn(List<BigDecimal> values) {
            addCriterion("INV_LOG_ID not in", values, "invLogId");
            return (Criteria) this;
        }

        public Criteria andInvLogIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("INV_LOG_ID between", value1, value2, "invLogId");
            return (Criteria) this;
        }

        public Criteria andInvLogIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("INV_LOG_ID not between", value1, value2, "invLogId");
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

        public Criteria andDivCorpNameIsNull() {
            addCriterion("DIV_CORP_NAME is null");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameIsNotNull() {
            addCriterion("DIV_CORP_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameEqualTo(String value) {
            addCriterion("DIV_CORP_NAME =", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameNotEqualTo(String value) {
            addCriterion("DIV_CORP_NAME <>", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameGreaterThan(String value) {
            addCriterion("DIV_CORP_NAME >", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameGreaterThanOrEqualTo(String value) {
            addCriterion("DIV_CORP_NAME >=", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameLessThan(String value) {
            addCriterion("DIV_CORP_NAME <", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameLessThanOrEqualTo(String value) {
            addCriterion("DIV_CORP_NAME <=", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameLike(String value) {
            addCriterion("DIV_CORP_NAME like", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameNotLike(String value) {
            addCriterion("DIV_CORP_NAME not like", value, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameIn(List<String> values) {
            addCriterion("DIV_CORP_NAME in", values, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameNotIn(List<String> values) {
            addCriterion("DIV_CORP_NAME not in", values, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameBetween(String value1, String value2) {
            addCriterion("DIV_CORP_NAME between", value1, value2, "divCorpName");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameNotBetween(String value1, String value2) {
            addCriterion("DIV_CORP_NAME not between", value1, value2, "divCorpName");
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

        public Criteria andTmsInvSidLikeInsensitive(String value) {
            addCriterion("upper(TMS_INV_SID) like", value.toUpperCase(), "tmsInvSid");
            return (Criteria) this;
        }

        public Criteria andDlvCorpSidLikeInsensitive(String value) {
            addCriterion("upper(DLV_CORP_SID) like", value.toUpperCase(), "dlvCorpSid");
            return (Criteria) this;
        }

        public Criteria andDivCorpNameLikeInsensitive(String value) {
            addCriterion("upper(DIV_CORP_NAME) like", value.toUpperCase(), "divCorpName");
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