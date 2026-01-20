package com.eatm.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.eatm.entity.Attendence;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
@Component

public class AttendenceDao {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private EntityTransaction entityTransaction;

    // Save Attendance
    public Attendence saveAttendence(Attendence attendence) {
        entityTransaction.begin();
        entityManager.persist(attendence);
        entityTransaction.commit();
        return attendence;
    }

    // Get Attendance by Id
    public Attendence getAttendenceById(int id) {
        return entityManager.find(Attendence.class, id);
    }

    // Update Attendance
    public Attendence updateAttendence(Attendence attendence) {
        entityTransaction.begin();
        Attendence updated = entityManager.merge(attendence);
        entityTransaction.commit();
        return updated;
    }

    // Delete Attendance
    public boolean deleteAttendence(int id) {
        Attendence attendence = entityManager.find(Attendence.class, id);
        if (attendence != null) {
            entityTransaction.begin();
            entityManager.remove(attendence);
            entityTransaction.commit();
            return true;
        }
        return false;
    }
}
