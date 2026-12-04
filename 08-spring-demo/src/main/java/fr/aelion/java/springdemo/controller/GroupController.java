package fr.aelion.java.springdemo.controller;

import fr.aelion.java.springdemo.dto.ContactDto;
import fr.aelion.java.springdemo.dto.GroupDto;
import fr.aelion.java.springdemo.dto.GroupRequest;
import fr.aelion.java.springdemo.service.GroupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/api/v1/groups")
@RequiredArgsConstructor
@Tag(name = "Groups")
public class GroupController {

    private final GroupService groupService;

    @Operation(summary = "List groups with their contact count")
    @GetMapping
    public List<GroupDto> findAll() {
        return groupService.findAll();
    }

    @Operation(summary = "Get one group")
    @GetMapping("/{id}")
    public GroupDto findById(@PathVariable Long id) {
        return groupService.findById(id);
    }

    @Operation(summary = "List the contacts of a group")
    @GetMapping("/{id}/contacts")
    public List<ContactDto> findContacts(@PathVariable Long id) {
        return groupService.findContacts(id);
    }

    @Operation(summary = "Create a group (409 if the name exists)")
    @PostMapping
    public ResponseEntity<GroupDto> create(@RequestBody GroupRequest request) {
        GroupDto created = groupService.create(request);
        var location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.id()).toUri();
        return ResponseEntity.created(location).body(created);
    }

    @Operation(summary = "Rename a group")
    @PutMapping("/{id}")
    public GroupDto update(@PathVariable Long id, @RequestBody GroupRequest request) {
        return groupService.update(id, request);
    }

    @Operation(summary = "Delete an empty group (409 if it still has contacts)")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        groupService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
