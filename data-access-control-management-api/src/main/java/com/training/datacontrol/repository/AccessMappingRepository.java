package com.training.datacontrol.repository;

import com.training.datacontrol.model.AccessMapping;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface AccessMappingRepository extends MongoRepository<AccessMapping, String> {
    List<AccessMapping> findByUserId(String userId);
    List<AccessMapping> findByDatasetId(String datasetId);
    Optional<AccessMapping> findByUserIdAndDatasetId(String userId, String datasetId);
    boolean existsByUserIdAndDatasetId(String userId, String datasetId);
    void deleteByUserIdAndDatasetId(String userId, String datasetId);
}
