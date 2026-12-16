import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    void testValidContact() {
        Contact c = new Contact("1234567890", "John", "Smith", "1234567890", "123 Main St");
        assertEquals("1234567890", c.getContactId());
        assertEquals("John", c.getFirstName());
        assertEquals("Smith", c.getLastName());
        assertEquals("1234567890", c.getPhone());
        assertEquals("123 Main St", c.getAddress());
    }

    @Test
    void testContactIdNull() {
        assertThrows(IllegalArgumentException.class, () -> new Contact(null, "John", "Smith", "1234567890", "123 Main St"));
    }

    @Test
    void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("12345678901", "John", "Smith", "1234567890", "123 Main St"));
    }

    @Test
    void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", null, "Smith", "1234567890", "123 Main St"));
    }

    @Test
    void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "ElevenChars", "Smith", "1234567890", "123 Main St"));
    }

    @Test
    void testLastNameNull() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", null, "1234567890", "123 Main St"));
    }

    @Test
    void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "ElevenChars", "1234567890", "123 Main St"));
    }

    @Test
    void testPhoneNull() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Smith", null, "123 Main St"));
    }

    @Test
    void testPhoneTooShort() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Smith", "123456789", "123 Main St"));
    }

    @Test
    void testPhoneTooLong() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Smith", "12345678901", "123 Main St"));
    }

    @Test
    void testPhoneNonDigits() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Smith", "123456789a", "123 Main St"));
    }

    @Test
    void testAddressNull() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Smith", "1234567890", null));
    }

    @Test
    void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("1", "John", "Smith", "1234567890", "1234567890123456789012345678901"));
    }

    @Test
    void testSetters() {
        Contact c = new Contact("1", "John", "Smith", "1234567890", "123 Main St");
        c.setFirstName("Jane");
        c.setLastName("Doe");
        c.setPhone("0987654321");
        c.setAddress("456 Oak Ave");
        assertEquals("Jane", c.getFirstName());
        assertEquals("Doe", c.getLastName());
        assertEquals("0987654321", c.getPhone());
        assertEquals("456 Oak Ave", c.getAddress());
    }

    @Test
    void testSettersInvalid() {
        Contact c = new Contact("1", "John", "Smith", "1234567890", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> c.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> c.setLastName("ElevenChars"));
        assertThrows(IllegalArgumentException.class, () -> c.setPhone("abc"));
        assertThrows(IllegalArgumentException.class, () -> c.setAddress(null));
    }
}
