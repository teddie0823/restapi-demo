package tw.edu.cycu.math.restapi_demo.Exceptions;

public class CourseNotFoundException extends RuntimeException {
    public CourseNotFoundException(Integer id) {
        super("The course id does not exist in our records");
    }
}
