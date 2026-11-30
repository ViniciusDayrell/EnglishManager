package com.vinicius.englishmanager.services;

import com.vinicius.englishmanager.model.entities.Teacher;
import com.vinicius.englishmanager.repositories.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository repository;

    public List<Teacher> findAll(){
        return repository.findAll();
    }

    public Teacher findById(Long id){
        Optional<Teacher> obj = repository.findById(id);

        return obj.orElseThrow(
                () -> new RuntimeException("Professor não encontrado!")
        );
    }

    public Teacher save(Teacher teacher){
        return repository.save(teacher);
    }

    public void delete(Long id){
        if(!repository.existsById(id)){
            throw new RuntimeException("Professor não encontrado");
        }

        repository.deleteById(id);
    }
}
