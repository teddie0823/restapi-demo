package tw.edu.cycu.math.restapi_demo.Services;

import java.util.List;
import java.util.Set;

import tw.edu.cycu.math.restapi_demo.Models.Course;
import tw.edu.cycu.math.restapi_demo.Models.Student;

public interface StudentService {
    Student getStudent(Integer id);
    Student saveStudent(Student student);
    void deleteStudent(Integer id);
    List<Student> getStudents();
    Set<Course> getEnrolledCourses(Integer id);
}
