package com.example.datacontrol.service;
import com.example.datacontrol.dto.DatasetRequest;
import com.example.datacontrol.exception.ForbiddenException;
import com.example.datacontrol.exception.ResourceNotFoundException;
import com.example.datacontrol.model.*;
import com.example.datacontrol.repository.*;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;
@Service
public class DatasetService {
 private final DatasetRepository datasets;private final AccessMappingRepository mappings;private final UserRepository users;
 public DatasetService(DatasetRepository datasets,AccessMappingRepository mappings,UserRepository users){this.datasets=datasets;this.mappings=mappings;this.users=users;}
 public Dataset create(DatasetRequest r,String adminEmail){AppUser admin=user(adminEmail);return datasets.save(new Dataset(r.name().trim(),r.description(),r.source(),admin.getId()));}
 public Dataset update(String id,DatasetRequest r){Dataset d=getExisting(id);d.setName(r.name().trim());d.setDescription(r.description());d.setSource(r.source());d.setUpdatedAt(Instant.now());return datasets.save(d);}
 public void delete(String id){getExisting(id);mappings.deleteAll(mappings.findByDatasetId(id));datasets.deleteById(id);}
 public List<Dataset> listFor(String email){AppUser u=user(email);if(u.getRole()==Role.ADMIN)return datasets.findAll();return mappings.findByUserId(u.getId()).stream().map(m->datasets.findById(m.getDatasetId()).orElse(null)).filter(java.util.Objects::nonNull).toList();}
 public Dataset getForUser(String id,String email){AppUser u=user(email);Dataset d=getExisting(id);if(u.getRole()!=Role.ADMIN&&!mappings.existsByUserIdAndDatasetId(u.getId(),id))throw new ForbiddenException("You do not have access to this dataset");return d;}
 public Dataset getExisting(String id){return datasets.findById(id).orElseThrow(()->new ResourceNotFoundException("Dataset not found"));}
 public AppUser user(String email){return users.findByEmailIgnoreCase(email).orElseThrow(()->new ResourceNotFoundException("User not found"));}
}
