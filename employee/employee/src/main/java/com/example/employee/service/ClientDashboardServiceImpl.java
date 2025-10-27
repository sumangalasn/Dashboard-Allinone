
package com.example.employee.service;

import com.example.employee.dto.ClientDashboardDto;
import com.example.employee.dto.ProjectDto;
import com.example.employee.entity.Project;
import com.example.employee.repository.InvoiceRepository;
import com.example.employee.repository.ProjectRepository;
import com.example.employee.repository.StickyNoteRepository;
import com.example.employee.repository.TicketRepository;
import com.example.employee.util.MapperUtil;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientDashboardServiceImpl implements ClientDashboardService {

    private final ProjectRepository projectRepository;
    private final TicketRepository ticketRepository;
    private final InvoiceRepository invoiceRepository;
    private final StickyNoteRepository stickyNoteRepository;

    public ClientDashboardServiceImpl(ProjectRepository projectRepository,
                                      TicketRepository ticketRepository,
                                      InvoiceRepository invoiceRepository,
                                      StickyNoteRepository stickyNoteRepository) {
        this.projectRepository = projectRepository;
        this.ticketRepository = ticketRepository;
        this.invoiceRepository = invoiceRepository;
        this.stickyNoteRepository = stickyNoteRepository;
    }

    @Override
    public ClientDashboardDto getDashboardForClient(Long clientId) {
        ClientDashboardDto dto = new ClientDashboardDto();
        dto.setClientId(clientId);

        long totalProjects = projectRepository.countByClientId(clientId);
        long ongoingProjects = projectRepository.countByClientIdAndStatus(clientId, "ONGOING");
        long completedProjects = projectRepository.countByClientIdAndStatus(clientId, "COMPLETED");

        dto.setTotalProjects(totalProjects);
        dto.setOngoingProjects(ongoingProjects);
        dto.setCompletedProjects(completedProjects);

        List<ProjectDto> recent = projectRepository.findTop5ByClientIdOrderByUpdatedAtDesc(clientId)
                .stream().map(MapperUtil::toProjectDto).collect(Collectors.toList());
        dto.setRecentProjects(recent);

        long totalTickets = ticketRepository.countByClientId(clientId);
        long openTickets = ticketRepository.countByClientIdAndStatus(clientId, "OPEN");
        long closedTickets = ticketRepository.countByClientIdAndStatus(clientId, "CLOSED");
        dto.setTotalTickets(totalTickets);
        dto.setOpenTickets(openTickets);
        dto.setClosedTickets(closedTickets);

        long totalInvoices = invoiceRepository.countByClientId(clientId);
        BigDecimal totalInvoiceAmount = invoiceRepository.sumAmountByClientId(clientId);
        BigDecimal paidInvoiceAmount = invoiceRepository.sumAmountByClientIdAndPaid(clientId, true);
        BigDecimal unpaidInvoiceAmount = invoiceRepository.sumAmountByClientIdAndPaid(clientId, false);
        dto.setTotalInvoices(totalInvoices);
        dto.setTotalInvoiceAmount(totalInvoiceAmount == null ? BigDecimal.ZERO : totalInvoiceAmount);
        dto.setPaidInvoiceAmount(paidInvoiceAmount == null ? BigDecimal.ZERO : paidInvoiceAmount);
        dto.setUnpaidInvoiceAmount(unpaidInvoiceAmount == null ? BigDecimal.ZERO : unpaidInvoiceAmount);

        long stickyCount = stickyNoteRepository.countByClientId(clientId);
        dto.setStickyNotesCount(stickyCount);

        return dto;
    }
}
