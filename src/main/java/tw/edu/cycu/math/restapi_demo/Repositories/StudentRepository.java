package tw.edu.cycu.math.restapi_demo.Repositories;

import org.springframework.data.repository.CrudRepository;

import tw.edu.cycu.math.restapi_demo.Models.Student;

public interface StudentRepository extends CrudRepository<Student, Integer> {
    
}
