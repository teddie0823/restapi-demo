package tw.edu.cycu.math.restapi_demo.Repositories;

import tw.edu.cycu.math.restapi_demo.Models.Course;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

public interface CourseRepository extends CrudRepository<Course, Integer> {
    List<Course> findByProfessorIdIsNull();
}
