package Sec13_Ex2.business.dao;

import Sec13_Ex2.business.model.Student;

import java.util.List;

public interface IStudentDao {
    List<Student> getAllStudent();
    Student findById(Integer i);
    void addStudent(Student st);
    void editStudent(Student st);
    void deleteStudent(Integer id);
}
