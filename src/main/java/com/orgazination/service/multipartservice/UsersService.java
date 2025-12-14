package com.orgazination.service.multipartservice;


import com.orgazination.dto.UserRequestDTO;
import com.orgazination.dto.UserResponseDTO;
import com.orgazination.entity.User;
import com.orgazination.mapper.UserMapper;
import com.orgazination.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UsersService {




        private final UserRepository userRepository;
        private final UserMapper userMapper;

        // -----------------------------
        // دریافت همه کاربران
        // -----------------------------
        public List<UserResponseDTO> findAll() {
            return userRepository.findAll()
                    .stream()
                    .map(userMapper::toDTO)
                    .toList();
        }

        // -----------------------------
        // ایجاد کاربر با JSON/XML
        // -----------------------------
        public User createUser(UserRequestDTO dto) {
            User user = userMapper.toEntity(dto);
            user.setRegisteredAt(LocalDateTime.now());
            return userRepository.save(user);
        }

        // -----------------------------
        // ایجاد کاربر از طریق فرم HTML
        // همراه با آپلود فایل (Profile Image)
        // -----------------------------
        public User createUserFromForm(UserRequestDTO dto, MultipartFile file) {
            User user = userMapper.toEntity(dto);
            user.setRegisteredAt(LocalDateTime.now());

            if (user.getMetadata() == null){
                user.setMetadata(new HashMap<>());
            }

            // آپلود فایل
            if (!file.isEmpty()) {
                String path = saveFile(file);
                user.getMetadata().put("profileImagePath", path);
            }

            return userRepository.save(user);
        }

        // -----------------------------
        // دریافت کاربر
        // -----------------------------
        public User findById(Long id) {
            return userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found"));
        }

        // -----------------------------
        // ذخیره فایل
        // -----------------------------
        private String saveFile(MultipartFile file) {
            try {
                Path uploadDir = Paths.get("uploads/profile");
                Files.createDirectories(uploadDir);

                String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
                Path filePath = uploadDir.resolve(fileName);

                Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                return filePath.toString();

            } catch (IOException e) {
                throw new RuntimeException("File upload error", e);
            }
        }
    }




