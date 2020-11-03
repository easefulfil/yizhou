package com.mz3co.fleet.dataaccess.dao;

import com.mz3co.fleet.dataaccess.model.Employee;

public interface EmployeeMapperEx {
    int insertSelectiveAndGetId(Employee record);
}