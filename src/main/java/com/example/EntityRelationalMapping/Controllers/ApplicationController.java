//package com.example.EntityRelationalMapping.Controllers;
//
//import com.example.EntityRelationalMapping.Models.Applications;
//import com.example.EntityRelationalMapping.Service.ApplicationService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/appl")
//public class ApplicationController{
//    @Autowired
//    ApplicationService appService;
//    @PostMapping("/{id}/addApp")
//    public ResponseEntity<?> addAppln(@RequestParam int id, @RequestBody Applications app){
//        return ResponseEntity.ok(appService.addAppln(id,app));
//    }
//}
