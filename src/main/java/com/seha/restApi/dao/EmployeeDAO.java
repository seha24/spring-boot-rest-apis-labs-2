package com.seha.restApi.dao;

import com.seha.restApi.entity.Employee;

import java.util.List;

public interface EmployeeDAO {

    List<Employee> findAll();
}
