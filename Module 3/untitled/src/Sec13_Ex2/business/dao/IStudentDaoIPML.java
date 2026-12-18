package Sec13_Ex2.business.dao;

import Sec13_Ex2.business.model.Student;
import Sec13_Ex2.ultils.ConectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class IStudentDaoIPML implements IStudentDao {

    @Override
    public List<Student> getAllStudent() {
        ArrayList<Student> studentList = new ArrayList<>();
        // mo ket noi
        Connection conn = ConectionDB.openConect();
        // tao truy van bang callable
        try {
            CallableStatement call = conn.prepareCall("{call get_all_students}");
            // thuc thi truy van
            ResultSet rs = call.executeQuery();
            // Xu li du lieu tra ve
            while(rs.next()) {
                Student s = new Student(
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getDate("date_of_birth").toLocalDate(),
                        rs.getString("email")
                );
                studentList.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConectionDB.closeConect(conn);
        }
        return studentList;
    }



    @Override
    public Student findById(Integer findId) {
        // mo ket noi
        Connection conn = ConectionDB.openConect();
        // tao truy van bang callable
        try {
            CallableStatement call = conn.prepareCall("{call find_student_by_id(?)}");
            call.setInt(1,findId);
            // thuc thi truy van
            ResultSet rs = call.executeQuery();
            // Xu li du lieu tra ve
            if(rs.next()) {
                Student s = new Student(
                        rs.getInt("student_id"),
                        rs.getString("full_name"),
                        rs.getDate("date_of_birth").toLocalDate(),
                        rs.getString("email")
                );
                return s;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConectionDB.closeConect(conn);
        }
        return null;
    }

    @Override
    public void addStudent(Student insertSt) {
        // mo ket noi
        Connection conn = ConectionDB.openConect();
        // tao truy van bang callable
        try {
            CallableStatement call = conn.prepareCall("{call add_student(?,?,?)}");
            call.setString(1,insertSt.getFull_name());
            call.setDate(2,java.sql.Date.valueOf(insertSt.getDate_of_birth()));
            call.setString(3,insertSt.getEmail());
            // thuc thi truy van
            call.executeUpdate();
            // Xu li du lieu tra ve


    } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConectionDB.closeConect(conn);
        }
    }

    @Override
    public void editStudent(Student editSt) {
        // mo ket noi
        Connection conn = ConectionDB.openConect();
        // tao truy van bang callable
        try {
            CallableStatement call = conn.prepareCall("{call update_student(?,?,?,?)}");
            call.setInt(1,editSt.getStudent_id());
            call.setString(2,editSt.getFull_name());
            call.setDate(3,java.sql.Date.valueOf(editSt.getDate_of_birth()));
            call.setString(4,editSt.getEmail());
            // thuc thi truy van
            call.execute();
            // Xu li du lieu tra ve


        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConectionDB.closeConect(conn);
        }
    }

    @Override
    public void deleteStudent(Integer deleteId) {
        // mo ket noi
        Connection conn = ConectionDB.openConect();
        // tao truy van bang callable
        try {
            CallableStatement call = conn.prepareCall("{call delete_student(?)}");
            call.setInt(1,deleteId);

            // thuc thi truy van
            call.execute();
            // Xu li du lieu tra ve


        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConectionDB.closeConect(conn);
        }
    }
}
