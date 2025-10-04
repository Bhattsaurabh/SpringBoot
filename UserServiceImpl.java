package com.udacity.jdnd.course3.critter.serviceImpl;

import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.EmployeeSkill;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import com.udacity.jdnd.course3.critter.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Transactional
@Service
public class UserServiceImpl implements UserService {


    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PetRepository petRepository;



    @Override
    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer getOwnerByPet(Long petId) {
        Pet pet = petRepository.findById(petId).orElse(null);
        if(pet != null)
        {
           return pet.getCustomer();
        }
        return null;
    }

    @Override
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Employee getEmployee(Long employeeId) {

        return  employeeRepository.findById(employeeId).orElse(null);
    }

    @Override
    public void setAvailability(Set<DayOfWeek> daysAvailable, Long employeeId) {

       Employee employee = employeeRepository.findById(employeeId).orElse(null);
        if(employee != null)
        {
            employee.setDaysAvailable(daysAvailable);
            employeeRepository.save(employee);
        }
    }

    @Override
    public List<Employee> findEmployeesForService(Set<EmployeeSkill>skills, LocalDate date) {

        DayOfWeek day = DayOfWeek.valueOf(date.getDayOfWeek().name());
        List<Employee> employees = employeeRepository.findByDaysAvailableContaining(day);

        return employees.stream().filter(employee -> employee.getSkills().containsAll(skills)).collect(Collectors.toList());


    }
}
