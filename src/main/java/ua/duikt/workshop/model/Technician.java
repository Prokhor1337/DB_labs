package ua.duikt.workshop.model;

import java.time.LocalDate;

public class Technician {
    private int technicianId;
    private String firstName;
    private String lastName;
    private String specialization;
    private String phone;
    private LocalDate hireDate;

    public Technician() {}

    public Technician(int technicianId, String firstName, String lastName, String specialization, String phone, LocalDate hireDate) {
        this.technicianId = technicianId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialization = specialization;
        this.phone = phone;
        this.hireDate = hireDate;
    }

    public Technician(String firstName, String lastName, String specialization, String phone, LocalDate hireDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.specialization = specialization;
        this.phone = phone;
        this.hireDate = hireDate;
    }

    public int getTechnicianId() { return technicianId; }
    public void setTechnicianId(int technicianId) { this.technicianId = technicianId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }

    @Override
    public String toString() {
        return String.format("ID: %-3d | Майстер: %-22s | Спеціалізація: %-30s | Тел: %-16s | Найм: %s",
                technicianId, firstName + " " + lastName, specialization, phone, hireDate);
    }
}
