package com.aichat.Smartai.service;

import com.aichat.Smartai.dto.OrganizationDto;
import com.aichat.Smartai.entity.Organization;
import com.aichat.Smartai.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrganizationService {
    private final OrganizationRepository orgRepo;

    public Organization createOrg(OrganizationDto dto){
        Organization org = new Organization();
        org.setName(dto.getName());
        org.setDomain(dto.getDomain());

        return orgRepo.save(org);
    }

    public List<Organization> getAllOrgs(){
        return orgRepo.findAll();
    }

    public Optional<Organization> getOrgByID(Long id){
        return orgRepo.findById(id);
    }

    public Optional<Organization> updateOrg(Long id, OrganizationDto dto){
        return orgRepo.findById(id).map(
                org -> {
                    org.setName(dto.getName());
                    org.setDomain(dto.getDomain());
                    return orgRepo.save(org);
                }
        );
    }

    public boolean deleteOrg(Long id){
        if(orgRepo.existsById(id)){
            orgRepo.deleteById(id);
            return true;
        }
        return false;
    }

}
