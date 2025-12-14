package com.orgazination.service.springmvcmodelservice;

import com.orgazination.dto.UserResponseDTO;
import com.orgazination.dto.formdto.JoinOrganizationForm;
import com.orgazination.entity.Organization;
import com.orgazination.entity.User;
import com.orgazination.repository.OrganizationRepository;
import com.orgazination.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class OrganizationJoinRequestService {

    private final UserRepository userRepository;
    private final OrganizationRepository organizationRepository;

    public OrganizationJoinRequestService(
            UserRepository userRepository,
            OrganizationRepository organizationRepository
    ) {
        this.userRepository = userRepository;
        this.organizationRepository = organizationRepository;
    }

    public UserResponseDTO processJoinRequest(JoinOrganizationForm form) {

        Organization org = organizationRepository.findById(form.getOrganizationId())
                .orElseThrow(() -> new IllegalArgumentException("Organization not found"));

        User user = new User();
        user.setFirstName(form.getFirstName());
        user.setLastName(form.getLastName());
        user.setAge(form.getAge());
        user.setEmail(form.getEmail());
        user.setActive(false); // pending approval
        user.setRegisteredAt(LocalDateTime.now());
        user.setOrganization(org);

        User saved = userRepository.save(user);

        return new UserResponseDTO(
                saved.getId(),
                saved.getFirstName(),
                saved.getLastName(),
                saved.getAge(),
                saved.getEmail(),
                saved.getActive(),
                saved.getRegisteredAt(),
                saved.getRole(),
                saved.getTags(),
                saved.getMetadata(),
                org.getId()
        );
    }
}

