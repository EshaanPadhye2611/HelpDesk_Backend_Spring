package com.helpdesk.HelpDesk.DTO.responses;

import com.helpdesk.HelpDesk.entity.Status;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Data
public class TicketResponse {
    private Long id;
    private String title;
    private String description;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime resolvedAt;
    private String createdBy;
    private String assignedTo;

}
