package com.example.datacontrol.controller;
import com.example.datacontrol.dto.*;
import com.example.datacontrol.model.AccessMapping;
import com.example.datacontrol.service.AccessService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/access") @PreAuthorize("hasRole('ADMIN')")
public class AccessController {
 private final AccessService service;public AccessController(AccessService service){this.service=service;}
 @PostMapping("/assign") @ResponseStatus(HttpStatus.CREATED) public AccessMapping assign(@Valid @RequestBody AssignAccessRequest r,Authentication auth){return service.assign(r.userId(),r.datasetId(),auth.getName());}
 @DeleteMapping("/{userId}/{datasetId}") @ResponseStatus(HttpStatus.NO_CONTENT) public void revoke(@PathVariable String userId,@PathVariable String datasetId){service.revoke(userId,datasetId);}
 @GetMapping public List<AccessMapping> all(){return service.all();}
}
