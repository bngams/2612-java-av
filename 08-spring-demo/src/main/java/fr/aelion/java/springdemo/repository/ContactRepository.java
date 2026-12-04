package fr.aelion.java.springdemo.repository;

import fr.aelion.java.springdemo.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

    // 1. Derived query: Spring Data builds the JPQL from the method name
    List<Contact> findByLastnameIgnoreCase(String lastname);

    List<Contact> findByGroupNameOrderByLastnameAsc(String groupName);

    // 2. JPQL: queries entities and their fields, not tables
    @Query("select distinct c from Contact c join c.addresses a where lower(a.city) = lower(:city)")
    List<Contact> findByCity(@Param("city") String city);

    // 3. Native SQL: written against the tables, sent as-is to H2
    @Query(value = """
            SELECT c.* FROM contact c
            WHERE LOWER(c.lastname) LIKE LOWER(CONCAT('%', :q, '%'))
               OR LOWER(c.firstname) LIKE LOWER(CONCAT('%', :q, '%'))
            ORDER BY c.lastname
            """, nativeQuery = true)
    List<Contact> searchNative(@Param("q") String q);

    long countByGroupId(Long groupId);
}
