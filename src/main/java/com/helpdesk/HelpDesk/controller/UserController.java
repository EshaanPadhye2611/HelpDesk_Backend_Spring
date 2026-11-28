package com.helpdesk.HelpDesk.controller;

import com.helpdesk.HelpDesk.DTO.requests.UserRequest;
import com.helpdesk.HelpDesk.DTO.responses.DeleteMessage;
import com.helpdesk.HelpDesk.DTO.responses.UserResponse;
import com.helpdesk.HelpDesk.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/createUser")
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(request));
    }
    @PutMapping("/updateUser")
    public ResponseEntity<UserResponse> updateUser(@Valid @RequestBody UserRequest request){
        return ResponseEntity.status(HttpStatus.OK).body(userService.updateUser(request));
    }
    @GetMapping("/getUsers")
    public List<UserResponse> getAllUsers(){
       return userService.getAllUsers();
    }

    @GetMapping("/getUser/{id}")
    public Optional<UserResponse> getAllUser(@PathVariable long id){
        return userService.getUser(id);
    }

    @DeleteMapping("/deleteUser/{id}")
    public DeleteMessage getAllUsers(@PathVariable long id){
        return userService.deleteUser(id);
    }


}