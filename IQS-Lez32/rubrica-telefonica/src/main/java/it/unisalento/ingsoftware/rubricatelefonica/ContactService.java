package it.unisalento.ingsoftware.rubricatelefonica;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ContactService {
    @Autowired
    private ContactsRepository contactsRepository; //Definisce il repository automatico sul database MySQL

    public ContactService(ContactsRepository contactsRepository) {
        this.contactsRepository = contactsRepository;
    }

    public Contact saveContact(ContactForm contactForm) {
        Contact contact = new Contact();
        contact.setFirstName(contactForm.getFirstName());
        contact.setLastName(contactForm.getLastName());
        contact.setPhone(contactForm.getPhone());
        contact.setEmail(contactForm.getEmail());
        return contactsRepository.save(contact);
    }

    public Optional<Contact> getContact(long contactId) {
        return contactsRepository.findById(contactId);
    }

    public List<Contact> getAllContacts() {
        List<Contact> contacts = contactsRepository.findAll();
        // Eventuale business logic
        return contacts;
    }
}
