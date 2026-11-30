package ua.duikt.workshop.model;

import java.util.Date;

public class Technician {
    private int technicianId;
    private String firstName;
    private String lastName;
    private String specialization;
    private String phone;
    private Date hireDate;

    public Technician() {}

    public Technician(int technicianId, String firstName, String lastName, String specialization, String phone, Date hireDate) {
        this.technicianId = technicianId;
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

    public String getFullName() { return firstName + " " + lastName; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Date getHireDate() { return hireDate; }
    public void setHireDate(Date hireDate) { this.hireDate = hireDate; }
}
