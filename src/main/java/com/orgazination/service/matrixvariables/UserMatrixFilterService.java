package com.orgazination.service.matrixvariables;

import com.orgazination.dto.UserResponseDTO;
import com.orgazination.enums.Role;

import java.util.List;

public interface UserMatrixFilterService {

   List<UserResponseDTO> filterUserByMatrix (
           Role role,
           Boolean active,
           Integer minAge,
           Integer maxAge,
           Long organizationId
   );


}
