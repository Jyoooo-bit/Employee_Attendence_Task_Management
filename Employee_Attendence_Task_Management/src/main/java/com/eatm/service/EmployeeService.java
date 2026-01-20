package com.eatm.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import com.eatm.dao.AddressDao;
import com.eatm.dao.AttendenceDao;
import com.eatm.dao.EmployeeDao;
import com.eatm.dao.TaskDao;
import com.eatm.entity.Address;
import com.eatm.entity.Attendence;
import com.eatm.entity.Employee;
import com.eatm.entity.Status;
import com.eatm.entity.Task;

@Service
public class EmployeeService implements IEmployeeService { 

    @Autowired
    private AddressDao addressDao;

    @Autowired
    private EmployeeDao employeeDao;
    @Autowired
    private TaskDao taskDao;


    @Override
    public String registerManager(Employee employee, Address address) {
        // Save address first
        addressDao.saveAddress(address);

        employee.setRole("manager");
        employee.setAddress(address);

        // Save employee
        employeeDao.saveEmployee(employee);

        return "success.jsp";
    }
    @Override
	public String addDeveloper(Employee employee,Address address) {
    	addressDao.saveAddress(address);
    	employee.setRole("developer");
    	employee.setAddress(address);
    	employeeDao.saveEmployee(employee);
    	return "success.jsp";
    }


    
    public String loginEmployee(String email, String password) {
        Employee dbEmployee = employeeDao.fetchEmployeeByEmailAndPassword(email, password);

        if (dbEmployee != null) {
            
        
            List<Attendence> listAttendence = dbEmployee.getAttendences();
            if (listAttendence == null) {
                listAttendence = new ArrayList<>();
            }

            // Add current attendance
            listAttendence.add(attendence);

            // Update employee's attendance list
            dbEmployee.setAttendences(listAttendence);
            employeeDao.updateEmployee(dbEmployee);


            return "loginSuccess.jsp";
        } else {
            return "login.jsp";
        }
        
    }
    public String createTask(Task task) {
    	task.setStatus(Status.CREATED);
    	taskDao.saveTask(task);
    	return "success.jsp";
    	}
    public String assignTask(int taskId, int employeeId) {
        Employee emp = employeeDao.getEmployeeById(employeeId);
        Task task = taskDao.getTaskById(taskId);

        if (emp != null && task != null) {
            
            task.setStatus(Status.ASSIGNED);
            taskDao.updateTask(task); 
            // Add task to employee's task list
            List<Task> taskList = emp.getTasks();
            if (taskList == null) {
            	taskList = new ArrayList<>();
            taskList.add(task);
            emp.setTasks(taskList);

            // Update employee
            employeeDao.updateEmployee(emp);


            return "success.jsp"; 
        } else {
            return "error.jsp"; 
        }
      }
		return null;
    }
        
    

    public String deleteDeveloper(int id) {
        Employee deleted = employeeDao.getEmployeeById(id);
       employeeDao.deleteEmployee( id); 
       return "success.jsp";


}
	
	public ModelAndView viewAllDeveloperWithTask() {
		List<Employee> listEmployee=employeeDao.fetchAllDeveloper();
		ModelAndView modelAndView= new ModelAndView("viewAllDeveloperWithTask.jsp");
		modelAndView.addObject("allEmployee",listEmployee);
		return modelAndView;
	}
	public String logoutEmployee(long employeeId) {
	    Employee dbEmployee = employeeDao.getEmployeeById(employeeId);

	    if (dbEmployee != null) {
	        List<Attendence> attendences = dbEmployee.getAttendences();

	        if (attendences != null && !attendences.isEmpty()) {
	            Attendence attendenceToUpdate = attendences.get(attendences.size() - 1);

	            if (attendenceToUpdate.getLogoutTime() == null) {
	                attendenceToUpdate.setLogoutTime(LocalDateTime.now());
	                attendenceDao.updateAttendence(attendenceToUpdate);
	            }
	        }
	        return "index.jsp";
	    }

	    return "error.jsp";
	}
	public String changeTaskStatus(long taskId) {
	    Task task = taskDao.getTaskById((int) taskId);
	    if (task != null) {
	        task.setStatus("Completed");
	        taskDao.updateTask(task);
	    }
	}
	


}
           

