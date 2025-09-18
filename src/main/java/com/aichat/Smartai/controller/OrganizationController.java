package com.aichat.Smartai.controller;

import com.aichat.Smartai.dto.OrganizationDto;
import com.aichat.Smartai.entity.Organization;
import com.aichat.Smartai.service.OrganizationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.ResponseEntity.notFound;

@RestController
@RequestMapping("/orgs")
@RequiredArgsConstructor
public class OrganizationController {
    private final OrganizationService orgService;

    @PostMapping
    public ResponseEntity<Organization> create(@RequestBody @Valid OrganizationDto dto){
        return ResponseEntity.ok(orgService.createOrg(dto));
    }

    @GetMapping
    public ResponseEntity<List<Organization>> getAll(){
        return ResponseEntity.ok(orgService.getAllOrgs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Organization> getById(@PathVariable Long id){
        return orgService.getOrgByID(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Organization> updateOrg(@PathVariable Long id, @RequestBody OrganizationDto dto){
        return orgService.updateOrg(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Organization> deleteOrg(@PathVariable Long id){
        return orgService.deleteOrg(id) ? ResponseEntity.noContent().build() :
                ResponseEntity.notFound().build();

    }
}
