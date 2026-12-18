package com.training.datacontrol.service;

import com.training.datacontrol.dto.AssignAccessRequest;
import com.training.datacontrol.model.AccessMapping;
import com.training.datacontrol.model.AppUser;
import com.training.datacontrol.model.Role;
import com.training.datacontrol.repository.AccessMappingRepository;
import com.training.datacontrol.repository.DatasetRepository;
import com.training.datacontrol.repository.UserRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;

@Service
public class AccessService {
    private final AccessMappingRepository mappings;
    private final UserRepository users;
    private final DatasetRepository datasets;

    public AccessService(AccessMappingRepository mappings, UserRepository users, DatasetRepository datasets) {
        this.mappings = mappings;
        this.users = users;
        this.datasets = datasets;
    }

    public AccessMapping assign(AssignAccessRequest request, AppUser admin) {
        Objects.requireNonNull(admin, "Authenticated admin is required");

        AppUser user = users.findById(request.userId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        if (user.getRole() != Role.USER) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Access can only be assigned to USER accounts");
        }
        if (!datasets.existsById(request.datasetId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Dataset not found");
        }
        if (mappings.existsByUserIdAndDatasetId(request.userId(), request.datasetId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Access is already assigned");
        }

        try {
            return mappings.save(new AccessMapping(request.userId(), request.datasetId(), admin.getId()));
        } catch (DuplicateKeyException ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Access is already assigned");
        }
    }

    public void revoke(AssignAccessRequest request) {
        if (!mappings.existsByUserIdAndDatasetId(request.userId(), request.datasetId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Access mapping not found");
        }
        mappings.deleteByUserIdAndDatasetId(request.userId(), request.datasetId());
    }

    public List<AccessMapping> all() {
        return mappings.findAll();
    }

    public List<AccessMapping> forUser(String userId) {
        return mappings.findByUserId(userId);
    }
}