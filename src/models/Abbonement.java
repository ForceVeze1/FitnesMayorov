package ru.fitness.models;

import java.time.LocalDate;

public class Abbonement {
    private LocalDate registrationDate;
    private LocalDate expiryDate;
    private Owner owner;
    private String type; // "Разовый", "Дневной", "Полный"

    public Abbonement(Owner owner, LocalDate expiryDate, String type) {
        this.registrationDate = LocalDate.now();
        this.expiryDate = expiryDate;
        this.owner = owner;
        this.type = type;
    }

    public LocalDate getExpiryDate() { return expiryDate; }
    public String getType() { return type; }
    public Owner getOwner() { return owner; }
}
