package fr.aelion.java.springdemo.service;

import fr.aelion.java.springdemo.dto.ContactDto;
import fr.aelion.java.springdemo.dto.GroupDto;
import fr.aelion.java.springdemo.dto.GroupRequest;
import fr.aelion.java.springdemo.entity.ContactGroup;
import fr.aelion.java.springdemo.exception.ConflictException;
import fr.aelion.java.springdemo.exception.NotFoundException;
import fr.aelion.java.springdemo.repository.ContactGroupRepository;
import fr.aelion.java.springdemo.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor // Lombok writes the constructor for the final fields
@Transactional(readOnly = true)
public class GroupService {

    private final ContactGroupRepository groupRepository;
    private final ContactRepository contactRepository;

    public List<GroupDto> findAll() {
        return groupRepository.findAll().stream().map(this::toDto).toList();
    }

    public GroupDto findById(Long id) {
        return toDto(getOrThrow(id));
    }

    public List<ContactDto> findContacts(Long id) {
        return getOrThrow(id).getContacts().stream().map(ContactService::toDto).toList();
    }

    @Transactional
    public GroupDto create(GroupRequest request) {
        String name = validName(request);
        if (groupRepository.existsByNameIgnoreCase(name)) {
            throw new ConflictException("Group '" + name + "' already exists");
        }
        ContactGroup group = new ContactGroup();
        group.setName(name);
        return toDto(groupRepository.save(group));
    }

    @Transactional
    public GroupDto update(Long id, GroupRequest request) {
        ContactGroup group = getOrThrow(id);
        String name = validName(request);
        groupRepository.findByNameIgnoreCase(name)
                .filter(other -> !other.getId().equals(id))
                .ifPresent(other -> { throw new ConflictException("Group '" + name + "' already exists"); });
        group.setName(name);
        return toDto(group);
    }

    @Transactional
    public void delete(Long id) {
        ContactGroup group = getOrThrow(id);
        if (contactRepository.countByGroupId(id) > 0) {
            throw new ConflictException("Group " + id + " still has contacts");
        }
        groupRepository.delete(group);
    }

    private ContactGroup getOrThrow(Long id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Group " + id + " not found"));
    }

    private static String validName(GroupRequest request) {
        if (request.name() == null || request.name().isBlank()) {
            throw new IllegalArgumentException("name is required");
        }
        if (request.name().length() > 50) {
            throw new IllegalArgumentException("name must be at most 50 characters");
        }
        return request.name().trim();
    }

    private GroupDto toDto(ContactGroup g) {
        return new GroupDto(g.getId(), g.getName(), contactRepository.countByGroupId(g.getId()));
    }
}
