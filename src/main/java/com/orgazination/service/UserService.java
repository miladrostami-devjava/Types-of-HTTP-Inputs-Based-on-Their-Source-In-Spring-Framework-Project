package com.orgazination.service;



import com.orgazination.dto.UserRequestDTO;
import com.orgazination.dto.UserResponseDTO;
import com.orgazination.entity.User;
import com.orgazination.mapper.UserMapper;
import com.orgazination.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponseDTO createUser(UserRequestDTO dto){
        User user = userMapper.toEntity(dto);
        userRepository.save(user);
        return userMapper.toDTO(user);
    }

    public List<UserResponseDTO> getAllUsers(){
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDTO)
                .collect(Collectors.toList());
    }


    public UserResponseDTO createAnUser(UserRequestDTO dto){
        User user = userMapper.toEntity(dto);
        user.setRegisteredAt(LocalDateTime.now());
        User saved = userRepository.save(user);
        return userMapper.toDTO(saved);
    }

    public List<UserResponseDTO> createUsersBulk(List<UserRequestDTO> dtos) {
        if (dtos == null || dtos.isEmpty()) return List.of();
        List<User> entities = dtos.stream().map(userMapper::toEntity).collect(Collectors.toList());
        entities.forEach(u -> {
            if (u.getRegisteredAt() == null) u.setRegisteredAt(LocalDateTime.now());
        });
        List<User> saved = userRepository.saveAll(entities);
        return saved.stream().map(userMapper::toDTO).collect(Collectors.toList());
    }

    public UserResponseDTO updatePartial(Long id, Map<String, Object> updates) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));

        // apply basic fields; validate types cautiously
        if (updates.containsKey("firstName")) {
            existing.setFirstName((String) updates.get("firstName"));
        }
        if (updates.containsKey("lastName")) {
            existing.setLastName((String) updates.get("lastName"));
        }
        if (updates.containsKey("age")) {
            Object o = updates.get("age");
            if (o instanceof Number) existing.setAge(((Number) o).intValue());
            else existing.setAge(Integer.parseInt(o.toString()));
        }
        if (updates.containsKey("email")) {
            existing.setEmail((String) updates.get("email"));
        }
        if (updates.containsKey("active")) {
            Object o = updates.get("active");
            if (o instanceof Boolean) existing.setActive((Boolean) o);
            else existing.setActive(Boolean.parseBoolean(o.toString()));
        }
        if (updates.containsKey("role")) {
            String roleStr = updates.get("role").toString();
            existing.setRole(Enum.valueOf(com.orgazination.enums.Role.class, roleStr));
        }
        if (updates.containsKey("tags")) {
            @SuppressWarnings("unchecked")
            List<String> tags = (List<String>) updates.get("tags");
            existing.setTags(tags);
        }
        if (updates.containsKey("metadata")) {
            @SuppressWarnings("unchecked")
            Map<String, String> metadata = (Map<String, String>) updates.get("metadata");
            existing.setMetadata(metadata);
        }
        if (updates.containsKey("organizationId")) {
            Object oid = updates.get("organizationId");
            Long orgId = oid == null ? null : (oid instanceof Number ? ((Number) oid).longValue() : Long.parseLong(oid.toString()));
            if (orgId != null) {
                com.orgazination.entity.Organization org = new com.orgazination.entity.Organization();
                org.setId(orgId);
                existing.setOrganization(org);
            } else {
                existing.setOrganization(null);
            }
        }

        User saved = userRepository.save(existing);
        return userMapper.toDTO(saved);
    }
}




