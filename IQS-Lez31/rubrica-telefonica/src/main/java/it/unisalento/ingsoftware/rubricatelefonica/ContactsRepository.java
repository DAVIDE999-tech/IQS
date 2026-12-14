package it.unisalento.ingsoftware.rubricatelefonica;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.IncorrectResultSizeDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class ContactsRepository {
    @Autowired
    private static JdbcTemplate jdbcTemplate;

    public ContactsRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Optional<Contact> findById(UUID id) {
        String sql = "select * from contacts where id = ?";
        try {
            return Optional.ofNullable(
                    jdbcTemplate.queryForObject(
                            sql,
                            new ContactRowMapper(),
                            id.toString()) //Attenzione va esplicitamente
                                           //convertito da UUID a String
            );
        } catch (IncorrectResultSizeDataAccessException ex) {
            return Optional.empty();
        }
    }

    public Contact save(Contact contact) {
        String sql = "insert into contacts (id, firstName, lastName, phone, email) values (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                contact.getId().toString(),
                contact.getFirstName(),
                contact.getLastName(),
                contact.getPhone(),
                contact.getEmail());
        return contact;
    }

    static class ContactRowMapper extends BeanPropertyRowMapper<Contact> {
        public ContactRowMapper() {
            super(Contact.class);
        }
    }
}
