package com.pluralsight.personboot;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class PersonController {

    PersonService service;

    @Autowired
    public PersonController(PersonService service) {
        this.service = service;
    }

    @GetMapping("/api/persons/exists")
    public boolean existsByName(@RequestParam(name = " name")String name){
        return this.service.existsByName(name);
    }


    @GetMapping("/api/persons")
    public ResponseEntity<List<Person>> getAllPeople(@RequestParam(name = "minAge", required = false) Integer minAge) {
        if (minAge != null) {
            List<Person> people = this.service.getPeopleByMinimumAge(minAge);
            return ResponseEntity.status(HttpStatus.OK).body(people);
        }
        return ResponseEntity.status(HttpStatus.I_AM_A_TEAPOT).body(this.service.getAllPeople());
    }

    @GetMapping("/api/persons/{id}")
    public Person getPersonById(@PathVariable Long id) {
        //TODO:Later
        //Person person

        return this.service.getPersonById(id);

//        Optional<Person> optionalPerson = this.repository.findById(id);
//        if (optionalPerson.isPresent()) {
//            return optionalPerson.get();
//        }
//        else{
//            return null;
//        }
        //Can be done this way too
        //Public person getPersonById (@PathVariable Long id)
        //return this.repository.findById(id).orElse(null
    }

    @PostMapping("/api/persons")
    public ResponseEntity<Person> createPerson(@RequestBody Person person) {
        if (person.getId() != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        //using service method to d  a check and using it to throw a status exception
        boolean nameExists = this.service.existsByName(person.getName());
        if (nameExists) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "That name already exists.");
        }

        Person createPerson = this.service.createPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(createPerson);

    }

    @DeleteMapping("/api/persons/{id}")
    public ResponseEntity<Void> deletePersonById(@PathVariable Long id) {
        try {

            this.service.deletePersonById(id);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        //return ResponseEntity.noContent().build();
    }

    @PutMapping("/api/persons/{id}")
    public ResponseEntity<Person> updatePersonById(@RequestBody Person newPerson,
                                                   @PathVariable Long id) {

        // If they did provide an ID in the new person object, and
        // it doesn't match the ID on the path variable...explode
        if (newPerson.getId() != null && newPerson.getId().equals(id)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();

        }
        //If updates person object from body is not complete,
        //Also bail, returning Bas_Request (400)
        if (newPerson.getName() == null || newPerson.getAge() == 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Person savedPerson = null;
        try {
            savedPerson = this.service.updatePersonById(newPerson, id);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(savedPerson);

    }


}
