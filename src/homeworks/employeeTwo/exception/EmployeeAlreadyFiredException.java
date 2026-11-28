package homeworks.employeeTwo.exception;

public class EmployeeAlreadyFiredException extends RuntimeException {
    public EmployeeAlreadyFiredException(String message) {
        super(message);
    }
}