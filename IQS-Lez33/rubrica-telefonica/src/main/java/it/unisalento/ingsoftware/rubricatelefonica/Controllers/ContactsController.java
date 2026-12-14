package it.unisalento.ingsoftware.rubricatelefonica.Controllers;

import it.unisalento.ingsoftware.rubricatelefonica.ServiceImpls.ContactService;
import it.unisalento.ingsoftware.rubricatelefonica.Models.Contact;
import it.unisalento.ingsoftware.rubricatelefonica.Services.IContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/phonebook/v1")
public class ContactsController {
    @Autowired
    private static IContactService contactService;

    public ContactsController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("/contacts")
    public List<Contact> getAllContacts() {
        return contactService.getAllContacts();
    }

    @GetMapping("/contacts/{id}")
    public ResponseEntity<Contact> getContactById(@PathVariable long id) {
        Optional<Contact> contact = contactService.getContact(id);
        if (contact.isPresent()) {
            return ResponseEntity.ok(contact.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/contact")
    public ResponseEntity<Contact> saveContact(@RequestBody Contact contact) {
        Contact newContact = contactService.saveContact(contact);
        return ResponseEntity.ok(newContact);
    }

    @PutMapping("/contacts/{id}")
    public ResponseEntity<Contact> updateContact(@PathVariable long id, @RequestBody Contact contact) {
        Contact updateContact = contactService.updateContact(id, contact);
        return ResponseEntity.ok(updateContact);
    }

    @DeleteMapping("/contacts/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable long id) {
        contactService.deleteContact(id);
        return ResponseEntity.ok("Contatto cancellato correttamente");
    }
}
