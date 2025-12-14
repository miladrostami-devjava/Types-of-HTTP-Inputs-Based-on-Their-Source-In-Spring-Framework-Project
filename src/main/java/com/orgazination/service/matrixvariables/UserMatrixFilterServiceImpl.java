package com.orgazination.service.matrixvariables;

import com.orgazination.dto.UserResponseDTO;
import com.orgazination.enums.Role;
import com.orgazination.mapper.UserMapper;
import com.orgazination.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserMatrixFilterServiceImpl implements UserMatrixFilterService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;



    @Override
    public List<UserResponseDTO> filterUserByMatrix(Role role, Boolean active, Integer minAge, Integer maxAge, Long organizationId) {
        return userRepository.findAll().stream()
                .filter(u -> role == null || u.getRole() == role)
                .filter(u -> active == null || u.getActive().equals(active))
                .filter(u -> minAge == null || u.getAge() >= minAge)
                .filter(u -> maxAge == null || u.getAge() <= maxAge)
                .filter(u -> organizationId == null ||
                        (u.getOrganization() != null &&
                                u.getOrganization().getId().equals(organizationId)))
                .map(userMapper::toDTO)
                .toList();
    }
    }


