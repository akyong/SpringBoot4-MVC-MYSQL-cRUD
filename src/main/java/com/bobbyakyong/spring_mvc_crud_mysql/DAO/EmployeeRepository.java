package com.bobbyakyong.spring_mvc_crud_mysql.DAO;


import com.bobbyakyong.spring_mvc_crud_mysql.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

/*
 * Copyright (c) 2025 Bobby Akyong
 * Author: Bobby Akyong
 *
 * This file is part of udemy.
 * Licensed under the MIT License.
 */
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
