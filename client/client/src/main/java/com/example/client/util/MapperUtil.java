
package com.example.client.util;

import com.example.client.dto.*;
import com.example.client.entity.*;

public final class MapperUtil {
    private MapperUtil() {}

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
}
