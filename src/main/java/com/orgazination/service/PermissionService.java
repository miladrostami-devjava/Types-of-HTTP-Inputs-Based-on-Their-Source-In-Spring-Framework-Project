package com.orgazination.service;


import com.orgazination.dto.PermissionDTO;
import com.orgazination.entity.Permission;
import com.orgazination.entity.User;
import com.orgazination.exception.EntityNotFoundException;
import com.orgazination.mapper.PermissionMapper;
import com.orgazination.repository.PermissionRepository;
import com.orgazination.repository.UserRepository;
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
public class PermissionService {

    private final PermissionRepository permissionRepository;
    private final UserRepository userRepository;
    private final PermissionMapper permissionMapper;

    public PermissionDTO createPermission(PermissionDTO dto) {
        Permission permission = permissionMapper.toEntity(dto);

        // اتصال کاربران به Permission در صورت وجود userIds
        if (dto.userIds() != null) {
            for (Long userId : dto.userIds()) {
                User user = userRepository.findById(userId)
                        .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + userId));
                permission.getUsers().add(user);
            }
        }

        Permission saved = permissionRepository.save(permission);
        return permissionMapper.toDTO(saved);
    }

    public PermissionDTO updatePermission(Long id, PermissionDTO dto) {
        Permission existing = permissionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Permission not found with id: " + id));

        existing.setCode(dto.code());
        existing.setLevel(dto.level());

        // بروزرسانی کاربران
        existing.getUsers().clear();
        if (dto.userIds() != null) {
            for (Long userId : dto.userIds()) {
                User user = userRepository.findById(userId)
                        .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + userId));
                existing.getUsers().add(user);
            }
        }

        Permission updated = permissionRepository.save(existing);
        return permissionMapper.toDTO(updated);
    }

    public PermissionDTO getPermission(Long id) {
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Permission not found with id: " + id));
        return permissionMapper.toDTO(permission);
    }

    public List<PermissionDTO> getAllPermissions() {
        return permissionRepository.findAll()
                .stream()
                .map(permissionMapper::toDTO)
                .collect(Collectors.toList());
    }

    public void deletePermission(Long id) {
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Permission not found with id: " + id));
        permissionRepository.delete(permission);
    }




    public List<PermissionDTO> createPermissionsBulk(List<PermissionDTO> dtos) {
        if (dtos == null || dtos.isEmpty()) return List.of();
        List<Permission> entities = new ArrayList<>();
        for (PermissionDTO dto : dtos) {
            Permission p = permissionMapper.toEntity(dto);
            if (dto.userIds() != null) {
                for (Long uid : dto.userIds()) {
                    User user = userRepository.findById(uid)
                            .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + uid));
                    p.getUsers().add(user);
                }
            }
            entities.add(p);
        }
        List<Permission> saved = permissionRepository.saveAll(entities);
        return saved.stream().map(permissionMapper::toDTO).collect(Collectors.toList());
    }

    public PermissionDTO updatePartial(Long id, Map<String, Object> updates) {
        Permission existing = permissionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Permission not found with id: " + id));

        if (updates.containsKey("code")) existing.setCode((String) updates.get("code"));
        if (updates.containsKey("level")) {
            existing.setLevel(Enum.valueOf(com.orgazination.enums.PermissionLevel.class, updates.get("level").toString()));
        }
        if (updates.containsKey("userIds")) {
            existing.getUsers().clear();
            @SuppressWarnings("unchecked")
            List<Object> list = (List<Object>) updates.get("userIds");
            for (Object o : list) {
                Long uid = o instanceof Number ? ((Number) o).longValue() : Long.parseLong(o.toString());
                User user = userRepository.findById(uid)
                        .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + uid));
                existing.getUsers().add(user);
            }
        }

        Permission saved = permissionRepository.save(existing);
        return permissionMapper.toDTO(saved);
    }


}
