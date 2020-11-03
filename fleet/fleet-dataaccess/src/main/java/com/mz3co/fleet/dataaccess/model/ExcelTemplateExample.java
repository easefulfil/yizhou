package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class ExcelTemplateExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public ExcelTemplateExample() {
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

        public Criteria andNameIsNull() {
            addCriterion("NAME is null");
            return (Criteria) this;
        }

        public Criteria andNameIsNotNull() {
            addCriterion("NAME is not null");
            return (Criteria) this;
        }

        public Criteria andNameEqualTo(String value) {
            addCriterion("NAME =", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameNotEqualTo(String value) {
            addCriterion("NAME <>", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameGreaterThan(String value) {
            addCriterion("NAME >", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameGreaterThanOrEqualTo(String value) {
            addCriterion("NAME >=", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameLessThan(String value) {
            addCriterion("NAME <", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameLessThanOrEqualTo(String value) {
            addCriterion("NAME <=", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameLike(String value) {
            addCriterion("NAME like", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameNotLike(String value) {
            addCriterion("NAME not like", value, "name");
            return (Criteria) this;
        }

        public Criteria andNameIn(List<String> values) {
            addCriterion("NAME in", values, "name");
            return (Criteria) this;
        }

        public Criteria andNameNotIn(List<String> values) {
            addCriterion("NAME not in", values, "name");
            return (Criteria) this;
        }

        public Criteria andNameBetween(String value1, String value2) {
            addCriterion("NAME between", value1, value2, "name");
            return (Criteria) this;
        }

        public Criteria andNameNotBetween(String value1, String value2) {
            addCriterion("NAME not between", value1, value2, "name");
            return (Criteria) this;
        }

        public Criteria andDbTablesIsNull() {
            addCriterion("DB_TABLES is null");
            return (Criteria) this;
        }

        public Criteria andDbTablesIsNotNull() {
            addCriterion("DB_TABLES is not null");
            return (Criteria) this;
        }

        public Criteria andDbTablesEqualTo(String value) {
            addCriterion("DB_TABLES =", value, "dbTables");
            return (Criteria) this;
        }

        public Criteria andDbTablesNotEqualTo(String value) {
            addCriterion("DB_TABLES <>", value, "dbTables");
            return (Criteria) this;
        }

        public Criteria andDbTablesGreaterThan(String value) {
            addCriterion("DB_TABLES >", value, "dbTables");
            return (Criteria) this;
        }

        public Criteria andDbTablesGreaterThanOrEqualTo(String value) {
            addCriterion("DB_TABLES >=", value, "dbTables");
            return (Criteria) this;
        }

        public Criteria andDbTablesLessThan(String value) {
            addCriterion("DB_TABLES <", value, "dbTables");
            return (Criteria) this;
        }

        public Criteria andDbTablesLessThanOrEqualTo(String value) {
            addCriterion("DB_TABLES <=", value, "dbTables");
            return (Criteria) this;
        }

        public Criteria andDbTablesLike(String value) {
            addCriterion("DB_TABLES like", value, "dbTables");
            return (Criteria) this;
        }

        public Criteria andDbTablesNotLike(String value) {
            addCriterion("DB_TABLES not like", value, "dbTables");
            return (Criteria) this;
        }

        public Criteria andDbTablesIn(List<String> values) {
            addCriterion("DB_TABLES in", values, "dbTables");
            return (Criteria) this;
        }

        public Criteria andDbTablesNotIn(List<String> values) {
            addCriterion("DB_TABLES not in", values, "dbTables");
            return (Criteria) this;
        }

        public Criteria andDbTablesBetween(String value1, String value2) {
            addCriterion("DB_TABLES between", value1, value2, "dbTables");
            return (Criteria) this;
        }

        public Criteria andDbTablesNotBetween(String value1, String value2) {
            addCriterion("DB_TABLES not between", value1, value2, "dbTables");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailIsNull() {
            addCriterion("TEMPLATE_DETAIL is null");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailIsNotNull() {
            addCriterion("TEMPLATE_DETAIL is not null");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailEqualTo(String value) {
            addCriterion("TEMPLATE_DETAIL =", value, "templateDetail");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailNotEqualTo(String value) {
            addCriterion("TEMPLATE_DETAIL <>", value, "templateDetail");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailGreaterThan(String value) {
            addCriterion("TEMPLATE_DETAIL >", value, "templateDetail");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailGreaterThanOrEqualTo(String value) {
            addCriterion("TEMPLATE_DETAIL >=", value, "templateDetail");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailLessThan(String value) {
            addCriterion("TEMPLATE_DETAIL <", value, "templateDetail");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailLessThanOrEqualTo(String value) {
            addCriterion("TEMPLATE_DETAIL <=", value, "templateDetail");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailLike(String value) {
            addCriterion("TEMPLATE_DETAIL like", value, "templateDetail");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailNotLike(String value) {
            addCriterion("TEMPLATE_DETAIL not like", value, "templateDetail");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailIn(List<String> values) {
            addCriterion("TEMPLATE_DETAIL in", values, "templateDetail");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailNotIn(List<String> values) {
            addCriterion("TEMPLATE_DETAIL not in", values, "templateDetail");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailBetween(String value1, String value2) {
            addCriterion("TEMPLATE_DETAIL between", value1, value2, "templateDetail");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailNotBetween(String value1, String value2) {
            addCriterion("TEMPLATE_DETAIL not between", value1, value2, "templateDetail");
            return (Criteria) this;
        }

        public Criteria andExcelDetailIsNull() {
            addCriterion("EXCEL_DETAIL is null");
            return (Criteria) this;
        }

        public Criteria andExcelDetailIsNotNull() {
            addCriterion("EXCEL_DETAIL is not null");
            return (Criteria) this;
        }

        public Criteria andExcelDetailEqualTo(String value) {
            addCriterion("EXCEL_DETAIL =", value, "excelDetail");
            return (Criteria) this;
        }

        public Criteria andExcelDetailNotEqualTo(String value) {
            addCriterion("EXCEL_DETAIL <>", value, "excelDetail");
            return (Criteria) this;
        }

        public Criteria andExcelDetailGreaterThan(String value) {
            addCriterion("EXCEL_DETAIL >", value, "excelDetail");
            return (Criteria) this;
        }

        public Criteria andExcelDetailGreaterThanOrEqualTo(String value) {
            addCriterion("EXCEL_DETAIL >=", value, "excelDetail");
            return (Criteria) this;
        }

        public Criteria andExcelDetailLessThan(String value) {
            addCriterion("EXCEL_DETAIL <", value, "excelDetail");
            return (Criteria) this;
        }

        public Criteria andExcelDetailLessThanOrEqualTo(String value) {
            addCriterion("EXCEL_DETAIL <=", value, "excelDetail");
            return (Criteria) this;
        }

        public Criteria andExcelDetailLike(String value) {
            addCriterion("EXCEL_DETAIL like", value, "excelDetail");
            return (Criteria) this;
        }

        public Criteria andExcelDetailNotLike(String value) {
            addCriterion("EXCEL_DETAIL not like", value, "excelDetail");
            return (Criteria) this;
        }

        public Criteria andExcelDetailIn(List<String> values) {
            addCriterion("EXCEL_DETAIL in", values, "excelDetail");
            return (Criteria) this;
        }

        public Criteria andExcelDetailNotIn(List<String> values) {
            addCriterion("EXCEL_DETAIL not in", values, "excelDetail");
            return (Criteria) this;
        }

        public Criteria andExcelDetailBetween(String value1, String value2) {
            addCriterion("EXCEL_DETAIL between", value1, value2, "excelDetail");
            return (Criteria) this;
        }

        public Criteria andExcelDetailNotBetween(String value1, String value2) {
            addCriterion("EXCEL_DETAIL not between", value1, value2, "excelDetail");
            return (Criteria) this;
        }

        public Criteria andCreateTimeIsNull() {
            addCriterion("CREATE_TIME is null");
            return (Criteria) this;
        }

        public Criteria andCreateTimeIsNotNull() {
            addCriterion("CREATE_TIME is not null");
            return (Criteria) this;
        }

        public Criteria andCreateTimeEqualTo(Date value) {
            addCriterionForJDBCDate("CREATE_TIME =", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeNotEqualTo(Date value) {
            addCriterionForJDBCDate("CREATE_TIME <>", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeGreaterThan(Date value) {
            addCriterionForJDBCDate("CREATE_TIME >", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeGreaterThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("CREATE_TIME >=", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeLessThan(Date value) {
            addCriterionForJDBCDate("CREATE_TIME <", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeLessThanOrEqualTo(Date value) {
            addCriterionForJDBCDate("CREATE_TIME <=", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeIn(List<Date> values) {
            addCriterionForJDBCDate("CREATE_TIME in", values, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeNotIn(List<Date> values) {
            addCriterionForJDBCDate("CREATE_TIME not in", values, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("CREATE_TIME between", value1, value2, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeNotBetween(Date value1, Date value2) {
            addCriterionForJDBCDate("CREATE_TIME not between", value1, value2, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreatorIsNull() {
            addCriterion("CREATOR is null");
            return (Criteria) this;
        }

        public Criteria andCreatorIsNotNull() {
            addCriterion("CREATOR is not null");
            return (Criteria) this;
        }

        public Criteria andCreatorEqualTo(String value) {
            addCriterion("CREATOR =", value, "creator");
            return (Criteria) this;
        }

        public Criteria andCreatorNotEqualTo(String value) {
            addCriterion("CREATOR <>", value, "creator");
            return (Criteria) this;
        }

        public Criteria andCreatorGreaterThan(String value) {
            addCriterion("CREATOR >", value, "creator");
            return (Criteria) this;
        }

        public Criteria andCreatorGreaterThanOrEqualTo(String value) {
            addCriterion("CREATOR >=", value, "creator");
            return (Criteria) this;
        }

        public Criteria andCreatorLessThan(String value) {
            addCriterion("CREATOR <", value, "creator");
            return (Criteria) this;
        }

        public Criteria andCreatorLessThanOrEqualTo(String value) {
            addCriterion("CREATOR <=", value, "creator");
            return (Criteria) this;
        }

        public Criteria andCreatorLike(String value) {
            addCriterion("CREATOR like", value, "creator");
            return (Criteria) this;
        }

        public Criteria andCreatorNotLike(String value) {
            addCriterion("CREATOR not like", value, "creator");
            return (Criteria) this;
        }

        public Criteria andCreatorIn(List<String> values) {
            addCriterion("CREATOR in", values, "creator");
            return (Criteria) this;
        }

        public Criteria andCreatorNotIn(List<String> values) {
            addCriterion("CREATOR not in", values, "creator");
            return (Criteria) this;
        }

        public Criteria andCreatorBetween(String value1, String value2) {
            addCriterion("CREATOR between", value1, value2, "creator");
            return (Criteria) this;
        }

        public Criteria andCreatorNotBetween(String value1, String value2) {
            addCriterion("CREATOR not between", value1, value2, "creator");
            return (Criteria) this;
        }

        public Criteria andUsingStatusIsNull() {
            addCriterion("USING_STATUS is null");
            return (Criteria) this;
        }

        public Criteria andUsingStatusIsNotNull() {
            addCriterion("USING_STATUS is not null");
            return (Criteria) this;
        }

        public Criteria andUsingStatusEqualTo(Short value) {
            addCriterion("USING_STATUS =", value, "usingStatus");
            return (Criteria) this;
        }

        public Criteria andUsingStatusNotEqualTo(Short value) {
            addCriterion("USING_STATUS <>", value, "usingStatus");
            return (Criteria) this;
        }

        public Criteria andUsingStatusGreaterThan(Short value) {
            addCriterion("USING_STATUS >", value, "usingStatus");
            return (Criteria) this;
        }

        public Criteria andUsingStatusGreaterThanOrEqualTo(Short value) {
            addCriterion("USING_STATUS >=", value, "usingStatus");
            return (Criteria) this;
        }

        public Criteria andUsingStatusLessThan(Short value) {
            addCriterion("USING_STATUS <", value, "usingStatus");
            return (Criteria) this;
        }

        public Criteria andUsingStatusLessThanOrEqualTo(Short value) {
            addCriterion("USING_STATUS <=", value, "usingStatus");
            return (Criteria) this;
        }

        public Criteria andUsingStatusIn(List<Short> values) {
            addCriterion("USING_STATUS in", values, "usingStatus");
            return (Criteria) this;
        }

        public Criteria andUsingStatusNotIn(List<Short> values) {
            addCriterion("USING_STATUS not in", values, "usingStatus");
            return (Criteria) this;
        }

        public Criteria andUsingStatusBetween(Short value1, Short value2) {
            addCriterion("USING_STATUS between", value1, value2, "usingStatus");
            return (Criteria) this;
        }

        public Criteria andUsingStatusNotBetween(Short value1, Short value2) {
            addCriterion("USING_STATUS not between", value1, value2, "usingStatus");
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

        public Criteria andCodeLikeInsensitive(String value) {
            addCriterion("upper(CODE) like", value.toUpperCase(), "code");
            return (Criteria) this;
        }

        public Criteria andNameLikeInsensitive(String value) {
            addCriterion("upper(NAME) like", value.toUpperCase(), "name");
            return (Criteria) this;
        }

        public Criteria andDbTablesLikeInsensitive(String value) {
            addCriterion("upper(DB_TABLES) like", value.toUpperCase(), "dbTables");
            return (Criteria) this;
        }

        public Criteria andTemplateDetailLikeInsensitive(String value) {
            addCriterion("upper(TEMPLATE_DETAIL) like", value.toUpperCase(), "templateDetail");
            return (Criteria) this;
        }

        public Criteria andExcelDetailLikeInsensitive(String value) {
            addCriterion("upper(EXCEL_DETAIL) like", value.toUpperCase(), "excelDetail");
            return (Criteria) this;
        }

        public Criteria andCreatorLikeInsensitive(String value) {
            addCriterion("upper(CREATOR) like", value.toUpperCase(), "creator");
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