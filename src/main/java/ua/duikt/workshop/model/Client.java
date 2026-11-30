package ua.duikt.workshop.model;

import java.time.LocalDate;

public class Client {
    private int clientId;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private LocalDate registrationDate;

    public Client() {}

    public Client(int clientId, String firstName, String lastName, String phone, String email, LocalDate registrationDate) {
        this.clientId = clientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.registrationDate = registrationDate;
    }

    public Client(String firstName, String lastName, String phone, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.registrationDate = LocalDate.now();
    }

    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }

    @Override
    public String toString() {
        return String.format("ID: %-3d | %-20s | Тел: %-16s | Email: %-25s | Дата: %s",
                clientId, firstName + " " + lastName, phone, (email != null ? email : "-"), registrationDate);
    }
}
