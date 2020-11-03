package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class DriverExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public DriverExample() {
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

        public Criteria andEIdIsNull() {
            addCriterion("E_ID is null");
            return (Criteria) this;
        }

        public Criteria andEIdIsNotNull() {
            addCriterion("E_ID is not null");
            return (Criteria) this;
        }

        public Criteria andEIdEqualTo(Long value) {
            addCriterion("E_ID =", value, "eId");
            return (Criteria) this;
        }

        public Criteria andEIdNotEqualTo(Long value) {
            addCriterion("E_ID <>", value, "eId");
            return (Criteria) this;
        }

        public Criteria andEIdGreaterThan(Long value) {
            addCriterion("E_ID >", value, "eId");
            return (Criteria) this;
        }

        public Criteria andEIdGreaterThanOrEqualTo(Long value) {
            addCriterion("E_ID >=", value, "eId");
            return (Criteria) this;
        }

        public Criteria andEIdLessThan(Long value) {
            addCriterion("E_ID <", value, "eId");
            return (Criteria) this;
        }

        public Criteria andEIdLessThanOrEqualTo(Long value) {
            addCriterion("E_ID <=", value, "eId");
            return (Criteria) this;
        }

        public Criteria andEIdIn(List<Long> values) {
            addCriterion("E_ID in", values, "eId");
            return (Criteria) this;
        }

        public Criteria andEIdNotIn(List<Long> values) {
            addCriterion("E_ID not in", values, "eId");
            return (Criteria) this;
        }

        public Criteria andEIdBetween(Long value1, Long value2) {
            addCriterion("E_ID between", value1, value2, "eId");
            return (Criteria) this;
        }

        public Criteria andEIdNotBetween(Long value1, Long value2) {
            addCriterion("E_ID not between", value1, value2, "eId");
            return (Criteria) this;
        }

        public Criteria andECodeIsNull() {
            addCriterion("E_CODE is null");
            return (Criteria) this;
        }

        public Criteria andECodeIsNotNull() {
            addCriterion("E_CODE is not null");
            return (Criteria) this;
        }

        public Criteria andECodeEqualTo(String value) {
            addCriterion("E_CODE =", value, "eCode");
            return (Criteria) this;
        }

        public Criteria andECodeNotEqualTo(String value) {
            addCriterion("E_CODE <>", value, "eCode");
            return (Criteria) this;
        }

        public Criteria andECodeGreaterThan(String value) {
            addCriterion("E_CODE >", value, "eCode");
            return (Criteria) this;
        }

        public Criteria andECodeGreaterThanOrEqualTo(String value) {
            addCriterion("E_CODE >=", value, "eCode");
            return (Criteria) this;
        }

        public Criteria andECodeLessThan(String value) {
            addCriterion("E_CODE <", value, "eCode");
            return (Criteria) this;
        }

        public Criteria andECodeLessThanOrEqualTo(String value) {
            addCriterion("E_CODE <=", value, "eCode");
            return (Criteria) this;
        }

        public Criteria andECodeLike(String value) {
            addCriterion("E_CODE like", value, "eCode");
            return (Criteria) this;
        }

        public Criteria andECodeNotLike(String value) {
            addCriterion("E_CODE not like", value, "eCode");
            return (Criteria) this;
        }

        public Criteria andECodeIn(List<String> values) {
            addCriterion("E_CODE in", values, "eCode");
            return (Criteria) this;
        }

        public Criteria andECodeNotIn(List<String> values) {
            addCriterion("E_CODE not in", values, "eCode");
            return (Criteria) this;
        }

        public Criteria andECodeBetween(String value1, String value2) {
            addCriterion("E_CODE between", value1, value2, "eCode");
            return (Criteria) this;
        }

        public Criteria andECodeNotBetween(String value1, String value2) {
            addCriterion("E_CODE not between", value1, value2, "eCode");
            return (Criteria) this;
        }

        public Criteria andEEnameIsNull() {
            addCriterion("E_ENAME is null");
            return (Criteria) this;
        }

        public Criteria andEEnameIsNotNull() {
            addCriterion("E_ENAME is not null");
            return (Criteria) this;
        }

        public Criteria andEEnameEqualTo(String value) {
            addCriterion("E_ENAME =", value, "eEname");
            return (Criteria) this;
        }

        public Criteria andEEnameNotEqualTo(String value) {
            addCriterion("E_ENAME <>", value, "eEname");
            return (Criteria) this;
        }

        public Criteria andEEnameGreaterThan(String value) {
            addCriterion("E_ENAME >", value, "eEname");
            return (Criteria) this;
        }

        public Criteria andEEnameGreaterThanOrEqualTo(String value) {
            addCriterion("E_ENAME >=", value, "eEname");
            return (Criteria) this;
        }

        public Criteria andEEnameLessThan(String value) {
            addCriterion("E_ENAME <", value, "eEname");
            return (Criteria) this;
        }

        public Criteria andEEnameLessThanOrEqualTo(String value) {
            addCriterion("E_ENAME <=", value, "eEname");
            return (Criteria) this;
        }

        public Criteria andEEnameLike(String value) {
            addCriterion("E_ENAME like", value, "eEname");
            return (Criteria) this;
        }

        public Criteria andEEnameNotLike(String value) {
            addCriterion("E_ENAME not like", value, "eEname");
            return (Criteria) this;
        }

        public Criteria andEEnameIn(List<String> values) {
            addCriterion("E_ENAME in", values, "eEname");
            return (Criteria) this;
        }

        public Criteria andEEnameNotIn(List<String> values) {
            addCriterion("E_ENAME not in", values, "eEname");
            return (Criteria) this;
        }

        public Criteria andEEnameBetween(String value1, String value2) {
            addCriterion("E_ENAME between", value1, value2, "eEname");
            return (Criteria) this;
        }

        public Criteria andEEnameNotBetween(String value1, String value2) {
            addCriterion("E_ENAME not between", value1, value2, "eEname");
            return (Criteria) this;
        }

        public Criteria andECnameIsNull() {
            addCriterion("E_CNAME is null");
            return (Criteria) this;
        }

        public Criteria andECnameIsNotNull() {
            addCriterion("E_CNAME is not null");
            return (Criteria) this;
        }

        public Criteria andECnameEqualTo(String value) {
            addCriterion("E_CNAME =", value, "eCname");
            return (Criteria) this;
        }

        public Criteria andECnameNotEqualTo(String value) {
            addCriterion("E_CNAME <>", value, "eCname");
            return (Criteria) this;
        }

        public Criteria andECnameGreaterThan(String value) {
            addCriterion("E_CNAME >", value, "eCname");
            return (Criteria) this;
        }

        public Criteria andECnameGreaterThanOrEqualTo(String value) {
            addCriterion("E_CNAME >=", value, "eCname");
            return (Criteria) this;
        }

        public Criteria andECnameLessThan(String value) {
            addCriterion("E_CNAME <", value, "eCname");
            return (Criteria) this;
        }

        public Criteria andECnameLessThanOrEqualTo(String value) {
            addCriterion("E_CNAME <=", value, "eCname");
            return (Criteria) this;
        }

        public Criteria andECnameLike(String value) {
            addCriterion("E_CNAME like", value, "eCname");
            return (Criteria) this;
        }

        public Criteria andECnameNotLike(String value) {
            addCriterion("E_CNAME not like", value, "eCname");
            return (Criteria) this;
        }

        public Criteria andECnameIn(List<String> values) {
            addCriterion("E_CNAME in", values, "eCname");
            return (Criteria) this;
        }

        public Criteria andECnameNotIn(List<String> values) {
            addCriterion("E_CNAME not in", values, "eCname");
            return (Criteria) this;
        }

        public Criteria andECnameBetween(String value1, String value2) {
            addCriterion("E_CNAME between", value1, value2, "eCname");
            return (Criteria) this;
        }

        public Criteria andECnameNotBetween(String value1, String value2) {
            addCriterion("E_CNAME not between", value1, value2, "eCname");
            return (Criteria) this;
        }

        public Criteria andIdcardIsNull() {
            addCriterion("IDCARD is null");
            return (Criteria) this;
        }

        public Criteria andIdcardIsNotNull() {
            addCriterion("IDCARD is not null");
            return (Criteria) this;
        }

        public Criteria andIdcardEqualTo(String value) {
            addCriterion("IDCARD =", value, "idcard");
            return (Criteria) this;
        }

        public Criteria andIdcardNotEqualTo(String value) {
            addCriterion("IDCARD <>", value, "idcard");
            return (Criteria) this;
        }

        public Criteria andIdcardGreaterThan(String value) {
            addCriterion("IDCARD >", value, "idcard");
            return (Criteria) this;
        }

        public Criteria andIdcardGreaterThanOrEqualTo(String value) {
            addCriterion("IDCARD >=", value, "idcard");
            return (Criteria) this;
        }

        public Criteria andIdcardLessThan(String value) {
            addCriterion("IDCARD <", value, "idcard");
            return (Criteria) this;
        }

        public Criteria andIdcardLessThanOrEqualTo(String value) {
            addCriterion("IDCARD <=", value, "idcard");
            return (Criteria) this;
        }

        public Criteria andIdcardLike(String value) {
            addCriterion("IDCARD like", value, "idcard");
            return (Criteria) this;
        }

        public Criteria andIdcardNotLike(String value) {
            addCriterion("IDCARD not like", value, "idcard");
            return (Criteria) this;
        }

        public Criteria andIdcardIn(List<String> values) {
            addCriterion("IDCARD in", values, "idcard");
            return (Criteria) this;
        }

        public Criteria andIdcardNotIn(List<String> values) {
            addCriterion("IDCARD not in", values, "idcard");
            return (Criteria) this;
        }

        public Criteria andIdcardBetween(String value1, String value2) {
            addCriterion("IDCARD between", value1, value2, "idcard");
            return (Criteria) this;
        }

        public Criteria andIdcardNotBetween(String value1, String value2) {
            addCriterion("IDCARD not between", value1, value2, "idcard");
            return (Criteria) this;
        }

        public Criteria andTelIsNull() {
            addCriterion("TEL is null");
            return (Criteria) this;
        }

        public Criteria andTelIsNotNull() {
            addCriterion("TEL is not null");
            return (Criteria) this;
        }

        public Criteria andTelEqualTo(String value) {
            addCriterion("TEL =", value, "tel");
            return (Criteria) this;
        }

        public Criteria andTelNotEqualTo(String value) {
            addCriterion("TEL <>", value, "tel");
            return (Criteria) this;
        }

        public Criteria andTelGreaterThan(String value) {
            addCriterion("TEL >", value, "tel");
            return (Criteria) this;
        }

        public Criteria andTelGreaterThanOrEqualTo(String value) {
            addCriterion("TEL >=", value, "tel");
            return (Criteria) this;
        }

        public Criteria andTelLessThan(String value) {
            addCriterion("TEL <", value, "tel");
            return (Criteria) this;
        }

        public Criteria andTelLessThanOrEqualTo(String value) {
            addCriterion("TEL <=", value, "tel");
            return (Criteria) this;
        }

        public Criteria andTelLike(String value) {
            addCriterion("TEL like", value, "tel");
            return (Criteria) this;
        }

        public Criteria andTelNotLike(String value) {
            addCriterion("TEL not like", value, "tel");
            return (Criteria) this;
        }

        public Criteria andTelIn(List<String> values) {
            addCriterion("TEL in", values, "tel");
            return (Criteria) this;
        }

        public Criteria andTelNotIn(List<String> values) {
            addCriterion("TEL not in", values, "tel");
            return (Criteria) this;
        }

        public Criteria andTelBetween(String value1, String value2) {
            addCriterion("TEL between", value1, value2, "tel");
            return (Criteria) this;
        }

        public Criteria andTelNotBetween(String value1, String value2) {
            addCriterion("TEL not between", value1, value2, "tel");
            return (Criteria) this;
        }

        public Criteria andEmailIsNull() {
            addCriterion("EMAIL is null");
            return (Criteria) this;
        }

        public Criteria andEmailIsNotNull() {
            addCriterion("EMAIL is not null");
            return (Criteria) this;
        }

        public Criteria andEmailEqualTo(String value) {
            addCriterion("EMAIL =", value, "email");
            return (Criteria) this;
        }

        public Criteria andEmailNotEqualTo(String value) {
            addCriterion("EMAIL <>", value, "email");
            return (Criteria) this;
        }

        public Criteria andEmailGreaterThan(String value) {
            addCriterion("EMAIL >", value, "email");
            return (Criteria) this;
        }

        public Criteria andEmailGreaterThanOrEqualTo(String value) {
            addCriterion("EMAIL >=", value, "email");
            return (Criteria) this;
        }

        public Criteria andEmailLessThan(String value) {
            addCriterion("EMAIL <", value, "email");
            return (Criteria) this;
        }

        public Criteria andEmailLessThanOrEqualTo(String value) {
            addCriterion("EMAIL <=", value, "email");
            return (Criteria) this;
        }

        public Criteria andEmailLike(String value) {
            addCriterion("EMAIL like", value, "email");
            return (Criteria) this;
        }

        public Criteria andEmailNotLike(String value) {
            addCriterion("EMAIL not like", value, "email");
            return (Criteria) this;
        }

        public Criteria andEmailIn(List<String> values) {
            addCriterion("EMAIL in", values, "email");
            return (Criteria) this;
        }

        public Criteria andEmailNotIn(List<String> values) {
            addCriterion("EMAIL not in", values, "email");
            return (Criteria) this;
        }

        public Criteria andEmailBetween(String value1, String value2) {
            addCriterion("EMAIL between", value1, value2, "email");
            return (Criteria) this;
        }

        public Criteria andEmailNotBetween(String value1, String value2) {
            addCriterion("EMAIL not between", value1, value2, "email");
            return (Criteria) this;
        }

        public Criteria andJoinDateIsNull() {
            addCriterion("JOIN_DATE is null");
            return (Criteria) this;
        }

        public Criteria andJoinDateIsNotNull() {
            addCriterion("JOIN_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andJoinDateEqualTo(Date value) {
            addCriterionForJDBCDate("JOIN_DATE =", value, "joinDate");
            return (Criteria) this;
        }

        public Criteria andJoinDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("JOIN_DATE <>", value, "joinDate");
            return (Criteria) this;
        }

        public Criteria andJoinDateGreaterThan(Date value) {
            addCriterionForJDBCDate("JOIN_DATE >", value, "joinDate");
            return (Criteria) this;
        }

        public Criteria andJoinDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("JOIN_DATE >=", value, "joinDate");
            return (Criteria) this;
        }

        public Criteria andJoinDateLessThan(Date value) {
            addCriterionForJDBCDate("JOIN_DATE <", value, "joinDate");
            return (Criteria) this;
        }

        public Criteria andJoinDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("JOIN_DATE <=", value, "joinDate");
            return (Criteria) this;
        }

        public Criteria andJoinDateIn(List<Date> values) {
            addCriterionForJDBCDate("JOIN_DATE in", values, "joinDate");
            return (Criteria) this;
        }

        public Criteria andJoinDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("JOIN_DATE not in", values, "joinDate");
            return (Criteria) this;
        }

        public Criteria andJoinDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("JOIN_DATE between", value1, value2, "joinDate");
            return (Criteria) this;
        }

        public Criteria andJoinDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("JOIN_DATE not between", value1, value2, "joinDate");
            return (Criteria) this;
        }

        public Criteria andLicenseNoIsNull() {
            addCriterion("LICENSE_NO is null");
            return (Criteria) this;
        }

        public Criteria andLicenseNoIsNotNull() {
            addCriterion("LICENSE_NO is not null");
            return (Criteria) this;
        }

        public Criteria andLicenseNoEqualTo(String value) {
            addCriterion("LICENSE_NO =", value, "licenseNo");
            return (Criteria) this;
        }

        public Criteria andLicenseNoNotEqualTo(String value) {
            addCriterion("LICENSE_NO <>", value, "licenseNo");
            return (Criteria) this;
        }

        public Criteria andLicenseNoGreaterThan(String value) {
            addCriterion("LICENSE_NO >", value, "licenseNo");
            return (Criteria) this;
        }

        public Criteria andLicenseNoGreaterThanOrEqualTo(String value) {
            addCriterion("LICENSE_NO >=", value, "licenseNo");
            return (Criteria) this;
        }

        public Criteria andLicenseNoLessThan(String value) {
            addCriterion("LICENSE_NO <", value, "licenseNo");
            return (Criteria) this;
        }

        public Criteria andLicenseNoLessThanOrEqualTo(String value) {
            addCriterion("LICENSE_NO <=", value, "licenseNo");
            return (Criteria) this;
        }

        public Criteria andLicenseNoLike(String value) {
            addCriterion("LICENSE_NO like", value, "licenseNo");
            return (Criteria) this;
        }

        public Criteria andLicenseNoNotLike(String value) {
            addCriterion("LICENSE_NO not like", value, "licenseNo");
            return (Criteria) this;
        }

        public Criteria andLicenseNoIn(List<String> values) {
            addCriterion("LICENSE_NO in", values, "licenseNo");
            return (Criteria) this;
        }

        public Criteria andLicenseNoNotIn(List<String> values) {
            addCriterion("LICENSE_NO not in", values, "licenseNo");
            return (Criteria) this;
        }

        public Criteria andLicenseNoBetween(String value1, String value2) {
            addCriterion("LICENSE_NO between", value1, value2, "licenseNo");
            return (Criteria) this;
        }

        public Criteria andLicenseNoNotBetween(String value1, String value2) {
            addCriterion("LICENSE_NO not between", value1, value2, "licenseNo");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeIsNull() {
            addCriterion("LICENSE_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeIsNotNull() {
            addCriterion("LICENSE_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeEqualTo(String value) {
            addCriterion("LICENSE_TYPE =", value, "licenseType");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeNotEqualTo(String value) {
            addCriterion("LICENSE_TYPE <>", value, "licenseType");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeGreaterThan(String value) {
            addCriterion("LICENSE_TYPE >", value, "licenseType");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeGreaterThanOrEqualTo(String value) {
            addCriterion("LICENSE_TYPE >=", value, "licenseType");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeLessThan(String value) {
            addCriterion("LICENSE_TYPE <", value, "licenseType");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeLessThanOrEqualTo(String value) {
            addCriterion("LICENSE_TYPE <=", value, "licenseType");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeLike(String value) {
            addCriterion("LICENSE_TYPE like", value, "licenseType");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeNotLike(String value) {
            addCriterion("LICENSE_TYPE not like", value, "licenseType");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeIn(List<String> values) {
            addCriterion("LICENSE_TYPE in", values, "licenseType");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeNotIn(List<String> values) {
            addCriterion("LICENSE_TYPE not in", values, "licenseType");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeBetween(String value1, String value2) {
            addCriterion("LICENSE_TYPE between", value1, value2, "licenseType");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeNotBetween(String value1, String value2) {
            addCriterion("LICENSE_TYPE not between", value1, value2, "licenseType");
            return (Criteria) this;
        }

        public Criteria andLicenseDateIsNull() {
            addCriterion("LICENSE_DATE is null");
            return (Criteria) this;
        }

        public Criteria andLicenseDateIsNotNull() {
            addCriterion("LICENSE_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andLicenseDateEqualTo(String value) {
            addCriterion("LICENSE_DATE =", value, "licenseDate");
            return (Criteria) this;
        }

        public Criteria andLicenseDateNotEqualTo(String value) {
            addCriterion("LICENSE_DATE <>", value, "licenseDate");
            return (Criteria) this;
        }

        public Criteria andLicenseDateGreaterThan(String value) {
            addCriterion("LICENSE_DATE >", value, "licenseDate");
            return (Criteria) this;
        }

        public Criteria andLicenseDateGreaterThanOrEqualTo(String value) {
            addCriterion("LICENSE_DATE >=", value, "licenseDate");
            return (Criteria) this;
        }

        public Criteria andLicenseDateLessThan(String value) {
            addCriterion("LICENSE_DATE <", value, "licenseDate");
            return (Criteria) this;
        }

        public Criteria andLicenseDateLessThanOrEqualTo(String value) {
            addCriterion("LICENSE_DATE <=", value, "licenseDate");
            return (Criteria) this;
        }

        public Criteria andLicenseDateLike(String value) {
            addCriterion("LICENSE_DATE like", value, "licenseDate");
            return (Criteria) this;
        }

        public Criteria andLicenseDateNotLike(String value) {
            addCriterion("LICENSE_DATE not like", value, "licenseDate");
            return (Criteria) this;
        }

        public Criteria andLicenseDateIn(List<String> values) {
            addCriterion("LICENSE_DATE in", values, "licenseDate");
            return (Criteria) this;
        }

        public Criteria andLicenseDateNotIn(List<String> values) {
            addCriterion("LICENSE_DATE not in", values, "licenseDate");
            return (Criteria) this;
        }

        public Criteria andLicenseDateBetween(String value1, String value2) {
            addCriterion("LICENSE_DATE between", value1, value2, "licenseDate");
            return (Criteria) this;
        }

        public Criteria andLicenseDateNotBetween(String value1, String value2) {
            addCriterion("LICENSE_DATE not between", value1, value2, "licenseDate");
            return (Criteria) this;
        }

        public Criteria andAreaNameIsNull() {
            addCriterion("AREA_NAME is null");
            return (Criteria) this;
        }

        public Criteria andAreaNameIsNotNull() {
            addCriterion("AREA_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andAreaNameEqualTo(String value) {
            addCriterion("AREA_NAME =", value, "areaName");
            return (Criteria) this;
        }

        public Criteria andAreaNameNotEqualTo(String value) {
            addCriterion("AREA_NAME <>", value, "areaName");
            return (Criteria) this;
        }

        public Criteria andAreaNameGreaterThan(String value) {
            addCriterion("AREA_NAME >", value, "areaName");
            return (Criteria) this;
        }

        public Criteria andAreaNameGreaterThanOrEqualTo(String value) {
            addCriterion("AREA_NAME >=", value, "areaName");
            return (Criteria) this;
        }

        public Criteria andAreaNameLessThan(String value) {
            addCriterion("AREA_NAME <", value, "areaName");
            return (Criteria) this;
        }

        public Criteria andAreaNameLessThanOrEqualTo(String value) {
            addCriterion("AREA_NAME <=", value, "areaName");
            return (Criteria) this;
        }

        public Criteria andAreaNameLike(String value) {
            addCriterion("AREA_NAME like", value, "areaName");
            return (Criteria) this;
        }

        public Criteria andAreaNameNotLike(String value) {
            addCriterion("AREA_NAME not like", value, "areaName");
            return (Criteria) this;
        }

        public Criteria andAreaNameIn(List<String> values) {
            addCriterion("AREA_NAME in", values, "areaName");
            return (Criteria) this;
        }

        public Criteria andAreaNameNotIn(List<String> values) {
            addCriterion("AREA_NAME not in", values, "areaName");
            return (Criteria) this;
        }

        public Criteria andAreaNameBetween(String value1, String value2) {
            addCriterion("AREA_NAME between", value1, value2, "areaName");
            return (Criteria) this;
        }

        public Criteria andAreaNameNotBetween(String value1, String value2) {
            addCriterion("AREA_NAME not between", value1, value2, "areaName");
            return (Criteria) this;
        }

        public Criteria andUserNameIsNull() {
            addCriterion("USER_NAME is null");
            return (Criteria) this;
        }

        public Criteria andUserNameIsNotNull() {
            addCriterion("USER_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andUserNameEqualTo(String value) {
            addCriterion("USER_NAME =", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameNotEqualTo(String value) {
            addCriterion("USER_NAME <>", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameGreaterThan(String value) {
            addCriterion("USER_NAME >", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameGreaterThanOrEqualTo(String value) {
            addCriterion("USER_NAME >=", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameLessThan(String value) {
            addCriterion("USER_NAME <", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameLessThanOrEqualTo(String value) {
            addCriterion("USER_NAME <=", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameLike(String value) {
            addCriterion("USER_NAME like", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameNotLike(String value) {
            addCriterion("USER_NAME not like", value, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameIn(List<String> values) {
            addCriterion("USER_NAME in", values, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameNotIn(List<String> values) {
            addCriterion("USER_NAME not in", values, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameBetween(String value1, String value2) {
            addCriterion("USER_NAME between", value1, value2, "userName");
            return (Criteria) this;
        }

        public Criteria andUserNameNotBetween(String value1, String value2) {
            addCriterion("USER_NAME not between", value1, value2, "userName");
            return (Criteria) this;
        }

        public Criteria andPasswordIsNull() {
            addCriterion("PASSWORD is null");
            return (Criteria) this;
        }

        public Criteria andPasswordIsNotNull() {
            addCriterion("PASSWORD is not null");
            return (Criteria) this;
        }

        public Criteria andPasswordEqualTo(String value) {
            addCriterion("PASSWORD =", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordNotEqualTo(String value) {
            addCriterion("PASSWORD <>", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordGreaterThan(String value) {
            addCriterion("PASSWORD >", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordGreaterThanOrEqualTo(String value) {
            addCriterion("PASSWORD >=", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordLessThan(String value) {
            addCriterion("PASSWORD <", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordLessThanOrEqualTo(String value) {
            addCriterion("PASSWORD <=", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordLike(String value) {
            addCriterion("PASSWORD like", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordNotLike(String value) {
            addCriterion("PASSWORD not like", value, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordIn(List<String> values) {
            addCriterion("PASSWORD in", values, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordNotIn(List<String> values) {
            addCriterion("PASSWORD not in", values, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordBetween(String value1, String value2) {
            addCriterion("PASSWORD between", value1, value2, "password");
            return (Criteria) this;
        }

        public Criteria andPasswordNotBetween(String value1, String value2) {
            addCriterion("PASSWORD not between", value1, value2, "password");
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

        public Criteria andRoleIdIsNull() {
            addCriterion("ROLE_ID is null");
            return (Criteria) this;
        }

        public Criteria andRoleIdIsNotNull() {
            addCriterion("ROLE_ID is not null");
            return (Criteria) this;
        }

        public Criteria andRoleIdEqualTo(BigDecimal value) {
            addCriterion("ROLE_ID =", value, "roleId");
            return (Criteria) this;
        }

        public Criteria andRoleIdNotEqualTo(BigDecimal value) {
            addCriterion("ROLE_ID <>", value, "roleId");
            return (Criteria) this;
        }

        public Criteria andRoleIdGreaterThan(BigDecimal value) {
            addCriterion("ROLE_ID >", value, "roleId");
            return (Criteria) this;
        }

        public Criteria andRoleIdGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("ROLE_ID >=", value, "roleId");
            return (Criteria) this;
        }

        public Criteria andRoleIdLessThan(BigDecimal value) {
            addCriterion("ROLE_ID <", value, "roleId");
            return (Criteria) this;
        }

        public Criteria andRoleIdLessThanOrEqualTo(BigDecimal value) {
            addCriterion("ROLE_ID <=", value, "roleId");
            return (Criteria) this;
        }

        public Criteria andRoleIdIn(List<BigDecimal> values) {
            addCriterion("ROLE_ID in", values, "roleId");
            return (Criteria) this;
        }

        public Criteria andRoleIdNotIn(List<BigDecimal> values) {
            addCriterion("ROLE_ID not in", values, "roleId");
            return (Criteria) this;
        }

        public Criteria andRoleIdBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("ROLE_ID between", value1, value2, "roleId");
            return (Criteria) this;
        }

        public Criteria andRoleIdNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("ROLE_ID not between", value1, value2, "roleId");
            return (Criteria) this;
        }

        public Criteria andWeixinIdIsNull() {
            addCriterion("WEIXIN_ID is null");
            return (Criteria) this;
        }

        public Criteria andWeixinIdIsNotNull() {
            addCriterion("WEIXIN_ID is not null");
            return (Criteria) this;
        }

        public Criteria andWeixinIdEqualTo(String value) {
            addCriterion("WEIXIN_ID =", value, "weixinId");
            return (Criteria) this;
        }

        public Criteria andWeixinIdNotEqualTo(String value) {
            addCriterion("WEIXIN_ID <>", value, "weixinId");
            return (Criteria) this;
        }

        public Criteria andWeixinIdGreaterThan(String value) {
            addCriterion("WEIXIN_ID >", value, "weixinId");
            return (Criteria) this;
        }

        public Criteria andWeixinIdGreaterThanOrEqualTo(String value) {
            addCriterion("WEIXIN_ID >=", value, "weixinId");
            return (Criteria) this;
        }

        public Criteria andWeixinIdLessThan(String value) {
            addCriterion("WEIXIN_ID <", value, "weixinId");
            return (Criteria) this;
        }

        public Criteria andWeixinIdLessThanOrEqualTo(String value) {
            addCriterion("WEIXIN_ID <=", value, "weixinId");
            return (Criteria) this;
        }

        public Criteria andWeixinIdLike(String value) {
            addCriterion("WEIXIN_ID like", value, "weixinId");
            return (Criteria) this;
        }

        public Criteria andWeixinIdNotLike(String value) {
            addCriterion("WEIXIN_ID not like", value, "weixinId");
            return (Criteria) this;
        }

        public Criteria andWeixinIdIn(List<String> values) {
            addCriterion("WEIXIN_ID in", values, "weixinId");
            return (Criteria) this;
        }

        public Criteria andWeixinIdNotIn(List<String> values) {
            addCriterion("WEIXIN_ID not in", values, "weixinId");
            return (Criteria) this;
        }

        public Criteria andWeixinIdBetween(String value1, String value2) {
            addCriterion("WEIXIN_ID between", value1, value2, "weixinId");
            return (Criteria) this;
        }

        public Criteria andWeixinIdNotBetween(String value1, String value2) {
            addCriterion("WEIXIN_ID not between", value1, value2, "weixinId");
            return (Criteria) this;
        }

        public Criteria andBandingTimeIsNull() {
            addCriterion("BANDING_TIME is null");
            return (Criteria) this;
        }

        public Criteria andBandingTimeIsNotNull() {
            addCriterion("BANDING_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andBandingTimeEqualTo(String value) {
            addCriterion("BANDING_TIME =", value, "bandingTime");
            return (Criteria) this;
        }

        public Criteria andBandingTimeNotEqualTo(String value) {
            addCriterion("BANDING_TIME <>", value, "bandingTime");
            return (Criteria) this;
        }

        public Criteria andBandingTimeGreaterThan(String value) {
            addCriterion("BANDING_TIME >", value, "bandingTime");
            return (Criteria) this;
        }

        public Criteria andBandingTimeGreaterThanOrEqualTo(String value) {
            addCriterion("BANDING_TIME >=", value, "bandingTime");
            return (Criteria) this;
        }

        public Criteria andBandingTimeLessThan(String value) {
            addCriterion("BANDING_TIME <", value, "bandingTime");
            return (Criteria) this;
        }

        public Criteria andBandingTimeLessThanOrEqualTo(String value) {
            addCriterion("BANDING_TIME <=", value, "bandingTime");
            return (Criteria) this;
        }

        public Criteria andBandingTimeLike(String value) {
            addCriterion("BANDING_TIME like", value, "bandingTime");
            return (Criteria) this;
        }

        public Criteria andBandingTimeNotLike(String value) {
            addCriterion("BANDING_TIME not like", value, "bandingTime");
            return (Criteria) this;
        }

        public Criteria andBandingTimeIn(List<String> values) {
            addCriterion("BANDING_TIME in", values, "bandingTime");
            return (Criteria) this;
        }

        public Criteria andBandingTimeNotIn(List<String> values) {
            addCriterion("BANDING_TIME not in", values, "bandingTime");
            return (Criteria) this;
        }

        public Criteria andBandingTimeBetween(String value1, String value2) {
            addCriterion("BANDING_TIME between", value1, value2, "bandingTime");
            return (Criteria) this;
        }

        public Criteria andBandingTimeNotBetween(String value1, String value2) {
            addCriterion("BANDING_TIME not between", value1, value2, "bandingTime");
            return (Criteria) this;
        }

        public Criteria andTel1IsNull() {
            addCriterion("TEL1 is null");
            return (Criteria) this;
        }

        public Criteria andTel1IsNotNull() {
            addCriterion("TEL1 is not null");
            return (Criteria) this;
        }

        public Criteria andTel1EqualTo(String value) {
            addCriterion("TEL1 =", value, "tel1");
            return (Criteria) this;
        }

        public Criteria andTel1NotEqualTo(String value) {
            addCriterion("TEL1 <>", value, "tel1");
            return (Criteria) this;
        }

        public Criteria andTel1GreaterThan(String value) {
            addCriterion("TEL1 >", value, "tel1");
            return (Criteria) this;
        }

        public Criteria andTel1GreaterThanOrEqualTo(String value) {
            addCriterion("TEL1 >=", value, "tel1");
            return (Criteria) this;
        }

        public Criteria andTel1LessThan(String value) {
            addCriterion("TEL1 <", value, "tel1");
            return (Criteria) this;
        }

        public Criteria andTel1LessThanOrEqualTo(String value) {
            addCriterion("TEL1 <=", value, "tel1");
            return (Criteria) this;
        }

        public Criteria andTel1Like(String value) {
            addCriterion("TEL1 like", value, "tel1");
            return (Criteria) this;
        }

        public Criteria andTel1NotLike(String value) {
            addCriterion("TEL1 not like", value, "tel1");
            return (Criteria) this;
        }

        public Criteria andTel1In(List<String> values) {
            addCriterion("TEL1 in", values, "tel1");
            return (Criteria) this;
        }

        public Criteria andTel1NotIn(List<String> values) {
            addCriterion("TEL1 not in", values, "tel1");
            return (Criteria) this;
        }

        public Criteria andTel1Between(String value1, String value2) {
            addCriterion("TEL1 between", value1, value2, "tel1");
            return (Criteria) this;
        }

        public Criteria andTel1NotBetween(String value1, String value2) {
            addCriterion("TEL1 not between", value1, value2, "tel1");
            return (Criteria) this;
        }

        public Criteria andDriverAddrIsNull() {
            addCriterion("DRIVER_ADDR is null");
            return (Criteria) this;
        }

        public Criteria andDriverAddrIsNotNull() {
            addCriterion("DRIVER_ADDR is not null");
            return (Criteria) this;
        }

        public Criteria andDriverAddrEqualTo(String value) {
            addCriterion("DRIVER_ADDR =", value, "driverAddr");
            return (Criteria) this;
        }

        public Criteria andDriverAddrNotEqualTo(String value) {
            addCriterion("DRIVER_ADDR <>", value, "driverAddr");
            return (Criteria) this;
        }

        public Criteria andDriverAddrGreaterThan(String value) {
            addCriterion("DRIVER_ADDR >", value, "driverAddr");
            return (Criteria) this;
        }

        public Criteria andDriverAddrGreaterThanOrEqualTo(String value) {
            addCriterion("DRIVER_ADDR >=", value, "driverAddr");
            return (Criteria) this;
        }

        public Criteria andDriverAddrLessThan(String value) {
            addCriterion("DRIVER_ADDR <", value, "driverAddr");
            return (Criteria) this;
        }

        public Criteria andDriverAddrLessThanOrEqualTo(String value) {
            addCriterion("DRIVER_ADDR <=", value, "driverAddr");
            return (Criteria) this;
        }

        public Criteria andDriverAddrLike(String value) {
            addCriterion("DRIVER_ADDR like", value, "driverAddr");
            return (Criteria) this;
        }

        public Criteria andDriverAddrNotLike(String value) {
            addCriterion("DRIVER_ADDR not like", value, "driverAddr");
            return (Criteria) this;
        }

        public Criteria andDriverAddrIn(List<String> values) {
            addCriterion("DRIVER_ADDR in", values, "driverAddr");
            return (Criteria) this;
        }

        public Criteria andDriverAddrNotIn(List<String> values) {
            addCriterion("DRIVER_ADDR not in", values, "driverAddr");
            return (Criteria) this;
        }

        public Criteria andDriverAddrBetween(String value1, String value2) {
            addCriterion("DRIVER_ADDR between", value1, value2, "driverAddr");
            return (Criteria) this;
        }

        public Criteria andDriverAddrNotBetween(String value1, String value2) {
            addCriterion("DRIVER_ADDR not between", value1, value2, "driverAddr");
            return (Criteria) this;
        }

        public Criteria andLicenseNumIsNull() {
            addCriterion("LICENSE_NUM is null");
            return (Criteria) this;
        }

        public Criteria andLicenseNumIsNotNull() {
            addCriterion("LICENSE_NUM is not null");
            return (Criteria) this;
        }

        public Criteria andLicenseNumEqualTo(String value) {
            addCriterion("LICENSE_NUM =", value, "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseNumNotEqualTo(String value) {
            addCriterion("LICENSE_NUM <>", value, "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseNumGreaterThan(String value) {
            addCriterion("LICENSE_NUM >", value, "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseNumGreaterThanOrEqualTo(String value) {
            addCriterion("LICENSE_NUM >=", value, "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseNumLessThan(String value) {
            addCriterion("LICENSE_NUM <", value, "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseNumLessThanOrEqualTo(String value) {
            addCriterion("LICENSE_NUM <=", value, "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseNumLike(String value) {
            addCriterion("LICENSE_NUM like", value, "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseNumNotLike(String value) {
            addCriterion("LICENSE_NUM not like", value, "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseNumIn(List<String> values) {
            addCriterion("LICENSE_NUM in", values, "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseNumNotIn(List<String> values) {
            addCriterion("LICENSE_NUM not in", values, "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseNumBetween(String value1, String value2) {
            addCriterion("LICENSE_NUM between", value1, value2, "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseNumNotBetween(String value1, String value2) {
            addCriterion("LICENSE_NUM not between", value1, value2, "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseRegIsNull() {
            addCriterion("LICENSE_REG is null");
            return (Criteria) this;
        }

        public Criteria andLicenseRegIsNotNull() {
            addCriterion("LICENSE_REG is not null");
            return (Criteria) this;
        }

        public Criteria andLicenseRegEqualTo(String value) {
            addCriterion("LICENSE_REG =", value, "licenseReg");
            return (Criteria) this;
        }

        public Criteria andLicenseRegNotEqualTo(String value) {
            addCriterion("LICENSE_REG <>", value, "licenseReg");
            return (Criteria) this;
        }

        public Criteria andLicenseRegGreaterThan(String value) {
            addCriterion("LICENSE_REG >", value, "licenseReg");
            return (Criteria) this;
        }

        public Criteria andLicenseRegGreaterThanOrEqualTo(String value) {
            addCriterion("LICENSE_REG >=", value, "licenseReg");
            return (Criteria) this;
        }

        public Criteria andLicenseRegLessThan(String value) {
            addCriterion("LICENSE_REG <", value, "licenseReg");
            return (Criteria) this;
        }

        public Criteria andLicenseRegLessThanOrEqualTo(String value) {
            addCriterion("LICENSE_REG <=", value, "licenseReg");
            return (Criteria) this;
        }

        public Criteria andLicenseRegLike(String value) {
            addCriterion("LICENSE_REG like", value, "licenseReg");
            return (Criteria) this;
        }

        public Criteria andLicenseRegNotLike(String value) {
            addCriterion("LICENSE_REG not like", value, "licenseReg");
            return (Criteria) this;
        }

        public Criteria andLicenseRegIn(List<String> values) {
            addCriterion("LICENSE_REG in", values, "licenseReg");
            return (Criteria) this;
        }

        public Criteria andLicenseRegNotIn(List<String> values) {
            addCriterion("LICENSE_REG not in", values, "licenseReg");
            return (Criteria) this;
        }

        public Criteria andLicenseRegBetween(String value1, String value2) {
            addCriterion("LICENSE_REG between", value1, value2, "licenseReg");
            return (Criteria) this;
        }

        public Criteria andLicenseRegNotBetween(String value1, String value2) {
            addCriterion("LICENSE_REG not between", value1, value2, "licenseReg");
            return (Criteria) this;
        }

        public Criteria andAreaCodeIsNull() {
            addCriterion("AREA_CODE is null");
            return (Criteria) this;
        }

        public Criteria andAreaCodeIsNotNull() {
            addCriterion("AREA_CODE is not null");
            return (Criteria) this;
        }

        public Criteria andAreaCodeEqualTo(String value) {
            addCriterion("AREA_CODE =", value, "areaCode");
            return (Criteria) this;
        }

        public Criteria andAreaCodeNotEqualTo(String value) {
            addCriterion("AREA_CODE <>", value, "areaCode");
            return (Criteria) this;
        }

        public Criteria andAreaCodeGreaterThan(String value) {
            addCriterion("AREA_CODE >", value, "areaCode");
            return (Criteria) this;
        }

        public Criteria andAreaCodeGreaterThanOrEqualTo(String value) {
            addCriterion("AREA_CODE >=", value, "areaCode");
            return (Criteria) this;
        }

        public Criteria andAreaCodeLessThan(String value) {
            addCriterion("AREA_CODE <", value, "areaCode");
            return (Criteria) this;
        }

        public Criteria andAreaCodeLessThanOrEqualTo(String value) {
            addCriterion("AREA_CODE <=", value, "areaCode");
            return (Criteria) this;
        }

        public Criteria andAreaCodeLike(String value) {
            addCriterion("AREA_CODE like", value, "areaCode");
            return (Criteria) this;
        }

        public Criteria andAreaCodeNotLike(String value) {
            addCriterion("AREA_CODE not like", value, "areaCode");
            return (Criteria) this;
        }

        public Criteria andAreaCodeIn(List<String> values) {
            addCriterion("AREA_CODE in", values, "areaCode");
            return (Criteria) this;
        }

        public Criteria andAreaCodeNotIn(List<String> values) {
            addCriterion("AREA_CODE not in", values, "areaCode");
            return (Criteria) this;
        }

        public Criteria andAreaCodeBetween(String value1, String value2) {
            addCriterion("AREA_CODE between", value1, value2, "areaCode");
            return (Criteria) this;
        }

        public Criteria andAreaCodeNotBetween(String value1, String value2) {
            addCriterion("AREA_CODE not between", value1, value2, "areaCode");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeIsNull() {
            addCriterion("DRVIER_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeIsNotNull() {
            addCriterion("DRVIER_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeEqualTo(String value) {
            addCriterion("DRVIER_TYPE =", value, "drvierType");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeNotEqualTo(String value) {
            addCriterion("DRVIER_TYPE <>", value, "drvierType");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeGreaterThan(String value) {
            addCriterion("DRVIER_TYPE >", value, "drvierType");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeGreaterThanOrEqualTo(String value) {
            addCriterion("DRVIER_TYPE >=", value, "drvierType");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeLessThan(String value) {
            addCriterion("DRVIER_TYPE <", value, "drvierType");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeLessThanOrEqualTo(String value) {
            addCriterion("DRVIER_TYPE <=", value, "drvierType");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeLike(String value) {
            addCriterion("DRVIER_TYPE like", value, "drvierType");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeNotLike(String value) {
            addCriterion("DRVIER_TYPE not like", value, "drvierType");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeIn(List<String> values) {
            addCriterion("DRVIER_TYPE in", values, "drvierType");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeNotIn(List<String> values) {
            addCriterion("DRVIER_TYPE not in", values, "drvierType");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeBetween(String value1, String value2) {
            addCriterion("DRVIER_TYPE between", value1, value2, "drvierType");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeNotBetween(String value1, String value2) {
            addCriterion("DRVIER_TYPE not between", value1, value2, "drvierType");
            return (Criteria) this;
        }

        public Criteria andLicenseExaminationDateIsNull() {
            addCriterion("LICENSE_EXAMINATION_DATE is null");
            return (Criteria) this;
        }

        public Criteria andLicenseExaminationDateIsNotNull() {
            addCriterion("LICENSE_EXAMINATION_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andLicenseExaminationDateEqualTo(Date value) {
            addCriterionForJDBCDate("LICENSE_EXAMINATION_DATE =", value, "licenseExaminationDate");
            return (Criteria) this;
        }

        public Criteria andLicenseExaminationDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("LICENSE_EXAMINATION_DATE <>", value, "licenseExaminationDate");
            return (Criteria) this;
        }

        public Criteria andLicenseExaminationDateGreaterThan(Date value) {
            addCriterionForJDBCDate("LICENSE_EXAMINATION_DATE >", value, "licenseExaminationDate");
            return (Criteria) this;
        }

        public Criteria andLicenseExaminationDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("LICENSE_EXAMINATION_DATE >=", value, "licenseExaminationDate");
            return (Criteria) this;
        }

        public Criteria andLicenseExaminationDateLessThan(Date value) {
            addCriterionForJDBCDate("LICENSE_EXAMINATION_DATE <", value, "licenseExaminationDate");
            return (Criteria) this;
        }

        public Criteria andLicenseExaminationDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("LICENSE_EXAMINATION_DATE <=", value, "licenseExaminationDate");
            return (Criteria) this;
        }

        public Criteria andLicenseExaminationDateIn(List<Date> values) {
            addCriterionForJDBCDate("LICENSE_EXAMINATION_DATE in", values, "licenseExaminationDate");
            return (Criteria) this;
        }

        public Criteria andLicenseExaminationDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("LICENSE_EXAMINATION_DATE not in", values, "licenseExaminationDate");
            return (Criteria) this;
        }

        public Criteria andLicenseExaminationDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("LICENSE_EXAMINATION_DATE between", value1, value2, "licenseExaminationDate");
            return (Criteria) this;
        }

        public Criteria andLicenseExaminationDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("LICENSE_EXAMINATION_DATE not between", value1, value2, "licenseExaminationDate");
            return (Criteria) this;
        }

        public Criteria andQualificationExaminationDateIsNull() {
            addCriterion("QUALIFICATION_EXAMINATION_DATE is null");
            return (Criteria) this;
        }

        public Criteria andQualificationExaminationDateIsNotNull() {
            addCriterion("QUALIFICATION_EXAMINATION_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andQualificationExaminationDateEqualTo(Date value) {
            addCriterionForJDBCDate("QUALIFICATION_EXAMINATION_DATE =", value, "qualificationExaminationDate");
            return (Criteria) this;
        }

        public Criteria andQualificationExaminationDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("QUALIFICATION_EXAMINATION_DATE <>", value, "qualificationExaminationDate");
            return (Criteria) this;
        }

        public Criteria andQualificationExaminationDateGreaterThan(Date value) {
            addCriterionForJDBCDate("QUALIFICATION_EXAMINATION_DATE >", value, "qualificationExaminationDate");
            return (Criteria) this;
        }

        public Criteria andQualificationExaminationDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("QUALIFICATION_EXAMINATION_DATE >=", value, "qualificationExaminationDate");
            return (Criteria) this;
        }

        public Criteria andQualificationExaminationDateLessThan(Date value) {
            addCriterionForJDBCDate("QUALIFICATION_EXAMINATION_DATE <", value, "qualificationExaminationDate");
            return (Criteria) this;
        }

        public Criteria andQualificationExaminationDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("QUALIFICATION_EXAMINATION_DATE <=", value, "qualificationExaminationDate");
            return (Criteria) this;
        }

        public Criteria andQualificationExaminationDateIn(List<Date> values) {
            addCriterionForJDBCDate("QUALIFICATION_EXAMINATION_DATE in", values, "qualificationExaminationDate");
            return (Criteria) this;
        }

        public Criteria andQualificationExaminationDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("QUALIFICATION_EXAMINATION_DATE not in", values, "qualificationExaminationDate");
            return (Criteria) this;
        }

        public Criteria andQualificationExaminationDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("QUALIFICATION_EXAMINATION_DATE between", value1, value2, "qualificationExaminationDate");
            return (Criteria) this;
        }

        public Criteria andQualificationExaminationDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("QUALIFICATION_EXAMINATION_DATE not between", value1, value2, "qualificationExaminationDate");
            return (Criteria) this;
        }

        public Criteria andECodeLikeInsensitive(String value) {
            addCriterion("upper(E_CODE) like", value.toUpperCase(), "eCode");
            return (Criteria) this;
        }

        public Criteria andEEnameLikeInsensitive(String value) {
            addCriterion("upper(E_ENAME) like", value.toUpperCase(), "eEname");
            return (Criteria) this;
        }

        public Criteria andECnameLikeInsensitive(String value) {
            addCriterion("upper(E_CNAME) like", value.toUpperCase(), "eCname");
            return (Criteria) this;
        }

        public Criteria andIdcardLikeInsensitive(String value) {
            addCriterion("upper(IDCARD) like", value.toUpperCase(), "idcard");
            return (Criteria) this;
        }

        public Criteria andTelLikeInsensitive(String value) {
            addCriterion("upper(TEL) like", value.toUpperCase(), "tel");
            return (Criteria) this;
        }

        public Criteria andEmailLikeInsensitive(String value) {
            addCriterion("upper(EMAIL) like", value.toUpperCase(), "email");
            return (Criteria) this;
        }

        public Criteria andLicenseNoLikeInsensitive(String value) {
            addCriterion("upper(LICENSE_NO) like", value.toUpperCase(), "licenseNo");
            return (Criteria) this;
        }

        public Criteria andLicenseTypeLikeInsensitive(String value) {
            addCriterion("upper(LICENSE_TYPE) like", value.toUpperCase(), "licenseType");
            return (Criteria) this;
        }

        public Criteria andLicenseDateLikeInsensitive(String value) {
            addCriterion("upper(LICENSE_DATE) like", value.toUpperCase(), "licenseDate");
            return (Criteria) this;
        }

        public Criteria andAreaNameLikeInsensitive(String value) {
            addCriterion("upper(AREA_NAME) like", value.toUpperCase(), "areaName");
            return (Criteria) this;
        }

        public Criteria andUserNameLikeInsensitive(String value) {
            addCriterion("upper(USER_NAME) like", value.toUpperCase(), "userName");
            return (Criteria) this;
        }

        public Criteria andPasswordLikeInsensitive(String value) {
            addCriterion("upper(PASSWORD) like", value.toUpperCase(), "password");
            return (Criteria) this;
        }

        public Criteria andWeixinIdLikeInsensitive(String value) {
            addCriterion("upper(WEIXIN_ID) like", value.toUpperCase(), "weixinId");
            return (Criteria) this;
        }

        public Criteria andBandingTimeLikeInsensitive(String value) {
            addCriterion("upper(BANDING_TIME) like", value.toUpperCase(), "bandingTime");
            return (Criteria) this;
        }

        public Criteria andTel1LikeInsensitive(String value) {
            addCriterion("upper(TEL1) like", value.toUpperCase(), "tel1");
            return (Criteria) this;
        }

        public Criteria andDriverAddrLikeInsensitive(String value) {
            addCriterion("upper(DRIVER_ADDR) like", value.toUpperCase(), "driverAddr");
            return (Criteria) this;
        }

        public Criteria andLicenseNumLikeInsensitive(String value) {
            addCriterion("upper(LICENSE_NUM) like", value.toUpperCase(), "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseRegLikeInsensitive(String value) {
            addCriterion("upper(LICENSE_REG) like", value.toUpperCase(), "licenseReg");
            return (Criteria) this;
        }

        public Criteria andAreaCodeLikeInsensitive(String value) {
            addCriterion("upper(AREA_CODE) like", value.toUpperCase(), "areaCode");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeLikeInsensitive(String value) {
            addCriterion("upper(DRVIER_TYPE) like", value.toUpperCase(), "drvierType");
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