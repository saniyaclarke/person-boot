package com.pluralsight.personboot;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Long> {
    List<Person> findByAgeGreaterThanEqual(int age); // Query Method
    boolean existsByName(String name);
}
