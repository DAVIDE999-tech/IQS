package it.unisalento.ingsoftware.rubricatelefonica;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Service
public class ContactService {
    private static ContactsRepository contactsRepository; //Simula un database
    private static Contact contact; //Il dato da inserire nel database

    @Autowired
    public ContactService(Contact contact, ContactsRepository contactsRepository) {
        this.contactsRepository = contactsRepository;
        this.contact = contact;
    }

    public Contact saveContact(ContactForm contactForm) {
        contact.setId(UUID.randomUUID());
        contact.setFirstName(contactForm.getFirstName());
        contact.setLastName(contactForm.getLastName());
        contact.setPhone(contactForm.getPhone());
        contact.setEmail(contactForm.getEmail());
        contactsRepository.save(contact);
        return contact;
    }

    public Optional<Contact> getContact(UUID contactId) {
        return contactsRepository.findById(contactId);
    }
}
