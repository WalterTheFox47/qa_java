package com.example;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import java.util.List;

class LionTest {

    @Test
    void lionConstructorThrowsExceptionForInvalidSex() {
        Feline felineMock = Mockito.mock(Feline.class);
        Exception exception = assertThrows(Exception.class, () -> {
            new Lion("Другой", felineMock);
        });
        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage());
    }

    @Test
    void getKittensReturnFelineKittens() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);
        when(felineMock.getKittens()).thenReturn(3);
        Lion lion = new Lion("Самец", felineMock);
        assertEquals(3, lion.getKittens());
    }

    @Test
    void getFoodReturnPredatorFood() throws Exception {
        Feline felineMock = Mockito.mock(Feline.class);
        when(felineMock.getFood("Хищник")).thenReturn(List.of("Мясо"));
        Lion lion = new Lion("Самка", felineMock);
        assertEquals(List.of("Мясо"), lion.getFood());
    }
}
