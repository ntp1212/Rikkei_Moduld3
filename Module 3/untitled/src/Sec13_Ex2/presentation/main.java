package Sec13_Ex2.presentation;

import Sec13_Ex2.business.dao.IStudentDao;
import Sec13_Ex2.business.dao.IStudentDaoIPML;

public class main {
    static void main(String[] args) {
        IStudentDao studentDao = new IStudentDaoIPML();
        studentDao.getAllStudent().forEach(System.out::println);

        System.out.println(studentDao.findById(4));
    }
}
