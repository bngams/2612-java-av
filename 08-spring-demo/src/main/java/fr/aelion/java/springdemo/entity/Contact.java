package fr.aelion.java.springdemo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "contact")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// @RequiredArgsConstructor
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @Required
    @Column(nullable = false, length = 45)
    private String lastname;

    // @Required
    @Column(nullable = false, length = 45)
    private String firstname;

    @Column(length = 100)
    private String email;

    @Column(length = 20)
    private String tel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "group_id")
    private ContactGroup group;

    // Step 08 experiment: serialising this entity directly loops forever
    // (Contact -> addresses -> Address.contact -> Contact ...). Step 09 answers with DTOs instead.
    @OneToMany(mappedBy = "contact", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Address> addresses = new ArrayList<>();

    public Contact(String firstname, String lastname) {
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public void addAddress(Address address) {
        addresses.add(address);
        address.setContact(this);
    }

    public void clearAddresses() {
        addresses.forEach(a -> a.setContact(null));
        addresses.clear();
    }
}
