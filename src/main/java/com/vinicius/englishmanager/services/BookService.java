package com.vinicius.englishmanager.services;

import com.vinicius.englishmanager.model.entities.Book;
import com.vinicius.englishmanager.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository repository;

    public List<Book> findAll(){
        return repository.findAll();
    }

    public Book findById(Long id){
        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Livro não encontrado!")
                );
    }

    public Book save(Book book){
        return repository.save(book);
    }

    public void delete(Long id){
        if(!repository.existsById(id)){
            throw new RuntimeException("Livro não encontrado");
        }

        repository.deleteById(id);
    }
}
