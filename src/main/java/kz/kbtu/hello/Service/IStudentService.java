package kz.kbtu.hello.Service;

import kz.kbtu.hello.entity.Student;

import java.util.List;

public interface IStudentService {
    List<Student> getAll();

    Student getById(Long id );

    List<Student> getHonors();

    List <Student> getByCourse(int course);

    Student create(Student student);

    Student update (Long id, Student newData);

    void delete(Long id);
}
