package fr.aelion.java.springdemo.dto;

import java.util.List;

/** Body of POST and PUT /api/v1/contacts. groupId may be null (no group). */
public record ContactRequest(
        String lastname,
        String firstname,
        String email,
        String tel,
        Long groupId,
        List<AddressRequest> addresses) {
}
