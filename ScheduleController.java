package com.udacity.jdnd.course3.critter.controller;

import com.udacity.jdnd.course3.critter.Dto.ScheduleDTO;
import com.udacity.jdnd.course3.critter.entity.Employee;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.entity.Schedule;
import com.udacity.jdnd.course3.critter.service.PetService;
import com.udacity.jdnd.course3.critter.service.ScheduleService;
import com.udacity.jdnd.course3.critter.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Handles web requests related to Schedules.
 */
@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    @Autowired
    private ScheduleService scheduleService;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private PetService petService;
    @Autowired
    private UserService userService;

    @PostMapping
    public ScheduleDTO createSchedule(@RequestBody ScheduleDTO scheduleDTO) {
        List<Long> employeeIds = scheduleDTO.getEmployeeIds();
        List<Long> petIds = scheduleDTO.getPetIds();

        List<Employee>employees = employeeIds.stream().map(empId-> userService.getEmployee(empId)).collect(Collectors.toList());
        List<Pet>pets = petIds.stream().map(petId-> petService.getPet(petId)).collect(Collectors.toList());

//        System.out.println("employees: "+employees);
//        System.out.println("pets: "+pets);


        Schedule schedule = modelMapper.map(scheduleDTO, Schedule.class);
        schedule.setEmployees(employees);
        schedule.setPets(pets);

        System.out.println("Schedule" +schedule);
        Schedule responseSchedule =  scheduleService.createSchedule(schedule);

        scheduleDTO = modelMapper.map(responseSchedule, ScheduleDTO.class);
        scheduleDTO.setEmployeeIds(employeeIds);
        scheduleDTO.setPetIds(petIds);
        scheduleDTO.setId(schedule.getId());
        return  scheduleDTO;
    }

    @GetMapping
    public List<ScheduleDTO> getAllSchedules() {
        List<Schedule> schedules = scheduleService.getAllSchedules();

        return schedules.stream().map(schedule -> {
            ScheduleDTO scheduleDTO = modelMapper.map(schedule, ScheduleDTO.class);
            scheduleDTO.setEmployeeIds(schedule.getEmployees().stream().map(emp->emp.getId()).collect(Collectors.toList()));
            scheduleDTO.setPetIds(schedule.getPets().stream().map(pets->pets.getId()).collect(Collectors.toList()));
            scheduleDTO.setId(schedule.getId());
            return scheduleDTO;
        }).collect(Collectors.toList());
    }

    @GetMapping("/pet/{petId}")
    public List<ScheduleDTO> getScheduleForPet(@PathVariable long petId) {

        List<Schedule>schedules =  scheduleService.getScheduleForPet(petId);
        System.out.println("total schedules: "+schedules.size());

        return schedules.stream().map(schedule -> {
            ScheduleDTO scheduleDTO = modelMapper.map(schedule, ScheduleDTO.class);
            scheduleDTO.setEmployeeIds(schedule.getEmployees().stream().map(emp->emp.getId()).collect(Collectors.toList()));
            scheduleDTO.setPetIds(schedule.getPets().stream().map(pets->pets.getId()).collect(Collectors.toList()));
            scheduleDTO.setId(schedule.getId());
            return scheduleDTO;
        }).collect(Collectors.toList());
    }

    @GetMapping("/employee/{employeeId}")
    public List<ScheduleDTO> getScheduleForEmployee(@PathVariable long employeeId) {
        List<Schedule>schedules = scheduleService.getScheduleForEmployee(employeeId);
        System.out.println("total schedules: "+schedules.size());
        return schedules.stream().map(schedule -> {
            ScheduleDTO scheduleDTO = modelMapper.map(schedule, ScheduleDTO.class);
            scheduleDTO.setEmployeeIds(schedule.getEmployees().stream().map(emp->emp.getId()).collect(Collectors.toList()));
            scheduleDTO.setPetIds(schedule.getPets().stream().map(pets->pets.getId()).collect(Collectors.toList()));
            scheduleDTO.setId(schedule.getId());
            return scheduleDTO;
        }).collect(Collectors.toList());
    }

    @GetMapping("/customer/{customerId}")
    public List<ScheduleDTO> getScheduleForCustomer(@PathVariable long customerId) {
        List<Schedule>schedules;
        List<Pet>pets;
        schedules = scheduleService.getScheduleForCustomer(customerId);

        return schedules.stream().map(schedule -> {
           ScheduleDTO scheduleDTO =  modelMapper.map(schedule, ScheduleDTO.class);
            scheduleDTO.setEmployeeIds(schedule.getEmployees().stream().map(emp->emp.getId()).collect(Collectors.toList()));
            scheduleDTO.setPetIds(schedule.getPets().stream().map(pet->pet.getId()).collect(Collectors.toList()));
            scheduleDTO.setId(schedule.getId());
            return scheduleDTO;
        }).collect(Collectors.toList());


    }
}
