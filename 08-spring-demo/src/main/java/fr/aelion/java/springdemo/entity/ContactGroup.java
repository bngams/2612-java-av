package fr.aelion.java.springdemo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "contact_group") // GROUP is a reserved SQL word
@Getter
@Setter
@NoArgsConstructor
public class ContactGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    // inverse side: the FK lives in contact.group_id
    @OneToMany(mappedBy = "group")
    private List<Contact> contacts = new ArrayList<>();
}
