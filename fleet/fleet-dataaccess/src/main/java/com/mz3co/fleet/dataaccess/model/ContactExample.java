package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class ContactExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public ContactExample() {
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

        public Criteria andCodeIsNull() {
            addCriterion("CODE is null");
            return (Criteria) this;
        }

        public Criteria andCodeIsNotNull() {
            addCriterion("CODE is not null");
            return (Criteria) this;
        }

        public Criteria andCodeEqualTo(String value) {
            addCriterion("CODE =", value, "code");
            return (Criteria) this;
        }

        public Criteria andCodeNotEqualTo(String value) {
            addCriterion("CODE <>", value, "code");
            return (Criteria) this;
        }

        public Criteria andCodeGreaterThan(String value) {
            addCriterion("CODE >", value, "code");
            return (Criteria) this;
        }

        public Criteria andCodeGreaterThanOrEqualTo(String value) {
            addCriterion("CODE >=", value, "code");
            return (Criteria) this;
        }

        public Criteria andCodeLessThan(String value) {
            addCriterion("CODE <", value, "code");
            return (Criteria) this;
        }

        public Criteria andCodeLessThanOrEqualTo(String value) {
            addCriterion("CODE <=", value, "code");
            return (Criteria) this;
        }

        public Criteria andCodeLike(String value) {
            addCriterion("CODE like", value, "code");
            return (Criteria) this;
        }

        public Criteria andCodeNotLike(String value) {
            addCriterion("CODE not like", value, "code");
            return (Criteria) this;
        }

        public Criteria andCodeIn(List<String> values) {
            addCriterion("CODE in", values, "code");
            return (Criteria) this;
        }

        public Criteria andCodeNotIn(List<String> values) {
            addCriterion("CODE not in", values, "code");
            return (Criteria) this;
        }

        public Criteria andCodeBetween(String value1, String value2) {
            addCriterion("CODE between", value1, value2, "code");
            return (Criteria) this;
        }

        public Criteria andCodeNotBetween(String value1, String value2) {
            addCriterion("CODE not between", value1, value2, "code");
            return (Criteria) this;
        }

        public Criteria andEnameIsNull() {
            addCriterion("ENAME is null");
            return (Criteria) this;
        }

        public Criteria andEnameIsNotNull() {
            addCriterion("ENAME is not null");
            return (Criteria) this;
        }

        public Criteria andEnameEqualTo(String value) {
            addCriterion("ENAME =", value, "ename");
            return (Criteria) this;
        }

        public Criteria andEnameNotEqualTo(String value) {
            addCriterion("ENAME <>", value, "ename");
            return (Criteria) this;
        }

        public Criteria andEnameGreaterThan(String value) {
            addCriterion("ENAME >", value, "ename");
            return (Criteria) this;
        }

        public Criteria andEnameGreaterThanOrEqualTo(String value) {
            addCriterion("ENAME >=", value, "ename");
            return (Criteria) this;
        }

        public Criteria andEnameLessThan(String value) {
            addCriterion("ENAME <", value, "ename");
            return (Criteria) this;
        }

        public Criteria andEnameLessThanOrEqualTo(String value) {
            addCriterion("ENAME <=", value, "ename");
            return (Criteria) this;
        }

        public Criteria andEnameLike(String value) {
            addCriterion("ENAME like", value, "ename");
            return (Criteria) this;
        }

        public Criteria andEnameNotLike(String value) {
            addCriterion("ENAME not like", value, "ename");
            return (Criteria) this;
        }

        public Criteria andEnameIn(List<String> values) {
            addCriterion("ENAME in", values, "ename");
            return (Criteria) this;
        }

        public Criteria andEnameNotIn(List<String> values) {
            addCriterion("ENAME not in", values, "ename");
            return (Criteria) this;
        }

        public Criteria andEnameBetween(String value1, String value2) {
            addCriterion("ENAME between", value1, value2, "ename");
            return (Criteria) this;
        }

        public Criteria andEnameNotBetween(String value1, String value2) {
            addCriterion("ENAME not between", value1, value2, "ename");
            return (Criteria) this;
        }

        public Criteria andCnameIsNull() {
            addCriterion("CNAME is null");
            return (Criteria) this;
        }

        public Criteria andCnameIsNotNull() {
            addCriterion("CNAME is not null");
            return (Criteria) this;
        }

        public Criteria andCnameEqualTo(String value) {
            addCriterion("CNAME =", value, "cname");
            return (Criteria) this;
        }

        public Criteria andCnameNotEqualTo(String value) {
            addCriterion("CNAME <>", value, "cname");
            return (Criteria) this;
        }

        public Criteria andCnameGreaterThan(String value) {
            addCriterion("CNAME >", value, "cname");
            return (Criteria) this;
        }

        public Criteria andCnameGreaterThanOrEqualTo(String value) {
            addCriterion("CNAME >=", value, "cname");
            return (Criteria) this;
        }

        public Criteria andCnameLessThan(String value) {
            addCriterion("CNAME <", value, "cname");
            return (Criteria) this;
        }

        public Criteria andCnameLessThanOrEqualTo(String value) {
            addCriterion("CNAME <=", value, "cname");
            return (Criteria) this;
        }

        public Criteria andCnameLike(String value) {
            addCriterion("CNAME like", value, "cname");
            return (Criteria) this;
        }

        public Criteria andCnameNotLike(String value) {
            addCriterion("CNAME not like", value, "cname");
            return (Criteria) this;
        }

        public Criteria andCnameIn(List<String> values) {
            addCriterion("CNAME in", values, "cname");
            return (Criteria) this;
        }

        public Criteria andCnameNotIn(List<String> values) {
            addCriterion("CNAME not in", values, "cname");
            return (Criteria) this;
        }

        public Criteria andCnameBetween(String value1, String value2) {
            addCriterion("CNAME between", value1, value2, "cname");
            return (Criteria) this;
        }

        public Criteria andCnameNotBetween(String value1, String value2) {
            addCriterion("CNAME not between", value1, value2, "cname");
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

        public Criteria andAddrIsNull() {
            addCriterion("ADDR is null");
            return (Criteria) this;
        }

        public Criteria andAddrIsNotNull() {
            addCriterion("ADDR is not null");
            return (Criteria) this;
        }

        public Criteria andAddrEqualTo(String value) {
            addCriterion("ADDR =", value, "addr");
            return (Criteria) this;
        }

        public Criteria andAddrNotEqualTo(String value) {
            addCriterion("ADDR <>", value, "addr");
            return (Criteria) this;
        }

        public Criteria andAddrGreaterThan(String value) {
            addCriterion("ADDR >", value, "addr");
            return (Criteria) this;
        }

        public Criteria andAddrGreaterThanOrEqualTo(String value) {
            addCriterion("ADDR >=", value, "addr");
            return (Criteria) this;
        }

        public Criteria andAddrLessThan(String value) {
            addCriterion("ADDR <", value, "addr");
            return (Criteria) this;
        }

        public Criteria andAddrLessThanOrEqualTo(String value) {
            addCriterion("ADDR <=", value, "addr");
            return (Criteria) this;
        }

        public Criteria andAddrLike(String value) {
            addCriterion("ADDR like", value, "addr");
            return (Criteria) this;
        }

        public Criteria andAddrNotLike(String value) {
            addCriterion("ADDR not like", value, "addr");
            return (Criteria) this;
        }

        public Criteria andAddrIn(List<String> values) {
            addCriterion("ADDR in", values, "addr");
            return (Criteria) this;
        }

        public Criteria andAddrNotIn(List<String> values) {
            addCriterion("ADDR not in", values, "addr");
            return (Criteria) this;
        }

        public Criteria andAddrBetween(String value1, String value2) {
            addCriterion("ADDR between", value1, value2, "addr");
            return (Criteria) this;
        }

        public Criteria andAddrNotBetween(String value1, String value2) {
            addCriterion("ADDR not between", value1, value2, "addr");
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

        public Criteria andClearingAccountIsNull() {
            addCriterion("CLEARING_ACCOUNT is null");
            return (Criteria) this;
        }

        public Criteria andClearingAccountIsNotNull() {
            addCriterion("CLEARING_ACCOUNT is not null");
            return (Criteria) this;
        }

        public Criteria andClearingAccountEqualTo(String value) {
            addCriterion("CLEARING_ACCOUNT =", value, "clearingAccount");
            return (Criteria) this;
        }

        public Criteria andClearingAccountNotEqualTo(String value) {
            addCriterion("CLEARING_ACCOUNT <>", value, "clearingAccount");
            return (Criteria) this;
        }

        public Criteria andClearingAccountGreaterThan(String value) {
            addCriterion("CLEARING_ACCOUNT >", value, "clearingAccount");
            return (Criteria) this;
        }

        public Criteria andClearingAccountGreaterThanOrEqualTo(String value) {
            addCriterion("CLEARING_ACCOUNT >=", value, "clearingAccount");
            return (Criteria) this;
        }

        public Criteria andClearingAccountLessThan(String value) {
            addCriterion("CLEARING_ACCOUNT <", value, "clearingAccount");
            return (Criteria) this;
        }

        public Criteria andClearingAccountLessThanOrEqualTo(String value) {
            addCriterion("CLEARING_ACCOUNT <=", value, "clearingAccount");
            return (Criteria) this;
        }

        public Criteria andClearingAccountLike(String value) {
            addCriterion("CLEARING_ACCOUNT like", value, "clearingAccount");
            return (Criteria) this;
        }

        public Criteria andClearingAccountNotLike(String value) {
            addCriterion("CLEARING_ACCOUNT not like", value, "clearingAccount");
            return (Criteria) this;
        }

        public Criteria andClearingAccountIn(List<String> values) {
            addCriterion("CLEARING_ACCOUNT in", values, "clearingAccount");
            return (Criteria) this;
        }

        public Criteria andClearingAccountNotIn(List<String> values) {
            addCriterion("CLEARING_ACCOUNT not in", values, "clearingAccount");
            return (Criteria) this;
        }

        public Criteria andClearingAccountBetween(String value1, String value2) {
            addCriterion("CLEARING_ACCOUNT between", value1, value2, "clearingAccount");
            return (Criteria) this;
        }

        public Criteria andClearingAccountNotBetween(String value1, String value2) {
            addCriterion("CLEARING_ACCOUNT not between", value1, value2, "clearingAccount");
            return (Criteria) this;
        }

        public Criteria andEmpNameIsNull() {
            addCriterion("EMP_NAME is null");
            return (Criteria) this;
        }

        public Criteria andEmpNameIsNotNull() {
            addCriterion("EMP_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andEmpNameEqualTo(String value) {
            addCriterion("EMP_NAME =", value, "empName");
            return (Criteria) this;
        }

        public Criteria andEmpNameNotEqualTo(String value) {
            addCriterion("EMP_NAME <>", value, "empName");
            return (Criteria) this;
        }

        public Criteria andEmpNameGreaterThan(String value) {
            addCriterion("EMP_NAME >", value, "empName");
            return (Criteria) this;
        }

        public Criteria andEmpNameGreaterThanOrEqualTo(String value) {
            addCriterion("EMP_NAME >=", value, "empName");
            return (Criteria) this;
        }

        public Criteria andEmpNameLessThan(String value) {
            addCriterion("EMP_NAME <", value, "empName");
            return (Criteria) this;
        }

        public Criteria andEmpNameLessThanOrEqualTo(String value) {
            addCriterion("EMP_NAME <=", value, "empName");
            return (Criteria) this;
        }

        public Criteria andEmpNameLike(String value) {
            addCriterion("EMP_NAME like", value, "empName");
            return (Criteria) this;
        }

        public Criteria andEmpNameNotLike(String value) {
            addCriterion("EMP_NAME not like", value, "empName");
            return (Criteria) this;
        }

        public Criteria andEmpNameIn(List<String> values) {
            addCriterion("EMP_NAME in", values, "empName");
            return (Criteria) this;
        }

        public Criteria andEmpNameNotIn(List<String> values) {
            addCriterion("EMP_NAME not in", values, "empName");
            return (Criteria) this;
        }

        public Criteria andEmpNameBetween(String value1, String value2) {
            addCriterion("EMP_NAME between", value1, value2, "empName");
            return (Criteria) this;
        }

        public Criteria andEmpNameNotBetween(String value1, String value2) {
            addCriterion("EMP_NAME not between", value1, value2, "empName");
            return (Criteria) this;
        }

        public Criteria andEmpIdIsNull() {
            addCriterion("EMP_ID is null");
            return (Criteria) this;
        }

        public Criteria andEmpIdIsNotNull() {
            addCriterion("EMP_ID is not null");
            return (Criteria) this;
        }

        public Criteria andEmpIdEqualTo(Long value) {
            addCriterion("EMP_ID =", value, "empId");
            return (Criteria) this;
        }

        public Criteria andEmpIdNotEqualTo(Long value) {
            addCriterion("EMP_ID <>", value, "empId");
            return (Criteria) this;
        }

        public Criteria andEmpIdGreaterThan(Long value) {
            addCriterion("EMP_ID >", value, "empId");
            return (Criteria) this;
        }

        public Criteria andEmpIdGreaterThanOrEqualTo(Long value) {
            addCriterion("EMP_ID >=", value, "empId");
            return (Criteria) this;
        }

        public Criteria andEmpIdLessThan(Long value) {
            addCriterion("EMP_ID <", value, "empId");
            return (Criteria) this;
        }

        public Criteria andEmpIdLessThanOrEqualTo(Long value) {
            addCriterion("EMP_ID <=", value, "empId");
            return (Criteria) this;
        }

        public Criteria andEmpIdIn(List<Long> values) {
            addCriterion("EMP_ID in", values, "empId");
            return (Criteria) this;
        }

        public Criteria andEmpIdNotIn(List<Long> values) {
            addCriterion("EMP_ID not in", values, "empId");
            return (Criteria) this;
        }

        public Criteria andEmpIdBetween(Long value1, Long value2) {
            addCriterion("EMP_ID between", value1, value2, "empId");
            return (Criteria) this;
        }

        public Criteria andEmpIdNotBetween(Long value1, Long value2) {
            addCriterion("EMP_ID not between", value1, value2, "empId");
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

        public Criteria andIsDhyIsNull() {
            addCriterion("IS_DHY is null");
            return (Criteria) this;
        }

        public Criteria andIsDhyIsNotNull() {
            addCriterion("IS_DHY is not null");
            return (Criteria) this;
        }

        public Criteria andIsDhyEqualTo(String value) {
            addCriterion("IS_DHY =", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyNotEqualTo(String value) {
            addCriterion("IS_DHY <>", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyGreaterThan(String value) {
            addCriterion("IS_DHY >", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyGreaterThanOrEqualTo(String value) {
            addCriterion("IS_DHY >=", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyLessThan(String value) {
            addCriterion("IS_DHY <", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyLessThanOrEqualTo(String value) {
            addCriterion("IS_DHY <=", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyLike(String value) {
            addCriterion("IS_DHY like", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyNotLike(String value) {
            addCriterion("IS_DHY not like", value, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyIn(List<String> values) {
            addCriterion("IS_DHY in", values, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyNotIn(List<String> values) {
            addCriterion("IS_DHY not in", values, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyBetween(String value1, String value2) {
            addCriterion("IS_DHY between", value1, value2, "isDhy");
            return (Criteria) this;
        }

        public Criteria andIsDhyNotBetween(String value1, String value2) {
            addCriterion("IS_DHY not between", value1, value2, "isDhy");
            return (Criteria) this;
        }

        public Criteria andTypeIsNull() {
            addCriterion("TYPE is null");
            return (Criteria) this;
        }

        public Criteria andTypeIsNotNull() {
            addCriterion("TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andTypeEqualTo(String value) {
            addCriterion("TYPE =", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeNotEqualTo(String value) {
            addCriterion("TYPE <>", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeGreaterThan(String value) {
            addCriterion("TYPE >", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeGreaterThanOrEqualTo(String value) {
            addCriterion("TYPE >=", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeLessThan(String value) {
            addCriterion("TYPE <", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeLessThanOrEqualTo(String value) {
            addCriterion("TYPE <=", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeLike(String value) {
            addCriterion("TYPE like", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeNotLike(String value) {
            addCriterion("TYPE not like", value, "type");
            return (Criteria) this;
        }

        public Criteria andTypeIn(List<String> values) {
            addCriterion("TYPE in", values, "type");
            return (Criteria) this;
        }

        public Criteria andTypeNotIn(List<String> values) {
            addCriterion("TYPE not in", values, "type");
            return (Criteria) this;
        }

        public Criteria andTypeBetween(String value1, String value2) {
            addCriterion("TYPE between", value1, value2, "type");
            return (Criteria) this;
        }

        public Criteria andTypeNotBetween(String value1, String value2) {
            addCriterion("TYPE not between", value1, value2, "type");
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

        public Criteria andIsjkIsNull() {
            addCriterion("ISJK is null");
            return (Criteria) this;
        }

        public Criteria andIsjkIsNotNull() {
            addCriterion("ISJK is not null");
            return (Criteria) this;
        }

        public Criteria andIsjkEqualTo(String value) {
            addCriterion("ISJK =", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkNotEqualTo(String value) {
            addCriterion("ISJK <>", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkGreaterThan(String value) {
            addCriterion("ISJK >", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkGreaterThanOrEqualTo(String value) {
            addCriterion("ISJK >=", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkLessThan(String value) {
            addCriterion("ISJK <", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkLessThanOrEqualTo(String value) {
            addCriterion("ISJK <=", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkLike(String value) {
            addCriterion("ISJK like", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkNotLike(String value) {
            addCriterion("ISJK not like", value, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkIn(List<String> values) {
            addCriterion("ISJK in", values, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkNotIn(List<String> values) {
            addCriterion("ISJK not in", values, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkBetween(String value1, String value2) {
            addCriterion("ISJK between", value1, value2, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsjkNotBetween(String value1, String value2) {
            addCriterion("ISJK not between", value1, value2, "isjk");
            return (Criteria) this;
        }

        public Criteria andIsxcIsNull() {
            addCriterion("ISXC is null");
            return (Criteria) this;
        }

        public Criteria andIsxcIsNotNull() {
            addCriterion("ISXC is not null");
            return (Criteria) this;
        }

        public Criteria andIsxcEqualTo(String value) {
            addCriterion("ISXC =", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcNotEqualTo(String value) {
            addCriterion("ISXC <>", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcGreaterThan(String value) {
            addCriterion("ISXC >", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcGreaterThanOrEqualTo(String value) {
            addCriterion("ISXC >=", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcLessThan(String value) {
            addCriterion("ISXC <", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcLessThanOrEqualTo(String value) {
            addCriterion("ISXC <=", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcLike(String value) {
            addCriterion("ISXC like", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcNotLike(String value) {
            addCriterion("ISXC not like", value, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcIn(List<String> values) {
            addCriterion("ISXC in", values, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcNotIn(List<String> values) {
            addCriterion("ISXC not in", values, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcBetween(String value1, String value2) {
            addCriterion("ISXC between", value1, value2, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsxcNotBetween(String value1, String value2) {
            addCriterion("ISXC not between", value1, value2, "isxc");
            return (Criteria) this;
        }

        public Criteria andIsshIsNull() {
            addCriterion("ISSH is null");
            return (Criteria) this;
        }

        public Criteria andIsshIsNotNull() {
            addCriterion("ISSH is not null");
            return (Criteria) this;
        }

        public Criteria andIsshEqualTo(String value) {
            addCriterion("ISSH =", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshNotEqualTo(String value) {
            addCriterion("ISSH <>", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshGreaterThan(String value) {
            addCriterion("ISSH >", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshGreaterThanOrEqualTo(String value) {
            addCriterion("ISSH >=", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshLessThan(String value) {
            addCriterion("ISSH <", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshLessThanOrEqualTo(String value) {
            addCriterion("ISSH <=", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshLike(String value) {
            addCriterion("ISSH like", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshNotLike(String value) {
            addCriterion("ISSH not like", value, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshIn(List<String> values) {
            addCriterion("ISSH in", values, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshNotIn(List<String> values) {
            addCriterion("ISSH not in", values, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshBetween(String value1, String value2) {
            addCriterion("ISSH between", value1, value2, "issh");
            return (Criteria) this;
        }

        public Criteria andIsshNotBetween(String value1, String value2) {
            addCriterion("ISSH not between", value1, value2, "issh");
            return (Criteria) this;
        }

        public Criteria andIslcIsNull() {
            addCriterion("ISLC is null");
            return (Criteria) this;
        }

        public Criteria andIslcIsNotNull() {
            addCriterion("ISLC is not null");
            return (Criteria) this;
        }

        public Criteria andIslcEqualTo(String value) {
            addCriterion("ISLC =", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcNotEqualTo(String value) {
            addCriterion("ISLC <>", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcGreaterThan(String value) {
            addCriterion("ISLC >", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcGreaterThanOrEqualTo(String value) {
            addCriterion("ISLC >=", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcLessThan(String value) {
            addCriterion("ISLC <", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcLessThanOrEqualTo(String value) {
            addCriterion("ISLC <=", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcLike(String value) {
            addCriterion("ISLC like", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcNotLike(String value) {
            addCriterion("ISLC not like", value, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcIn(List<String> values) {
            addCriterion("ISLC in", values, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcNotIn(List<String> values) {
            addCriterion("ISLC not in", values, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcBetween(String value1, String value2) {
            addCriterion("ISLC between", value1, value2, "islc");
            return (Criteria) this;
        }

        public Criteria andIslcNotBetween(String value1, String value2) {
            addCriterion("ISLC not between", value1, value2, "islc");
            return (Criteria) this;
        }

        public Criteria andIswhpIsNull() {
            addCriterion("ISWHP is null");
            return (Criteria) this;
        }

        public Criteria andIswhpIsNotNull() {
            addCriterion("ISWHP is not null");
            return (Criteria) this;
        }

        public Criteria andIswhpEqualTo(String value) {
            addCriterion("ISWHP =", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpNotEqualTo(String value) {
            addCriterion("ISWHP <>", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpGreaterThan(String value) {
            addCriterion("ISWHP >", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpGreaterThanOrEqualTo(String value) {
            addCriterion("ISWHP >=", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpLessThan(String value) {
            addCriterion("ISWHP <", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpLessThanOrEqualTo(String value) {
            addCriterion("ISWHP <=", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpLike(String value) {
            addCriterion("ISWHP like", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpNotLike(String value) {
            addCriterion("ISWHP not like", value, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpIn(List<String> values) {
            addCriterion("ISWHP in", values, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpNotIn(List<String> values) {
            addCriterion("ISWHP not in", values, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpBetween(String value1, String value2) {
            addCriterion("ISWHP between", value1, value2, "iswhp");
            return (Criteria) this;
        }

        public Criteria andIswhpNotBetween(String value1, String value2) {
            addCriterion("ISWHP not between", value1, value2, "iswhp");
            return (Criteria) this;
        }

        public Criteria andCostChangeIsNull() {
            addCriterion("COST_CHANGE is null");
            return (Criteria) this;
        }

        public Criteria andCostChangeIsNotNull() {
            addCriterion("COST_CHANGE is not null");
            return (Criteria) this;
        }

        public Criteria andCostChangeEqualTo(Long value) {
            addCriterion("COST_CHANGE =", value, "costChange");
            return (Criteria) this;
        }

        public Criteria andCostChangeNotEqualTo(Long value) {
            addCriterion("COST_CHANGE <>", value, "costChange");
            return (Criteria) this;
        }

        public Criteria andCostChangeGreaterThan(Long value) {
            addCriterion("COST_CHANGE >", value, "costChange");
            return (Criteria) this;
        }

        public Criteria andCostChangeGreaterThanOrEqualTo(Long value) {
            addCriterion("COST_CHANGE >=", value, "costChange");
            return (Criteria) this;
        }

        public Criteria andCostChangeLessThan(Long value) {
            addCriterion("COST_CHANGE <", value, "costChange");
            return (Criteria) this;
        }

        public Criteria andCostChangeLessThanOrEqualTo(Long value) {
            addCriterion("COST_CHANGE <=", value, "costChange");
            return (Criteria) this;
        }

        public Criteria andCostChangeIn(List<Long> values) {
            addCriterion("COST_CHANGE in", values, "costChange");
            return (Criteria) this;
        }

        public Criteria andCostChangeNotIn(List<Long> values) {
            addCriterion("COST_CHANGE not in", values, "costChange");
            return (Criteria) this;
        }

        public Criteria andCostChangeBetween(Long value1, Long value2) {
            addCriterion("COST_CHANGE between", value1, value2, "costChange");
            return (Criteria) this;
        }

        public Criteria andCostChangeNotBetween(Long value1, Long value2) {
            addCriterion("COST_CHANGE not between", value1, value2, "costChange");
            return (Criteria) this;
        }

        public Criteria andDimissionDateIsNull() {
            addCriterion("DIMISSION_DATE is null");
            return (Criteria) this;
        }

        public Criteria andDimissionDateIsNotNull() {
            addCriterion("DIMISSION_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andDimissionDateEqualTo(Date value) {
            addCriterionForJDBCDate("DIMISSION_DATE =", value, "dimissionDate");
            return (Criteria) this;
        }

        public Criteria andDimissionDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("DIMISSION_DATE <>", value, "dimissionDate");
            return (Criteria) this;
        }

        public Criteria andDimissionDateGreaterThan(Date value) {
            addCriterionForJDBCDate("DIMISSION_DATE >", value, "dimissionDate");
            return (Criteria) this;
        }

        public Criteria andDimissionDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("DIMISSION_DATE >=", value, "dimissionDate");
            return (Criteria) this;
        }

        public Criteria andDimissionDateLessThan(Date value) {
            addCriterionForJDBCDate("DIMISSION_DATE <", value, "dimissionDate");
            return (Criteria) this;
        }

        public Criteria andDimissionDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("DIMISSION_DATE <=", value, "dimissionDate");
            return (Criteria) this;
        }

        public Criteria andDimissionDateIn(List<Date> values) {
            addCriterionForJDBCDate("DIMISSION_DATE in", values, "dimissionDate");
            return (Criteria) this;
        }

        public Criteria andDimissionDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("DIMISSION_DATE not in", values, "dimissionDate");
            return (Criteria) this;
        }

        public Criteria andDimissionDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("DIMISSION_DATE between", value1, value2, "dimissionDate");
            return (Criteria) this;
        }

        public Criteria andDimissionDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("DIMISSION_DATE not between", value1, value2, "dimissionDate");
            return (Criteria) this;
        }

        public Criteria andOnJobIsNull() {
            addCriterion("ON_JOB is null");
            return (Criteria) this;
        }

        public Criteria andOnJobIsNotNull() {
            addCriterion("ON_JOB is not null");
            return (Criteria) this;
        }

        public Criteria andOnJobEqualTo(String value) {
            addCriterion("ON_JOB =", value, "onJob");
            return (Criteria) this;
        }

        public Criteria andOnJobNotEqualTo(String value) {
            addCriterion("ON_JOB <>", value, "onJob");
            return (Criteria) this;
        }

        public Criteria andOnJobGreaterThan(String value) {
            addCriterion("ON_JOB >", value, "onJob");
            return (Criteria) this;
        }

        public Criteria andOnJobGreaterThanOrEqualTo(String value) {
            addCriterion("ON_JOB >=", value, "onJob");
            return (Criteria) this;
        }

        public Criteria andOnJobLessThan(String value) {
            addCriterion("ON_JOB <", value, "onJob");
            return (Criteria) this;
        }

        public Criteria andOnJobLessThanOrEqualTo(String value) {
            addCriterion("ON_JOB <=", value, "onJob");
            return (Criteria) this;
        }

        public Criteria andOnJobLike(String value) {
            addCriterion("ON_JOB like", value, "onJob");
            return (Criteria) this;
        }

        public Criteria andOnJobNotLike(String value) {
            addCriterion("ON_JOB not like", value, "onJob");
            return (Criteria) this;
        }

        public Criteria andOnJobIn(List<String> values) {
            addCriterion("ON_JOB in", values, "onJob");
            return (Criteria) this;
        }

        public Criteria andOnJobNotIn(List<String> values) {
            addCriterion("ON_JOB not in", values, "onJob");
            return (Criteria) this;
        }

        public Criteria andOnJobBetween(String value1, String value2) {
            addCriterion("ON_JOB between", value1, value2, "onJob");
            return (Criteria) this;
        }

        public Criteria andOnJobNotBetween(String value1, String value2) {
            addCriterion("ON_JOB not between", value1, value2, "onJob");
            return (Criteria) this;
        }

        public Criteria andCodeLikeInsensitive(String value) {
            addCriterion("upper(CODE) like", value.toUpperCase(), "code");
            return (Criteria) this;
        }

        public Criteria andEnameLikeInsensitive(String value) {
            addCriterion("upper(ENAME) like", value.toUpperCase(), "ename");
            return (Criteria) this;
        }

        public Criteria andCnameLikeInsensitive(String value) {
            addCriterion("upper(CNAME) like", value.toUpperCase(), "cname");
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

        public Criteria andTel1LikeInsensitive(String value) {
            addCriterion("upper(TEL1) like", value.toUpperCase(), "tel1");
            return (Criteria) this;
        }

        public Criteria andEmailLikeInsensitive(String value) {
            addCriterion("upper(EMAIL) like", value.toUpperCase(), "email");
            return (Criteria) this;
        }

        public Criteria andAddrLikeInsensitive(String value) {
            addCriterion("upper(ADDR) like", value.toUpperCase(), "addr");
            return (Criteria) this;
        }

        public Criteria andAreaCodeLikeInsensitive(String value) {
            addCriterion("upper(AREA_CODE) like", value.toUpperCase(), "areaCode");
            return (Criteria) this;
        }

        public Criteria andAreaNameLikeInsensitive(String value) {
            addCriterion("upper(AREA_NAME) like", value.toUpperCase(), "areaName");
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

        public Criteria andLicenseNumLikeInsensitive(String value) {
            addCriterion("upper(LICENSE_NUM) like", value.toUpperCase(), "licenseNum");
            return (Criteria) this;
        }

        public Criteria andLicenseRegLikeInsensitive(String value) {
            addCriterion("upper(LICENSE_REG) like", value.toUpperCase(), "licenseReg");
            return (Criteria) this;
        }

        public Criteria andDrvierTypeLikeInsensitive(String value) {
            addCriterion("upper(DRVIER_TYPE) like", value.toUpperCase(), "drvierType");
            return (Criteria) this;
        }

        public Criteria andClearingAccountLikeInsensitive(String value) {
            addCriterion("upper(CLEARING_ACCOUNT) like", value.toUpperCase(), "clearingAccount");
            return (Criteria) this;
        }

        public Criteria andEmpNameLikeInsensitive(String value) {
            addCriterion("upper(EMP_NAME) like", value.toUpperCase(), "empName");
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

        public Criteria andIsDhyLikeInsensitive(String value) {
            addCriterion("upper(IS_DHY) like", value.toUpperCase(), "isDhy");
            return (Criteria) this;
        }

        public Criteria andTypeLikeInsensitive(String value) {
            addCriterion("upper(TYPE) like", value.toUpperCase(), "type");
            return (Criteria) this;
        }

        public Criteria andRemarkLikeInsensitive(String value) {
            addCriterion("upper(REMARK) like", value.toUpperCase(), "remark");
            return (Criteria) this;
        }

        public Criteria andIsjkLikeInsensitive(String value) {
            addCriterion("upper(ISJK) like", value.toUpperCase(), "isjk");
            return (Criteria) this;
        }

        public Criteria andIsxcLikeInsensitive(String value) {
            addCriterion("upper(ISXC) like", value.toUpperCase(), "isxc");
            return (Criteria) this;
        }

        public Criteria andIsshLikeInsensitive(String value) {
            addCriterion("upper(ISSH) like", value.toUpperCase(), "issh");
            return (Criteria) this;
        }

        public Criteria andIslcLikeInsensitive(String value) {
            addCriterion("upper(ISLC) like", value.toUpperCase(), "islc");
            return (Criteria) this;
        }

        public Criteria andIswhpLikeInsensitive(String value) {
            addCriterion("upper(ISWHP) like", value.toUpperCase(), "iswhp");
            return (Criteria) this;
        }

        public Criteria andOnJobLikeInsensitive(String value) {
            addCriterion("upper(ON_JOB) like", value.toUpperCase(), "onJob");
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