package ru.fitness.app;

import ru.fitness.enums.Zone;
import ru.fitness.models.Abbonement;
import java.time.LocalTime;
import java.util.Arrays;

public class FitnessClub {
    private Abbonement[] gymMembers = new Abbonement[20];
    private Abbonement[] poolMembers = new Abbonement[20];
    private Abbonement[] groupMembers = new Abbonement[20];

    // Метод теперь принимает время входа
    public void checkIn(Zone zone, Abbonement abbonement, LocalTime time) {
        // 1. Проверка срока действия
        if (abbonement.getExpiryDate().isBefore(java.time.LocalDate.now())) {
            System.out.println("ОТКАЗ: Абонемент просрочен!");
            return;
        }

        boolean accessGranted = false;
        String type = abbonement.getType();
        int hour = time.getHour();

        // 2. Логика по ТЗ (учитываем время, переданное в метод)
        switch (zone) {
            case GYM:
                if (type.equals("Разовый") || type.equals("Полный")) {
                    if (hour >= 8 && hour < 22) accessGranted = true;
                } else if (type.equals("Дневной")) {
                    if (hour >= 8 && hour < 16) accessGranted = true;
                }
                break;
            case POOL:
                if (type.equals("Разовый") || type.equals("Полный")) {
                    if (hour >= 8 && hour < 22) accessGranted = true;
                }
                break;
            case GROUP_CLASSES:
                if (type.equals("Дневной") && hour >= 8 && hour < 16) accessGranted = true;
                if (type.equals("Полный") && hour >= 8 && hour < 22) accessGranted = true;
                break;
        }

        if (!accessGranted) {
            System.out.println("ОТКАЗ: " + abbonement.getOwner().getLastName() +
                    " не может войти в " + zone + " в " + time);
            return;
        }

        addToArray(zone, abbonement);
    }

    private void addToArray(Zone zone, Abbonement abbonement) {
        Abbonement[] target = switch (zone) {
            case GYM -> gymMembers;
            case POOL -> poolMembers;
            case GROUP_CLASSES -> groupMembers;
        };

        for (int i = 0; i < target.length; i++) {
            if (target[i] == null) {
                target[i] = abbonement;
                System.out.println(abbonement.getOwner().getLastName() + " вошел в " + zone + " (Время: 12:00)");
                return;
            }
        }
    }

    public void closeClub() {
        Arrays.fill(gymMembers, null);
        Arrays.fill(poolMembers, null);
        Arrays.fill(groupMembers, null);
        System.out.println("Клуб закрыт, все свободны.");
    }
}
