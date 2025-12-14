package com.orgazination.service.formDataService;


import com.orgazination.dto.UserResponseDTO;
import com.orgazination.entity.User;
import com.orgazination.mapper.UserMapper;
import com.orgazination.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.orgazination.enums.Role;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Search service that accepts form parameters and performs in-memory filtering using repository data.
 * For production, convert these filters into repository queries (Specifications/QueryDSL).
 */
@Service
public class UserSearchFormService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserSearchFormService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public List<UserResponseDTO> search(String firstName, String lastName,
                                        Integer ageFrom, Integer ageTo,
                                        Boolean active, String roleStr,
                                        Set<String> tags, Long orgId, Long deptId) {

        Role role = null;
        if (roleStr != null && !roleStr.isBlank()) {
            try {
                role = Role.valueOf(roleStr);
            } catch (IllegalArgumentException ex) {
                // invalid role - ignore or handle as needed; here we treat as no role filter
                role = null;
            }
        }

        List<User> all = userRepository.findAll();
        Role finalRole = role;
        return all.stream()
                .filter(u -> firstName == null || u.getFirstName() != null && u.getFirstName().toLowerCase().contains(firstName.toLowerCase()))
                .filter(u -> lastName == null || u.getLastName() != null && u.getLastName().toLowerCase().contains(lastName.toLowerCase()))
                .filter(u -> ageFrom == null || (u.getAge() != null && u.getAge() >= ageFrom))
                .filter(u -> ageTo == null || (u.getAge() != null && u.getAge() <= ageTo))
                .filter(u -> active == null || (u.getActive() != null && u.getActive().equals(active)))
                .filter(u -> finalRole == null || (u.getRole() != null && u.getRole().equals(finalRole)))
                .filter(u -> tags == null || (u.getTags() != null && u.getTags().stream().anyMatch(tags::contains)))
                .filter(u -> orgId == null || (u.getOrganization() != null && u.getOrganization().getId().equals(orgId)))
                // deptId filter requires User->Department relation (not present in User entity). Skipped or implement if available.
                .map(userMapper::toDTO)
                .collect(Collectors.toList());
    }
}
