import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
    private ContactService service;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        service.addContact(new Contact("1", "John", "Smith", "1234567890", "123 Main St"));
    }

    @Test
    void testAddContact() {
        assertNotNull(service.getContact("1"));
        assertEquals("John", service.getContact("1").getFirstName());
    }

    @Test
    void testAddDuplicateId() {
        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(new Contact("1", "Jane", "Doe", "0987654321", "456 Oak Ave")));
    }

    @Test
    void testAddNullContact() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    void testDeleteContact() {
        service.deleteContact("1");
        assertNull(service.getContact("1"));
    }

    @Test
    void testDeleteMissingContact() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("999"));
    }

    @Test
    void testUpdateContact() {
        service.updateContact("1", "Jane", "Doe", "0987654321", "456 Oak Ave");
        Contact c = service.getContact("1");
        assertEquals("Jane", c.getFirstName());
        assertEquals("Doe", c.getLastName());
        assertEquals("0987654321", c.getPhone());
        assertEquals("456 Oak Ave", c.getAddress());
    }

    @Test
    void testUpdateMissingContact() {
        assertThrows(IllegalArgumentException.class,
            () -> service.updateContact("999", "Jane", "Doe", "0987654321", "456 Oak Ave"));
    }

    @Test
    void testUpdateInvalidLeavesContactUnchanged() {
        assertThrows(IllegalArgumentException.class,
            () -> service.updateContact("1", "Jane", "Doe", "bad", "456 Oak Ave"));
        assertEquals("John", service.getContact("1").getFirstName());
    }
}
