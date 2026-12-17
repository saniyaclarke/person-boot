package com.pluralsight.personboot;

import jakarta.persistence.EntityNotFoundException;
import org.hibernate.query.sqm.EntityTypeException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {
    PersonRepository repository;

    @Autowired
    public void setRepository(PersonRepository repository) {
        this.repository = repository;
    }

    //    @Autowired
//    public PersonService(PersonRepository repository){
//        this.repository = repository;
//    }
    public List<Person> getAllPeople() {
        return this.repository.findAll();
    }

    public Person updatePersonById(Person newPerson, Long id) {

        Person oldPerson = this.repository.findById(id).orElse(null);
        if (oldPerson == null) {
            throw new EntityNotFoundException();
            //The unhandled exception bubbles up the call stack
        }

        oldPerson.setName(newPerson.getName());
        oldPerson.setAge(newPerson.getAge());

        return this.repository.save(oldPerson);


    }
}
