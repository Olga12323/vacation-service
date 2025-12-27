package ru.netology.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class VacationServiceTest {

    @Test
    public void testCalculateFirstExample() {
        VacationService service = new VacationService();

        // Пример из условия: income=10000, expenses=3000, threshold=20000
        int actual = service.calculate(10_000, 3_000, 20_000);
        int expected = 3;

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testCalculateSecondExample() {
        VacationService service = new VacationService();

        // Второй пример из условия: income=100000, expenses=60000, threshold=150000
        int actual = service.calculate(100_000, 60_000, 150_000);
        int expected = 2;

        Assertions.assertEquals(expected, actual);
    }
}
