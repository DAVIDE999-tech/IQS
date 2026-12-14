package it.unisalento.ingsoftware.rubricatelefonica;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/contacts")
public class ContactsController {
    @Autowired
    private static ContactService contactService;

    public ContactsController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("/new") //localhost:8080/contacts/new viene visulizzata la form vuota
    public ModelAndView newContactForm() {
        return new ModelAndView("contact-form").
                addObject("contact", new ContactForm());
    }

    @PostMapping("/new")
    public ModelAndView handleNewContactSubmission(@ModelAttribute("contact") @Valid ContactForm contactForm,
                                                   Errors errors,
                                                   RedirectAttributes redirectAttributes) {
        if (errors.hasErrors()) {
            return new ModelAndView("contact-form")
                    .addObject("contact", contactForm);
        }

        Contact contact = contactService.saveContact(contactForm);

        redirectAttributes.addFlashAttribute("newContact", true);

        return new ModelAndView("redirect:/contacts?id=" + contact.getId());
    }

    @GetMapping
    public ModelAndView contactsDetails(@RequestParam("id") long contactId) {
        return contactService.getContact(contactId)
                .map(c -> new ModelAndView("contact-details")
                        .addObject("contact", c))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

    }

    @GetMapping("/all")
    public ModelAndView getContacts() {
        List<Contact> contacts = contactService.getAllContacts();
        return new ModelAndView("all-contacts").addObject("all", contacts);
    }
}
