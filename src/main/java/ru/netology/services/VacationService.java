package ru.netology.services;

public class VacationService {
    public int calculate(int income, int expenses, int threshold) {
        int count = 0; // счётчик месяцев отдыха
        int money = 0; // количество денег на счету

        for (int month = 0; month < 12; month++) {
            if (money >= threshold) {
                // отдых
                count++;
                money = money - expenses;
                money = money / 3;
            } else {
                // работа
                money = money + income - expenses;
            }
        }
        return count;
    }
}