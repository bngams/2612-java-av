package fr.aelion.java.springdemo.service;

import fr.aelion.java.springdemo.dto.*;
import fr.aelion.java.springdemo.entity.Address;
import fr.aelion.java.springdemo.entity.Contact;
import fr.aelion.java.springdemo.entity.ContactGroup;
import fr.aelion.java.springdemo.exception.NotFoundException;
import fr.aelion.java.springdemo.repository.ContactGroupRepository;
import fr.aelion.java.springdemo.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ContactService {

    // Step 07, first version: field injection
    //   @Autowired private ContactRepository contactRepository;
    // Works, but the dependency is hidden, can't be final, and the class can't be built in a plain unit test.
    // Final version: constructor injection (no @Autowired needed with a single constructor).
    private final ContactRepository contactRepository;
    private final ContactGroupRepository groupRepository;

    public ContactService(ContactRepository contactRepository, ContactGroupRepository groupRepository) {
        this.contactRepository = contactRepository;
        this.groupRepository = groupRepository;
    }

    public List<ContactDto> findAll() {
        return contactRepository.findAll().stream().map(ContactService::toDto).toList();
    }

    public ContactDto findById(Long id) {
        return toDto(getOrThrow(id));
    }

    public List<ContactDto> findByLastname(String lastname) {
        return contactRepository.findByLastnameIgnoreCase(lastname).stream().map(ContactService::toDto).toList();
    }

    public List<ContactDto> findByCity(String city) {
        return contactRepository.findByCity(city).stream().map(ContactService::toDto).toList();
    }

    public List<ContactDto> search(String q) {
        return contactRepository.searchNative(q).stream().map(ContactService::toDto).toList();
    }

    public List<ContactDto> findByGroupName(String groupName) {
        return contactRepository.findByGroupNameOrderByLastnameAsc(groupName).stream().map(ContactService::toDto).toList();
    }

    @Transactional
    public ContactDto create(ContactRequest request) {
        Contact contact = new Contact();
        apply(contact, request);
        return toDto(contactRepository.save(contact));
    }

    @Transactional
    public ContactDto update(Long id, ContactRequest request) {
        Contact contact = getOrThrow(id);
        apply(contact, request);
        return toDto(contact); // managed entity: changes are flushed at commit
    }

    @Transactional
    public void delete(Long id) {
        contactRepository.delete(getOrThrow(id)); // addresses removed by cascade
    }

    private Contact getOrThrow(Long id) {
        return contactRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Contact " + id + " not found"));
    }

    private void apply(Contact contact, ContactRequest request) {
        if (request.lastname() == null || request.lastname().isBlank()
                || request.firstname() == null || request.firstname().isBlank()) {
            throw new IllegalArgumentException("lastname and firstname are required");
        }
        contact.setLastname(request.lastname());
        contact.setFirstname(request.firstname());
        contact.setEmail(request.email());
        contact.setTel(request.tel());
        contact.setGroup(request.groupId() == null ? null : findGroup(request.groupId()));
        if (request.addresses() != null) {
            contact.clearAddresses();
            for (AddressRequest a : request.addresses()) {
                Address address = new Address();
                address.setStreet(a.street());
                address.setCity(a.city());
                address.setZipCode(a.zipCode());
                contact.addAddress(address);
            }
        }
    }

    private ContactGroup findGroup(Long groupId) {
        return groupRepository.findById(groupId)
                .orElseThrow(() -> new NotFoundException("Group " + groupId + " not found"));
    }

    static ContactDto toDto(Contact c) {
        return new ContactDto(
                c.getId(),
                c.getLastname(),
                c.getFirstname(),
                c.getEmail(),
                c.getTel(),
                c.getGroup() == null ? null : c.getGroup().getName(),
                c.getAddresses().stream()
                        .map(a -> new AddressDto(a.getId(), a.getStreet(), a.getCity(), a.getZipCode()))
                        .toList());
    }
}
