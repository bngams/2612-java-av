package fr.aelion.java.db.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entite JPA : une classe Java <=> une table.
 * JPA impose : un constructeur sans argument + un identifiant (@Id).
 *
 * La meme table "contacts" est utilisee par le DAO JDBC et par l'ORM.
 */
@Entity
@Table(name = "contacts")
@Data // @Getter + @Setter + toString + equals/hashCode
@NoArgsConstructor
@AllArgsConstructor
public class Contact {

    @Id
    // IDENTITY : l'id est genere par la colonne auto-increment de la base
    // (compatible avec les INSERT faits a la main en JDBC)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "fullname", nullable = false, length = 100)
    // Hibernate Validator Lib
    // @MaxLength, MinLength, @NotNull
    private String name;

    @Column(name = "email", unique = true, length = 150)
    private String email;

    /** Constructeur pratique pour un nouveau contact (id genere par la base). */
    public Contact(String name, String email) {
        this(null, name, email);
    }
}
