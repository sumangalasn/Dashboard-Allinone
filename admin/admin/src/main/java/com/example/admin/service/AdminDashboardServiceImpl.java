
package com.example.admin.service;

import com.example.admin.dto.AdminDashboardDto;
import com.example.admin.dto.ProjectDto;
import com.example.admin.dto.NoticeDto;
import com.example.admin.repository.*;
import com.example.admin.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminDashboardServiceImpl implements AdminDashboardService {

    private final ClientRepository clientRepository;
    private final EmployeeRepository employeeRepository;
    private final ProjectRepository projectRepository;
    private final TicketRepository ticketRepository;
    private final InvoiceRepository invoiceRepository;
    private final PaymentRepository paymentRepository;
    private final ExpenseRepository expenseRepository;
    private final NoticeRepository noticeRepository;

    public AdminDashboardServiceImpl(ClientRepository clientRepository,
                                     EmployeeRepository employeeRepository,
                                     ProjectRepository projectRepository,
                                     TicketRepository ticketRepository,
                                     InvoiceRepository invoiceRepository,
                                     PaymentRepository paymentRepository,
                                     ExpenseRepository expenseRepository,
                                     NoticeRepository noticeRepository) {
        this.clientRepository = clientRepository;
        this.employeeRepository = employeeRepository;
        this.projectRepository = projectRepository;
        this.ticketRepository = ticketRepository;
        this.invoiceRepository = invoiceRepository;
        this.paymentRepository = paymentRepository;
        this.expenseRepository = expenseRepository;
        this.noticeRepository = noticeRepository;
    }

    @Override
    public AdminDashboardDto getDashboardForAdmin(Long adminId) {
        AdminDashboardDto dto = new AdminDashboardDto();
        dto.setAdminId(adminId);

        dto.setTotalClients(clientRepository.count());
        dto.setTotalEmployees(employeeRepository.count());
        dto.setTotalProjects(projectRepository.count());
        dto.setOngoingProjects(projectRepository.countByClientIdAndStatusNot(0L, "COMPLETED")); // placeholder
        dto.setCompletedProjects(projectRepository.countByClientIdAndStatus(0L, "COMPLETED")); // placeholder

        dto.setTotalTickets(ticketRepository.count());
        dto.setOpenTickets(ticketRepository.countByClientIdAndStatus(0L, "OPEN")); // placeholder

        dto.setTotalInvoices(invoiceRepository.count());
        BigDecimal earnings = paymentRepository.sumAllPayments();
        dto.setTotalEarnings(earnings == null ? BigDecimal.ZERO : earnings);

        dto.setTotalExpenses(expenseRepository.count());
        BigDecimal expenseSum = expenseRepository.sumAllAmounts();
        dto.setTotalExpenseAmount(expenseSum == null ? BigDecimal.ZERO : expenseSum);

        List<ProjectDto> recentProjects = projectRepository.findTop5ByClientIdOrderByUpdatedAtDesc(0L)
                .stream().map(MapperUtil::toProjectDto).collect(Collectors.toList());
        dto.setRecentProjects(recentProjects);

        List<NoticeDto> recentNotices = noticeRepository.findAll().stream().limit(5).map(MapperUtil::toNoticeDto).collect(Collectors.toList());
        dto.setRecentNotices(recentNotices);

        return dto;
    }
}
