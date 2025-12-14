package com.orgazination.service;


import com.orgazination.dto.DepartmentDTO;
import com.orgazination.entity.Department;
import com.orgazination.entity.Organization;
import com.orgazination.exception.EntityNotFoundException;
import com.orgazination.mapper.DepartmentMapper;
import com.orgazination.repository.DepartmentRepository;
import com.orgazination.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final OrganizationRepository organizationRepository;
    private final DepartmentMapper departmentMapper;

    public DepartmentDTO createDepartment(DepartmentDTO dto) {
        Organization org = organizationRepository.findById(dto.organizationId())
                .orElseThrow(() -> new EntityNotFoundException("Organization not found with id: " + dto.organizationId()));
        Department dept = departmentMapper.toEntity(dto);
        dept.setOrganization(org);

        Department saved = departmentRepository.save(dept);
        return departmentMapper.toDTO(saved);
    }

    public DepartmentDTO updateDepartment(Long id, DepartmentDTO dto) {
        Department existing = departmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + id));

        existing.setName(dto.name());
        existing.setFloorNumber(dto.floorNumber());

        if (!existing.getOrganization().getId().equals(dto.organizationId())) {
            Organization org = organizationRepository.findById(dto.organizationId())
                    .orElseThrow(() -> new EntityNotFoundException("Organization not found with id: " + dto.organizationId()));
            existing.setOrganization(org);
        }

        Department updated = departmentRepository.save(existing);
        return departmentMapper.toDTO(updated);
    }

    public DepartmentDTO getDepartment(Long id) {
        Department dept = departmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + id));
        return departmentMapper.toDTO(dept);
    }

    public List<DepartmentDTO> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(departmentMapper::toDTO)
                .collect(Collectors.toList());
    }

    public void deleteDepartment(Long id) {
        Department dept = departmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + id));
        departmentRepository.delete(dept);
    }



    public List<DepartmentDTO> createDepartmentsBulk(List<DepartmentDTO> dtos) {
        if (dtos == null || dtos.isEmpty()) return List.of();
        List<Department> entities = new ArrayList<>();
        for (DepartmentDTO dto : dtos) {
            Organization org = organizationRepository.findById(dto.organizationId())
                    .orElseThrow(() -> new EntityNotFoundException("Organization not found with id: " + dto.organizationId()));
            Department dept = departmentMapper.toEntity(dto);
            dept.setOrganization(org);
            entities.add(dept);
        }
        List<Department> saved = departmentRepository.saveAll(entities);
        return saved.stream().map(departmentMapper::toDTO).collect(Collectors.toList());
    }

    public DepartmentDTO updatePartial(Long id, Map<String, Object> updates) {
        Department existing = departmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Department not found with id: " + id));

        if (updates.containsKey("name")) existing.setName((String) updates.get("name"));
        if (updates.containsKey("floorNumber")) {
            Object o = updates.get("floorNumber");
            if (o instanceof Number) existing.setFloorNumber(((Number) o).intValue());
            else existing.setFloorNumber(Integer.parseInt(o.toString()));
        }
        if (updates.containsKey("organizationId")) {
            Long oid = updates.get("organizationId") == null ? null : Long.parseLong(updates.get("organizationId").toString());
            if (oid != null) {
                Organization org = organizationRepository.findById(oid)
                        .orElseThrow(() -> new EntityNotFoundException("Organization not found with id: " + oid));
                existing.setOrganization(org);
            } else {
                existing.setOrganization(null);
            }
        }

        Department saved = departmentRepository.save(existing);
        return departmentMapper.toDTO(saved);
    }


}

