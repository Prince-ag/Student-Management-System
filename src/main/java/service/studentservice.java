package service;

import com.example.StudentManagementsystem.model.studentmodel;
import org.springframework.stereotype.Service;
import repository.studentrepository;

@Service
public class studentservice {
    private final studentrepository repository;


    public studentservice(studentrepository repository) {
        this.repository = repository;
    }
    // add student
    public studentmodel addStudent(studentmodel student ){
        return repository.save(student);
    }

}
