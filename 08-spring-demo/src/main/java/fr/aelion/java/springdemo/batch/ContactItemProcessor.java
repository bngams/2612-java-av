package fr.aelion.java.springdemo.batch;

import fr.aelion.java.springdemo.batch.models.ContactBatch;
import fr.aelion.java.springdemo.entity.Contact;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.infrastructure.item.ItemProcessor;

@Slf4j
public class ContactItemProcessor implements ItemProcessor<ContactBatch, Contact> {

    @Override
    public Contact process(final ContactBatch person) {
        final String firstName = person.firstname().toUpperCase();
        final String lastName = person.lastname().toUpperCase();

        final Contact transformedPerson = new Contact(firstName, lastName);

        log.info("Converting ({}) into ({})", person, transformedPerson);

        return transformedPerson;
    }

}
