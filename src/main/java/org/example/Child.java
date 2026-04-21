package org.example;

import java.time.LocalDate;

public class Child {
    private String name;
    private LocalDate dateOfBirth;
    private String emergencyContact;
    private String medicalNotes;

    public Child(String name, LocalDate dateOfBirth, String emergencyContact, String medicalNotes) {
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.emergencyContact = emergencyContact;
        this.medicalNotes = medicalNotes;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public void setEmergencyContact(String emergencyContact) {
        this.emergencyContact = emergencyContact;
    }

    public String getMedicalNotes() {
        return medicalNotes;
    }

    public void setMedicalNotes(String medicalNotes) {
        this.medicalNotes = medicalNotes;
    }

    @Override
    public String toString() {
        return "Child{" +
                "name='" + name + '\n' +
                ", dateOfBirth=" + dateOfBirth + '\n' +
                ", emergencyContact='" + emergencyContact + '\n' +
                ", medicalNotes='" + medicalNotes + '\n' +
                '}';
    }
}
