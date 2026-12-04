package fr.aelion.java.springdemo.controller;

import fr.aelion.java.springdemo.dto.ContactDto;
import fr.aelion.java.springdemo.dto.ContactRequest;
import fr.aelion.java.springdemo.service.ContactService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/api/v1/contacts")
@Tag(name = "Contacts")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @Operation(summary = "List contacts, optionally filtered by lastname, city, group or free text")
    @GetMapping
    public List<ContactDto> findAll(@RequestParam(required = false) String lastname,
                                    @RequestParam(required = false) String city,
                                    @RequestParam(required = false) String group,
                                    @RequestParam(required = false) String q) {
        if (lastname != null) return contactService.findByLastname(lastname); // derived query
        if (city != null) return contactService.findByCity(city);             // JPQL
        if (q != null) return contactService.search(q);                       // native SQL
        if (group != null) return contactService.findByGroupName(group);
        return contactService.findAll();
    }

    @Operation(summary = "Get one contact")
    @GetMapping("/{id}")
    public ContactDto findById(@PathVariable Long id) {
        return contactService.findById(id);
    }

    @Operation(summary = "Create a contact")
    @PostMapping
    public ResponseEntity<ContactDto> create(@RequestBody ContactRequest request) {
        ContactDto created = contactService.create(request);
        var location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @Operation(summary = "Replace a contact")
    @PutMapping("/{id}")
    public ContactDto update(@PathVariable Long id, @RequestBody ContactRequest request) {
        return contactService.update(id, request);
    }

    @Operation(summary = "Delete a contact and its addresses")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        contactService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
