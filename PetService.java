package com.udacity.jdnd.course3.critter.service;

import com.udacity.jdnd.course3.critter.Dto.PetDTO;
import com.udacity.jdnd.course3.critter.entity.Pet;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface PetService {

    Pet savePet( Pet pet);

    Pet getPet( Long petId);

    List<Pet> getPets();

    List<Pet> getPetsByOwner( Long ownerId);
}
