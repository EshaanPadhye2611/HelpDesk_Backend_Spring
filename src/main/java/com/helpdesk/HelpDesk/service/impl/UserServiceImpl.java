package com.helpdesk.HelpDesk.service.impl;

import com.helpdesk.HelpDesk.DTO.requests.UserRequest;
import com.helpdesk.HelpDesk.DTO.responses.DeleteMessage;
import com.helpdesk.HelpDesk.entity.Role;
import com.helpdesk.HelpDesk.entity.User;
import com.helpdesk.HelpDesk.repository.UserRepository;
import com.helpdesk.HelpDesk.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserServiceImpl<UserResponse> implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public com.helpdesk.HelpDesk.DTO.responses.UserResponse createUser(UserRequest request){
       if(userRepository.existsByEmail(request.getEmail())){
           throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
       }
        User user = new User();
        user.setName(request.getName());
         user.setEmail(request.getEmail());
         user.setPassword(passwordEncoder.encode(request.getPassword()));
      user.setRole(request.getRole() != null ? request.getRole() : Role.USER);

         return toResponse(userRepository.save(user));
    }

    public List<com.helpdesk.HelpDesk.DTO.responses.UserResponse> getAllUsers(){
        log.info("Users getting displayed {}");
        return userRepository.findAll().stream().map(this::toResponse).toList();
    }

    public DeleteMessage deleteUser(long id){
       Optional<User> user = userRepository.findById(id);
       DeleteMessage d = new DeleteMessage();
        userRepository.deleteById(id);
       d.setMessage(user.get().getName() + "has been deleted successfully");

      return d;
    }

    public Optional<com.helpdesk.HelpDesk.DTO.responses.UserResponse> getUser(long id){
        Optional<com.helpdesk.HelpDesk.DTO.responses.UserResponse> user = userRepository.findById(id).map(this::toResponse);
         log.info("Getting user by id {}" , user.get());
         return user;

    }

    public com.helpdesk.HelpDesk.DTO.responses.UserResponse updateUser(UserRequest request){
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Email not found"));

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole() != null ? request.getRole() : Role.USER);
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        return toResponse(userRepository.save(user));

    }
    private com.helpdesk.HelpDesk.DTO.responses.UserResponse toResponse(User user) {
        com.helpdesk.HelpDesk.DTO.responses.UserResponse r = new com.helpdesk.HelpDesk.DTO.responses.UserResponse();
        r.setId(user.getId());
        r.setName(user.getName());
        r.setEmail(user.getEmail());
        r.setRole(user.getRole());
        r.setCreatedAt(user.getCreatedAt());
        return r;
    }

}
