package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class FelineTest {

    Feline feline = new Feline();

    @Test
    void eatMeatReturnPredatorFoodList() throws Exception {
        List<String> food = feline.eatMeat();
        assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
    }

    @Test
    void getFamilyReturnCatsFamily() {
        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    void getKittensDefaultReturnOne() {
        assertEquals(1, feline.getKittens());
    }

    @Test
    void getKittensReturnSetNumber() {
        assertEquals(5, feline.getKittens(5));
    }
}
