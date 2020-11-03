package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class FrozenVehicleTaskExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public FrozenVehicleTaskExample() {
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

        public Criteria andAddrNameIsNull() {
            addCriterion("ADDR_NAME is null");
            return (Criteria) this;
        }

        public Criteria andAddrNameIsNotNull() {
            addCriterion("ADDR_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andAddrNameEqualTo(String value) {
            addCriterion("ADDR_NAME =", value, "addrName");
            return (Criteria) this;
        }

        public Criteria andAddrNameNotEqualTo(String value) {
            addCriterion("ADDR_NAME <>", value, "addrName");
            return (Criteria) this;
        }

        public Criteria andAddrNameGreaterThan(String value) {
            addCriterion("ADDR_NAME >", value, "addrName");
            return (Criteria) this;
        }

        public Criteria andAddrNameGreaterThanOrEqualTo(String value) {
            addCriterion("ADDR_NAME >=", value, "addrName");
            return (Criteria) this;
        }

        public Criteria andAddrNameLessThan(String value) {
            addCriterion("ADDR_NAME <", value, "addrName");
            return (Criteria) this;
        }

        public Criteria andAddrNameLessThanOrEqualTo(String value) {
            addCriterion("ADDR_NAME <=", value, "addrName");
            return (Criteria) this;
        }

        public Criteria andAddrNameLike(String value) {
            addCriterion("ADDR_NAME like", value, "addrName");
            return (Criteria) this;
        }

        public Criteria andAddrNameNotLike(String value) {
            addCriterion("ADDR_NAME not like", value, "addrName");
            return (Criteria) this;
        }

        public Criteria andAddrNameIn(List<String> values) {
            addCriterion("ADDR_NAME in", values, "addrName");
            return (Criteria) this;
        }

        public Criteria andAddrNameNotIn(List<String> values) {
            addCriterion("ADDR_NAME not in", values, "addrName");
            return (Criteria) this;
        }

        public Criteria andAddrNameBetween(String value1, String value2) {
            addCriterion("ADDR_NAME between", value1, value2, "addrName");
            return (Criteria) this;
        }

        public Criteria andAddrNameNotBetween(String value1, String value2) {
            addCriterion("ADDR_NAME not between", value1, value2, "addrName");
            return (Criteria) this;
        }

        public Criteria andAddrCodeIsNull() {
            addCriterion("ADDR_CODE is null");
            return (Criteria) this;
        }

        public Criteria andAddrCodeIsNotNull() {
            addCriterion("ADDR_CODE is not null");
            return (Criteria) this;
        }

        public Criteria andAddrCodeEqualTo(String value) {
            addCriterion("ADDR_CODE =", value, "addrCode");
            return (Criteria) this;
        }

        public Criteria andAddrCodeNotEqualTo(String value) {
            addCriterion("ADDR_CODE <>", value, "addrCode");
            return (Criteria) this;
        }

        public Criteria andAddrCodeGreaterThan(String value) {
            addCriterion("ADDR_CODE >", value, "addrCode");
            return (Criteria) this;
        }

        public Criteria andAddrCodeGreaterThanOrEqualTo(String value) {
            addCriterion("ADDR_CODE >=", value, "addrCode");
            return (Criteria) this;
        }

        public Criteria andAddrCodeLessThan(String value) {
            addCriterion("ADDR_CODE <", value, "addrCode");
            return (Criteria) this;
        }

        public Criteria andAddrCodeLessThanOrEqualTo(String value) {
            addCriterion("ADDR_CODE <=", value, "addrCode");
            return (Criteria) this;
        }

        public Criteria andAddrCodeLike(String value) {
            addCriterion("ADDR_CODE like", value, "addrCode");
            return (Criteria) this;
        }

        public Criteria andAddrCodeNotLike(String value) {
            addCriterion("ADDR_CODE not like", value, "addrCode");
            return (Criteria) this;
        }

        public Criteria andAddrCodeIn(List<String> values) {
            addCriterion("ADDR_CODE in", values, "addrCode");
            return (Criteria) this;
        }

        public Criteria andAddrCodeNotIn(List<String> values) {
            addCriterion("ADDR_CODE not in", values, "addrCode");
            return (Criteria) this;
        }

        public Criteria andAddrCodeBetween(String value1, String value2) {
            addCriterion("ADDR_CODE between", value1, value2, "addrCode");
            return (Criteria) this;
        }

        public Criteria andAddrCodeNotBetween(String value1, String value2) {
            addCriterion("ADDR_CODE not between", value1, value2, "addrCode");
            return (Criteria) this;
        }

        public Criteria andUnloadNameIsNull() {
            addCriterion("UNLOAD_NAME is null");
            return (Criteria) this;
        }

        public Criteria andUnloadNameIsNotNull() {
            addCriterion("UNLOAD_NAME is not null");
            return (Criteria) this;
        }

        public Criteria andUnloadNameEqualTo(String value) {
            addCriterion("UNLOAD_NAME =", value, "unloadName");
            return (Criteria) this;
        }

        public Criteria andUnloadNameNotEqualTo(String value) {
            addCriterion("UNLOAD_NAME <>", value, "unloadName");
            return (Criteria) this;
        }

        public Criteria andUnloadNameGreaterThan(String value) {
            addCriterion("UNLOAD_NAME >", value, "unloadName");
            return (Criteria) this;
        }

        public Criteria andUnloadNameGreaterThanOrEqualTo(String value) {
            addCriterion("UNLOAD_NAME >=", value, "unloadName");
            return (Criteria) this;
        }

        public Criteria andUnloadNameLessThan(String value) {
            addCriterion("UNLOAD_NAME <", value, "unloadName");
            return (Criteria) this;
        }

        public Criteria andUnloadNameLessThanOrEqualTo(String value) {
            addCriterion("UNLOAD_NAME <=", value, "unloadName");
            return (Criteria) this;
        }

        public Criteria andUnloadNameLike(String value) {
            addCriterion("UNLOAD_NAME like", value, "unloadName");
            return (Criteria) this;
        }

        public Criteria andUnloadNameNotLike(String value) {
            addCriterion("UNLOAD_NAME not like", value, "unloadName");
            return (Criteria) this;
        }

        public Criteria andUnloadNameIn(List<String> values) {
            addCriterion("UNLOAD_NAME in", values, "unloadName");
            return (Criteria) this;
        }

        public Criteria andUnloadNameNotIn(List<String> values) {
            addCriterion("UNLOAD_NAME not in", values, "unloadName");
            return (Criteria) this;
        }

        public Criteria andUnloadNameBetween(String value1, String value2) {
            addCriterion("UNLOAD_NAME between", value1, value2, "unloadName");
            return (Criteria) this;
        }

        public Criteria andUnloadNameNotBetween(String value1, String value2) {
            addCriterion("UNLOAD_NAME not between", value1, value2, "unloadName");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeIsNull() {
            addCriterion("UNLOAD_CODE is null");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeIsNotNull() {
            addCriterion("UNLOAD_CODE is not null");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeEqualTo(String value) {
            addCriterion("UNLOAD_CODE =", value, "unloadCode");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeNotEqualTo(String value) {
            addCriterion("UNLOAD_CODE <>", value, "unloadCode");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeGreaterThan(String value) {
            addCriterion("UNLOAD_CODE >", value, "unloadCode");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeGreaterThanOrEqualTo(String value) {
            addCriterion("UNLOAD_CODE >=", value, "unloadCode");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeLessThan(String value) {
            addCriterion("UNLOAD_CODE <", value, "unloadCode");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeLessThanOrEqualTo(String value) {
            addCriterion("UNLOAD_CODE <=", value, "unloadCode");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeLike(String value) {
            addCriterion("UNLOAD_CODE like", value, "unloadCode");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeNotLike(String value) {
            addCriterion("UNLOAD_CODE not like", value, "unloadCode");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeIn(List<String> values) {
            addCriterion("UNLOAD_CODE in", values, "unloadCode");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeNotIn(List<String> values) {
            addCriterion("UNLOAD_CODE not in", values, "unloadCode");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeBetween(String value1, String value2) {
            addCriterion("UNLOAD_CODE between", value1, value2, "unloadCode");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeNotBetween(String value1, String value2) {
            addCriterion("UNLOAD_CODE not between", value1, value2, "unloadCode");
            return (Criteria) this;
        }

        public Criteria andStandardMileageIsNull() {
            addCriterion("\"STANDARD _MILEAGE\" is null");
            return (Criteria) this;
        }

        public Criteria andStandardMileageIsNotNull() {
            addCriterion("\"STANDARD _MILEAGE\" is not null");
            return (Criteria) this;
        }

        public Criteria andStandardMileageEqualTo(String value) {
            addCriterion("\"STANDARD _MILEAGE\" =", value, "standardMileage");
            return (Criteria) this;
        }

        public Criteria andStandardMileageNotEqualTo(String value) {
            addCriterion("\"STANDARD _MILEAGE\" <>", value, "standardMileage");
            return (Criteria) this;
        }

        public Criteria andStandardMileageGreaterThan(String value) {
            addCriterion("\"STANDARD _MILEAGE\" >", value, "standardMileage");
            return (Criteria) this;
        }

        public Criteria andStandardMileageGreaterThanOrEqualTo(String value) {
            addCriterion("\"STANDARD _MILEAGE\" >=", value, "standardMileage");
            return (Criteria) this;
        }

        public Criteria andStandardMileageLessThan(String value) {
            addCriterion("\"STANDARD _MILEAGE\" <", value, "standardMileage");
            return (Criteria) this;
        }

        public Criteria andStandardMileageLessThanOrEqualTo(String value) {
            addCriterion("\"STANDARD _MILEAGE\" <=", value, "standardMileage");
            return (Criteria) this;
        }

        public Criteria andStandardMileageLike(String value) {
            addCriterion("\"STANDARD _MILEAGE\" like", value, "standardMileage");
            return (Criteria) this;
        }

        public Criteria andStandardMileageNotLike(String value) {
            addCriterion("\"STANDARD _MILEAGE\" not like", value, "standardMileage");
            return (Criteria) this;
        }

        public Criteria andStandardMileageIn(List<String> values) {
            addCriterion("\"STANDARD _MILEAGE\" in", values, "standardMileage");
            return (Criteria) this;
        }

        public Criteria andStandardMileageNotIn(List<String> values) {
            addCriterion("\"STANDARD _MILEAGE\" not in", values, "standardMileage");
            return (Criteria) this;
        }

        public Criteria andStandardMileageBetween(String value1, String value2) {
            addCriterion("\"STANDARD _MILEAGE\" between", value1, value2, "standardMileage");
            return (Criteria) this;
        }

        public Criteria andStandardMileageNotBetween(String value1, String value2) {
            addCriterion("\"STANDARD _MILEAGE\" not between", value1, value2, "standardMileage");
            return (Criteria) this;
        }

        public Criteria andPieceNumIsNull() {
            addCriterion("PIECE_NUM is null");
            return (Criteria) this;
        }

        public Criteria andPieceNumIsNotNull() {
            addCriterion("PIECE_NUM is not null");
            return (Criteria) this;
        }

        public Criteria andPieceNumEqualTo(BigDecimal value) {
            addCriterion("PIECE_NUM =", value, "pieceNum");
            return (Criteria) this;
        }

        public Criteria andPieceNumNotEqualTo(BigDecimal value) {
            addCriterion("PIECE_NUM <>", value, "pieceNum");
            return (Criteria) this;
        }

        public Criteria andPieceNumGreaterThan(BigDecimal value) {
            addCriterion("PIECE_NUM >", value, "pieceNum");
            return (Criteria) this;
        }

        public Criteria andPieceNumGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("PIECE_NUM >=", value, "pieceNum");
            return (Criteria) this;
        }

        public Criteria andPieceNumLessThan(BigDecimal value) {
            addCriterion("PIECE_NUM <", value, "pieceNum");
            return (Criteria) this;
        }

        public Criteria andPieceNumLessThanOrEqualTo(BigDecimal value) {
            addCriterion("PIECE_NUM <=", value, "pieceNum");
            return (Criteria) this;
        }

        public Criteria andPieceNumIn(List<BigDecimal> values) {
            addCriterion("PIECE_NUM in", values, "pieceNum");
            return (Criteria) this;
        }

        public Criteria andPieceNumNotIn(List<BigDecimal> values) {
            addCriterion("PIECE_NUM not in", values, "pieceNum");
            return (Criteria) this;
        }

        public Criteria andPieceNumBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("PIECE_NUM between", value1, value2, "pieceNum");
            return (Criteria) this;
        }

        public Criteria andPieceNumNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("PIECE_NUM not between", value1, value2, "pieceNum");
            return (Criteria) this;
        }

        public Criteria andCostRateIsNull() {
            addCriterion("COST_RATE is null");
            return (Criteria) this;
        }

        public Criteria andCostRateIsNotNull() {
            addCriterion("COST_RATE is not null");
            return (Criteria) this;
        }

        public Criteria andCostRateEqualTo(BigDecimal value) {
            addCriterion("COST_RATE =", value, "costRate");
            return (Criteria) this;
        }

        public Criteria andCostRateNotEqualTo(BigDecimal value) {
            addCriterion("COST_RATE <>", value, "costRate");
            return (Criteria) this;
        }

        public Criteria andCostRateGreaterThan(BigDecimal value) {
            addCriterion("COST_RATE >", value, "costRate");
            return (Criteria) this;
        }

        public Criteria andCostRateGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("COST_RATE >=", value, "costRate");
            return (Criteria) this;
        }

        public Criteria andCostRateLessThan(BigDecimal value) {
            addCriterion("COST_RATE <", value, "costRate");
            return (Criteria) this;
        }

        public Criteria andCostRateLessThanOrEqualTo(BigDecimal value) {
            addCriterion("COST_RATE <=", value, "costRate");
            return (Criteria) this;
        }

        public Criteria andCostRateIn(List<BigDecimal> values) {
            addCriterion("COST_RATE in", values, "costRate");
            return (Criteria) this;
        }

        public Criteria andCostRateNotIn(List<BigDecimal> values) {
            addCriterion("COST_RATE not in", values, "costRate");
            return (Criteria) this;
        }

        public Criteria andCostRateBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("COST_RATE between", value1, value2, "costRate");
            return (Criteria) this;
        }

        public Criteria andCostRateNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("COST_RATE not between", value1, value2, "costRate");
            return (Criteria) this;
        }

        public Criteria andOrderNumIsNull() {
            addCriterion("ORDER_NUM is null");
            return (Criteria) this;
        }

        public Criteria andOrderNumIsNotNull() {
            addCriterion("ORDER_NUM is not null");
            return (Criteria) this;
        }

        public Criteria andOrderNumEqualTo(BigDecimal value) {
            addCriterion("ORDER_NUM =", value, "orderNum");
            return (Criteria) this;
        }

        public Criteria andOrderNumNotEqualTo(BigDecimal value) {
            addCriterion("ORDER_NUM <>", value, "orderNum");
            return (Criteria) this;
        }

        public Criteria andOrderNumGreaterThan(BigDecimal value) {
            addCriterion("ORDER_NUM >", value, "orderNum");
            return (Criteria) this;
        }

        public Criteria andOrderNumGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("ORDER_NUM >=", value, "orderNum");
            return (Criteria) this;
        }

        public Criteria andOrderNumLessThan(BigDecimal value) {
            addCriterion("ORDER_NUM <", value, "orderNum");
            return (Criteria) this;
        }

        public Criteria andOrderNumLessThanOrEqualTo(BigDecimal value) {
            addCriterion("ORDER_NUM <=", value, "orderNum");
            return (Criteria) this;
        }

        public Criteria andOrderNumIn(List<BigDecimal> values) {
            addCriterion("ORDER_NUM in", values, "orderNum");
            return (Criteria) this;
        }

        public Criteria andOrderNumNotIn(List<BigDecimal> values) {
            addCriterion("ORDER_NUM not in", values, "orderNum");
            return (Criteria) this;
        }

        public Criteria andOrderNumBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("ORDER_NUM between", value1, value2, "orderNum");
            return (Criteria) this;
        }

        public Criteria andOrderNumNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("ORDER_NUM not between", value1, value2, "orderNum");
            return (Criteria) this;
        }

        public Criteria andTaskMileageIsNull() {
            addCriterion("TASK_MILEAGE is null");
            return (Criteria) this;
        }

        public Criteria andTaskMileageIsNotNull() {
            addCriterion("TASK_MILEAGE is not null");
            return (Criteria) this;
        }

        public Criteria andTaskMileageEqualTo(String value) {
            addCriterion("TASK_MILEAGE =", value, "taskMileage");
            return (Criteria) this;
        }

        public Criteria andTaskMileageNotEqualTo(String value) {
            addCriterion("TASK_MILEAGE <>", value, "taskMileage");
            return (Criteria) this;
        }

        public Criteria andTaskMileageGreaterThan(String value) {
            addCriterion("TASK_MILEAGE >", value, "taskMileage");
            return (Criteria) this;
        }

        public Criteria andTaskMileageGreaterThanOrEqualTo(String value) {
            addCriterion("TASK_MILEAGE >=", value, "taskMileage");
            return (Criteria) this;
        }

        public Criteria andTaskMileageLessThan(String value) {
            addCriterion("TASK_MILEAGE <", value, "taskMileage");
            return (Criteria) this;
        }

        public Criteria andTaskMileageLessThanOrEqualTo(String value) {
            addCriterion("TASK_MILEAGE <=", value, "taskMileage");
            return (Criteria) this;
        }

        public Criteria andTaskMileageLike(String value) {
            addCriterion("TASK_MILEAGE like", value, "taskMileage");
            return (Criteria) this;
        }

        public Criteria andTaskMileageNotLike(String value) {
            addCriterion("TASK_MILEAGE not like", value, "taskMileage");
            return (Criteria) this;
        }

        public Criteria andTaskMileageIn(List<String> values) {
            addCriterion("TASK_MILEAGE in", values, "taskMileage");
            return (Criteria) this;
        }

        public Criteria andTaskMileageNotIn(List<String> values) {
            addCriterion("TASK_MILEAGE not in", values, "taskMileage");
            return (Criteria) this;
        }

        public Criteria andTaskMileageBetween(String value1, String value2) {
            addCriterion("TASK_MILEAGE between", value1, value2, "taskMileage");
            return (Criteria) this;
        }

        public Criteria andTaskMileageNotBetween(String value1, String value2) {
            addCriterion("TASK_MILEAGE not between", value1, value2, "taskMileage");
            return (Criteria) this;
        }

        public Criteria andTaskTonIsNull() {
            addCriterion("TASK_TON is null");
            return (Criteria) this;
        }

        public Criteria andTaskTonIsNotNull() {
            addCriterion("TASK_TON is not null");
            return (Criteria) this;
        }

        public Criteria andTaskTonEqualTo(BigDecimal value) {
            addCriterion("TASK_TON =", value, "taskTon");
            return (Criteria) this;
        }

        public Criteria andTaskTonNotEqualTo(BigDecimal value) {
            addCriterion("TASK_TON <>", value, "taskTon");
            return (Criteria) this;
        }

        public Criteria andTaskTonGreaterThan(BigDecimal value) {
            addCriterion("TASK_TON >", value, "taskTon");
            return (Criteria) this;
        }

        public Criteria andTaskTonGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("TASK_TON >=", value, "taskTon");
            return (Criteria) this;
        }

        public Criteria andTaskTonLessThan(BigDecimal value) {
            addCriterion("TASK_TON <", value, "taskTon");
            return (Criteria) this;
        }

        public Criteria andTaskTonLessThanOrEqualTo(BigDecimal value) {
            addCriterion("TASK_TON <=", value, "taskTon");
            return (Criteria) this;
        }

        public Criteria andTaskTonIn(List<BigDecimal> values) {
            addCriterion("TASK_TON in", values, "taskTon");
            return (Criteria) this;
        }

        public Criteria andTaskTonNotIn(List<BigDecimal> values) {
            addCriterion("TASK_TON not in", values, "taskTon");
            return (Criteria) this;
        }

        public Criteria andTaskTonBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("TASK_TON between", value1, value2, "taskTon");
            return (Criteria) this;
        }

        public Criteria andTaskTonNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("TASK_TON not between", value1, value2, "taskTon");
            return (Criteria) this;
        }

        public Criteria andTaskOutputIsNull() {
            addCriterion("TASK_OUTPUT is null");
            return (Criteria) this;
        }

        public Criteria andTaskOutputIsNotNull() {
            addCriterion("TASK_OUTPUT is not null");
            return (Criteria) this;
        }

        public Criteria andTaskOutputEqualTo(String value) {
            addCriterion("TASK_OUTPUT =", value, "taskOutput");
            return (Criteria) this;
        }

        public Criteria andTaskOutputNotEqualTo(String value) {
            addCriterion("TASK_OUTPUT <>", value, "taskOutput");
            return (Criteria) this;
        }

        public Criteria andTaskOutputGreaterThan(String value) {
            addCriterion("TASK_OUTPUT >", value, "taskOutput");
            return (Criteria) this;
        }

        public Criteria andTaskOutputGreaterThanOrEqualTo(String value) {
            addCriterion("TASK_OUTPUT >=", value, "taskOutput");
            return (Criteria) this;
        }

        public Criteria andTaskOutputLessThan(String value) {
            addCriterion("TASK_OUTPUT <", value, "taskOutput");
            return (Criteria) this;
        }

        public Criteria andTaskOutputLessThanOrEqualTo(String value) {
            addCriterion("TASK_OUTPUT <=", value, "taskOutput");
            return (Criteria) this;
        }

        public Criteria andTaskOutputLike(String value) {
            addCriterion("TASK_OUTPUT like", value, "taskOutput");
            return (Criteria) this;
        }

        public Criteria andTaskOutputNotLike(String value) {
            addCriterion("TASK_OUTPUT not like", value, "taskOutput");
            return (Criteria) this;
        }

        public Criteria andTaskOutputIn(List<String> values) {
            addCriterion("TASK_OUTPUT in", values, "taskOutput");
            return (Criteria) this;
        }

        public Criteria andTaskOutputNotIn(List<String> values) {
            addCriterion("TASK_OUTPUT not in", values, "taskOutput");
            return (Criteria) this;
        }

        public Criteria andTaskOutputBetween(String value1, String value2) {
            addCriterion("TASK_OUTPUT between", value1, value2, "taskOutput");
            return (Criteria) this;
        }

        public Criteria andTaskOutputNotBetween(String value1, String value2) {
            addCriterion("TASK_OUTPUT not between", value1, value2, "taskOutput");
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

        public Criteria andTransportBillIsNull() {
            addCriterion("TRANSPORT_BILL is null");
            return (Criteria) this;
        }

        public Criteria andTransportBillIsNotNull() {
            addCriterion("TRANSPORT_BILL is not null");
            return (Criteria) this;
        }

        public Criteria andTransportBillEqualTo(String value) {
            addCriterion("TRANSPORT_BILL =", value, "transportBill");
            return (Criteria) this;
        }

        public Criteria andTransportBillNotEqualTo(String value) {
            addCriterion("TRANSPORT_BILL <>", value, "transportBill");
            return (Criteria) this;
        }

        public Criteria andTransportBillGreaterThan(String value) {
            addCriterion("TRANSPORT_BILL >", value, "transportBill");
            return (Criteria) this;
        }

        public Criteria andTransportBillGreaterThanOrEqualTo(String value) {
            addCriterion("TRANSPORT_BILL >=", value, "transportBill");
            return (Criteria) this;
        }

        public Criteria andTransportBillLessThan(String value) {
            addCriterion("TRANSPORT_BILL <", value, "transportBill");
            return (Criteria) this;
        }

        public Criteria andTransportBillLessThanOrEqualTo(String value) {
            addCriterion("TRANSPORT_BILL <=", value, "transportBill");
            return (Criteria) this;
        }

        public Criteria andTransportBillLike(String value) {
            addCriterion("TRANSPORT_BILL like", value, "transportBill");
            return (Criteria) this;
        }

        public Criteria andTransportBillNotLike(String value) {
            addCriterion("TRANSPORT_BILL not like", value, "transportBill");
            return (Criteria) this;
        }

        public Criteria andTransportBillIn(List<String> values) {
            addCriterion("TRANSPORT_BILL in", values, "transportBill");
            return (Criteria) this;
        }

        public Criteria andTransportBillNotIn(List<String> values) {
            addCriterion("TRANSPORT_BILL not in", values, "transportBill");
            return (Criteria) this;
        }

        public Criteria andTransportBillBetween(String value1, String value2) {
            addCriterion("TRANSPORT_BILL between", value1, value2, "transportBill");
            return (Criteria) this;
        }

        public Criteria andTransportBillNotBetween(String value1, String value2) {
            addCriterion("TRANSPORT_BILL not between", value1, value2, "transportBill");
            return (Criteria) this;
        }

        public Criteria andAgreementIsNull() {
            addCriterion("AGREEMENT is null");
            return (Criteria) this;
        }

        public Criteria andAgreementIsNotNull() {
            addCriterion("AGREEMENT is not null");
            return (Criteria) this;
        }

        public Criteria andAgreementEqualTo(String value) {
            addCriterion("AGREEMENT =", value, "agreement");
            return (Criteria) this;
        }

        public Criteria andAgreementNotEqualTo(String value) {
            addCriterion("AGREEMENT <>", value, "agreement");
            return (Criteria) this;
        }

        public Criteria andAgreementGreaterThan(String value) {
            addCriterion("AGREEMENT >", value, "agreement");
            return (Criteria) this;
        }

        public Criteria andAgreementGreaterThanOrEqualTo(String value) {
            addCriterion("AGREEMENT >=", value, "agreement");
            return (Criteria) this;
        }

        public Criteria andAgreementLessThan(String value) {
            addCriterion("AGREEMENT <", value, "agreement");
            return (Criteria) this;
        }

        public Criteria andAgreementLessThanOrEqualTo(String value) {
            addCriterion("AGREEMENT <=", value, "agreement");
            return (Criteria) this;
        }

        public Criteria andAgreementLike(String value) {
            addCriterion("AGREEMENT like", value, "agreement");
            return (Criteria) this;
        }

        public Criteria andAgreementNotLike(String value) {
            addCriterion("AGREEMENT not like", value, "agreement");
            return (Criteria) this;
        }

        public Criteria andAgreementIn(List<String> values) {
            addCriterion("AGREEMENT in", values, "agreement");
            return (Criteria) this;
        }

        public Criteria andAgreementNotIn(List<String> values) {
            addCriterion("AGREEMENT not in", values, "agreement");
            return (Criteria) this;
        }

        public Criteria andAgreementBetween(String value1, String value2) {
            addCriterion("AGREEMENT between", value1, value2, "agreement");
            return (Criteria) this;
        }

        public Criteria andAgreementNotBetween(String value1, String value2) {
            addCriterion("AGREEMENT not between", value1, value2, "agreement");
            return (Criteria) this;
        }

        public Criteria andStartFromIsNull() {
            addCriterion("START_FROM is null");
            return (Criteria) this;
        }

        public Criteria andStartFromIsNotNull() {
            addCriterion("START_FROM is not null");
            return (Criteria) this;
        }

        public Criteria andStartFromEqualTo(String value) {
            addCriterion("START_FROM =", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromNotEqualTo(String value) {
            addCriterion("START_FROM <>", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromGreaterThan(String value) {
            addCriterion("START_FROM >", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromGreaterThanOrEqualTo(String value) {
            addCriterion("START_FROM >=", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromLessThan(String value) {
            addCriterion("START_FROM <", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromLessThanOrEqualTo(String value) {
            addCriterion("START_FROM <=", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromLike(String value) {
            addCriterion("START_FROM like", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromNotLike(String value) {
            addCriterion("START_FROM not like", value, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromIn(List<String> values) {
            addCriterion("START_FROM in", values, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromNotIn(List<String> values) {
            addCriterion("START_FROM not in", values, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromBetween(String value1, String value2) {
            addCriterion("START_FROM between", value1, value2, "startFrom");
            return (Criteria) this;
        }

        public Criteria andStartFromNotBetween(String value1, String value2) {
            addCriterion("START_FROM not between", value1, value2, "startFrom");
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

        public Criteria andStartDateIsNull() {
            addCriterion("START_DATE is null");
            return (Criteria) this;
        }

        public Criteria andStartDateIsNotNull() {
            addCriterion("START_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andStartDateEqualTo(Date value) {
            addCriterionForJDBCDate("START_DATE =", value, "startDate");
            return (Criteria) this;
        }

        public Criteria andStartDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("START_DATE <>", value, "startDate");
            return (Criteria) this;
        }

        public Criteria andStartDateGreaterThan(Date value) {
            addCriterionForJDBCDate("START_DATE >", value, "startDate");
            return (Criteria) this;
        }

        public Criteria andStartDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("START_DATE >=", value, "startDate");
            return (Criteria) this;
        }

        public Criteria andStartDateLessThan(Date value) {
            addCriterionForJDBCDate("START_DATE <", value, "startDate");
            return (Criteria) this;
        }

        public Criteria andStartDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("START_DATE <=", value, "startDate");
            return (Criteria) this;
        }

        public Criteria andStartDateIn(List<Date> values) {
            addCriterionForJDBCDate("START_DATE in", values, "startDate");
            return (Criteria) this;
        }

        public Criteria andStartDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("START_DATE not in", values, "startDate");
            return (Criteria) this;
        }

        public Criteria andStartDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("START_DATE between", value1, value2, "startDate");
            return (Criteria) this;
        }

        public Criteria andStartDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("START_DATE not between", value1, value2, "startDate");
            return (Criteria) this;
        }

        public Criteria andEndDateIsNull() {
            addCriterion("END_DATE is null");
            return (Criteria) this;
        }

        public Criteria andEndDateIsNotNull() {
            addCriterion("END_DATE is not null");
            return (Criteria) this;
        }

        public Criteria andEndDateEqualTo(Date value) {
            addCriterionForJDBCDate("END_DATE =", value, "endDate");
            return (Criteria) this;
        }

        public Criteria andEndDateNotEqualTo(Date value) {
            addCriterionForJDBCDate("END_DATE <>", value, "endDate");
            return (Criteria) this;
        }

        public Criteria andEndDateGreaterThan(Date value) {
            addCriterionForJDBCDate("END_DATE >", value, "endDate");
            return (Criteria) this;
        }

        public Criteria andEndDateGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("END_DATE >=", value, "endDate");
            return (Criteria) this;
        }

        public Criteria andEndDateLessThan(Date value) {
            addCriterionForJDBCDate("END_DATE <", value, "endDate");
            return (Criteria) this;
        }

        public Criteria andEndDateLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("END_DATE <=", value, "endDate");
            return (Criteria) this;
        }

        public Criteria andEndDateIn(List<Date> values) {
            addCriterionForJDBCDate("END_DATE in", values, "endDate");
            return (Criteria) this;
        }

        public Criteria andEndDateNotIn(List<Date> values) {
            addCriterionForJDBCDate("END_DATE not in", values, "endDate");
            return (Criteria) this;
        }

        public Criteria andEndDateBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("END_DATE between", value1, value2, "endDate");
            return (Criteria) this;
        }

        public Criteria andEndDateNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("END_DATE not between", value1, value2, "endDate");
            return (Criteria) this;
        }

        public Criteria andFrozenvehicleidIsNull() {
            addCriterion("FROZENVEHICLEID is null");
            return (Criteria) this;
        }

        public Criteria andFrozenvehicleidIsNotNull() {
            addCriterion("FROZENVEHICLEID is not null");
            return (Criteria) this;
        }

        public Criteria andFrozenvehicleidEqualTo(BigDecimal value) {
            addCriterion("FROZENVEHICLEID =", value, "frozenvehicleid");
            return (Criteria) this;
        }

        public Criteria andFrozenvehicleidNotEqualTo(BigDecimal value) {
            addCriterion("FROZENVEHICLEID <>", value, "frozenvehicleid");
            return (Criteria) this;
        }

        public Criteria andFrozenvehicleidGreaterThan(BigDecimal value) {
            addCriterion("FROZENVEHICLEID >", value, "frozenvehicleid");
            return (Criteria) this;
        }

        public Criteria andFrozenvehicleidGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("FROZENVEHICLEID >=", value, "frozenvehicleid");
            return (Criteria) this;
        }

        public Criteria andFrozenvehicleidLessThan(BigDecimal value) {
            addCriterion("FROZENVEHICLEID <", value, "frozenvehicleid");
            return (Criteria) this;
        }

        public Criteria andFrozenvehicleidLessThanOrEqualTo(BigDecimal value) {
            addCriterion("FROZENVEHICLEID <=", value, "frozenvehicleid");
            return (Criteria) this;
        }

        public Criteria andFrozenvehicleidIn(List<BigDecimal> values) {
            addCriterion("FROZENVEHICLEID in", values, "frozenvehicleid");
            return (Criteria) this;
        }

        public Criteria andFrozenvehicleidNotIn(List<BigDecimal> values) {
            addCriterion("FROZENVEHICLEID not in", values, "frozenvehicleid");
            return (Criteria) this;
        }

        public Criteria andFrozenvehicleidBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("FROZENVEHICLEID between", value1, value2, "frozenvehicleid");
            return (Criteria) this;
        }

        public Criteria andFrozenvehicleidNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("FROZENVEHICLEID not between", value1, value2, "frozenvehicleid");
            return (Criteria) this;
        }

        public Criteria andTransportTypeIsNull() {
            addCriterion("TRANSPORT_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andTransportTypeIsNotNull() {
            addCriterion("TRANSPORT_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andTransportTypeEqualTo(String value) {
            addCriterion("TRANSPORT_TYPE =", value, "transportType");
            return (Criteria) this;
        }

        public Criteria andTransportTypeNotEqualTo(String value) {
            addCriterion("TRANSPORT_TYPE <>", value, "transportType");
            return (Criteria) this;
        }

        public Criteria andTransportTypeGreaterThan(String value) {
            addCriterion("TRANSPORT_TYPE >", value, "transportType");
            return (Criteria) this;
        }

        public Criteria andTransportTypeGreaterThanOrEqualTo(String value) {
            addCriterion("TRANSPORT_TYPE >=", value, "transportType");
            return (Criteria) this;
        }

        public Criteria andTransportTypeLessThan(String value) {
            addCriterion("TRANSPORT_TYPE <", value, "transportType");
            return (Criteria) this;
        }

        public Criteria andTransportTypeLessThanOrEqualTo(String value) {
            addCriterion("TRANSPORT_TYPE <=", value, "transportType");
            return (Criteria) this;
        }

        public Criteria andTransportTypeLike(String value) {
            addCriterion("TRANSPORT_TYPE like", value, "transportType");
            return (Criteria) this;
        }

        public Criteria andTransportTypeNotLike(String value) {
            addCriterion("TRANSPORT_TYPE not like", value, "transportType");
            return (Criteria) this;
        }

        public Criteria andTransportTypeIn(List<String> values) {
            addCriterion("TRANSPORT_TYPE in", values, "transportType");
            return (Criteria) this;
        }

        public Criteria andTransportTypeNotIn(List<String> values) {
            addCriterion("TRANSPORT_TYPE not in", values, "transportType");
            return (Criteria) this;
        }

        public Criteria andTransportTypeBetween(String value1, String value2) {
            addCriterion("TRANSPORT_TYPE between", value1, value2, "transportType");
            return (Criteria) this;
        }

        public Criteria andTransportTypeNotBetween(String value1, String value2) {
            addCriterion("TRANSPORT_TYPE not between", value1, value2, "transportType");
            return (Criteria) this;
        }

        public Criteria andStandardRateIsNull() {
            addCriterion("STANDARD_RATE is null");
            return (Criteria) this;
        }

        public Criteria andStandardRateIsNotNull() {
            addCriterion("STANDARD_RATE is not null");
            return (Criteria) this;
        }

        public Criteria andStandardRateEqualTo(BigDecimal value) {
            addCriterion("STANDARD_RATE =", value, "standardRate");
            return (Criteria) this;
        }

        public Criteria andStandardRateNotEqualTo(BigDecimal value) {
            addCriterion("STANDARD_RATE <>", value, "standardRate");
            return (Criteria) this;
        }

        public Criteria andStandardRateGreaterThan(BigDecimal value) {
            addCriterion("STANDARD_RATE >", value, "standardRate");
            return (Criteria) this;
        }

        public Criteria andStandardRateGreaterThanOrEqualTo(BigDecimal value) {
            addCriterion("STANDARD_RATE >=", value, "standardRate");
            return (Criteria) this;
        }

        public Criteria andStandardRateLessThan(BigDecimal value) {
            addCriterion("STANDARD_RATE <", value, "standardRate");
            return (Criteria) this;
        }

        public Criteria andStandardRateLessThanOrEqualTo(BigDecimal value) {
            addCriterion("STANDARD_RATE <=", value, "standardRate");
            return (Criteria) this;
        }

        public Criteria andStandardRateIn(List<BigDecimal> values) {
            addCriterion("STANDARD_RATE in", values, "standardRate");
            return (Criteria) this;
        }

        public Criteria andStandardRateNotIn(List<BigDecimal> values) {
            addCriterion("STANDARD_RATE not in", values, "standardRate");
            return (Criteria) this;
        }

        public Criteria andStandardRateBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("STANDARD_RATE between", value1, value2, "standardRate");
            return (Criteria) this;
        }

        public Criteria andStandardRateNotBetween(BigDecimal value1, BigDecimal value2) {
            addCriterion("STANDARD_RATE not between", value1, value2, "standardRate");
            return (Criteria) this;
        }

        public Criteria andStandardOutputIsNull() {
            addCriterion("STANDARD_OUTPUT is null");
            return (Criteria) this;
        }

        public Criteria andStandardOutputIsNotNull() {
            addCriterion("STANDARD_OUTPUT is not null");
            return (Criteria) this;
        }

        public Criteria andStandardOutputEqualTo(String value) {
            addCriterion("STANDARD_OUTPUT =", value, "standardOutput");
            return (Criteria) this;
        }

        public Criteria andStandardOutputNotEqualTo(String value) {
            addCriterion("STANDARD_OUTPUT <>", value, "standardOutput");
            return (Criteria) this;
        }

        public Criteria andStandardOutputGreaterThan(String value) {
            addCriterion("STANDARD_OUTPUT >", value, "standardOutput");
            return (Criteria) this;
        }

        public Criteria andStandardOutputGreaterThanOrEqualTo(String value) {
            addCriterion("STANDARD_OUTPUT >=", value, "standardOutput");
            return (Criteria) this;
        }

        public Criteria andStandardOutputLessThan(String value) {
            addCriterion("STANDARD_OUTPUT <", value, "standardOutput");
            return (Criteria) this;
        }

        public Criteria andStandardOutputLessThanOrEqualTo(String value) {
            addCriterion("STANDARD_OUTPUT <=", value, "standardOutput");
            return (Criteria) this;
        }

        public Criteria andStandardOutputLike(String value) {
            addCriterion("STANDARD_OUTPUT like", value, "standardOutput");
            return (Criteria) this;
        }

        public Criteria andStandardOutputNotLike(String value) {
            addCriterion("STANDARD_OUTPUT not like", value, "standardOutput");
            return (Criteria) this;
        }

        public Criteria andStandardOutputIn(List<String> values) {
            addCriterion("STANDARD_OUTPUT in", values, "standardOutput");
            return (Criteria) this;
        }

        public Criteria andStandardOutputNotIn(List<String> values) {
            addCriterion("STANDARD_OUTPUT not in", values, "standardOutput");
            return (Criteria) this;
        }

        public Criteria andStandardOutputBetween(String value1, String value2) {
            addCriterion("STANDARD_OUTPUT between", value1, value2, "standardOutput");
            return (Criteria) this;
        }

        public Criteria andStandardOutputNotBetween(String value1, String value2) {
            addCriterion("STANDARD_OUTPUT not between", value1, value2, "standardOutput");
            return (Criteria) this;
        }

        public Criteria andAreaNameLikeInsensitive(String value) {
            addCriterion("upper(AREA_NAME) like", value.toUpperCase(), "areaName");
            return (Criteria) this;
        }

        public Criteria andAreaCodeLikeInsensitive(String value) {
            addCriterion("upper(AREA_CODE) like", value.toUpperCase(), "areaCode");
            return (Criteria) this;
        }

        public Criteria andAddrNameLikeInsensitive(String value) {
            addCriterion("upper(ADDR_NAME) like", value.toUpperCase(), "addrName");
            return (Criteria) this;
        }

        public Criteria andAddrCodeLikeInsensitive(String value) {
            addCriterion("upper(ADDR_CODE) like", value.toUpperCase(), "addrCode");
            return (Criteria) this;
        }

        public Criteria andUnloadNameLikeInsensitive(String value) {
            addCriterion("upper(UNLOAD_NAME) like", value.toUpperCase(), "unloadName");
            return (Criteria) this;
        }

        public Criteria andUnloadCodeLikeInsensitive(String value) {
            addCriterion("upper(UNLOAD_CODE) like", value.toUpperCase(), "unloadCode");
            return (Criteria) this;
        }

        public Criteria andStandardMileageLikeInsensitive(String value) {
            addCriterion("upper(\"STANDARD _MILEAGE\") like", value.toUpperCase(), "standardMileage");
            return (Criteria) this;
        }

        public Criteria andTaskMileageLikeInsensitive(String value) {
            addCriterion("upper(TASK_MILEAGE) like", value.toUpperCase(), "taskMileage");
            return (Criteria) this;
        }

        public Criteria andTaskOutputLikeInsensitive(String value) {
            addCriterion("upper(TASK_OUTPUT) like", value.toUpperCase(), "taskOutput");
            return (Criteria) this;
        }

        public Criteria andTransportBillLikeInsensitive(String value) {
            addCriterion("upper(TRANSPORT_BILL) like", value.toUpperCase(), "transportBill");
            return (Criteria) this;
        }

        public Criteria andAgreementLikeInsensitive(String value) {
            addCriterion("upper(AGREEMENT) like", value.toUpperCase(), "agreement");
            return (Criteria) this;
        }

        public Criteria andStartFromLikeInsensitive(String value) {
            addCriterion("upper(START_FROM) like", value.toUpperCase(), "startFrom");
            return (Criteria) this;
        }

        public Criteria andAmountLikeInsensitive(String value) {
            addCriterion("upper(AMOUNT) like", value.toUpperCase(), "amount");
            return (Criteria) this;
        }

        public Criteria andTransportTypeLikeInsensitive(String value) {
            addCriterion("upper(TRANSPORT_TYPE) like", value.toUpperCase(), "transportType");
            return (Criteria) this;
        }

        public Criteria andStandardOutputLikeInsensitive(String value) {
            addCriterion("upper(STANDARD_OUTPUT) like", value.toUpperCase(), "standardOutput");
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