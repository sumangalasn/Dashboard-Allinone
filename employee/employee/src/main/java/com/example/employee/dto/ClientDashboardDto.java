
package com.example.employee.dto;

import java.math.BigDecimal;
import java.util.List;

public class ClientDashboardDto {
    private Long clientId;

    private long totalProjects;
    private long ongoingProjects;
    private long completedProjects;
    private List<ProjectDto> recentProjects;

    private long totalTickets;
    private long openTickets;
    private long closedTickets;

    private long totalInvoices;
    private BigDecimal totalInvoiceAmount;
    private BigDecimal paidInvoiceAmount;
    private BigDecimal unpaidInvoiceAmount;

    private long stickyNotesCount;

    public Long getClientId() { return clientId; }
    public void setClientId(Long clientId) { this.clientId = clientId; }

    public long getTotalProjects() { return totalProjects; }
    public void setTotalProjects(long totalProjects) { this.totalProjects = totalProjects; }
    public long getOngoingProjects() { return ongoingProjects; }
    public void setOngoingProjects(long ongoingProjects) { this.ongoingProjects = ongoingProjects; }
    public long getCompletedProjects() { return completedProjects; }
    public void setCompletedProjects(long completedProjects) { this.completedProjects = completedProjects; }
    public List<ProjectDto> getRecentProjects() { return recentProjects; }
    public void setRecentProjects(List<ProjectDto> recentProjects) { this.recentProjects = recentProjects; }

    public long getTotalTickets() { return totalTickets; }
    public void setTotalTickets(long totalTickets) { this.totalTickets = totalTickets; }
    public long getOpenTickets() { return openTickets; }
    public void setOpenTickets(long openTickets) { this.openTickets = openTickets; }
    public long getClosedTickets() { return closedTickets; }
    public void setClosedTickets(long closedTickets) { this.closedTickets = closedTickets; }

    public long getTotalInvoices() { return totalInvoices; }
    public void setTotalInvoices(long totalInvoices) { this.totalInvoices = totalInvoices; }
    public BigDecimal getTotalInvoiceAmount() { return totalInvoiceAmount; }
    public void setTotalInvoiceAmount(BigDecimal totalInvoiceAmount) { this.totalInvoiceAmount = totalInvoiceAmount; }
    public BigDecimal getPaidInvoiceAmount() { return paidInvoiceAmount; }
    public void setPaidInvoiceAmount(BigDecimal paidInvoiceAmount) { this.paidInvoiceAmount = paidInvoiceAmount; }
    public BigDecimal getUnpaidInvoiceAmount() { return unpaidInvoiceAmount; }
    public void setUnpaidInvoiceAmount(BigDecimal unpaidInvoiceAmount) { this.unpaidInvoiceAmount = unpaidInvoiceAmount; }

    public long getStickyNotesCount() { return stickyNotesCount; }
    public void setStickyNotesCount(long stickyNotesCount) { this.stickyNotesCount = stickyNotesCount; }
}
