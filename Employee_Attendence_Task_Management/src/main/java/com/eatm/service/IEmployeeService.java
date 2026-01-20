package com.eatm.service;

import org.springframework.web.servlet.ModelAndView;

import com.eatm.entity.Address;
import com.eatm.entity.Employee;
import com.eatm.entity.Task;

public interface IEmployeeService{
	public String registerManager(Employee employee ,Address address);
	public String loginEmployee(String email,String password);
	public String addDeveloper(Employee employee, Address address);
	public String createTask(Task task);
	public String assignTask(int taskId, int employeeId);
	public String deleteDeveloper( int id);
	public ModelAndView viewAllDeveloperWithTask();
	public String logoutEmployee(long employeeId);
	public String changeTaskStatus(long taskId);
	public String updateEmployeeData(String email, String name);
}
