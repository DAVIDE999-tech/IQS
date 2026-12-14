package it.unisalento.ingsoftware.rubricatelefonica.Repositories;

import it.unisalento.ingsoftware.rubricatelefonica.Models.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContactsRepository extends JpaRepository<Contact, Long> {
    Optional<Contact> findById(long id);
    List<Contact> findAll();
    Contact save(Contact contact);
    void deleteById(long id);
}
