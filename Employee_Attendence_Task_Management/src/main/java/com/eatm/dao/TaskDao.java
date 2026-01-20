package com.eatm.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.eatm.entity.Task;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
@Component

public class TaskDao {


		    @Autowired
		    private EntityManager entityManager;

		    @Autowired
		    private EntityTransaction entityTransaction;

		    public Task saveTask(Task task) {
		        entityTransaction.begin();
		        entityManager.persist(task);
		        entityTransaction.commit();
		        return task;
		    }

		    public Task getTaskById(int id) {
		        return entityManager.find(Task.class, id);
		    }

		    public Task updateTask(Task task) {
		        entityTransaction.begin();
		        Task updated = entityManager.merge(task);
		        entityTransaction.commit();
		        return updated;
		    }

		    public boolean deleteTask(int id) {
		        Task task = entityManager.find(Task.class, id);
		        if (task != null) {
		            entityTransaction.begin();
		            entityManager.remove(task);
		            entityTransaction.commit();
		            return true;
		        }
		        return false;
		    }
		    public Task getTaskById(long taskId) {
		        return entityManager.find(Task.class, taskId);
		    }

		    public Task updateTask(Task task) {
		        entityTransaction.begin();
		        Task updated = entityManager.merge(task);
		        entityTransaction.commit();
		        return updated;
		    }


}
