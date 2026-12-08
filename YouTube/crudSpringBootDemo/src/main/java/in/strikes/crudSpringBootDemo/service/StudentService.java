package in.strikes.crudSpringBootDemo.service;

import in.strikes.crudSpringBootDemo.entities.Student;
import in.strikes.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq){
        // business logic
       ;
        Student studentResponse = studentRepository.save(studentReq);

        return studentResponse;
    }

    //1.Listen to an endpoint(/student)

    //2. Business Logic

    //3. Interact with db to store

    //4. Response back to client
}
