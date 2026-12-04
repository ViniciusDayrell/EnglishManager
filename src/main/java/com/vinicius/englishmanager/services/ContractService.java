package com.vinicius.englishmanager.services;

import com.vinicius.englishmanager.model.entities.Contract;
import com.vinicius.englishmanager.repositories.ContractRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContractService {

    @Autowired
    private ContractRepository repository;

    public List<Contract> findAll(){
        return repository.findAll();
    }

    public Contract findById(Long id){
        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Contrato não encontrado!")
                );
    }

    public Contract save(Contract contract){
        return repository.save(contract);
    }

    public void delete(Long id){
        if(!repository.existsById(id)){
            throw new RuntimeException("Contrato não encontrado");
        }

        repository.deleteById(id);
    }
}
