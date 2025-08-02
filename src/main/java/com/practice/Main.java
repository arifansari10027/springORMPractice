package com.practice;

import com.practice.Dao.StudentDao;
import com.practice.entity.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        StudentDao studentDao = context.getBean("StudentDao", StudentDao.class);

        Student student = new Student(101, "Arif", "arifansari10027@outlook.com");
        int stud = studentDao.insert(student);
        System.out.println("Added " + stud);
    }
}