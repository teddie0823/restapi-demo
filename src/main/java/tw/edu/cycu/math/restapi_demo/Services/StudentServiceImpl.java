package tw.edu.cycu.math.restapi_demo.Services;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import tw.edu.cycu.math.restapi_demo.Exceptions.StudentNotFoundException;
import tw.edu.cycu.math.restapi_demo.Models.Course;
import tw.edu.cycu.math.restapi_demo.Models.Student;
import tw.edu.cycu.math.restapi_demo.Repositories.StudentRepository;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {
    
    StudentRepository studentRepository;

    static Student unwrapStudent(Optional<Student> entity, Integer id) {
        if (entity.isPresent()) return entity.get();
        else throw new StudentNotFoundException(id);
    }

    @Override
    public Student getStudent(Integer id) {
        Optional<Student> student = studentRepository.findById(id);
        return unwrapStudent(student, id);
        
    }

    @Override
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }

    @Override
    public List<Student> getStudents() {
        return (List<Student>)studentRepository.findAll();
    }

    @Override
    public Set<Course> getEnrolledCourses(Integer id) {
        Student student = getStudent(id);
        return student.getCourses();
    }
    
}
