package com.helpdesk.HelpDesk.repository;

import com.helpdesk.HelpDesk.DTO.responses.TicketResponse;
import com.helpdesk.HelpDesk.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket,Long> {

    List<Ticket> findByCreatedBy_Id(long createdById);
    List<Ticket> findByAssignedTo_Id(long assignedToId);
}
