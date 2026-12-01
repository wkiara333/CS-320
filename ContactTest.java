import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {
    @Test
    void createsValidContact() {
        Contact contact = new Contact("123", "Alex", "Taylor", "9195551234", "123 Main St");
        assertAll(
            () -> assertEquals("123", contact.getContactId()),
            () -> assertEquals("Alex", contact.getFirstName()),
            () -> assertEquals("Taylor", contact.getLastName()),
            () -> assertEquals("9195551234", contact.getPhone()),
            () -> assertEquals("123 Main St", contact.getAddress())
        );
    }

    @Test
    void acceptsMaximumFieldLengths() {
        assertDoesNotThrow(() -> new Contact("1234567890", "1234567890", "1234567890",
                "0123456789", "123456789012345678901234567890"));
    }

    @Test
    void rejectsInvalidIds() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(null, "Alex", "Taylor", "9195551234", "Home"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("12345678901", "Alex", "Taylor", "9195551234", "Home"));
    }

    @Test
    void rejectsInvalidNames() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", null, "Taylor", "9195551234", "Home"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "12345678901", "Taylor", "9195551234", "Home"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Alex", null, "9195551234", "Home"));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Alex", "12345678901", "9195551234", "Home"));
    }

    @Test
    void rejectsInvalidPhoneNumbers() {
        for (String phone : new String[] {null, "123456789", "12345678901", "12345abcde", "123-456-7890"}) {
            assertThrows(IllegalArgumentException.class,
                    () -> new Contact("1", "Alex", "Taylor", phone, "Home"));
        }
    }

    @Test
    void rejectsInvalidAddresses() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Alex", "Taylor", "9195551234", null));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("1", "Alex", "Taylor", "9195551234", "1234567890123456789012345678901"));
    }

    @Test
    void settersValidateUpdatesAndPreservePreviousValues() {
        Contact contact = new Contact("1", "Alex", "Taylor", "9195551234", "Home");
        contact.setFirstName("Jordan");
        contact.setLastName("Smith");
        contact.setPhone("2125559876");
        contact.setAddress("New Address");
        assertAll(
            () -> assertEquals("Jordan", contact.getFirstName()),
            () -> assertEquals("Smith", contact.getLastName()),
            () -> assertEquals("2125559876", contact.getPhone()),
            () -> assertEquals("New Address", contact.getAddress()),
            () -> assertEquals("1", contact.getContactId())
        );
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("12345678901"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("invalid"));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertEquals("Jordan", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("2125559876", contact.getPhone());
        assertEquals("New Address", contact.getAddress());
    }
}
