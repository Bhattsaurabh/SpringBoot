package com.udacity.jdnd.course3.critter.serviceImpl;


import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.entity.Schedule;
import com.udacity.jdnd.course3.critter.repository.CustomerRepository;
import com.udacity.jdnd.course3.critter.repository.EmployeeRepository;
import com.udacity.jdnd.course3.critter.repository.PetRepository;
import com.udacity.jdnd.course3.critter.repository.ScheduleRepository;
import com.udacity.jdnd.course3.critter.service.ScheduleService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Transactional
@Service
public class ScheduleServiceImpl  implements ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    private PetRepository petRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private CustomerRepository customerRepository;



    @Override
    public Schedule createSchedule(Schedule schedule) {
        return scheduleRepository.save(schedule);
    }

    @Override
    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    @Override
    public List<Schedule> getScheduleForPet(Long petId) {

        Pet pet = petRepository.findById(petId).orElse(null);
        List<Schedule>schedules = new ArrayList<>();

        if(pet != null)
        {
            schedules = scheduleRepository.findByPetsContaining(pet);
        }
        return schedules;
    }

    @Override
    public List<Schedule> getScheduleForEmployee(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElse(null);
        List<Schedule>schedules = new ArrayList<>();

        if(employee != null)
        {
            schedules  = scheduleRepository.findByEmployeesContaining(employee);
        }
        return schedules;
    }


    @Override
    public List<Schedule> getScheduleForCustomer(Long customerId) {

        List<Pet> pets = petRepository.findByCustomerId(customerId);
        List<Schedule>schedules = new ArrayList<>();

        if(pets != null)
        {
            schedules = scheduleRepository.findByPetsIn(pets);
        }

        return schedules;

    }
}
