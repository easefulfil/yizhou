package com.mz3co.fleet.dataaccess.model;

import com.mz3co.fleet.page.Page;
import java.util.ArrayList;
import java.util.List;

public class MileageDictionaryExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    protected Page page;

    public MileageDictionaryExample() {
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

        public Criteria andTransferAddrIsNull() {
            addCriterion("TRANSFER_ADDR is null");
            return (Criteria) this;
        }

        public Criteria andTransferAddrIsNotNull() {
            addCriterion("TRANSFER_ADDR is not null");
            return (Criteria) this;
        }

        public Criteria andTransferAddrEqualTo(String value) {
            addCriterion("TRANSFER_ADDR =", value, "transferAddr");
            return (Criteria) this;
        }

        public Criteria andTransferAddrNotEqualTo(String value) {
            addCriterion("TRANSFER_ADDR <>", value, "transferAddr");
            return (Criteria) this;
        }

        public Criteria andTransferAddrGreaterThan(String value) {
            addCriterion("TRANSFER_ADDR >", value, "transferAddr");
            return (Criteria) this;
        }

        public Criteria andTransferAddrGreaterThanOrEqualTo(String value) {
            addCriterion("TRANSFER_ADDR >=", value, "transferAddr");
            return (Criteria) this;
        }

        public Criteria andTransferAddrLessThan(String value) {
            addCriterion("TRANSFER_ADDR <", value, "transferAddr");
            return (Criteria) this;
        }

        public Criteria andTransferAddrLessThanOrEqualTo(String value) {
            addCriterion("TRANSFER_ADDR <=", value, "transferAddr");
            return (Criteria) this;
        }

        public Criteria andTransferAddrLike(String value) {
            addCriterion("TRANSFER_ADDR like", value, "transferAddr");
            return (Criteria) this;
        }

        public Criteria andTransferAddrNotLike(String value) {
            addCriterion("TRANSFER_ADDR not like", value, "transferAddr");
            return (Criteria) this;
        }

        public Criteria andTransferAddrIn(List<String> values) {
            addCriterion("TRANSFER_ADDR in", values, "transferAddr");
            return (Criteria) this;
        }

        public Criteria andTransferAddrNotIn(List<String> values) {
            addCriterion("TRANSFER_ADDR not in", values, "transferAddr");
            return (Criteria) this;
        }

        public Criteria andTransferAddrBetween(String value1, String value2) {
            addCriterion("TRANSFER_ADDR between", value1, value2, "transferAddr");
            return (Criteria) this;
        }

        public Criteria andTransferAddrNotBetween(String value1, String value2) {
            addCriterion("TRANSFER_ADDR not between", value1, value2, "transferAddr");
            return (Criteria) this;
        }

        public Criteria andMileageIdIsNull() {
            addCriterion("MILEAGE_ID is null");
            return (Criteria) this;
        }

        public Criteria andMileageIdIsNotNull() {
            addCriterion("MILEAGE_ID is not null");
            return (Criteria) this;
        }

        public Criteria andMileageIdEqualTo(Long value) {
            addCriterion("MILEAGE_ID =", value, "mileageId");
            return (Criteria) this;
        }

        public Criteria andMileageIdNotEqualTo(Long value) {
            addCriterion("MILEAGE_ID <>", value, "mileageId");
            return (Criteria) this;
        }

        public Criteria andMileageIdGreaterThan(Long value) {
            addCriterion("MILEAGE_ID >", value, "mileageId");
            return (Criteria) this;
        }

        public Criteria andMileageIdGreaterThanOrEqualTo(Long value) {
            addCriterion("MILEAGE_ID >=", value, "mileageId");
            return (Criteria) this;
        }

        public Criteria andMileageIdLessThan(Long value) {
            addCriterion("MILEAGE_ID <", value, "mileageId");
            return (Criteria) this;
        }

        public Criteria andMileageIdLessThanOrEqualTo(Long value) {
            addCriterion("MILEAGE_ID <=", value, "mileageId");
            return (Criteria) this;
        }

        public Criteria andMileageIdIn(List<Long> values) {
            addCriterion("MILEAGE_ID in", values, "mileageId");
            return (Criteria) this;
        }

        public Criteria andMileageIdNotIn(List<Long> values) {
            addCriterion("MILEAGE_ID not in", values, "mileageId");
            return (Criteria) this;
        }

        public Criteria andMileageIdBetween(Long value1, Long value2) {
            addCriterion("MILEAGE_ID between", value1, value2, "mileageId");
            return (Criteria) this;
        }

        public Criteria andMileageIdNotBetween(Long value1, Long value2) {
            addCriterion("MILEAGE_ID not between", value1, value2, "mileageId");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeIsNull() {
            addCriterion("VEHICLE_TYPE is null");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeIsNotNull() {
            addCriterion("VEHICLE_TYPE is not null");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeEqualTo(String value) {
            addCriterion("VEHICLE_TYPE =", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeNotEqualTo(String value) {
            addCriterion("VEHICLE_TYPE <>", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeGreaterThan(String value) {
            addCriterion("VEHICLE_TYPE >", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeGreaterThanOrEqualTo(String value) {
            addCriterion("VEHICLE_TYPE >=", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeLessThan(String value) {
            addCriterion("VEHICLE_TYPE <", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeLessThanOrEqualTo(String value) {
            addCriterion("VEHICLE_TYPE <=", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeLike(String value) {
            addCriterion("VEHICLE_TYPE like", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeNotLike(String value) {
            addCriterion("VEHICLE_TYPE not like", value, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeIn(List<String> values) {
            addCriterion("VEHICLE_TYPE in", values, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeNotIn(List<String> values) {
            addCriterion("VEHICLE_TYPE not in", values, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeBetween(String value1, String value2) {
            addCriterion("VEHICLE_TYPE between", value1, value2, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeNotBetween(String value1, String value2) {
            addCriterion("VEHICLE_TYPE not between", value1, value2, "vehicleType");
            return (Criteria) this;
        }

        public Criteria andStartAddrLikeInsensitive(String value) {
            addCriterion("upper(START_ADDR) like", value.toUpperCase(), "startAddr");
            return (Criteria) this;
        }

        public Criteria andTransferAddrLikeInsensitive(String value) {
            addCriterion("upper(TRANSFER_ADDR) like", value.toUpperCase(), "transferAddr");
            return (Criteria) this;
        }

        public Criteria andVehicleTypeLikeInsensitive(String value) {
            addCriterion("upper(VEHICLE_TYPE) like", value.toUpperCase(), "vehicleType");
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