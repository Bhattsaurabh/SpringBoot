package com.udacity.jdnd.course3.critter.controller;

import com.udacity.jdnd.course3.critter.Dto.CustomerDTO;
import com.udacity.jdnd.course3.critter.Dto.EmployeeDTO;
import com.udacity.jdnd.course3.critter.Dto.EmployeeRequestDTO;
import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.service.PetService;
import com.udacity.jdnd.course3.critter.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.web.bind.annotation.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Handles web requests related to Users.
 *
 * Includes requests for both customers and employees. Splitting this into separate user and customer controllers
 * would be fine too, though that is not part of the required scope for this class.
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private UserService userService;

    @Autowired
    private PetService petService;


    @PostMapping("/customer")
    public CustomerDTO saveCustomer(@RequestBody CustomerDTO customerDTO) {

        Customer customer = modelMapper.map(customerDTO, Customer.class);
        List<Long>petIds = customerDTO.getPetIds();
        List<Pet> pets = new ArrayList<>();
        if(petIds != null)
        {
            pets =  petIds.stream().map(petId-> {
              Pet pet =   petService.getPet(petId);
              pet.setCustomer(customer);
              return pet;
            }).collect(Collectors.toList());
            customer.setPets(pets);

        }

        Customer responseCustomer = userService.saveCustomer(customer);
        CustomerDTO responseCustomerDTO = modelMapper.map(responseCustomer, CustomerDTO.class);

        List<Pet> responsePets = new ArrayList<>();
        if(responseCustomer.getPets() != null)
        {
            responsePets = responseCustomer.getPets();
        }
        if(responsePets != null)
        {
            List<Long>resPetIds = responsePets.stream().map(pet->pet.getId()).collect(Collectors.toList());
            responseCustomerDTO.setPetIds(resPetIds);
            responseCustomerDTO.setId(responseCustomer.getId());
        }

        return responseCustomerDTO;
    }



    @GetMapping("/customer")
    public List<CustomerDTO> getAllCustomers(){

        List<Customer> customers = userService.getAllCustomers();
        List<CustomerDTO> customerDTOS = new ArrayList<>();

        if(customers != null)
        {
            customerDTOS = customers.stream().map(customer -> {
                CustomerDTO customerDTO = modelMapper.map(customer, CustomerDTO.class);
                if(customer.getPets() != null)
                {
                    List<Long> petIds = customer.getPets().stream().map(pet -> pet.getId()).collect(Collectors.toList());
                    customerDTO.setPetIds(petIds);
                }

                customerDTO.setId(customer.getId());
                return customerDTO;
            }).collect(Collectors.toList());
        }

        return customerDTOS;
    }

    @GetMapping("/customer/pet/{petId}")
    public CustomerDTO getOwnerByPet(@PathVariable long petId){

        CustomerDTO customerDTO = null;
        Customer customer = userService.getOwnerByPet(petId);
        if(customer != null && customer.getPets() != null )
        {
            List<Long>petIds = customer.getPets().stream().map(pet -> pet.getId()).collect(Collectors.toList());
            customerDTO = modelMapper.map(customer, CustomerDTO.class);
            customerDTO.setPetIds(petIds);
            customerDTO.setId(customer.getId());

        }

        return customerDTO;
    }

    @PostMapping("/employee")
    public EmployeeDTO saveEmployee(@RequestBody EmployeeDTO employeeDTO) {


        Employee emp =  modelMapper.map(employeeDTO, Employee.class);
        Employee responseEmp = userService.saveEmployee(emp);

        EmployeeDTO employeeDTO1 =  modelMapper.map(responseEmp, EmployeeDTO.class);
        employeeDTO1.setId(responseEmp.getId());
        return employeeDTO1;

    }

    @GetMapping("/employee/{employeeId}")
    public EmployeeDTO getEmployee(@PathVariable long employeeId) {
        Employee employee = userService.getEmployee(employeeId);

        EmployeeDTO employeeDTO =  modelMapper.map(employee, EmployeeDTO.class);
        employeeDTO.setId(employee.getId());

        return employeeDTO;
    }

    @PutMapping("/employee/{employeeId}")
    public void setAvailability(@RequestBody Set<DayOfWeek> daysAvailable, @PathVariable long employeeId) {
        System.out.println(daysAvailable);
        userService.setAvailability(daysAvailable, employeeId);
    }



    @GetMapping("/employee/availability")
    public List<EmployeeDTO> findEmployeesForService(@RequestBody EmployeeRequestDTO employeeDTO) {

        List<Employee>Employees =  userService.findEmployeesForService(employeeDTO.getSkills(),employeeDTO.getDate());

          return Employees.stream().map(employee -> {

             EmployeeDTO employeeDTO1 =  modelMapper.map(employee, EmployeeDTO.class);
              employeeDTO1.setId(employee.getId());
              return employeeDTO1;
          }).collect(Collectors.toList());


    }

}
