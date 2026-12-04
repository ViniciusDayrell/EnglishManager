package com.vinicius.englishmanager.services;

import com.vinicius.englishmanager.model.entities.ClassGroupBook;
import com.vinicius.englishmanager.repositories.ClassGroupBookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassGroupBookService {

    @Autowired
    private ClassGroupBookRepository repository;

    public List<ClassGroupBook> findAll(){
        return repository.findAll();
    }

    public ClassGroupBook findById(Long id){
        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Turma não encontrada!")
                );
    }

    public ClassGroupBook save(ClassGroupBook classGroupBook){
        return repository.save(classGroupBook);
    }

    public void delete(Long id){
        if(!repository.existsById(id)){
            throw new RuntimeException("Turma não encontrada");
        }

        repository.deleteById(id);
    }
}
