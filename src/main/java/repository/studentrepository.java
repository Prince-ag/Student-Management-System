package repository;

import com.example.StudentManagementsystem.model.studentmodel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface studentrepository extends MongoRepository <studentmodel,String>{

}
