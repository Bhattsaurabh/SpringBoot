package com.udacity.jdnd.course3.critter.service;


import com.udacity.jdnd.course3.critter.Dto.CustomerDTO;
import com.udacity.jdnd.course3.critter.Dto.EmployeeDTO;
import com.udacity.jdnd.course3.critter.Dto.EmployeeRequestDTO;
import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.EmployeeSkill;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface UserService {

    Customer saveCustomer(Customer customer);

     Customer getCustomerById(Long id);

     List<Customer> getAllCustomers();

     Customer getOwnerByPet(Long petId);



     Employee saveEmployee( Employee employee);

     Employee getEmployee( Long employeeId);

    void setAvailability( Set<DayOfWeek> daysAvailable, Long employeeId);

    List<Employee> findEmployeesForService(Set<EmployeeSkill>skills, LocalDate date);

}
