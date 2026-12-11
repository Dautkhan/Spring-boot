package kz.kbtu.hello.entity;

import jakarta.persistence.*;
@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int course;
    private double gpa;

    public Student(Long id,String name,int course,double gpa){
        this.id = id;
        this.name = name;
        this.course = course;
        this.gpa = gpa;
    }
    public Student (){
    }
    public Long getId(){return id;}
    public String getName(){return name;}
    public int  getCourse() {return course;}
    public double getGpa() {return gpa;}

    public void setId(Long id){this.id =  id;}
    public void setName(String name) {this.name = name;}
    public void setCourse (int course) {this.course = course;}
    public void setGpa(double  gpa) {this.gpa = gpa;}


}
