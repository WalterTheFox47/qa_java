package com.example;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

class CatTest {

    @Test
    void getSoundReturnMeow() {
        Feline feline = new Feline();
        Cat cat = new Cat(feline);
        assertEquals("Мяу", cat.getSound());
    }

    @Test
    void getFoodReturnPredatorFood() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);
        when(felineMock.eatMeat()).thenReturn(List.of("Животные"));
        Cat cat = new Cat(felineMock);

        assertEquals(List.of("Животные"), cat.getFood());
    }
}
