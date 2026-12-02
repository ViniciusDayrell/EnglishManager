package com.vinicius.englishmanager.resources;

import com.vinicius.englishmanager.model.entities.ClassGroup;
import com.vinicius.englishmanager.services.ClassGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/classgroups")
public class ClassGroupResource {

    @Autowired
    private ClassGroupService service;

    @GetMapping
    public ResponseEntity<List<ClassGroup>> findAll(){
        List<ClassGroup> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<ClassGroup> findById(@PathVariable Long id){
        ClassGroup obj = service.findById(id);
        return ResponseEntity.ok().body(obj);
    }
}
