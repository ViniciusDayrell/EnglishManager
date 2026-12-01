package com.vinicius.englishmanager.services;

import com.vinicius.englishmanager.model.entities.Student;
import com.vinicius.englishmanager.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public List<Student> findAll(){
        return repository.findAll();
    }

    public Student findById(Long id){
        return repository.findById(id)
            .orElseThrow(
                () -> new RuntimeException("Aluno(a) não encontrado!")
        );
    }

    public Student save(Student student){
        return repository.save(student);
    }

    public void delete(Long id){
        if(!repository.existsById(id)){
            throw new RuntimeException("Aluno(a) não encontrado");
        }

        repository.deleteById(id);
    }
}
