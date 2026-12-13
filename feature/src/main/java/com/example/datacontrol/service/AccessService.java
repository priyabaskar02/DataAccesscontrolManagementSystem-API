package com.example.datacontrol.service;
import com.example.datacontrol.exception.ConflictException;
import com.example.datacontrol.exception.ResourceNotFoundException;
import com.example.datacontrol.model.*;
import com.example.datacontrol.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class AccessService {
 private final AccessMappingRepository mappings;private final UserRepository users;private final DatasetRepository datasets;
 public AccessService(AccessMappingRepository mappings,UserRepository users,DatasetRepository datasets){this.mappings=mappings;this.users=users;this.datasets=datasets;}
 public AccessMapping assign(String userId,String datasetId,String adminEmail){AppUser user=users.findById(userId).orElseThrow(()->new ResourceNotFoundException("User not found"));if(user.getRole()!=Role.USER)throw new IllegalArgumentException("Access can only be assigned to USER accounts");if(!datasets.existsById(datasetId))throw new ResourceNotFoundException("Dataset not found");if(mappings.existsByUserIdAndDatasetId(userId,datasetId))throw new ConflictException("This user already has access to the dataset");AppUser admin=users.findByEmailIgnoreCase(adminEmail).orElseThrow();return mappings.save(new AccessMapping(userId,datasetId,admin.getId()));}
 public void revoke(String userId,String datasetId){if(!mappings.existsByUserIdAndDatasetId(userId,datasetId))throw new ResourceNotFoundException("Access mapping not found");mappings.deleteByUserIdAndDatasetId(userId,datasetId);}
 public List<AccessMapping> all(){return mappings.findAll();}
}
