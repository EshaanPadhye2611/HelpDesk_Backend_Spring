package com.helpdesk.HelpDesk.service;

import com.helpdesk.HelpDesk.DTO.requests.UserRequest;
import com.helpdesk.HelpDesk.DTO.responses.DeleteMessage;
import com.helpdesk.HelpDesk.DTO.responses.UserResponse;

import java.util.List;
import java.util.Optional;

public interface UserService {

    UserResponse createUser(UserRequest request);
    List<UserResponse> getAllUsers();

    DeleteMessage deleteUser(long id);

    Optional<UserResponse> getUser(long id);

    UserResponse updateUser(UserRequest request);

}
