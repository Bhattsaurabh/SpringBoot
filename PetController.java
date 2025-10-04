package com.udacity.jdnd.course3.critter.controller;

import com.udacity.jdnd.course3.critter.Dto.PetDTO;
import com.udacity.jdnd.course3.critter.entity.Customer;
import com.udacity.jdnd.course3.critter.entity.Pet;
import com.udacity.jdnd.course3.critter.service.PetService;
import com.udacity.jdnd.course3.critter.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Handles web requests related to Pets.
 */
@RestController
@RequestMapping("/pet")
public class PetController {

    @Autowired
    private PetService petService;
    @Autowired
    private UserService userService;
    @Autowired
    private ModelMapper modelMapper;

    @PostMapping
    public PetDTO savePet(@RequestBody PetDTO petDTO) {

        Customer customer =   userService.getCustomerById(petDTO.getOwnerId());
        //System.out.println(customer);
        Pet pet =  modelMapper.map(petDTO, Pet.class);

            pet.setCustomer(customer);

            if(customer.getPets() == null)
            {
                customer.setPets(new ArrayList<>());
            }
            customer.getPets().add(pet);

        Pet savedPet =  petService.savePet(pet);

       PetDTO responsePetDTO =  modelMapper.map(savedPet, PetDTO.class);
       if(savedPet.getCustomer().getId() != null)
       {
           responsePetDTO.setOwnerId(savedPet.getCustomer().getId());
       }
        //System.out.println(responsePetDTO);
        return responsePetDTO;
    }

    @GetMapping("/{petId}")
    public PetDTO getPet(@PathVariable long petId) {

        Pet pet = petService.getPet(petId);
        PetDTO petDTO = modelMapper.map(pet, PetDTO.class);
        petDTO.setOwnerId(pet.getCustomer().getId());

        return petDTO;
    }

    @GetMapping
    public List<PetDTO> getPets(){
        List<Pet>allPets = petService.getPets();

        List<PetDTO>petDTOS = new ArrayList<>();

        if(allPets == null)
            return  petDTOS;

           petDTOS =   allPets.stream().map(pet->{
            PetDTO petDTO = modelMapper.map(pet, PetDTO.class);
            petDTO.setOwnerId(pet.getCustomer().getId());
            return petDTO;
        }).collect(Collectors.toList());

        return petDTOS;
    }

    @GetMapping("/owner/{ownerId}")
    public List<PetDTO> getPetsByOwner(@PathVariable long ownerId) {
        List<Pet>pets = petService.getPetsByOwner(ownerId);

        List<PetDTO>responsePetDtoList  = pets.stream().map(pet -> {

            PetDTO petDTO = modelMapper.map(pet, PetDTO.class);
            petDTO.setOwnerId(pet.getCustomer().getId());
            return petDTO;
        }).collect(Collectors.toList());

        return responsePetDtoList;

    }
}
