package ru.fitness.app;

import ru.fitness.enums.Zone;
import ru.fitness.models.Abbonement;
import ru.fitness.models.Owner;
import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        FitnessClub club = new FitnessClub();

        // Фиксируем время на 12:00 дня
        LocalTime noon = LocalTime.of(12, 0);

        Owner o1 = new Owner("Иван", "Иванов", 1990);
        Owner o2 = new Owner("Анна", "Петрова", 1995);

        // Дневной абонемент (действует до 16:00)
        Abbonement daily = new Abbonement(o1, LocalDate.now().plusMonths(1), "Дневной");
        // Разовый абонемент (действует до 22:00)
        Abbonement single = new Abbonement(o2, LocalDate.now(), "Разовый");

        // В 12:00 всех должны пустить согласно правилам
        club.checkIn(Zone.GYM, daily, noon);
        club.checkIn(Zone.POOL, single, noon);

        club.closeClub();
    }
}
