package it.unisalento.ingsoftware.rubricatelefonica.Services;

import it.unisalento.ingsoftware.rubricatelefonica.Models.Contact;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public interface IContactService {
    Optional<Contact> getContact(long contactId);

    List<Contact> getAllContacts();

    Contact saveContact(Contact contact);

    Contact updateContact(long id, Contact updatedContact);

    void deleteContact(long id);
}
