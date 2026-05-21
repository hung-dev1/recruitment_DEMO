package com.example.crubdemo.dao;

import com.example.crubdemo.entity.Instructor;
import com.example.crubdemo.entity.InstructorDetail;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public class AppDAOImpl implements  IAppDAO {

    private EntityManager em;

    @Autowired
    public AppDAOImpl(EntityManager em) {
        this.em = em;
    }
    @Override
    @Transactional
    public void save(Instructor theInstructor) {
          em.persist(theInstructor);
    }

    @Override
    @Transactional
    public boolean find(Instructor theInstructor) {
        if(existsByEmail(theInstructor.getEmail())) {
            return true;
        }
       return false;
    }

    @Override
    public boolean existsByEmail(String email) {
        String jpql = "SELECT COUNT(i) FROM Instructor i WHERE i.email = :email";
        TypedQuery<Long> query = em.createQuery(jpql, Long.class);
        query.setParameter("email", email);
        long count = query.getSingleResult();
        return  count > 0;
    }

    @Override
    public Instructor findInstructorById(int theId) {
        return em.find(Instructor.class, theId);
    }

    @Override
    @Transactional
    public void deleteInstructorById(int theId) {
        Instructor theInstructor = findInstructorById(theId);
        if(theInstructor != null) {
            em.remove(theInstructor);
        } else {
            System.out.println("Instructor with id " + theId + " not found");
        }

    }

    @Override
    public InstructorDetail findInstructorDetailById(int theId) {
     return  em.find(InstructorDetail.class, theId);
    }

    @Override
    @Transactional
    public void deleteInstructorDetailById(int theId) {

        // retrieve instructor detail
        InstructorDetail theInstructorDetail = findInstructorDetailById(theId);
          theInstructorDetail.getTheInstructor().setInstructorDetail(null);

        if(theInstructorDetail != null) {
            em.remove(theInstructorDetail);
        } else {
            System.out.println("InstructorDetail with id " + theId + " not found");
        }
    }
}
