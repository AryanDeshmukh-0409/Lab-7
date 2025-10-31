package utility;

/**
 * Validation utility for student form fields.
 * Returns an error message string if validation fails, or null if valid.
 */
public class validations {

    public static String validateStudentForm(
            String first_name,
            int age,
            String gender,
            String phone_number,
            String continent) {

        // ---- First Name ----
        if (first_name == null || first_name.isBlank()) {
            return "First name is required!";
        }

        if (!first_name.matches("[a-zA-Z\\s]+")) {
            return "First name can only contain letters and spaces!";
        }

        // ---- Gender ----
        if (gender == null || gender.isBlank()) {
            return "Please select a gender!";
        }

        // ---- Age ----
        if (age <= 0) {
            return "Age must be greater than 0!";
        }

        // ---- Phone ----
        if (phone_number == null || phone_number.isBlank()) {
            return "Phone number is required!";
        }

        String cleanPhone = phone_number.replaceAll("[\\s\\-\\(\\)]", "");
        if (!cleanPhone.matches("\\d{10,15}")) {
            return "Invalid phone number! Must be 10–15 digits.";
        }

        // ---- Continent ----
        if (continent == null || continent.isBlank()) {
            return "Please select a continent!";
        }

        // ✅ All good
        return null;
    }
}
