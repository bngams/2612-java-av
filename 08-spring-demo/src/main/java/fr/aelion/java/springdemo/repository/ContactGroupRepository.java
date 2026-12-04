package fr.aelion.java.springdemo.repository;

import fr.aelion.java.springdemo.entity.ContactGroup;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContactGroupRepository extends JpaRepository<ContactGroup, Long> {

    Optional<ContactGroup> findByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCase(String name);
}
