import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class InterestCalculatorTest {
    private InterestCalculator calculator;

    @BeforeEach
    void setUp() {
        
        calculator = new InterestCalculator();
    }

    @Test
    void calculateCompoundTest(){
        //datos simples
        assertEquals(1100, calculator.calculateCompound(1000, 0.1, 1));
        //valores grandes
        assertEquals(2.5937424601E11, calculator.calculateCompound(10, 10, 10));
        //Principal <0
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompound(-10.0, 2.0, 20);
        });
        assertEquals("Principal must be positive", exception.getMessage());
        //rate <0
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompound(10.0, -2.0, 20);
        });
        assertEquals("Rate must be positive", exception1.getMessage());
        //years<0
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculateCompound(10.0, 2.0, -20);
        });
        assertEquals("Years must be positive", exception2.getMessage());


    }

    @Test
    void monthlyPaymentTest(){
        //tolerancia
        assertEquals(11, calculator.monthlyPayment(10, 10, 2),1);
        
        //Principal <0
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.monthlyPayment(-10, 1, 1);
            calculator.monthlyPayment(0, 1, 1);
        });
        assertEquals("Invalid values", exception.getMessage());
        //rate <0
        Exception exception1 = assertThrows(IllegalArgumentException.class, () -> {
            calculator.monthlyPayment(1, -1, 1);
        });
        assertEquals("Invalid values", exception1.getMessage());
        //years<0
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            calculator.monthlyPayment(0, 0, -1);
            calculator.monthlyPayment(1, 1, 0);
        });
        assertEquals("Invalid values", exception2.getMessage());
        //prestamo a mas meses
        assertEquals(8, calculator.monthlyPayment(10, 10, 10),1);
        //el resultado es menor que cuando son dos meses
       
    }
   


    }





