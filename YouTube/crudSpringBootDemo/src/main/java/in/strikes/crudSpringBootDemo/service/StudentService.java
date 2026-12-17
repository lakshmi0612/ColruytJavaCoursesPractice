package in.strikes.crudSpringBootDemo.service;

import in.strikes.crudSpringBootDemo.entities.Student;
import in.strikes.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq){
        // business logic

        studentReq.setDeleted(false);
        Student studentResponse = studentRepository.save(studentReq);

        return studentResponse;
    }



    public Student getStudent(Long id) {
        Optional<Student> readStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(readStudent.isPresent()){
            return readStudent.get();
        }
        return null;
    }

    public List<Student> getAllStudent() {

        return studentRepository.findByDeletedIsFalse();

    }

    public Student updateStudent(Long id, Student student) {
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty()){
            return null;
        }

        Student studentToSave = existingStudent.get();
        studentToSave.setName(student.getName());
        studentToSave.setRollNo(student.getRollNo());
        studentToSave.setSubject(student.getSubject());
        studentToSave.setEmail(student.getEmail());
        studentToSave.setAge(student.getAge());

        studentToSave.setDeleted(false);

        return  studentRepository.save(studentToSave);

    }

    public Boolean deleteStudent(Long id) {
        boolean isPresent = studentRepository.existsById(id);

        if(!isPresent) return false;

        studentRepository.deleteById(id);

        return true;
    }

    public Boolean deleteStudentSoftly(Long id) {

        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty()) return false;

        Student studentToSave = existingStudent.get();

        studentToSave.setDeleted(true);

        studentRepository.save(studentToSave);

        return true;


    }

    //1.Listen to an endpoint(/student)

    //2. Business Logic

    //3. Interact with db to store

    //4. Response back to client
}
