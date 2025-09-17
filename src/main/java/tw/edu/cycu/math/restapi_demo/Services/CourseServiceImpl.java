package tw.edu.cycu.math.restapi_demo.Services;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import tw.edu.cycu.math.restapi_demo.Exceptions.CourseNotFoundException;
import tw.edu.cycu.math.restapi_demo.Models.Course;
import tw.edu.cycu.math.restapi_demo.Models.Student;
import tw.edu.cycu.math.restapi_demo.Repositories.CourseRepository;
import tw.edu.cycu.math.restapi_demo.Repositories.StudentRepository;

@Service
@AllArgsConstructor
public class CourseServiceImpl implements CourseService {

    CourseRepository courseRepository;
    StudentRepository studentRepository;

    @Override
    public List<Course> getCourses() {
        return (List<Course>) courseRepository.findAll();
    }

    static Course unwrapCourse(Optional<Course> entity, Integer id) {
        if (entity.isPresent()) return entity.get();
        else throw new CourseNotFoundException(id);
    }

    @Override
    public Course getCourseById(Integer id) {
        Optional<Course> course = courseRepository.findById(id);
        return unwrapCourse(course, id);
    }


    @Override
    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    @Override
    public void deleteCourse(Integer id) {
        courseRepository.deleteById(id);
    }

    @Override
    public Course updateCourse(Course course) {
        return courseRepository.save(course);
    }

    @Override
    public Course addStudentToCourse(Integer studentId, Integer courseId) {
        Course course = getCourseById(courseId);
        Optional<Student> student = studentRepository.findById(studentId);
        Student unwrappedStudent = StudentServiceImpl.unwrapStudent(student, studentId);
        course.getStudents().add(unwrappedStudent);
        return courseRepository.save(course);
    }

    @Override
    public Set<Student> getEnrolledStudents(Integer id) {
        Course course = getCourseById(id);
        return course.getStudents();
    }


    
}
