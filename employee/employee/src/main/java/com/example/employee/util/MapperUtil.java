
package com.example.employee.util;

import com.example.employee.dto.*;
import com.example.employee.entity.*;

public final class MapperUtil {
    private MapperUtil() {}

    // Existing mappings for Project, Ticket, Invoice, StickyNote
    public static ProjectDto toProjectDto(Project p) {
        if (p == null) return null;
        ProjectDto d = new ProjectDto();
        d.setId(p.getId());
        d.setClientId(p.getClientId());
        d.setName(p.getName());
        d.setStatus(p.getStatus());
        d.setUpdatedAt(p.getUpdatedAt());
        return d;
    }

    public static Project toProject(ProjectDto d) {
        if (d == null) return null;
        Project p = new Project();
        p.setId(d.getId());
        p.setClientId(d.getClientId());
        p.setName(d.getName());
        p.setStatus(d.getStatus());
        p.setUpdatedAt(d.getUpdatedAt());
        return p;
    }

    public static TicketDto toTicketDto(Ticket t) {
        if (t == null) return null;
        TicketDto d = new TicketDto();
        d.setId(t.getId());
        d.setClientId(t.getClientId());
        d.setSubject(t.getSubject());
        d.setStatus(t.getStatus());
        d.setCreatedAt(t.getCreatedAt());
        return d;
    }

    public static Ticket toTicket(TicketDto d) {
        if (d == null) return null;
        Ticket t = new Ticket();
        t.setId(d.getId());
        t.setClientId(d.getClientId());
        t.setSubject(d.getSubject());
        t.setStatus(d.getStatus());
        t.setCreatedAt(d.getCreatedAt());
        return t;
    }

    public static InvoiceDto toInvoiceDto(Invoice i) {
        if (i == null) return null;
        InvoiceDto d = new InvoiceDto();
        d.setId(i.getId());
        d.setClientId(i.getClientId());
        d.setAmount(i.getAmount());
        d.setPaid(i.isPaid());
        d.setIssuedAt(i.getIssuedAt());
        return d;
    }

    public static Invoice toInvoice(InvoiceDto d) {
        if (d == null) return null;
        Invoice i = new Invoice();
        i.setId(d.getId());
        i.setClientId(d.getClientId());
        i.setAmount(d.getAmount());
        i.setPaid(d.isPaid());
        i.setIssuedAt(d.getIssuedAt());
        return i;
    }

    public static StickyNoteDto toStickyNoteDto(StickyNote s) {
        if (s == null) return null;
        StickyNoteDto d = new StickyNoteDto();
        d.setId(s.getId());
        d.setClientId(s.getClientId());
        d.setContent(s.getContent());
        d.setCreatedAt(s.getCreatedAt());
        return d;
    }

    public static StickyNote toStickyNote(StickyNoteDto d) {
        if (d == null) return null;
        StickyNote s = new StickyNote();
        s.setId(d.getId());
        s.setClientId(d.getClientId());
        s.setContent(d.getContent());
        s.setCreatedAt(d.getCreatedAt());
        return s;
    }

    // New mappings
    public static AttendanceDto toAttendanceDto(Attendance a) {
        if (a == null) return null;
        AttendanceDto d = new AttendanceDto();
        d.setId(a.getId());
        d.setEmployeeId(a.getEmployeeId());
        d.setDate(a.getDate());
        d.setStatus(a.getStatus());
        d.setNote(a.getNote());
        return d;
    }

    public static Attendance toAttendance(AttendanceDto d) {
        if (d == null) return null;
        Attendance a = new Attendance();
        a.setId(d.getId());
        a.setEmployeeId(d.getEmployeeId());
        a.setDate(d.getDate());
        a.setStatus(d.getStatus());
        a.setNote(d.getNote());
        return a;
    }

    public static TaskDto toTaskDto(Task t) {
        if (t == null) return null;
        TaskDto d = new TaskDto();
        d.setId(t.getId());
        d.setProjectId(t.getProjectId());
        d.setAssignedTo(t.getAssignedTo());
        d.setTitle(t.getTitle());
        d.setDescription(t.getDescription());
        d.setStatus(t.getStatus());
        d.setDueDate(t.getDueDate());
        return d;
    }

    public static Task toTask(TaskDto d) {
        if (d == null) return null;
        Task t = new Task();
        t.setId(d.getId());
        t.setProjectId(d.getProjectId());
        t.setAssignedTo(d.getAssignedTo());
        t.setTitle(d.getTitle());
        t.setDescription(d.getDescription());
        t.setStatus(d.getStatus());
        t.setDueDate(d.getDueDate());
        return t;
    }

    public static TimeLogDto toTimeLogDto(TimeLog t) {
        if (t == null) return null;
        TimeLogDto d = new TimeLogDto();
        d.setId(t.getId());
        d.setEmployeeId(t.getEmployeeId());
        d.setTaskId(t.getTaskId());
        d.setStartTime(t.getStartTime());
        d.setEndTime(t.getEndTime());
        d.setMinutes(t.getMinutes());
        return d;
    }

    public static TimeLog toTimeLog(TimeLogDto d) {
        if (d == null) return null;
        TimeLog t = new TimeLog();
        t.setId(d.getId());
        t.setEmployeeId(d.getEmployeeId());
        t.setTaskId(d.getTaskId());
        t.setStartTime(d.getStartTime());
        t.setEndTime(d.getEndTime());
        t.setMinutes(d.getMinutes());
        return t;
    }

    public static MessageDto toMessageDto(Message m) {
        if (m == null) return null;
        MessageDto d = new MessageDto();
        d.setId(m.getId());
        d.setFromUserId(m.getFromUserId());
        d.setToUserId(m.getToUserId());
        d.setContent(m.getContent());
        d.setSentAt(m.getSentAt());
        return d;
    }

    public static Message toMessage(MessageDto d) {
        if (d == null) return null;
        Message m = new Message();
        m.setId(d.getId());
        m.setFromUserId(d.getFromUserId());
        m.setToUserId(d.getToUserId());
        m.setContent(d.getContent());
        m.setSentAt(d.getSentAt());
        return m;
    }

    public static NoticeDto toNoticeDto(Notice n) {
        if (n == null) return null;
        NoticeDto d = new NoticeDto();
        d.setId(n.getId());
        d.setTitle(n.getTitle());
        d.setContent(n.getContent());
        d.setPublishedAt(n.getPublishedAt());
        return d;
    }

    public static Notice toNotice(NoticeDto d) {
        if (d == null) return null;
        Notice n = new Notice();
        n.setId(d.getId());
        n.setTitle(d.getTitle());
        n.setContent(d.getContent());
        n.setPublishedAt(d.getPublishedAt());
        return n;
    }
}
