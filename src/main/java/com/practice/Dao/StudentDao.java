package com.practice.Dao;

import com.practice.entity.Student;
import org.springframework.orm.hibernate5.HibernateTemplate;

public class StudentDao {

    private HibernateTemplate hibernateTemplate;

    //Save student method
    public int insert(Student student) {
        Integer i = (Integer) this.hibernateTemplate.save(student);
        return i;
    }

    public HibernateTemplate getHibernateTemplate() {
        return hibernateTemplate;
    }

    public void setHibernateTemplate(HibernateTemplate hibernateTemplate) {
        this.hibernateTemplate = hibernateTemplate;
    }
}
