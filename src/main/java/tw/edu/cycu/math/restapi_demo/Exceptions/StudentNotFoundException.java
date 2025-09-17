package tw.edu.cycu.math.restapi_demo.Exceptions;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(Integer id) {
        super("The dtudent id does not exist in our records");
    }
}
