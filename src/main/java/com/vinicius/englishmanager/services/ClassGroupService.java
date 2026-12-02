package com.vinicius.englishmanager.services;

import com.vinicius.englishmanager.model.entities.ClassGroup;
import com.vinicius.englishmanager.repositories.ClassGroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassGroupService {

    @Autowired
    private ClassGroupRepository repository;

    public List<ClassGroup> findAll(){
        return repository.findAll();
    }

    public ClassGroup findById(Long id){
        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Turma não encontrada!")
                );
    }

    public ClassGroup save(ClassGroup classGroup){
        return repository.save(classGroup);
    }

    public void delete(Long id){
        if(!repository.existsById(id)){
            throw new RuntimeException("Turma não encontrada");
        }

        repository.deleteById(id);
    }
}
