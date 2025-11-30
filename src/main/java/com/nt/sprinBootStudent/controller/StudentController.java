package com.nt.sprinBootStudent.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    @GetMapping("/get")
    public ResponseEntity<String> studentName(){
        return new ResponseEntity<>("AdyaAhree", HttpStatus.OK);
    }
}
