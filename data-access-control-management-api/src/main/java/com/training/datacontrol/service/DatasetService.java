package com.training.datacontrol.service;

import com.training.datacontrol.dto.DatasetRequest;
import com.training.datacontrol.model.AppUser;
import com.training.datacontrol.model.Dataset;
import com.training.datacontrol.repository.AccessMappingRepository;
import com.training.datacontrol.repository.DatasetRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

@Service
public class DatasetService {
    private final DatasetRepository datasets;
    private final AccessMappingRepository mappings;

    public DatasetService(DatasetRepository datasets, AccessMappingRepository mappings) {
        this.datasets = datasets;
        this.mappings = mappings;
    }

    public Dataset create(DatasetRequest request, AppUser actor) {
        return datasets.save(new Dataset(request.name(), request.description(),
                request.source(), actor.getId()));
    }

    public List<Dataset> listFor(AppUser actor) {
        if (actor.getRole().name().equals("ADMIN")) return datasets.findAll();
        return mappings.findByUserId(actor.getId()).stream()
                .map(m -> datasets.findById(m.getDatasetId()).orElse(null))
                .filter(d -> d != null).toList();
    }

    public Dataset getById(String id, AppUser actor) {
        Dataset dataset = datasets.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Dataset not found"));
        if (actor.getRole().name().equals("USER")
                && !mappings.existsByUserIdAndDatasetId(actor.getId(), id)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You do not have access to this dataset");
        }
        return dataset;
    }

    public Dataset update(String id, DatasetRequest request) {
        Dataset dataset = datasets.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Dataset not found"));
        dataset.setName(request.name());
        dataset.setDescription(request.description());
        dataset.setSource(request.source());
        dataset.setUpdatedAt(Instant.now());
        return datasets.save(dataset);
    }

    public void delete(String id) {
        if (!datasets.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Dataset not found");
        datasets.deleteById(id);
        mappings.deleteAll(mappings.findByDatasetId(id));
    }
}
