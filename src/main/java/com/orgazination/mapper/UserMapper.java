package com.orgazination.mapper;

import com.orgazination.dto.UserRequestDTO;
import com.orgazination.dto.UserResponseDTO;
import com.orgazination.entity.Organization;
import com.orgazination.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    // -------------------------
    //   Manual Mapping toEntity
    // -------------------------
    public User toEntity(UserRequestDTO dto) {
        if (dto == null) return null;

        User user = new User();
        user.setFirstName(dto.firstName());
        user.setLastName(dto.lastName());
        user.setAge(dto.age());
        user.setEmail(dto.email());
        user.setActive(dto.active());
        user.setRole(dto.role());
        user.setTags(dto.tags());
        user.setMetadata(dto.metadata());

        // organizationId → Organization
        if (dto.organizationId() != null) {
            Organization org = new Organization();
            org.setId(dto.organizationId());
            user.setOrganization(org);
        }

        return user;
    }


    // -------------------------
    //   Manual Mapping toDTO
    // -------------------------
    public UserResponseDTO toDTO(User user) {
        if (user == null) return null;

        return new UserResponseDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getAge(),
                user.getEmail(),
                user.getActive(),
                user.getRegisteredAt(),
                user.getRole(),
                user.getTags(),
                user.getMetadata(),
                user.getOrganization() != null ? user.getOrganization().getId() : null
        );
    }


    // helper methods (حفظ شدند اما دیگر کاربرد خاصی ندارند)
    public Organization map(Long id) {
        if (id == null) return null;
        Organization o = new Organization();
        o.setId(id);
        return o;
    }

    public Long map(Organization organization) {
        return organization == null ? null : organization.getId();
    }
}
