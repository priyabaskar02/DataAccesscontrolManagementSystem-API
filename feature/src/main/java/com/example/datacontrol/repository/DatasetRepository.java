package com.example.datacontrol.repository;
import com.example.datacontrol.model.Dataset;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface DatasetRepository extends MongoRepository<Dataset,String> {}
