package com.orgazination.mapper;


import com.orgazination.dto.DepartmentDTO;
import com.orgazination.entity.Department;
import com.orgazination.entity.Organization;
import org.springframework.stereotype.Component;

@Component
public class DepartmentMapper {

    // -------------------------
    // DTO → Entity
    // -------------------------
    public Department toEntity(DepartmentDTO dto) {
        if (dto == null) return null;

        Department dept = new Department();
        dept.setId(dto.id());
        dept.setName(dto.name());
        dept.setFloorNumber(dto.floorNumber());

        // Map organizationId → Organization
        if (dto.organizationId() != null) {
            Organization org = new Organization();
            org.setId(dto.organizationId());
            dept.setOrganization(org);
        }

        return dept;
    }

    // -------------------------
    // Entity → DTO
    // -------------------------
    public DepartmentDTO toDTO(Department dept) {
        if (dept == null) return null;

        Long organizationId = null;
        if (dept.getOrganization() != null) {
            organizationId = dept.getOrganization().getId();
        }

        return new DepartmentDTO(
                dept.getId(),
                dept.getName(),
                dept.getFloorNumber(),
                organizationId
        );
    }

    // -------------------------
    // helper method (اختیاری)
    // -------------------------
    private Organization mapOrganization(Long id) {
        if (id == null) return null;
        Organization org = new Organization();
        org.setId(id);
        return org;
    }
}
