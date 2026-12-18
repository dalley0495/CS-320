import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();

        contact = new Contact("123", "John", "Smith",
                "0123456789", "123 Main Street");

        service.addContact(contact);
    }

    @Test
    void testAddUniqueContact() {
        Contact second = new Contact("456", "Jane", "Jones",
                "9876543210", "456 Oak Street");

        service.addContact(second);

        assertSame(contact, service.getContact("123"));
        assertSame(second, service.getContact("456"));
    }

    @Test
    void testRejectDuplicateId() {
        Contact duplicate = new Contact("123", "Jane", "Jones",
                "9876543210", "456 Oak Street");

        assertThrows(IllegalArgumentException.class,
                () -> service.addContact(duplicate));

        assertSame(contact, service.getContact("123"));
    }

    @Test
    void testRejectNullContact() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addContact(null));
    }

    @Test
    void testDeleteContact() {
        Contact second = new Contact("456", "Jane", "Jones",
                "9876543210", "456 Oak Street");

        service.addContact(second);
        service.deleteContact("123");

        assertNull(service.getContact("123"));
        assertSame(second, service.getContact("456"));
    }

    @Test
    void testDeleteUnknownId() {
        assertThrows(IllegalArgumentException.class,
                () -> service.deleteContact("999"));

        assertSame(contact, service.getContact("123"));
    }

    @Test
    void testUpdateFirstName() {
        service.updateFirstName("123", "Jane");

        assertEquals("Jane",
                service.getContact("123").getFirstName());
    }

    @Test
    void testUpdateLastName() {
        service.updateLastName("123", "Jones");

        assertEquals("Jones",
                service.getContact("123").getLastName());
    }

    @Test
    void testUpdatePhone() {
        service.updatePhone("123", "9876543210");

        assertEquals("9876543210",
                service.getContact("123").getPhone());
    }

    @Test
    void testUpdateAddress() {
        service.updateAddress("123", "456 Oak Street");

        assertEquals("456 Oak Street",
                service.getContact("123").getAddress());
    }

    @Test
    void testUpdatesAffectOnlySpecifiedContact() {
        Contact second = new Contact("456", "Jane", "Jones",
                "9876543210", "456 Oak Street");

        service.addContact(second);

        service.updateFirstName("123", "Mark");
        service.updateLastName("123", "Brown");
        service.updatePhone("123", "1112223333");
        service.updateAddress("123", "789 Elm Street");

        assertEquals("123", service.getContact("123").getContactId());
        assertEquals("Jane", second.getFirstName());
        assertEquals("Jones", second.getLastName());
        assertEquals("9876543210", second.getPhone());
        assertEquals("456 Oak Street", second.getAddress());
    }

    @Test
    void testRejectInvalidUpdates() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateFirstName("123", null));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateFirstName("123", "Abcdefghijk"));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateLastName("123", null));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateLastName("123", "Abcdefghijk"));

        assertThrows(IllegalArgumentException.class,
                () -> service.updatePhone("123", null));

        assertThrows(IllegalArgumentException.class,
                () -> service.updatePhone("123", "1234"));

        assertThrows(IllegalArgumentException.class,
                () -> service.updatePhone("123", "12345abc90"));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateAddress("123", null));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateAddress("123",
                        "1234567890123456789012345678901"));

        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("0123456789", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void testUpdateUnknownId() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateFirstName("999", "Jane"));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateLastName("999", "Jones"));

        assertThrows(IllegalArgumentException.class,
                () -> service.updatePhone("999", "9876543210"));

        assertThrows(IllegalArgumentException.class,
                () -> service.updateAddress("999", "456 Oak Street"));

        assertSame(contact, service.getContact("123"));
    }
}