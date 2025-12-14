package com.orgazination.controller.viewcontroller;

import com.orgazination.entity.User;
import com.orgazination.repository.OrganizationRepository;
import com.orgazination.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/web/join-org")
public class JoinOrganizationViewController {

    private final UserRepository userRepository;
    private final OrganizationRepository organizationRepository;

    public JoinOrganizationViewController(UserRepository userRepository, OrganizationRepository organizationRepository) {
        this.userRepository = userRepository;
        this.organizationRepository = organizationRepository;
    }
//http://localhost:8089/web/join-org/details/1
    @GetMapping("/details/{userId}")
    public String showRequestDetails(
            @PathVariable Long userId,
            Model model
    ) {
        User user = userRepository.findById(userId)
                .orElseThrow();

        model.addAttribute("user", user);
        model.addAttribute("organization", user.getOrganization());

        return "join-request-details"; // Thymeleaf template name
    }
}

