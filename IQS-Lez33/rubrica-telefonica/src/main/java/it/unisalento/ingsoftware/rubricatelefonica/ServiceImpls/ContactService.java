package it.unisalento.ingsoftware.rubricatelefonica.ServiceImpls;

import it.unisalento.ingsoftware.rubricatelefonica.Models.Contact;
import it.unisalento.ingsoftware.rubricatelefonica.Repositories.ContactsRepository;
import it.unisalento.ingsoftware.rubricatelefonica.Services.IContactService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ContactService implements IContactService {
    @Autowired
    private ContactsRepository contactsRepository; //Definisce il repository automatico sul database MySQL

    public ContactService(ContactsRepository contactsRepository) {
        this.contactsRepository = contactsRepository;
    }

    @Override
    public Optional<Contact> getContact(long contactId) {
        return contactsRepository.findById(contactId);
    }

    @Override
    public List<Contact> getAllContacts() {
        return contactsRepository.findAll();
        // Eventuale business logic
    }

    @Override
    public Contact saveContact(Contact contact) {
        return contactsRepository.save(contact);
    }

    @Override
    public Contact updateContact(long id, Contact updatedContact) {
        Optional<Contact> existingContact = contactsRepository.findById(id);
        if (existingContact.isPresent()) {
            Contact contact = existingContact.get();
            contact.setFirstName(updatedContact.getFirstName());
            contact.setLastName(updatedContact.getLastName());
            contact.setPhone(updatedContact.getPhone());
            contact.setEmail(updatedContact.getEmail());
            return contactsRepository.save(contact);
        } else {
            throw new RuntimeException("Contatto non trovato.");
        }
    }

    @Override
    public void deleteContact(long id) {
        Optional<Contact> existingContact = contactsRepository.findById(id);
        if (existingContact.isPresent()) {
            contactsRepository.deleteById(id);
        } else {
            throw new RuntimeException("Contatto non trovato.");
        }
    }
}
