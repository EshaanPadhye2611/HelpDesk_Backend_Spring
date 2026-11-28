package com.helpdesk.HelpDesk.DTO.responses;

public record AuthResponse(String token, String tokenType, long expiresInMs,String role) {}