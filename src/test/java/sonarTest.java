import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class sonarTest {

    sonar cal = new sonar();

    @Test
    public void testAddition() {
        assertEquals(10, cal.add(5, 5));
    }

    @Test
    public void testSubtraction() {
        assertEquals(5, cal.subtract(10, 5));
    }

    @Test
    public void testMultiplication() {
        assertEquals(20, cal.multiply(4, 5));
    }

    @Test
    public void testDivision() {
        assertEquals(5.0, cal.divide(10, 2));
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> cal.divide(10, 0));
    }
}
