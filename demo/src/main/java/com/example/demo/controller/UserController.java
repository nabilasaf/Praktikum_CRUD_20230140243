package com.example.demo.controller;

import com.example.demo.model.dto.UserAddRequest;
import com.example.demo.model.dto.UserDto;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping(
            path = "/api/users",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE

    )
    public ResponseEntity<Map<String, Object>> AddUser(@RequestBody UserAddRequest request){
        UserDto result = userService.AddUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "status", "succes",
                "data", result
        ));
    }
    @GetMapping(
            path = "/api/users",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public  ResponseEntity<Map<String, Object>> getAllUsers(){
        List<UserDto> result = userService.getAllUsers();
        return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                "status", "succes",
                "data", result
        ));
    }
    @GetMapping(
            path = "/api/users/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Map<String, Object>> getUserById(@PathVariable ("id")String id){
        UserDto result = userService.getUserById(id);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                "status", "succes",
                "data", result
        ));
    }
    @PutMapping(
            path = "/api/users/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE

    )
    public ResponseEntity<Map<String,Object>> UpdateUser(
            @PathVariable("id")String id,
            @RequestBody UserAddRequest request
    ){
        UserDto result = userService.UpdateUser(id, request);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                "status", "succes",
                "data", result
        ));
    }

    @DeleteMapping(
            path = "/api/users/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Map<String,Object>> DeleteUser(@PathVariable("id")String id){
        userService.DeleteUser(id);
        return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                "status", "succes delete user with id" + id
        ));
    }
}
