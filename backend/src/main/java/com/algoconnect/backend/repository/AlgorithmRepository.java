package com.algoconnect.backend.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.algoconnect.backend.model.AlgorithmEntity;

@Repository
public interface AlgorithmRepository extends MongoRepository<AlgorithmEntity, String> {
    AlgorithmEntity findByName(String name);
}
