package tw.edu.cycu.math.restapi_demo.Services;

import java.util.List;
import java.util.Set;

import tw.edu.cycu.math.restapi_demo.Models.Course;
import tw.edu.cycu.math.restapi_demo.Models.Student;

public interface CourseService {
    
    List<Course> getCourses();
    Course getCourseById(Integer id);
    Course saveCourse(Course course);
    Course updateCourse(Course course);
    void deleteCourse(Integer id);
    Course addStudentToCourse(Integer studentId, Integer courseId);
    Set<Student> getEnrolledStudents(Integer id);
}
