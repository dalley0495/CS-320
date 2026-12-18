public class Contact {
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String contactId, String firstName, String lastName,
                   String phone, String address) {
        this.contactId = validateText(contactId, 10, "Contact ID");
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public void setFirstName(String firstName) {
        this.firstName = validateText(firstName, 10, "First name");
    }

    public void setLastName(String lastName) {
        this.lastName = validateText(lastName, 10, "Last name");
    }

    public void setPhone(String phone) {
        // Keep the phone as a string so leading zeros are preserved.
        if (phone == null || !phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Phone must contain exactly 10 digits.");
        }
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = validateText(address, 30, "Address");
    }

    private static String validateText(String value, int maxLength, String field) {
        if (value == null || value.trim().isEmpty() || value.length() > maxLength) {
            throw new IllegalArgumentException(field + " must be nonblank and no longer than "
                    + maxLength + " characters.");
        }
        return value;
    }
}