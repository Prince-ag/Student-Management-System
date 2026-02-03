//import dto.StudentResponseDto;

package service;

import com.example.StudentManagementsystem.model.studentmodel;
import dto.StudentResponseDto;
import org.springframework.stereotype.Service;
import repository.studentrepository;

import java.util.List;

@Service
public class studentservice{
    private final studentrepository repository;


    public studentservice(studentrepository repository) {
        this.repository = repository;
    }
    // add student
    public studentmodel addStudent(studentmodel student ){
        return repository.save(student);
    }
    public List<studentmodel> getStudents(){
        return repository.findAll();
    }
    public studentmodel updateStudent(String id,studentmodel student){
        studentmodel existingStudent=repository.findById(id)
                .orElseThrow(()->new RuntimeException("no students found"));
        existingStudent.setAge(student.getAge());
        existingStudent.setName(student.getName());
        existingStudent.setEmail(student.getEmail());
        return repository.save(existingStudent);

    }
    public studentmodel deleteStudent(String id){
        studentmodel st=repository.findById(id)
                .orElseThrow(()->new RuntimeException("student not found"));

        repository.deleteById(id);
        return st;
    }
}
//
//public class studentservice{
//    public StudentResponseDto addStudent(StudentRequestDto dto){
//
//    }
//}

public class StudentService {
    public List<StudentResponseDto> getAllStudent() {
        return repository.findAll().stream().map(s -> new StudentResponseDto(
                s.getId(),
                s.getName(),
                s.getAge(),
                s.getEmail()
        )).toList();
    }
}
