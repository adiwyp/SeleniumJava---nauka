import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class ZadanieAsercja {

    Calculator calculator = new Calculator();
    int a = 2;
    int b = 2;

    int oczekiwaneTrue = 4;
    int oczekiwanyFalse = 2;


    @Test
    void asercjaTrue() {
        int result = calculator.add(a, b); // przypisanie metody i działania add do zmiennej result
        assertTrue(oczekiwaneTrue == result); // sprawdzenie czy oczekiwany przez nas warunek jest
        // równy z wynikiem metody
    }

    @Test
    void asercjaFalse() {
        int result = calculator.add(a, b);
        assertFalse(oczekiwanyFalse == result); // sprawdzenie czy oczekiwany przez nas warunek jest
        // różny od wyniku metody     }
    }
        @Test
        void asercjaEquals() {
            int result = calculator.add(a, b);
            assertEquals(oczekiwaneTrue, result); // sprawdza czy oba obiekty sa sobie równe

        }
    }








