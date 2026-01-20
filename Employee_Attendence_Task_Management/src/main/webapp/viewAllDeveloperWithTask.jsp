<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
List<Employee> list = (List<Employee>) request.getAttribute("allEmployee");
for (Employee employee : list) {
%>
<h3><%= employee.getName() %> <%= employee.getRole() %></h3>
<%
List<Task> listTask = employee.getTask();
if (listTask != null) {
    for (Task task : listTask) {
%>
<h3><%= task.getTaskName() %> <%= task.getDuration() %> <%= task.getStatus() %></h3>
<%
    }
}
}
%>
</body>
</html>
