import static org.junit.Assert.*;
import org.junit.Test;
/*
Provide a set of unit tests (preferably using JUnit) that would test the method checkPin(int pin) according to the MC/DC requirements. 
Explain how you chose the test data and constructed the corresponding test cases to satisfy the MC/DC testing criteria. 
Hint: The PIN class interface does not allow you to change the PIN state directly, this is on purpose, as it would be insecure otherwise. 
To allow the PIN object to be in different states, you can follow two strategies, choose one:
Initialize a default PIN object and bring it to the desired state using the available API 
(for example, if you need to have it with only one try left, construct a PIN object and provide a wrong PIN twice).
Use the Java reflection API to manipulate the internals of the PIN object directly.
*/
public class PINTest {
    @Test
    public void testRow2() {
        PIN pin = new PIN(1234);
        pin.checkPin(1111); 
        pin.checkPin(2222); 
        pin.checkPin(3333); // tryCounter > 0 now False
        pin.checkPin(1234); // Pin == securePin now True
        assertFalse(pin.isVerified()); // Should not be verified
    }
    @Test
    public void testRow3() {
        PIN pin = new PIN(1234);
        pin.checkPin(1111); // tryCounter > 0 is True, but pin == securePin is False
        assertFalse(pin.isVerified()); // Should not be verified
    }
    @Test
    public void testRow4() {
        PIN pin = new PIN(1234);
        pin.checkPin(1234); // tryCounter > 0 is True, and pin == securePin is True
        assertTrue(pin.isVerified()); // Should be verified
    }
    @Test
    public void testRow7() {
        PIN pin = new PIN(1234);
        pin.checkPin(1234); // access is now True
        pin.checkPin(1111); // tryCounter > 0 is True, pin == securePin is False
        assertTrue(pin.isVerified()); // Should be verified
    }
}