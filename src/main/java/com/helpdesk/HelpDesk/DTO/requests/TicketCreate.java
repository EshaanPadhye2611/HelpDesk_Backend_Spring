package com.helpdesk.HelpDesk.DTO.requests;

import com.helpdesk.HelpDesk.entity.Status;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data

public class TicketCreate {
    @NotBlank(message = "Title cannot be empty")
    private String title;
    @NotBlank(message = "description cannot be empty")
    private String description;

    private Status status;



}
