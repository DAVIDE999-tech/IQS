package it.unisalento.ingsoftware.rubricatelefonica;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/contacts")
public class ContactsController {

    @GetMapping("/new") //localhost:8080/contacts/new viene visulizzata la form vuota
    public ModelAndView newContactForm() {
        return new ModelAndView("contact-form").
                addObject("contact", new ContactForm());
    }

    @PostMapping("/new")
    public ModelAndView handleNewContactSubmission(@ModelAttribute @Valid ContactForm contactForm,
                                                   Errors errors) {
        if (errors.hasErrors()) {
            return new ModelAndView("contact-form");
        }
        return new ModelAndView("contact-details").
                addObject("contact", contactForm);
    }
}
