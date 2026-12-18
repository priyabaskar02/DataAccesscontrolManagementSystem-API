package com.training.datacontrol.repository;

import com.training.datacontrol.model.Dataset;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DatasetRepository extends MongoRepository<Dataset, String> {}
