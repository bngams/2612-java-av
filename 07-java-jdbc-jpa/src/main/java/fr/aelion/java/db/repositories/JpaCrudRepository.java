package fr.aelion.java.db.repositories;

import fr.aelion.java.db.datasources.JPA;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

/**
 * Implementation generique du CRUD avec JPA : ecrite une seule fois,
 * reutilisee par tous les repositories concrets (ContactRepository, ...).
 */
public abstract class JpaCrudRepository<T, ID> implements CrudRepository<T, ID> {

    private final Class<T> entityClass;

    protected JpaCrudRepository(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    @Override
    public List<T> findAll() {
        return query(em -> em
                .createQuery("SELECT e FROM " + entityClass.getSimpleName() + " e", entityClass)
                .getResultList());
    }

    @Override
    public Optional<T> findById(ID id) {
        return query(em -> Optional.ofNullable(em.find(entityClass, id)));
    }

    @Override
    public T save(T entity) {
        // merge : INSERT si l'entite n'a pas d'id, UPDATE sinon
        return transaction(em -> em.merge(entity));
    }

    @Override
    public void deleteById(ID id) {
        transaction(em -> {
            T entity = em.find(entityClass, id);
            if (entity != null) {
                em.remove(entity);
            }
            return null;
        });
    }

    @Override
    public long count() {
        return query(em -> em
                .createQuery("SELECT COUNT(e) FROM " + entityClass.getSimpleName() + " e", Long.class)
                .getSingleResult());
    }

    // ---- outils pour les sous-classes ----

    /** Lecture : ouvre un EntityManager, execute, le ferme. */
    protected <R> R query(Function<EntityManager, R> work) {
        try (EntityManager em = JPA.createEntityManager()) {
            return work.apply(em);
        }
    }

    /** Ecriture : meme chose, dans une transaction (commit ou rollback). */
    protected <R> R transaction(Function<EntityManager, R> work) {
        try (EntityManager em = JPA.createEntityManager()) {
            EntityTransaction tx = em.getTransaction();
            try {
                tx.begin();
                R result = work.apply(em);
                tx.commit();
                return result;
            } catch (RuntimeException e) {
                if (tx.isActive()) {
                    tx.rollback();
                }
                throw e;
            }
        }
    }
}
