import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    private Contact validContact() {
        return new Contact("123", "John", "Smith",
                "0123456789", "123 Main Street");
    }

    @Test
    void testValidContact() {
        Contact contact = validContact();

        assertEquals("123", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("0123456789", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void testMaximumLengths() {
        String ten = "1234567890";
        String thirty = "123456789012345678901234567890";

        Contact contact = new Contact(ten, "Abcdefghij",
                "Abcdefghij", ten, thirty);

        assertEquals(ten, contact.getContactId());
        assertEquals("Abcdefghij", contact.getFirstName());
        assertEquals("Abcdefghij", contact.getLastName());
        assertEquals(ten, contact.getPhone());
        assertEquals(thirty, contact.getAddress());
    }

    @Test
    void testInvalidContactId() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact(null, "John", "Smith",
                        "0123456789", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("12345678901", "John", "Smith",
                        "0123456789", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("", "John", "Smith",
                        "0123456789", "123 Main Street"));
    }

    @Test
    void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("123", null, "Smith",
                        "0123456789", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("123", "Abcdefghijk", "Smith",
                        "0123456789", "123 Main Street"));
    }

    @Test
    void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("123", "John", null,
                        "0123456789", "123 Main Street"));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("123", "John", "Abcdefghijk",
                        "0123456789", "123 Main Street"));
    }

    @Test
    void testInvalidPhone() {
        for (String phone : new String[]{null, "123456789",
                "12345678901", "12345abc90", "123-456789", ""}) {

            assertThrows(IllegalArgumentException.class, () ->
                    new Contact("123", "John", "Smith",
                            phone, "123 Main Street"));
        }
    }

    @Test
    void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () ->
                new Contact("123", "John", "Smith",
                        "0123456789", null));

        assertThrows(IllegalArgumentException.class, () ->
                new Contact("123", "John", "Smith",
                        "0123456789",
                        "1234567890123456789012345678901"));
    }

    @Test
    void testValidUpdatesKeepIdUnchanged() {
        Contact contact = validContact();

        contact.setFirstName("Jane");
        contact.setLastName("Jones");
        contact.setPhone("9876543210");
        contact.setAddress("456 Oak Street");

        assertEquals("123", contact.getContactId());
        assertEquals("Jane", contact.getFirstName());
        assertEquals("Jones", contact.getLastName());
        assertEquals("9876543210", contact.getPhone());
        assertEquals("456 Oak Street", contact.getAddress());
    }

    @Test
    void testInvalidUpdatesKeepOriginalValues() {
        Contact contact = validContact();

        assertThrows(IllegalArgumentException.class,
                () -> contact.setFirstName(null));

        assertThrows(IllegalArgumentException.class,
                () -> contact.setFirstName("Abcdefghijk"));

        assertThrows(IllegalArgumentException.class,
                () -> contact.setLastName(null));

        assertThrows(IllegalArgumentException.class,
                () -> contact.setLastName("Abcdefghijk"));

        assertThrows(IllegalArgumentException.class,
                () -> contact.setPhone(null));

        assertThrows(IllegalArgumentException.class,
                () -> contact.setPhone("123456789"));

        assertThrows(IllegalArgumentException.class,
                () -> contact.setPhone("12345678901"));

        assertThrows(IllegalArgumentException.class,
                () -> contact.setPhone("12345abc90"));

        assertThrows(IllegalArgumentException.class,
                () -> contact.setAddress(null));

        assertThrows(IllegalArgumentException.class,
                () -> contact.setAddress(
                        "1234567890123456789012345678901"));

        assertEquals("John", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("0123456789", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void testBlankRequiredFields() {
        Contact contact = validContact();

        assertThrows(IllegalArgumentException.class,
                () -> contact.setFirstName(""));

        assertThrows(IllegalArgumentException.class,
                () -> contact.setLastName(" "));

        assertThrows(IllegalArgumentException.class,
                () -> contact.setAddress(""));
    }
}