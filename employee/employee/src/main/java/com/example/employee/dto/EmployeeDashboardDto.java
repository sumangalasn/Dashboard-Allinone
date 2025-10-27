
package com.example.employee.dto;

import java.util.List;

public class EmployeeDashboardDto {
    private Long employeeId;

    private long totalAssignedProjects;
    private long totalOpenTasks;
    private long tasksDueToday;
    private long totalTimeLoggedMinutes;

    private List<TaskDto> recentTasks;

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
    public long getTotalAssignedProjects() { return totalAssignedProjects; }
    public void setTotalAssignedProjects(long totalAssignedProjects) { this.totalAssignedProjects = totalAssignedProjects; }
    public long getTotalOpenTasks() { return totalOpenTasks; }
    public void setTotalOpenTasks(long totalOpenTasks) { this.totalOpenTasks = totalOpenTasks; }
    public long getTasksDueToday() { return tasksDueToday; }
    public void setTasksDueToday(long tasksDueToday) { this.tasksDueToday = tasksDueToday; }
    public long getTotalTimeLoggedMinutes() { return totalTimeLoggedMinutes; }
    public void setTotalTimeLoggedMinutes(long totalTimeLoggedMinutes) { this.totalTimeLoggedMinutes = totalTimeLoggedMinutes; }
    public List<TaskDto> getRecentTasks() { return recentTasks; }
    public void setRecentTasks(List<TaskDto> recentTasks) { this.recentTasks = recentTasks; }
}
