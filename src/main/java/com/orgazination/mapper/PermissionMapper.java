package com.orgazination.mapper;


import com.orgazination.dto.PermissionDTO;
import com.orgazination.entity.Permission;
import com.orgazination.entity.User;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class PermissionMapper {

    // -------------------------
    // Manual mapping: DTO → Entity
    // -------------------------
    public Permission toEntity(PermissionDTO dto) {
        if (dto == null) return null;

        Permission permission = new Permission();
        permission.setId(dto.id());
        permission.setCode(dto.code());
        permission.setLevel(dto.level());

        // Map userIds → Set<User>
        if (dto.userIds() != null) {
            Set<User> users = dto.userIds().stream()
                    .map(this::userFromId)
                    .collect(Collectors.toSet());
            permission.setUsers(users);
        }

        return permission;
    }

    // -------------------------
    // Manual mapping: Entity → DTO
    // -------------------------
    public PermissionDTO toDTO(Permission permission) {
        if (permission == null) return null;

        Set<Long> userIds = null;
        if (permission.getUsers() != null) {
            userIds = permission.getUsers().stream()
                    .map(User::getId)
                    .collect(Collectors.toSet());
        }

        return new PermissionDTO(
                permission.getId(),
                permission.getCode(),
                permission.getLevel(),
                userIds
        );
    }

    // -------------------------
    // helper method: create User from id
    // -------------------------
    private User userFromId(Long id) {
        if (id == null) return null;
        User user = new User();
        user.setId(id);
        return user;
    }
}
