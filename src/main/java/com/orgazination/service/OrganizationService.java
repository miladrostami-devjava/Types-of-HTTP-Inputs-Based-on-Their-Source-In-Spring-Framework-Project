package com.orgazination.service;


import com.orgazination.dto.OrganizationDTO;
import com.orgazination.entity.Organization;
import com.orgazination.exception.EntityNotFoundException;
import com.orgazination.mapper.OrganizationMapper;
import com.orgazination.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final OrganizationMapper organizationMapper;

    public OrganizationDTO createOrganization(OrganizationDTO dto) {
        Organization org = organizationMapper.toEntity(dto);
        Organization saved = organizationRepository.save(org);
        return organizationMapper.toDTO(saved);
    }

    public OrganizationDTO updateOrganization(Long id, OrganizationDTO dto) {
        Organization existing = organizationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Organization not found with id: " + id));

        // بروزرسانی فیلدهای اصلی
        existing.setName(dto.name());
        existing.setType(dto.type());
        existing.setActive(dto.active());

        Organization updated = organizationRepository.save(existing);
        return organizationMapper.toDTO(updated);
    }

    public OrganizationDTO getOrganization(Long id) {
        Organization org = organizationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Organization not found with id: " + id));
        return organizationMapper.toDTO(org);
    }

    public List<OrganizationDTO> getAllOrganizations() {
        return organizationRepository.findAll()
                .stream()
                .map(organizationMapper::toDTO)
                .collect(Collectors.toList());
    }

    public void deleteOrganization(Long id) {
        Organization org = organizationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Organization not found with id: " + id));
        organizationRepository.delete(org);
    }


    public List<OrganizationDTO> createOrganizationsBulk(List<OrganizationDTO> dtos) {
        if (dtos == null || dtos.isEmpty()) return List.of();
        List<Organization> entities = dtos.stream().map(organizationMapper::toEntity).collect(Collectors.toList());
        List<Organization> saved = organizationRepository.saveAll(entities);
        return saved.stream().map(organizationMapper::toDTO).collect(Collectors.toList());
    }

    public OrganizationDTO updatePartial(Long id, Map<String, Object> updates) {
        Organization existing = organizationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Organization not found with id: " + id));

        if (updates.containsKey("name")) existing.setName((String) updates.get("name"));
        if (updates.containsKey("type")) {
            existing.setType(Enum.valueOf(com.orgazination.enums.OrganizationType.class, updates.get("type").toString()));
        }
        if (updates.containsKey("active")) {
            Object o = updates.get("active");
            if (o instanceof Boolean) existing.setActive((Boolean) o);
            else existing.setActive(Boolean.parseBoolean(o.toString()));
        }

        Organization saved = organizationRepository.save(existing);
        return organizationMapper.toDTO(saved);
    }


}

