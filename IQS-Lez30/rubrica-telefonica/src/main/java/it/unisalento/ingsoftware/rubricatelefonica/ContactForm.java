package it.unisalento.ingsoftware.rubricatelefonica;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

class ContactForm {
    @NotEmpty
    @Size(max = 50)
    private String firstName;

    @NotEmpty
    @Size(max = 100)
    private String lastName;

    @NotEmpty
    @Size(max = 20)
    private String phone;

    @Email
    @Size(max = 100)
    private String email;

    public @NotEmpty @Size(max = 50) String getFirstName() {
        return firstName;
    }

    public void setFirstName(@NotEmpty @Size(max = 50) String firstName) {
        this.firstName = firstName;
    }

    public @NotEmpty @Size(max = 100) String getLastName() {
        return lastName;
    }

    public void setLastName(@NotEmpty @Size(max = 100) String lastName) {
        this.lastName = lastName;
    }

    public @NotEmpty @Size(max = 20) String getPhone() {
        return phone;
    }

    public void setPhone(@NotEmpty @Size(max = 20) String phone) {
        this.phone = phone;
    }

    public @Email @Size(max = 100) String getEmail() {
        return email;
    }

    public void setEmail(@Email @Size(max = 100) String email) {
        this.email = email;
    }
}
