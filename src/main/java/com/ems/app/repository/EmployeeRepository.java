
package com.ems.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.app.entity.Employee;
import com.ems.app.enums.EmployeeStatus;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);

    Optional<Employee> findByEmployeeCode(String employeeCode);

    List<Employee> findByDepartmentId(Long departmentId);

    List<Employee> findByStatus(String status);

    boolean existsByEmail(String email);

    boolean existsByEmployeeCode(String employeeCode);
    
    List<Employee> findByStatus(EmployeeStatus status);
}
