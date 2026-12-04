package fr.aelion.java.springdemo.dto;

import java.util.List;

/** What the API returns: flat, no back-reference, so no JSON recursion. */
public record ContactDto(
        Long id,
        String lastname,
        String firstname,
        String email,
        String tel,
        String group,
        List<AddressDto> addresses) {
}
