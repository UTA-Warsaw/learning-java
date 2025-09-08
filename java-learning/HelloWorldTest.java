import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloWorldTest {

    @Test
    public void testGetMessage() {
        HelloWorld app = new HelloWorld();
        String expected = "Hello, Piotr! Welcome to Java 🚀";
        assertEquals(expected, app.getMessage());
    }
}
