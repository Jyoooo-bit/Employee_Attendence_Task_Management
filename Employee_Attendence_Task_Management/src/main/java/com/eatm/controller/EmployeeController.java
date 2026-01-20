package com.eatm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.eatm.entity.Address;
import com.eatm.entity.Employee;
import com.eatm.entity.Task;
import com.eatm.service.EmployeeService;
import com.eatm.service.IEmployeeService;
@Controller
public class EmployeeController {

    @Autowired
    IEmployeeService employeeService;

    @RequestMapping("/register")
    public String registerManager(@ModelAttribute Employee employee, @ModelAttribute Address address) {
        return employeeService.registerManager(employee,address);
    }

	@RequestMapping("/login")
	public String loginEmployee(@RequestParam ("email") String email, @RequestParam("password") String password) {
	return employeeService.loginEmployee(email,password);

}

@RequestMapping("/addDeveloper")
public String addDeveloper(@ModelAttribute Employee employee,@ModelAttribute Address address)  {
return employeeService.addDeveloper(employee,address);
}
@RequestMapping("/createTask")
public String createTask(@ModelAttribute Task task) {
	return employeeService.createTask(task);
}
@RequestMapping("/assignTask")
public String assignTask(@RequestParam int taskId, @RequestParam int employeeId) {
    return employeeService.assignTask(taskId, employeeId);
}

@RequestMapping("/deleteDeveloper")
public String deleteDeveloper(@RequestParam("developerId") int developerid) {
    return employeeService.deleteDeveloper(developerid);
}

@RequestMapping("/viewAllDeveloperWithTask")
public ModelAndView viewAllDeveloperWithTask() {
	return employeeService.viewAllDeveloperWithTask();

}
@RequestMapping("/logout")
public String logoutEmployee(@RequestParam("employeeId") long employeeId) {
    employeeService.logoutEmployee(employeeId);
    return "login.jsp";
}
@RequestMapping("/changeTaskStatus")
public String changeTaskStatus(@RequestParam("taskId") long taskId) {
    employeeService.changeTaskStatus(taskId);
    return "index.jsp"; 
}
@RequestMapping("/updateEmployeeData")
public String updateEmployeeData(@RequestParam("email") String email, @RequestParam("name") String name) {
    employeeService.updateEmployeeData(email, name);
    return "index.jsp";  
}



}
