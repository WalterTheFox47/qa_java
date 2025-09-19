package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class AnimalTest {

    Animal animal = new Animal();

    @Test
    void getFoodHerbivoreReturnList() throws Exception {
        List<String> food = animal.getFood("Травоядное");
        assertEquals(List.of("Трава", "Различные растения"), food);
    }

    @Test
    void getFoodPredatorReturnList() throws Exception {
        List<String> food = animal.getFood("Хищник");
        assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
    }

    @Test
    void getFoodThrowsExceptionForUnknownKind() {
        Exception exception = assertThrows(Exception.class, () -> {
            animal.getFood("Неизвестное");
        });
        assertEquals("Неизвестный вид животного, используйте значение Травоядное или Хищник", exception.getMessage());
    }

    @Test
    void getFamilyReturnString() {
        String family = animal.getFamily();
        assertTrue(family.contains("семейств"));
    }
}
