
package com.example.admin.dto;

import java.math.BigDecimal;
import java.util.List;

public class AdminDashboardDto {
    private Long adminId;

    private long totalClients;
    private long totalEmployees;
    private long totalProjects;
    private long ongoingProjects;
    private long completedProjects;

    private long totalTickets;
    private long openTickets;

    private long totalInvoices;
    private BigDecimal totalEarnings;

    private long totalExpenses;
    private BigDecimal totalExpenseAmount;

    private List<ProjectDto> recentProjects;
    private List<NoticeDto> recentNotices;

    public Long getAdminId() { return adminId; }
    public void setAdminId(Long adminId) { this.adminId = adminId; }
    public long getTotalClients() { return totalClients; }
    public void setTotalClients(long totalClients) { this.totalClients = totalClients; }
    public long getTotalEmployees() { return totalEmployees; }
    public void setTotalEmployees(long totalEmployees) { this.totalEmployees = totalEmployees; }
    public long getTotalProjects() { return totalProjects; }
    public void setTotalProjects(long totalProjects) { this.totalProjects = totalProjects; }
    public long getOngoingProjects() { return ongoingProjects; }
    public void setOngoingProjects(long ongoingProjects) { this.ongoingProjects = ongoingProjects; }
    public long getCompletedProjects() { return completedProjects; }
    public void setCompletedProjects(long completedProjects) { this.completedProjects = completedProjects; }
    public long getTotalTickets() { return totalTickets; }
    public void setTotalTickets(long totalTickets) { this.totalTickets = totalTickets; }
    public long getOpenTickets() { return openTickets; }
    public void setOpenTickets(long openTickets) { this.openTickets = openTickets; }
    public long getTotalInvoices() { return totalInvoices; }
    public void setTotalInvoices(long totalInvoices) { this.totalInvoices = totalInvoices; }
    public BigDecimal getTotalEarnings() { return totalEarnings; }
    public void setTotalEarnings(BigDecimal totalEarnings) { this.totalEarnings = totalEarnings; }
    public long getTotalExpenses() { return totalExpenses; }
    public void setTotalExpenses(long totalExpenses) { this.totalExpenses = totalExpenses; }
    public BigDecimal getTotalExpenseAmount() { return totalExpenseAmount; }
    public void setTotalExpenseAmount(BigDecimal totalExpenseAmount) { this.totalExpenseAmount = totalExpenseAmount; }
    public List<ProjectDto> getRecentProjects() { return recentProjects; }
    public void setRecentProjects(List<ProjectDto> recentProjects) { this.recentProjects = recentProjects; }
    public List<NoticeDto> getRecentNotices() { return recentNotices; }
    public void setRecentNotices(List<NoticeDto> recentNotices) { this.recentNotices = recentNotices; }
}
