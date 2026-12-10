package kz.kbtu.hello.Service;

import kz.kbtu.hello.Repository.StudentRepository;
import kz.kbtu.hello.Student;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;

    //DI
    public StudentService(StudentRepository repository){
        this.repository = repository;
    }
    public List<Student> getAll(){
        return repository.findAll();
    }

    public Student getById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

    }

    public List <Student> getHonors(){
        return repository.findByGpaGreaterThanEqual(3.5);
    }
    // SQL:  SELECT * FROM students WHERE course = ?
    public List<Student> getByCourse (int course){
        return repository.findByCourse(course);
    }
    public Student create(Student student){
        student.setId(null);
        return repository.save(student);  // save вернёт студента уже с id
    }

    public Student update(Long id, Student newData){
        Student student = getById(id);  // нашли или 404
        student.setName(newData.getName());
        student.setCourse(newData.getCourse());
        student.setGpa(newData.getGpa());
        return repository.save(student); // записали изменения в базу
    }

    public void delete(Long id) {
        Student student = getById (id); // нашли или 404
         repository.delete(student);
    }



}














//private List<Student> students = new ArrayList<>(List.of(
//            new Student(1L, "Ali", 3, 3.5),
//            new Student(2L, "Beka", 2, 2.0),
//            new Student(3L, "Batyr", 4, 3.9),
//            new Student(4L, "Alish", 1, 1.5)
//    ));
//    private Long nextId = 5L;
//
//    public List<Student> getAll() {
//        return students;
//    }
//
//    public Student getById(Long id) {
//        for (Student s : students) {
//            if (s.getId().equals(id)) {
//                return s;
//            }
//        }
//        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
//    }
//
//    public List<Student> getHonors() {
//        List<Student> topStudent = new ArrayList<>();
//        for (Student s : students) {
//            if (s.getGpa() >= 3.5) {
//                topStudent.add(s);
//            }
//        }
//
//        return topStudent;
//    }
//
//    public Student create(Student student) {
//        student.setId(nextId);
//        nextId++;
//        students.add(student);
//        return student;
//    }
//
//    public Student update(Long id, Student newData) {
//        Student student = getById(id);
//        student.setName(newData.getName());
//        student.setCourse(newData.getCourse());
//        student.setGpa(newData.getGpa());
//        return student;
//    }
//
//    public void delete(Long id) {
//        Student student = getById(id);
//        students.remove(student);
//    }
