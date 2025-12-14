package com.orgazination.controller.multipartfilecontroller;


import com.orgazination.dto.UserRequestDTO;
import com.orgazination.dto.UserResponseDTO;
import com.orgazination.entity.User;
import com.orgazination.mapper.UserMapper;
import com.orgazination.service.multipartservice.UsersService;
import com.orgazination.wrapper.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/api/v3/users")
@RequiredArgsConstructor
public class UsersController {

//http:localhost:8089/api/v3/users/create
//http:localhost:8089/api/v3/users/creates
//http:localhost:8089/api/v3/users/api
//http:localhost:8089/api/v3/users/api/1
    private final UsersService userService;
    private final UserMapper userMapper;

    // -------------------------------
    // 1) صفحه لیست کاربران (Thymeleaf)
    // -------------------------------
    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        return "users/list";
    }

    // -------------------------------
    // 2) صفحه فرم ایجاد کاربر
    // -------------------------------
    @GetMapping("/create")
    public String createUserForm(Model model) {
        model.addAttribute("userForm", new UserRequestDTO(
                "", "", 18, "", true, null, List.of(), Map.of(), null
        ));
        return "users/create";
    }

    // ----------------------------------------------------
    // 3) دریافت داده فرم HTML با @ModelAttribute (Thymeleaf)
    // ----------------------------------------------------
    @PostMapping("/creates")
    public String createUserSubmit(
            @ModelAttribute("userForm") UserRequestDTO dto,
            @RequestParam("profileImage") MultipartFile file,
            Model model
    ) {
        userService.createUserFromForm(dto, file);
        model.addAttribute("success", true);
        return "users/create";
    }

    // -------------------------------------------------------
    // 4) ایجاد کاربر با @RequestBody (JSON یا XML)
    // -------------------------------------------------------
    @PostMapping(value = "/api", consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    @ResponseBody
    public ApiResponse<UserResponseDTO> createUserApi(
            @RequestBody UserRequestDTO dto
    ) {
        User user = userService.createUser(dto);
        return ApiResponse.success(userMapper.toDTO(user));
    }

    // -------------------------------------------------------
    // 5) دریافت کاربر با ID (JSON یا XML)
    // -------------------------------------------------------
    @GetMapping(value = "/api/{id}", produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    @ResponseBody
    public ApiResponse<UserResponseDTO> getUserApi(@PathVariable Long id) {
        return ApiResponse.success(userMapper.toDTO(userService.findById(id)));
    }




}
