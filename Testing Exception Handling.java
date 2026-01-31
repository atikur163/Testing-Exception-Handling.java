STEP–1: Create Package & Custom Exceptions
📁 Package name: validation
📄 InvalidAgeException.java
package validation;

public class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

📄 InvalidDeptException.java
package validation;

public class InvalidDeptException extends Exception {
    public InvalidDeptException(String message) {
        super(message);
    }
}

STEP–2: Create Validation Class (Using Exceptions)
📄 EmployeeValidation.java
package validation;

public class EmployeeValidation {

    public static void checkAge(int age) throws InvalidAgeException {
        if (age < 18 || age > 60) {
            throw new InvalidAgeException("Invalid Age! Age must be between 18 and 60.");
        }
    }

    public static void checkDept(String dept) throws InvalidDeptException {
        if (!(dept.equalsIgnoreCase("CSE") ||
              dept.equalsIgnoreCase("EEE") ||
              dept.equalsIgnoreCase("BBA"))) {
            throw new InvalidDeptException("Invalid Department! Allowed: CSE, EEE, BBA.");
        }
    }
}

STEP–3: Create Main Class (Testing Exception Handling)
📄 TestValidation.java
import validation.EmployeeValidation;
import validation.InvalidAgeException;
import validation.InvalidDeptException;

import java.util.Scanner;

public class TestValidation {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter Age: ");
            int age = input.nextInt();
            input.nextLine(); // consume newline

            System.out.print("Enter Department: ");
            String dept = input.nextLine();

            EmployeeValidation.checkAge(age);
            EmployeeValidation.checkDept(dept);

            System.out.println("Validation Successful ✔");

        } catch (InvalidAgeException | InvalidDeptException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            input.close();
        }
    }
}

STEP–4: Create Module (Module System)
📄 module-info.java
module EmployeeValidationModule {
    exports validation;
}
