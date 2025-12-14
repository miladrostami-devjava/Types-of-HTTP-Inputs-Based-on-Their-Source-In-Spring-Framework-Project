package com.orgazination.mapper;

import com.orgazination.dto.OrganizationDTO;
import com.orgazination.entity.Department;
import com.orgazination.entity.Organization;
import com.orgazination.entity.User;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class OrganizationMapper {

    // -------------------------
    // DTO → Entity
    // -------------------------
    public Organization toEntity(OrganizationDTO dto) {
        if (dto == null) return null;

        Organization org = new Organization();
        org.setId(dto.id());
        org.setName(dto.name());
        org.setType(dto.type());
        org.setActive(dto.active());

        // Map userIds → List<User>
        if (dto.userIds() != null) {
            List<User> users = new ArrayList<>();
            for (Long id : dto.userIds()) {
                User u = new User();
                u.setId(id);
                users.add(u);
            }
            org.setUsers(users);
        }

        // Map departmentIds → List<Department>
        if (dto.departmentIds() != null) {
            List<Department> departments = new ArrayList<>();
            for (Long id : dto.departmentIds()) {
                Department d = new Department();
                d.setId(id);
                departments.add(d);
            }
            org.setDepartments(departments);
        }

        return org;
    }

    // -------------------------
    // Entity → DTO
    // -------------------------
    public OrganizationDTO toDTO(Organization org) {
        if (org == null) return null;

        List<Long> userIds = null;
        if (org.getUsers() != null) {
            userIds = new ArrayList<>();
            for (User u : org.getUsers()) {
                userIds.add(u.getId());
            }
        }

        List<Long> departmentIds = null;
        if (org.getDepartments() != null) {
            departmentIds = new ArrayList<>();
            for (Department d : org.getDepartments()) {
                departmentIds.add(d.getId());
            }
        }

        return new OrganizationDTO(
                org.getId(),
                org.getName(),
                org.getType(),
                org.getActive(),
                userIds,
                departmentIds
        );
    }

    // -------------------------
    // helper methods (در صورت نیاز)
    // -------------------------
    private User mapUser(Long id) {
        if (id == null) return null;
        User user = new User();
        user.setId(id);
        return user;
    }

    private Department mapDepartment(Long id) {
        if (id == null) return null;
        Department d = new Department();
        d.setId(id);
        return d;
    }
}
