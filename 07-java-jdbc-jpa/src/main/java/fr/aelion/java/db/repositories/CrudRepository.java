package fr.aelion.java.db.repositories;

import java.util.List;
import java.util.Optional;

/**
 * Contrat generique d'un repository : les operations CRUD
 * independamment de l'entite (T) et du type de son identifiant (ID).
 *
 * C'est le meme principe que CrudRepository / JpaRepository de Spring Data.
 */
public interface CrudRepository<T, ID> {

    List<T> findAll();

    Optional<T> findById(ID id);

    /** Cree l'entite si elle est nouvelle, la met a jour sinon. */
    T save(T entity);

    void deleteById(ID id);

    long count();
}
