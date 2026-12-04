package fr.aelion.java.springdemo.batch.models;

/**
 * One CSV line: "Jill,Doe" -> firstname, lastname.
 * The record components must match, by name and count, the names given to the reader's .names(...).
 */
public record ContactBatch(String firstname, String lastname) {
}
