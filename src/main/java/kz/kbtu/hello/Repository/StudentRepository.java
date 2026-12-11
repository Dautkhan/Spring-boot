package kz.kbtu.hello.Repository;
import kz.kbtu.hello.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByGpaGreaterThanEqual(double gpa);

    List<Student> findByCourse(int course);

}
